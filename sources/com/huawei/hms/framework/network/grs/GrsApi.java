package com.huawei.hms.framework.network.grs;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.local.model.CountryCodeBean;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class GrsApi {
    private static final String TAG = "GrsApi";
    private static GrsClient grsClient;

    public GrsApi() {
    }

    @Deprecated
    public static void ayncGetGrsUrl(String r1, String r2, IQueryUrlCallBack r3) {
        if (r3 != null) goto L5;
        Logger.w(TAG, "IQueryUrlCallBack is must not null for process continue.");
        return;
    L5:
        GrsClient r0 = grsClient;
        if (r0 == null) goto L12;
        if (r1 == null) goto L12;
        if (r2 == null) goto L12;
        r0.ayncGetGrsUrl(r1, r2, r3);
        return;
    L12:
        r3.onCallBackFail(-6);
    }

    @Deprecated
    public static void ayncGetGrsUrls(String r1, IQueryUrlsCallBack r2) {
        if (r2 != null) goto L5;
        Logger.w(TAG, "IQueryUrlsCallBack is must not null for process continue.");
        return;
    L5:
        GrsClient r0 = grsClient;
        if (r0 == null) goto L11;
        if (r1 == null) goto L11;
        r0.ayncGetGrsUrls(r1, r2);
        return;
    L11:
        r2.onCallBackFail(-6);
    }

    @Deprecated
    public static void clearSp() {
        GrsClient r0 = grsClient;
        if (r0 != null) goto L6;
        Logger.w(TAG, "GrsApi.clearSp return because grsClient is null.");
        return;
    L6:
        r0.clearSp();
    }

    @Deprecated
    public static boolean forceExpire() {
        GrsClient r0 = grsClient;
        if (r0 != null) goto L7;
        Logger.w(TAG, "GrsApi.forceExpire return false because grsClient is null.");
        return false;
    L7:
        return r0.forceExpire();
    }

    @Deprecated
    public static CountryCodeBean getCountryCode(Context r0, boolean r1) {
        return a.a(r0, r1);
    }

    @Deprecated
    public static int grsSdkInit(Context r2, GrsBaseInfo r3) {
        Logger.w(TAG, "GrsApi.grsSdkInit is @Deprecated,  And Only Application Can Call Once");
        grsClient = new GrsClient(r2, r3);
        return 0;
    }

    @Deprecated
    public static String synGetGrsUrl(String r1, String r2) {
        GrsClient r0 = grsClient;
        if (r0 == null) goto L9;
        if (r1 == null) goto L9;
        if (r2 == null) goto L9;
        return r0.synGetGrsUrl(r1, r2);
    L9:
        Logger.w(TAG, "GrsApi.synGetGrsUrl method maybe grsSdkInit has not completed and grsClient is null.");
        return null;
    }

    @Deprecated
    public static Map<String, String> synGetGrsUrls(String r1) {
        GrsClient r0 = grsClient;
        if (r0 == null) goto L8;
        if (r1 == null) goto L8;
        return r0.synGetGrsUrls(r1);
    L8:
        Logger.w(TAG, "GrsApi.synGetGrsUrls method maybe grsSdkInit has not completed and grsClient is null.");
        return new HashMap();
    }
}
