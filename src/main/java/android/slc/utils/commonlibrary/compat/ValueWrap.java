package android.slc.utils.commonlibrary.compat;

/**
 * @author slc
 * @date 2022/04/02 下午 7:07
 */
public class ValueWrap<T> {
    private T data;

    public ValueWrap(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
