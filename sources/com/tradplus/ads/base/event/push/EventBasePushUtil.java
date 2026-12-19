package com.tradplus.ads.base.event.push;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.common.TPDiskManager;
import com.tradplus.ads.base.common.TPURLManager;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.pushcenter.http.PushCenterHttpUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class EventBasePushUtil {
    public EventBasePushUtil() {
    }

    private String getEventUrl() {
        String r0 = getPushUrl();
        if (TextUtils.isEmpty(r0) == true) goto L5;
        return r0;
    L5:
        return TPURLManager.getInstance().getTPEventUrl();
    }

    private boolean isNetworkAvailable() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L7;
        return false;
    L7:
        return DeviceUtils.isNetworkAvailable(r0);
    }

    public abstract Pair<String[], String[]> getEvents(int r1);

    public abstract String getLogType();

    public abstract String getPushUrl();

    public void pushEvent(int r4) {
        if (isNetworkAvailable() == true) goto L19;
        TPDiskManager.getInstance().checkDatabaseSizeWillDelete(true);
        return;
    L19:
        final Pair<String[], String[]> r5 = getEvents(r4);     // Catch: Throwable -> L16
        if (r5 != null) goto L9;
        return;
    L9:
        if (r5.first != null) goto L11;
        return;
    L11:
        if (r5.second == null) goto L22;
        PushCenterHttpUtils.pushMessageArray(getEventUrl(), (String[]) r5.second, new AnonymousClass1(this, r5));     // Catch: Throwable -> L16
        return;
    L22:
        return;
    L16:
        th = move-exception;
        th.printStackTrace();
    }

    public void pushSingleEvent(final Object r3) {
        if (isNetworkAvailable() == true) goto L6;
        TPDiskManager.getInstance().checkDatabaseSizeWillDelete(true);
        saveEvent(r3);
        return;
    L6:
        setEventTime(r3);
        PushCenterHttpUtils.pushSingleMessage(getEventUrl(), r3, new AnonymousClass2(this, r3));
    }

    public abstract void removeEvent(String... r1);

    public abstract void saveEvent(Object r1);

    public abstract void setEventTime(Object r1);
}
