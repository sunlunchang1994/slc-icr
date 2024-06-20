package android.slc.ruoyi.core.page;

/**
 * 表格分页数据对象
 *
 * @author ruoyi
 */
public class TableDataInfoPlus extends TableDataInfoRuoYi {

    /**
     * 当前页
     */
    private int current;
    /**
     * 总页数
     */
    private int pages;
    /**
     * 是否最后一页
     */
    private boolean isLastPage;
    /**
     * 当前页的数量
     */
    private int size;

    public int getCurrent() {
        return current;
    }

    public void setCurrent(int current) {
        this.current = current;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public boolean isLastPage() {
        return isLastPage;
    }

    public void setLastPage(boolean lastPage) {
        isLastPage = lastPage;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
