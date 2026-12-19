package com.tradplus.ads.base.event.push;

import android.content.Context;
import android.util.Pair;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.common.TPURLManager;
import com.tradplus.ads.base.event.TPMessageUtils;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.pushcenter.reqeust.BaseRequest;

/* JADX INFO: loaded from: classes4.dex */
public class EventPushUtil extends EventBasePushUtil {
    public EventPushUtil() {
    }

    private static String getEventUrl() {
        return TPURLManager.getInstance().getTPEventUrl();
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public Pair<String[], String[]> getEvents(int r2) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L7;
        return null;
    L7:
        return TPMessageUtils.getEvent(r0, r2);
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public String getLogType() {
        return "CACHETRADPLUSTYPE";
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public String getPushUrl() {
        return getEventUrl();
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void removeEvent(String... r1) {
        TPMessageUtils.removeEvent(r1);
        TPPushCenter.getInstance().pushEvent();
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void saveEvent(Object r2) {
        if ((r2 instanceof BaseRequest) == false) goto L6;
        TPMessageUtils.saveEvent((BaseRequest) r2);
        return;
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void setEventTime(Object r5) {
        if ((r5 instanceof BaseRequest) == false) goto L10;
        BaseRequest r6 = (BaseRequest) r5;
        r6.setTime((int) ((System.currentTimeMillis() - r6.getCreateTime()) / 1000));     // Catch: Exception -> L7
        return;
    L11:
        return;
    }
}
