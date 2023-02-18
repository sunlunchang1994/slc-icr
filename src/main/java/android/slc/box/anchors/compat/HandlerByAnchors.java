package android.slc.box.anchors.compat;

import javafx.application.Platform;

public class HandlerByAnchors {
    public void post(Runnable runnable){
        Platform.runLater(runnable);
    }
}
