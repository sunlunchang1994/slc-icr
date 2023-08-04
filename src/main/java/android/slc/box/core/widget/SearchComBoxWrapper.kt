package android.slc.box.core.widget

import android.slc.box.core.property.DataChangeListener
import cn.hutool.core.collection.CollUtil
import cn.hutool.core.util.StrUtil
import javafx.application.Platform
import javafx.scene.control.ComboBox
import javafx.scene.input.MouseEvent

/**
 * 搜索选择框
 */
class SearchComBoxWrapper<T>(private val comboBox: ComboBox<T>, private val searchConversion: ((T) -> String)? = null) {
    companion object {
        //密集事件缓冲时间
        const val DEF_DENSE_POPUP_HIDE_BUFFER_TIME = 256
    }

    /**
     * item
     */
    var items: List<T> = mutableListOf()

    /**
     * 最后一次隐藏的时间
     */
    private var lastHideTime: Long = 0

    /**
     * 密集事件缓冲时间
     */
    var densePopupHideBufferTime = DEF_DENSE_POPUP_HIDE_BUFFER_TIME

    /**
     * 应用搜索
     */
    fun applySearch() {
        //开启编辑
        this.comboBox.isEditable = true
        //编辑文本监听
        this.comboBox.editor.textProperty().addListener(DataChangeListener {
            Platform.runLater {
                //此处将筛选运行在事件之后，不然系统会报错
                if (System.currentTimeMillis() - this.lastHideTime > densePopupHideBufferTime) {
                    //如果正在显示则筛选
                    if (this.comboBox.isShowing) {
                        val filterItems = filterItems()
                        this.comboBox.items.setAll(filterItems)
                    }
                }
            }
        })
        //添加输入框点击事件监听
        this.comboBox.editor.addEventFilter(MouseEvent.MOUSE_CLICKED) {
            if (this.comboBox.isShowing) {
                this.comboBox.hide()
            } else if (System.currentTimeMillis() - this.lastHideTime > densePopupHideBufferTime) {
                //此处是为了防止在显示后点击输入框，popup自动消失后此处才监听到事件，此时已经识别为隐藏状态，又把输入框调用出来，防止此bug
                this.comboBox.show()
            }
        }
        //添加显示状态监听
        this.comboBox.showingProperty().addListener(DataChangeListener {
            if (it) {
                this.comboBox.items.setAll(this.items)

            } else {
                this.lastHideTime = System.currentTimeMillis()
            }
        })
    }

    /**
     * 过滤item
     */
    private fun filterItems(): Collection<T> {
        return CollUtil.filterNew(this.items) { itItem ->
            return@filterNew searchConversion?.let { itSearchConversion ->
                StrUtil.contains(itSearchConversion.invoke(itItem), this.comboBox.editor.text)
            } ?: StrUtil.contains(itItem.toString(), this.comboBox.editor.text)
        }
    }
}