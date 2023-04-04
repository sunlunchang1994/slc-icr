package android.slc.box.core.utils


class DpUtils(private val windowWidth: Int? = null) {
    companion object {
        const val CMS_SCREEN_WIDTH = 411.0
        private val WINDOW_MAX_WIDTH = ViewUtils.getAppWindowMaxWidth()
    }

    private fun getWindowWidth(): Double {
        return windowWidth?.toDouble() ?: WINDOW_MAX_WIDTH
    }

    private fun getPxScale(): Double {
        return getWindowWidth() / CMS_SCREEN_WIDTH
    }

    private fun getDpScale(): Double {
        return CMS_SCREEN_WIDTH / getWindowWidth()
    }

    fun dp2Px(value: Int): Double {
        return String.format("%.2f", (value * getPxScale())).toDouble()
    }

    fun dp2Px(value: Float): Double {
        return String.format("%.2f", (value * getPxScale())).toDouble()
    }

    fun dp2Px(value: Double): Double {
        return String.format("%.2f", (value * getPxScale())).toDouble()
    }

    fun px2Dp(value: Int): Double {
        return String.format("%.2f", (value * getDpScale())).toDouble()
    }

    fun px2Dp(value: Float): Double {
        return String.format("%.2f", (value * getDpScale())).toDouble()
    }

    fun px2Dp(value: Double): Double {
        return String.format("%.2f", (value * getDpScale())).toDouble()
    }
}
