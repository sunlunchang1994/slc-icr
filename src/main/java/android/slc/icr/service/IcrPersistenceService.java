package android.slc.icr.service;

import android.slc.icr.core.service.IcrChartRoomMemberService;
import android.slc.icr.core.service.IcrUserChartRoomService;

/**
 * @author slc
 * @date 2024/6/24
 **/
public interface IcrPersistenceService {

    IcrUserChartRoomService getIcrUserChartRoomService();

    IcrChartRoomMemberService getIcrChartRoomMemberService();
}
