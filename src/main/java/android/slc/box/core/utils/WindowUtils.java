package android.slc.box.core.utils;

import android.slc.box.core.controller.EventPlusHandler;
import javafx.stage.Window;
import javafx.stage.WindowEvent;

public class WindowUtils {

    /**
     * 关闭窗口
     *
     * @param window
     */
    public static void destroy(Window window) {
        if (window != null) {
            window.fireEvent(new WindowEvent(window, WindowEvent.WINDOW_CLOSE_REQUEST));
        }
    }

    public static EventPlusHandler getOnWindowCloseRequest(Window window) {
        if (window == null) {
            return null;
        }
        if (window.getOnCloseRequest() instanceof EventPlusHandler) {
            EventPlusHandler onCloseEventHandler = (EventPlusHandler) window.getOnCloseRequest();
            return onCloseEventHandler;
        } else {
            EventPlusHandler onCloseEventHandler = new EventPlusHandler();
            window.setOnCloseRequest(onCloseEventHandler);
            return onCloseEventHandler;
        }
    }

    public static void addOnWindowCloseRequest(Window window, EventPlusHandler.EventPlusHandlerListener eventPlusHandlerListener) {
        EventPlusHandler eventPlusHandler = getOnWindowCloseRequest(window);
        if (eventPlusHandler != null) {
            eventPlusHandler.addEventPlusHandlerListener(eventPlusHandlerListener);
        }
    }

    public static void removeOnWindowCloseRequest(Window window, EventPlusHandler.EventPlusHandlerListener eventPlusHandlerListener) {
        EventPlusHandler eventPlusHandler = getOnWindowCloseRequest(window);
        if (eventPlusHandler != null) {
            eventPlusHandler.removeEventPlusHandlerListener(eventPlusHandlerListener);
        }
    }
}
