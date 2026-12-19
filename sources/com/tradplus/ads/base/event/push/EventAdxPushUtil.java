package com.tradplus.ads.base.event.push;

import android.util.Pair;
import com.tradplus.ads.base.common.TPURLManager;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.base.event.TPPushCenter;

/* JADX INFO: loaded from: classes4.dex */
public class EventAdxPushUtil extends EventBasePushUtil {
    public EventAdxPushUtil() {
    }

    private static String getAdxUrl() {
        return TPURLManager.getInstance().getAdxEventUrl();
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public Pair<String[], String[]> getEvents(int r1) {
        return StoreManager.getEventAdx(r1);
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public String getLogType() {
        return "ADX";
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public String getPushUrl() {
        return getAdxUrl();
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void removeEvent(String... r1) {
        StoreManager.removeAdxEvent(r1);
        TPPushCenter.getInstance().pushAdxEvent();
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void saveEvent(Object r1) {
        StoreManager.saveAdxEvent(r1);
    }

    @Override // com.tradplus.ads.base.event.push.EventBasePushUtil
    public void setEventTime(Object r1) {
    }
}
