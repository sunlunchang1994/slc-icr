package android.slc.box.commonlibrary;

/**
 * @author slc
 * @date 2023/9/2
 **/
public class ZoomUtils {

    /**
     * 保持比例缩放
     *
     * @param srcWidth
     * @param srcHeight
     * @param targetWidth
     * @param targetHeight
     * @return
     */
    public static RectF preserveRatioZoom(double srcWidth, double srcHeight, double targetWidth, double targetHeight) {
        double srcRatio = srcWidth / srcHeight;
        double targetRatio = targetWidth / targetHeight;
        if (targetRatio > srcRatio) {
            //目标宽高比大于原始图片宽高比
            double tempTargetWidth = targetHeight / srcHeight * srcWidth;
            return new RectF(tempTargetWidth, targetHeight);
        }
        if (targetRatio < srcRatio) {
            //目标宽高比小于原始图片宽高比
            double tempTargetHeight = targetWidth / srcWidth * srcHeight;
            return new RectF(targetWidth, tempTargetHeight);
        }
        return new RectF(targetWidth, targetHeight);
    }

    public static class RectF {
        private double width;
        private double height;

        public RectF() {
        }

        public RectF(double width, double height) {
            this.width = width;
            this.height = height;
        }

        public double getWidth() {
            return width;
        }

        public void setWidth(double width) {
            this.width = width;
        }

        public double getHeight() {
            return height;
        }

        public void setHeight(double height) {
            this.height = height;
        }
    }
}
