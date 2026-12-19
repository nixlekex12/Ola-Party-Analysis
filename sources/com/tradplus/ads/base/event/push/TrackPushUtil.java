package com.tradplus.ads.base.event.push;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.event.TPMessageUtils;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.request.EventShowEndRequest;
import com.tradplus.ads.pushcenter.http.PushCenterHttpUtils;

/* JADX INFO: loaded from: classes4.dex */
public class TrackPushUtil {
    public TrackPushUtil() {
    }

    private static boolean isNetworkAvailable() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L7;
        return false;
    L7:
        return DeviceUtils.isNetworkAvailable(r0);
    }

    public static String pareError(int r2) {
        if (r2 <= 0) goto L10;
        if (isNetworkAvailable() == false) goto L7;
        return "Unspecified error.";
    L7:
        return "No internet connection detected.";
    L10:
        if (r2 < 400) goto L13;
        return "Unable to connect to TradPlus adserver.";
    L13:
        return "Unspecified error.";
    }

    public static void pushTrack(int r5) {
        if (isNetworkAvailable() == true) goto L5;
        return;
    L5:
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L8;
        return;
    L8:
        Pair<String[], EventShowEndRequest[]> r6 = TPMessageUtils.getTrackUrlAndMessage(r0, r5);
        if (r6 == null) goto L20;
        int r1 = ((String[]) r6.first).length;
        int r2 = 0;
    L11:
        if (r2 >= r1) goto L25;
        if (TextUtils.isEmpty(((String[]) r6.first)[r2]) == true) goto L19;
        if (((EventShowEndRequest[]) r6.second)[r2] != null) goto L18;
        removeTrackAndMessage(((String[]) r6.first)[r2]);
        goto L19
    L18:
        pushTracks(((String[]) r6.first)[r2].split("@")[0], ((EventShowEndRequest[]) r6.second)[r2]);
    L19:
        r2 = r2 + 1;
        goto L11
    L25:
        return;
    }

    public static void pushTracks(final String r3, final EventShowEndRequest r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        LogUtil.ownShow("pushTrackMessage url=" + r3);
        final String r0 = r3 + "@" + r4.getSuuid();
        LogUtil.ownShow("pushTrackMessage eventShowEndRequest event.getSuuid()=" + r0);
        PushCenterHttpUtils.pushGet(r3, new AnonymousClass1(r3, r4, r0));
        return;
    }

    public static void removeTrackAndMessage(String r0) {
        TPMessageUtils.removeTracks(r0);
    }
}
