package com.yy.gslbsdk.protocol;

import android.os.SystemClock;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.gslbsdk.cache.DataCacheMgr;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class i {
    public static String[] a(String r4, boolean r5) {
        long r0 = SystemClock.uptimeMillis();
        String[] r6 = b(r4, r5);
        long r2 = SystemClock.uptimeMillis() - r0;     // Catch: Throwable -> L9
        if (r6 == null) goto L6;
        String r7 = r6[0];     // Catch: Throwable -> L9
    L7:
        com.yy.gslbsdk.util.a.h(r2, r7);     // Catch: Throwable -> L9
        goto L8
    L6:
        r7 = String.valueOf(-999);     // Catch: Throwable -> L9
    L8:
        return r6;
    }

    private static String[] b(String r4, boolean r5) {
        String r0 = com.yy.gslbsdk.util.c.d;
        if (r0 != null) goto L5;
    L6:
        r0 = "";
    L8:
        if (com.yy.gslbsdk.control.a.v(r4) != 6) goto L10;
        r4 = "[" + r4 + "]";
    L10:
        String r6 = r4 + "/srv_query_v2?usercfg=" + r0;
        HashMap r1 = new HashMap();
        r1.put("host", com.yy.gslbsdk.util.c.D);
        r1.put("p", "a");
        r1.put("devid", com.yy.gslbsdk.util.c.c);
        r1.put("gslbid", DataCacheMgr.INSTANCE.getIdentity(com.yy.gslbsdk.util.c.a));
        r1.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, com.yy.gslbsdk.util.c.b);
        r1.put("version", "3.5.2-duowan-abroad");
        com.yy.gslbsdk.util.e.d("UpdateServerProtocolMgr", String.format(Locale.US, "requestProtocol ,url =  %s", new Object[]{r6}));
        if (r5 == false) goto L15;
        return com.yy.gslbsdk.network.a.d("https://" + r6, com.yy.gslbsdk.util.c.D, r1);
    L15:
        return com.yy.gslbsdk.network.a.c("http://" + r6, r1);
    L5:
        if (r0.trim().length() >= 1) goto L8;
        goto L6
    }

    public static int c(String r7, LinkedHashMap<Integer, h> r8) {
        if (r7 == null) goto L17;
        if (r8 == null) goto L22;
        JSONObject r0 = new JSONObject(r7);     // Catch: Exception -> L14
        int r9 = e(r0.getInt("s"));     // Catch: Exception -> L14
        int r1 = r0.getInt("ver");     // Catch: Exception -> L14
        JSONArray r2 = r0.getJSONArray("dns");     // Catch: Exception -> L14
        int r3 = 0;
    L6:
        if (r3 >= r2.length()) goto L13;
        JSONObject r4 = r2.getJSONObject(r3);     // Catch: Exception -> L14
        int r5 = r4.getInt("v");     // Catch: Exception -> L14
        if (r8.containsKey(Integer.valueOf(r5)) == true) goto L11;
        h r6 = new h();     // Catch: Exception -> L14
        r6.e(r1);     // Catch: Exception -> L14
        r6.d(r5);     // Catch: Exception -> L14
        r8.put(Integer.valueOf(r5), r6);     // Catch: Exception -> L14
    L11:
        r8.get(Integer.valueOf(r5)).a().add(r4.getString("ip"));     // Catch: Exception -> L14
        r3 = r3 + 1;
        goto L6
    L13:
        return r9;
    L14:
        e = move-exception;
        com.yy.gslbsdk.util.e.b("UpdateServerProtocolMgr", "UpdateServerProtocolMgr.responseProtocol: " + e.getMessage());
        return 3;
    L22:
        return 5;
    L17:
        return 5;
    }

    public static int d(String r7, LinkedHashMap<Integer, h> r8) {
        if (r7 == null) goto L17;
        if (r8 == null) goto L22;
        JSONObject r0 = new JSONObject(r7);     // Catch: Exception -> L14
        int r9 = e(r0.getInt("s"));     // Catch: Exception -> L14
        int r1 = r0.getInt("ver");     // Catch: Exception -> L14
        JSONArray r2 = r0.getJSONArray("dns_v6");     // Catch: Exception -> L14
        int r3 = 0;
    L6:
        if (r3 >= r2.length()) goto L13;
        JSONObject r4 = r2.getJSONObject(r3);     // Catch: Exception -> L14
        int r5 = r4.getInt("v");     // Catch: Exception -> L14
        if (r8.containsKey(Integer.valueOf(r5)) == true) goto L11;
        h r6 = new h();     // Catch: Exception -> L14
        r6.e(r1);     // Catch: Exception -> L14
        r6.d(r5);     // Catch: Exception -> L14
        r8.put(Integer.valueOf(r5), r6);     // Catch: Exception -> L14
    L11:
        r8.get(Integer.valueOf(r5)).a().add(r4.getString("ip"));     // Catch: Exception -> L14
        r3 = r3 + 1;
        goto L6
    L13:
        return r9;
    L14:
        e = move-exception;
        com.yy.gslbsdk.util.e.b("UpdateServerProtocolMgr", "UpdateServerProtocolMgr.responseProtocol: " + e.getMessage());
        return 3;
    L22:
        return 5;
    L17:
        return 5;
    }

    private static int e(int r2) {
        if (r2 != 0) goto L4;
        return 0;
    L4:
        if (r2 != 1) goto L6;
        return 4;
    L6:
        if (r2 != 2) goto L8;
        return 6;
    L8:
        if (r2 == 3) goto L14;
        if (r2 == 4) goto L12;
        return 8;
    L12:
        return 7;
    L14:
        return 5;
    }
}
