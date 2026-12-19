package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.sUS.a;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.pvs$pvs, reason: collision with other inner class name */
    static class C0221pvs {
        static final Random pvs = null;

        static {
            pvs = pvs.vG();
        }
    }

    public static String icD() {
        String r0 = pvs(8);
        if (r0 != null) goto L5;
    L6:
        return null;
    L5:
        if (r0.length() != 16) goto L6;
        return r0;
    }

    public static String icD(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r4;
    L5:
        String r0 = pvs();
        String r1 = pvs(r0, 32);
        String r2 = icD();
        String r3 = null;
        if (r1 == null) goto L10;
        if (r2 == null) goto L10;
        r3 = com.bytedance.sdk.component.Jd.pvs.pvs(r4, r2, r1);
    L10:
        return 3 + r0 + r2 + r3;
    }

    public static String pvs() {
        String r0 = pvs(16);
        if (r0 != null) goto L5;
    L6:
        return null;
    L5:
        if (r0.length() != 32) goto L6;
        return r0;
    }

    public static String pvs(int r1) {
        byte[] r2 = new byte[r1];     // Catch: Exception -> L4
        C0221pvs.pvs.nextBytes(r2);     // Catch: Exception -> L4
        return NB.pvs(r2);
    L4:
        return null;
    }

    public static String pvs(String r2, int r3) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if (r2.length() != r3) goto L10;
        int r0 = r3 / 2;
        return r2.substring(r0, r3) + r2.substring(0, r0);
    L10:
        return null;
    }

    public static JSONObject pvs(String r6) {
        JSONObject r2 = new JSONObject();
        if (TextUtils.isEmpty(r6) == false) goto L17;
        return r2;
    L17:
        String r4 = icD(r6);     // Catch: Throwable -> L11
        if (TextUtils.isEmpty(r4) == true) goto L9;
        r2.put(CrashHianalyticsData.MESSAGE, r4);     // Catch: Throwable -> L11
        r2.put("cypher", 3);     // Catch: Throwable -> L11
    L16:
    L15:
        return r2;
    L9:
        r2.put(CrashHianalyticsData.MESSAGE, r6);     // Catch: Throwable -> L11
        r2.put("cypher", 0);     // Catch: Throwable -> L11
    L11:
        r2.put(CrashHianalyticsData.MESSAGE, r6);     // Catch: Throwable -> L13
        r2.put("cypher", 0);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        th.getMessage();
        goto L15
    }

    public static JSONObject pvs(JSONObject r0) {
        if (r0 != null) goto L6;
        return new JSONObject();
    L6:
        return pvs(r0.toString());
    }

    public static String vG(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r4;
    L5:
        if (r4.length() < 49) goto L12;
        String r0 = pvs(r4.substring(1, 33), 32);
        String r2 = r4.substring(33, 49);
        if (r2 == null) goto L13;
        if (r0 != null) goto L10;
        return r4;
    L10:
        return com.bytedance.sdk.component.Jd.pvs.icD(r4.substring(49), r2, r0);
    L13:
        return r4;
    L12:
        return r4;
    }

    public static Random vG() {
        if (Build.VERSION.SDK_INT < 26) goto L9;
        return a.a();
    L7:
        return new SecureRandom();
    L9:
        return new SecureRandom();
    }
}
