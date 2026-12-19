package com.tradplus.ads.pushcenter.http;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.tradplus.ads.base.network.TPRequestManager;
import com.tradplus.ads.common.JSONHelper;
import com.tradplus.ads.common.util.LogUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PushCenterHttpUtils {
    private static Context context;
    private static boolean enableLog;

    static {
    }

    public PushCenterHttpUtils() {
    }

    private static String addTimeDiff(String r6) {
        JSONObject r0 = new JSONObject(r6);     // Catch: Exception -> L4
        long r1 = System.currentTimeMillis();     // Catch: Exception -> L4
        r0.put(CrashHianalyticsData.TIME, (int) ((r1 - r0.optLong("createTime", r1)) / 1000));     // Catch: Exception -> L4
        return r0.toString();
    L7:
        return r6;
    }

    public static void init(Context r0) {
        context = r0;
    }

    private static void printLog(String r1, String r2) {
        if (enableLog == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L7;
        r2 = "tradplus push";
    L7:
        LogUtil.show(r1, r2);
    }

    public static void push(String r2, String r3, final Listener r4) {
        if (context != null) goto L5;
        return;
    L5:
        TPRequestManager.getInstance().requestPushMessage(r2, r3, new AnonymousClass1(r4));
    }

    public static void pushGet(String r2, Listener r3) {
        printLog("pushGet url=" + r2, null);
        push(r2, null, r3);
    }

    public static void pushMessageArray(String r7, String[] r8, Listener r9) {
        if (TextUtils.isEmpty(r7) == true) goto L14;
        if (r8 != null) goto L6;
        return;
    L6:
        if (r8.length == 0) goto L16;
        LogUtil.ownShow("push url = " + r7);
        StringBuilder r0 = new StringBuilder();
        r0.append("[");
        int r1 = r8.length;
        int r2 = 0;
        int r3 = 0;
    L9:
        if (r2 >= r1) goto L11;
        String r4 = addTimeDiff(r8[r2]);
        r0.append(r4);
        r0.append(",");
        StringBuilder r5 = new StringBuilder();
        r5.append("tradplus push size:");
        r5.append(r8.length);
        r5.append(" index:");
        r5.append(r3);
        printLog(r4, r5.toString());
        r2 = r2 + 1;
        r3 = r3 + 1;
        goto L9
    L11:
        r0.deleteCharAt(r0.length() - 1);
        r0.append("]");
        String r10 = r0.toString();
        LogUtil.ownShow("push url DATA = " + r0);
        push(r7, r10, r9);
        return;
    L16:
        return;
    }

    public static void pushSingleMessage(String r3, Object r4, Listener r5) {
        LogUtil.ownShow("push url = " + r3);
        if (r4 != null) goto L5;
        return;
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("[");
        printLog("pushMessage url=" + r3, null);
        r0.append(JSONHelper.toJSON(r4));
        r0.append("]");
        String r6 = r0.toString();
        printLog(r6, null);
        push(r3, r6, r5);
    }
}
