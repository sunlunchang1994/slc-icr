package android.slc.box.anchors.task

import android.slc.box.anchors.AnchorsRuntime
import android.slc.box.anchors.util.Utils.compareTask
import android.slc.box.anchors.log.LogTaskListener
import android.slc.box.anchors.task.listener.TaskListener
import android.slc.box.anchors.task.listener.TaskListenerBuilder
import android.slc.box.anchors.task.lock.LockableTask
import android.slc.box.anchors.task.project.Project
import org.apache.commons.lang3.StringUtils
import java.util.*
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.CopyOnWriteArraySet

/**
 * created by yummylau on 2019/03/11
 */
abstract class Task @JvmOverloads constructor(//mId,唯一存在
    val id: String, //是否是异步存在
    val isAsyncTask: Boolean = false
) : Runnable, Comparable<Task> {

    @TaskState
    var state: Int
        protected set
    var priority //优先级，数值越低，优先级越低
            : Int
    var executeTime: Long = 0
        protected set
    val behindTasks = CopyOnWriteArrayList<Task>() //被依赖者
    val dependTasks = CopyOnWriteArraySet<Task>() //依赖者
    private val taskListeners: MutableList<TaskListener> = ArrayList() //监听器
    private var logTaskListeners: TaskListener? = LogTaskListener()
    internal lateinit var anchorsRuntime: AnchorsRuntime

    internal fun bindRuntime(anchorsRuntime: AnchorsRuntime) {
        this.anchorsRuntime = anchorsRuntime;
    }

    fun addTaskListener(function: TaskListenerBuilder.() -> Unit) {
        taskListeners.add(TaskListenerBuilder().also(function))
    }

    fun addTaskListener(taskListener: TaskListener?) {
        taskListener?.let {
            if (!taskListeners.contains(it)) {
                taskListeners.add(it)
            }
        }
    }

    @Synchronized
    open fun start() {
        if (state != TaskState.IDLE) {
            throw RuntimeException("can no run task $id again!")
        }
        toStart()
        executeTime = System.currentTimeMillis()
        anchorsRuntime.executeTask(this)
    }

    override fun run() {
        toRunning()
        run(id)
        toFinish()
        val behindTaskIds = modifySons(behindTasks.map { it.id }.toTypedArray())
        tryCutoutBehind(behindTaskIds)
        notifyBehindTasks()
        release()
    }

    protected abstract fun run(name: String)

    protected open fun modifySons(behindTaskIds: Array<String>): Array<String> {
        return behindTaskIds
    }

    fun toStart() {
        state = TaskState.START
        anchorsRuntime.setStateInfo(this)
        if (anchorsRuntime.debuggable) {
            logTaskListeners!!.onStart(this)
        }
        for (listener in taskListeners) {
            listener.onStart(this)
        }
    }

    fun toRunning() {
        state = TaskState.RUNNING
        anchorsRuntime.setStateInfo(this)
        anchorsRuntime.setThreadName(this, Thread.currentThread().name)
        if (anchorsRuntime.debuggable) {
            logTaskListeners!!.onRunning(this)
        }
        for (listener in taskListeners) {
            listener.onRunning(this)
        }
    }

    fun toFinish() {
        state = TaskState.FINISHED
        anchorsRuntime.setStateInfo(this)
        if (anchorsRuntime.debuggable) {
            logTaskListeners!!.onFinish(this)
        }
        for (listener in taskListeners) {
            listener.onFinish(this)
        }
    }

    val dependTaskName: Set<String>
        get() {
            val result: MutableSet<String> = HashSet()
            for (task in dependTasks) {
                result.add(task.id)
            }
            return result
        }

    fun removeDepend(originTask: Task?) {
        if (dependTasks.contains(originTask)) {
            dependTasks.remove(originTask)
        }
    }

    fun updateBehind(updateTask: Task, originTask: Task?) {
        if (behindTasks.contains(originTask)) {
            behindTasks.remove(originTask)
        }
        behindTasks.add(updateTask)
    }

    /**
     * 后置触发, 和 [Task.dependOn] 方向相反，都可以设置依赖关系
     *
     * @param task
     */
    open fun behind(task: Task) {
        var itTask = task
        if (itTask !== this) {
            if (itTask is Project) {
                itTask = itTask.startTask
            }
            behindTasks.add(itTask)
            itTask.dependOn(this)
        }
    }

    open fun removeBehind(task: Task) {
        var itTask = task
        if (itTask !== this) {
            if (itTask is Project) {
                itTask = itTask.startTask
            }
            behindTasks.remove(itTask)
            itTask.removeDependence(this)
        }
    }

    /**
     * 前置条件, 和 [Task.behind] 方向相反，都可以设置依赖关系
     *
     * @param task
     */
    open fun dependOn(task: Task) {
        var itTask = task
        if (itTask !== this) {
            if (itTask is Project) {
                itTask = itTask.endTask
            }
            dependTasks.add(itTask)
            //防止外部所有直接调用dependOn无法构建完整图
            if (!itTask.behindTasks.contains(this)) {
                itTask.behindTasks.add(this)
            }
        }
    }

    open fun removeDependence(task: Task) {
        var itTask = task
        if (itTask !== this) {
            if (itTask is Project) {
                itTask = itTask.endTask
            }
            dependTasks.remove(itTask)
            if (itTask.behindTasks.contains(this)) {
                itTask.behindTasks.remove(this)
            }
        }
    }


    private fun removeDependenceChain(task: Task) {
        removeDependence(task)//删除前驱节点
        if (dependTasks.isEmpty()) {
            //如果没有其他依赖节点，删除后续任务的依赖关系
            for (behindTask in behindTasks) {
                behindTask.removeDependenceChain(this)
            }
            anchorsRuntime.removeAnchorTask(id)
        }
    }

    private fun tryCutoutBehind(behindTaskIds: Array<String>) {
        val cutOutTasks = behindTasks.filterNot { behindTaskIds.contains(it.id) }
        for (task in cutOutTasks) {
            task.removeDependenceChain(this)
        }
    }

    override fun compareTo(other: Task): Int {
        return compareTask(this, other)
    }

    /**
     * 通知后置者自己已经完成了
     */
    fun notifyBehindTasks() {
        if (this is LockableTask) {
            if (!this.successToUnlock()) {
                return
            }
        }
        if (behindTasks.isNotEmpty()) {
            if (behindTasks.size > 1) {
                val elements = behindTasks.toTypedArray()
                Arrays.sort(elements, anchorsRuntime.taskComparator)
                for (index in elements.indices) {
                    behindTasks[index] = elements[index]
                }
//                Collections.sort(behindTasks, anchorsRuntime.taskComparator)
            }
            //遍历记下来的任务，通知它们说存在的前置已经完成
            for (task in behindTasks) {
                task.dependTaskFinish(this)
            }
        }
    }

    /**
     * 依赖的任务已经完成
     * 比如 B -> A (B 依赖 A), A 完成之后调用该方法通知 B "A依赖已经完成了"
     * 当且仅当 B 的所有依赖都已经完成了, B 开始执行
     *
     * @param dependTask
     */
    @Synchronized
    fun dependTaskFinish(dependTask: Task?) {
        if (dependTasks.isEmpty()) {
            return
        }
        dependTasks.remove(dependTask)
        //所有前置任务都已经完成了
        if (dependTasks.isEmpty()) {
            start()
        }
    }

    open fun release() {
        state = TaskState.RELEASE
        anchorsRuntime.setStateInfo(this)
        anchorsRuntime.removeAnchorTask(id)
        anchorsRuntime.getTaskRuntimeInfo(id)?.clearTask()
        dependTasks.clear()
        behindTasks.clear()
        if (anchorsRuntime.debuggable) {
            logTaskListeners?.onRelease(this)
            logTaskListeners = null
        }
        for (listener in taskListeners) {
            listener.onRelease(this)
        }
        taskListeners.clear()
    }

    companion object {
        const val DEFAULT_PRIORITY = 0
    }

    init {
        priority = DEFAULT_PRIORITY
        require(!StringUtils.isEmpty(id)) { "task's mId can't be empty" }
        state = TaskState.IDLE
    }
}
