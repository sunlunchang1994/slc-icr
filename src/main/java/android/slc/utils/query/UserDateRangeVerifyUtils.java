package android.slc.utils.query;

import org.apache.commons.lang3.StringUtils;
import org.dromara.common.boxes.SlcBoxesConstants;
import org.dromara.common.boxes.query.QUserDateRange;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.core.utils.DateUtils;

import java.text.ParseException;

/**
 * 用户日期信息验证工具类
 *
 * @author slc
 * @date 2022/03/12 下午 5:06
 */
public class UserDateRangeVerifyUtils {
    /**
     * 验证是否存在查询条件
     *
     * @param qUserDateRange
     */
    public static void verify(QUserDateRange qUserDateRange) {
        if (qUserDateRange == null) {
            throw new ServiceException("请选择查询条件");
        }
    }

    /**
     * 校验开始时间是否存在
     *
     * @param qUserDateRange
     */
    public static void verifyTimeStart(QUserDateRange qUserDateRange) {
        verify(qUserDateRange);
        if (StringUtils.isEmpty(qUserDateRange.getTimeStart())) {
            throw new ServiceException("请选择开始时间");
        }
    }


    /**
     * 校验结束时间是否存在
     *
     * @param qUserDateRange
     */
    public static void verifyTimeEnd(QUserDateRange qUserDateRange) {
        verify(qUserDateRange);
        if (StringUtils.isEmpty(qUserDateRange.getTimeEnd())) {
            throw new ServiceException("请选择结束时间");
        }
    }

    /**
     * 检验开始和结束时间是否存在
     *
     * @param qUserDateRange
     */
    public static void verifyTime(QUserDateRange qUserDateRange) {
        verifyTimeStart(qUserDateRange);
        verifyTimeEnd(qUserDateRange);
    }

    /**
     * 校验用户信息和时间
     *
     * @param qUserDateRange
     */
    public static void verifyUserStart(QUserDateRange qUserDateRange) {
        verify(qUserDateRange);
        if (qUserDateRange.getUserId() == null) {
            throw new ServiceException("请选择用户");
        }
        verifyTimeStart(qUserDateRange);
    }

    /**
     * 校验用户信息和时间
     *
     * @param qUserDateRange
     */
    public static void verifyUserEnd(QUserDateRange qUserDateRange) {
        verify(qUserDateRange);
        if (qUserDateRange.getUserId() == null) {
            throw new ServiceException("请选择用户");
        }
        verifyTimeEnd(qUserDateRange);
    }

    /**
     * 校验用户信息和时间
     *
     * @param qUserDateRange
     */
    public static void verifyUserTime(QUserDateRange qUserDateRange) {
        verify(qUserDateRange);
        if (qUserDateRange.getUserId() == null) {
            throw new ServiceException("请选择用户");
        }
        verifyTime(qUserDateRange);
    }

    /**
     * 校验年月日是否合法
     *
     * @param qUserDateRange
     */
    public static void verifyTimeLicit(QUserDateRange qUserDateRange) {
        verifyYmdLicit(qUserDateRange, "开始时间不得大于结束时间");
    }

    public static void verifyYmdLicit(QUserDateRange qUserDateRange, String errorMsg) {
        verifyTime(qUserDateRange);
        try {
            long timeStartM = DateUtils.parseDate(qUserDateRange.getTimeStart(), SlcBoxesConstants.DateParser.VALUE_TIME_PATTERN_BY_Y_D_COMMON).getTime();
            long timeEndM = DateUtils.parseDate(qUserDateRange.getTimeEnd(), SlcBoxesConstants.DateParser.VALUE_TIME_PATTERN_BY_Y_D_COMMON).getTime();
            if (timeStartM > timeEndM) {
                throw new ServiceException(errorMsg);
            }
        } catch (ParseException e) {
            throw new ServiceException("时间格式错误");
        }
    }

    /**
     * 格式化时间
     *
     * @param qUserDateRange
     */
    public static void formatTime2Local(QUserDateRange qUserDateRange) {
        formatTime2Local(qUserDateRange, SlcBoxesConstants.DateParser.VALUE_TIME_PATTERN_BY_Y_D_COMMON);
    }

    public static void formatTime2Local(QUserDateRange qUserDateRange, String pattern) {
        try {
            if (StringUtils.isNotEmpty(qUserDateRange.getTimeStart())) {
                qUserDateRange.setTimeStartByLocalDate(SlcTimeCompatUtils.date2LocalDate(DateUtils.parseDate(qUserDateRange.getTimeStart(), pattern)));
            }
            if (StringUtils.isNotEmpty(qUserDateRange.getTimeEnd())) {
                qUserDateRange.setTimeEndByLocalDate(SlcTimeCompatUtils.date2LocalDate(DateUtils.parseDate(qUserDateRange.getTimeEnd(), pattern)));
            }
        } catch (ParseException e) {
            throw new ServiceException("时间格式错误");
        }
    }
}
