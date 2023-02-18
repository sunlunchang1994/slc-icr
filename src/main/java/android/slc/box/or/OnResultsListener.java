package android.slc.box.or;

public interface OnResultsListener<T> {
    void onSucceed(T data);

    void onError(int errorCode, String errorMessage);
}