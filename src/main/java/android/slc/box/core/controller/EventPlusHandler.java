package android.slc.box.core.controller;

import javafx.event.EventHandler;
import javafx.stage.WindowEvent;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * @author slc
 * @date 2022/09/27 上午 9:18
 */
public class EventPlusHandler implements EventHandler<WindowEvent> {

    private final List<EventPlusHandlerListener> eventPlusHandlerListenerList = new ArrayList<>();

    /**
     * 添加窗口关闭监听
     *
     * @param eventPlusHandlerListener
     */
    public void addEventPlusHandlerListener(EventPlusHandlerListener eventPlusHandlerListener) {
        eventPlusHandlerListenerList.add(eventPlusHandlerListener);
        eventPlusHandlerListenerList.sort(Comparator.comparingInt(EventPlusHandlerListener::getPriority));
    }

    /**
     * 移除窗口关闭监听
     *
     * @param eventPlusHandlerListener
     */
    public void removeEventPlusHandlerListener(EventPlusHandlerListener eventPlusHandlerListener) {
        eventPlusHandlerListenerList.remove(eventPlusHandlerListener);
    }

    /**
     * 通知
     *
     * @param event
     */
    private void notifyHandle(WindowEvent event) {
        eventPlusHandlerListenerList.sort(Comparator.comparingInt(EventPlusHandlerListener::getPriority));
        List<EventPlusHandlerListener> eventPlusHandlerListenerListTemp = new ArrayList<>(eventPlusHandlerListenerList);
        for (EventPlusHandlerListener eventPlusHandlerListener : eventPlusHandlerListenerListTemp) {
            eventPlusHandlerListener.handle(event);
        }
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
         * 返回值 返回true则拦截改监听继续往下走
         */
        void handle(WindowEvent event);

        /**
         * 优先级
         *
         * @return
         */
        default int getPriority() {
            return PRIORITY_COMMONLY;
        }
    }
}
