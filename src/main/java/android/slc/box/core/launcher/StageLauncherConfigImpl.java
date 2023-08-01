package android.slc.box.core.launcher;

import android.slc.box.core.utils.StageUtils;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;

public class StageLauncherConfigImpl implements StageLauncherConfig {

    @Override
    public void setStageParams(@NotNull Stage currentStage) {

    }

    @Override
    public void setStageParamsRunLast(@NotNull Stage currentStage) {
        StageLauncherConfig.super.setStageParamsRunLast(currentStage);
        StageUtils.setWindowMinSizeFromViewUtils(currentStage);
        //StageUtils.setWindowMaxSizeFromViewUtils(currentStage);
        //currentStage.centerOnScreen();
    }
}
