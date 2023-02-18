package android.slc.box.or;

import android.slc.box.commonlibrary.compat.SlcResourceUtils;
import android.slc.box.core.provider.ResourceProvider;

public class SlcCallbackConfig {
    public static final SlcCallbackConfig defSlcCallbackConfig = new SlcCallbackConfig();
    private String mDialogMsg;
    private String mToastRes;
    private boolean mIsShowDialog;
    private boolean mIsShowToast = false;
    private boolean mIsAutoDismissDialog = true;

    private SlcCallbackConfig() {
    }

    private SlcCallbackConfig(String mDialogMsg, String mToastRes, boolean mIsShowDialog, boolean mIsShowToast, boolean isAutoDismissDialog) {
        this.mDialogMsg = mDialogMsg;
        this.mToastRes = mToastRes;
        this.mIsShowDialog = mIsShowDialog;
        this.mIsShowToast = mIsShowToast;
        this.mIsAutoDismissDialog = isAutoDismissDialog;
    }

    public String getDialogMsg() {
        return mDialogMsg;
    }

    public String getToastRes() {
        return mToastRes;
    }

    public boolean isIsShowDialog() {
        return mIsShowDialog;
    }

    public boolean isIsShowToast() {
        return mIsShowToast;
    }

    public boolean isIsAutoDismissDialog() {
        return mIsAutoDismissDialog;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static class Builder {
        private String mDialogMsg;
        private String mToastRes;
        private boolean mIsShowDialog;
        private boolean mIsShowToast = true;
        private boolean mIsAutoDismissDialog = true;

        public Builder() {
            mDialogMsg = SlcResourceUtils.getString(ResourceProvider.getInstance().getResourceBundle(), "net_date_is_loading");
            mToastRes = SlcResourceUtils.getString(ResourceProvider.getInstance().getResourceBundle(),
                    "net_date_acquisition_failed");
        }

        public Builder showDialog(boolean showDialog) {
            mIsShowDialog = showDialog;
            return this;
        }

        public Builder showToast(boolean showToast) {
            mIsShowToast = showToast;
            return this;
        }

        public Builder setDialogMsg(String dialogMsg) {
            this.mDialogMsg = dialogMsg;
            showDialog(true);
            return this;
        }

        public Builder setToastRes(String toastRes) {
            this.mToastRes = toastRes;
            showToast(true);
            return this;
        }

        public Builder setIsAutoDismissDialog(boolean isAutoDismissDialog) {
            this.mIsAutoDismissDialog = isAutoDismissDialog;
            return this;
        }

        public SlcCallbackConfig build() {
            return new SlcCallbackConfig(mDialogMsg, mToastRes, mIsShowDialog, mIsShowToast, mIsAutoDismissDialog);
        }
    }
}
