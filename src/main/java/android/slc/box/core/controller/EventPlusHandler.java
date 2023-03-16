package android.slc.box.core.controller;

import javafx.event.EventHandler;
import javafx.stage.WindowEvent;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/**
 * @author slc
 * @date 2022/09/27 上午 9:18
 */
public class EventPlusHandler implements EventHandler<WindowEvent> {

    private final List<EventPlusHandlerListener> eventPlusHandlerListenerList = new ArrayList<>();
    private boolean listenerTraverseSpecies = false;
    private final List<AwaitEventPlusHandlerListener> awaitEventPlusHandlerListenerList = new ArrayList<>();

    /**
     * 添加窗口关闭监听
     *
     * @param eventPlusHandlerListener
     */
    public synchronized void addEventPlusHandlerListener(EventPlusHandlerListener eventPlusHandlerListener) {
        if (listenerTraverseSpecies) {
            awaitEventPlusHandlerListenerList.add(new AwaitEventPlusHandlerListener(eventPlusHandlerListener, AwaitEventPlusHandlerListener.AwaitEventType.ADD));
            return;
        }
        eventPlusHandlerListenerList.add(eventPlusHandlerListener);
    }

    /**
     * 移除窗口关闭监听
     *
     * @param eventPlusHandlerListener
     */
    public synchronized void removeEventPlusHandlerListener(EventPlusHandlerListener eventPlusHandlerListener) {
        if (listenerTraverseSpecies) {
            awaitEventPlusHandlerListenerList.add(new AwaitEventPlusHandlerListener(eventPlusHandlerListener, AwaitEventPlusHandlerListener.AwaitEventType.REMOVE));
            return;
        }
        eventPlusHandlerListenerList.remove(eventPlusHandlerListener);
    }

    /**
     * 通知
     *
     * @param event
     */
    private synchronized void notifyHandle(WindowEvent event) {
        if (event.isConsumed()) {
            return;
        }
        //监听迭代
        listenerTraverseSpecies = true;
        //按照优先级排序
        eventPlusHandlerListenerList.sort(Comparator.comparingInt(EventPlusHandlerListener::getPriority));
        Iterator<EventPlusHandlerListener> eventPlusHandlerListenerListIterator = eventPlusHandlerListenerList.iterator();
        EventPlusHandlerListener eventPlusHandlerListener;
        while (eventPlusHandlerListenerListIterator.hasNext()) {
            //获取下一个监听进行处理
            eventPlusHandlerListener = eventPlusHandlerListenerListIterator.next();
            if (!event.isConsumed()) {
                boolean listenerStatus = eventPlusHandlerListener.handle(event);
                if (listenerStatus) {
                    eventPlusHandlerListenerListIterator.remove();
                }
            } else if (eventPlusHandlerListener.consumedIsListener()) {
                eventPlusHandlerListener.handle(event);
            }
        }
        //eventPlusHandlerListenerList.removeAll(waitRemovalList);
        for (AwaitEventPlusHandlerListener awaitEventPlusHandlerListener : awaitEventPlusHandlerListenerList) {
            switch (awaitEventPlusHandlerListener.awaitEventType) {
                case ADD:
                    eventPlusHandlerListenerList.add(awaitEventPlusHandlerListener.eventPlusHandlerListener);
                    break;
                case REMOVE:
                    eventPlusHandlerListenerList.remove(awaitEventPlusHandlerListener.eventPlusHandlerListener);
                    break;
            }
        }
        listenerTraverseSpecies = false;
    }

    @Override
    public void handle(WindowEvent event) {
        notifyHandle(event);
    }

    /**
     * 窗口关闭监听
     */
    public interface EventPlusHandlerListener {
        int PRIORITY_HIGHEST = 0;
        int PRIORITY_LOWEST = 100;
        //常用
        int PRIORITY_COMMONLY = 50;

        /**
         * 关闭监听
         * 返回值 返回true则表示后续不在监听，false反之
         */
        boolean handle(WindowEvent event);

        /**
         * 优先级
         *
         * @return
         */
        default int getPriority() {
            return PRIORITY_COMMONLY;
        }

        /**
         * 被消耗了是否也监听
         *
         * @return
         */
        default boolean consumedIsListener() {
            return false;
        }
    }

    public static class AwaitEventPlusHandlerListener {
        private final EventPlusHandlerListener eventPlusHandlerListener;
        private final AwaitEventType awaitEventType;

        public AwaitEventPlusHandlerListener(EventPlusHandlerListener eventPlusHandlerListener, AwaitEventType awaitEventType) {
            this.eventPlusHandlerListener = eventPlusHandlerListener;
            this.awaitEventType = awaitEventType;
        }

        public EventPlusHandlerListener getEventPlusHandlerListener() {
            return eventPlusHandlerListener;
        }

        public AwaitEventType getAwaitEventType() {
            return awaitEventType;
        }

        public enum AwaitEventType {
            ADD,
            REMOVE
        }
    }
}
