package com.yy.gslbsdk.protocol;

import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.gslbsdk.cache.DataCacheMgr;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static String[] a(String[] r6, String r7, boolean r8, boolean r9, String r10) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r6.length;
        r0.append("dns=");
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L8;
        r0.append(r6[r3]);
        if (r3 >= (r1 - 1)) goto L7;
        r0.append(',');
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        String r11 = r0.toString();
        String r2 = DataCacheMgr.INSTANCE.getIdentity(com.yy.gslbsdk.util.c.a);
        HashMap r4 = new HashMap();
        r4.put("host", com.yy.gslbsdk.util.c.D);
        r4.put("p", "a");
        r4.put("devid", com.yy.gslbsdk.util.c.c);
        r4.put("gslbid", r2);
        r4.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, com.yy.gslbsdk.util.c.b);
        r4.put("version", "3.5.2-duowan-abroad");
        String r5 = com.yy.gslbsdk.util.c.a();
        String r12 = com.yy.gslbsdk.util.c.b();
        if (com.yy.gslbsdk.control.a.v(r7) != 6) goto L12;
        r7 = "[" + r7 + "]";
    L12:
        if (TextUtils.equals("v4", com.yy.gslbsdk.util.c.g) == false) goto L14;
        String r13 = "country=" + r5 + "&region=" + r12;
    L15:
        Object[] r14 = new Object[5];
        if (r9 == false) goto L18;
        String r15 = "https";
    L19:
        r14[0] = r15;
        r14[1] = r7;
        r14[2] = com.yy.gslbsdk.util.c.g;
        r14[3] = r13;
        r14[4] = r10;
        String r16 = String.format("%s://%s/dns_query_%s?%s&requestId=%s", r14);
        if (r8 == false) goto L22;
        r16 = r16 + "&rescount=-1";
    L22:
        com.yy.gslbsdk.util.e.a("HttpDNSProtocolMgr", String.format(Locale.US, "request dns query, url: %s, host: %s, header: %s, dnsStr: %s", new Object[]{r16, com.yy.gslbsdk.util.c.D, r4, r11}));
        if (r9 == false) goto L27;
        return com.yy.gslbsdk.network.a.g(r16, com.yy.gslbsdk.util.c.D, r11, r4);
    L27:
        return com.yy.gslbsdk.network.a.f(r16, r11, r4);
    L18:
        r15 = "http";
        goto L19
    L14:
        r13 = "usercfg=" + r5;
        goto L15
    }

    public static String[] b(String[] r2, String r3, boolean r4, boolean r5, String r6) {
        long r0 = SystemClock.uptimeMillis();
        String[] r7 = a(r2, r3, r4, r5, r6);
        long r8 = SystemClock.uptimeMillis() - r0;     // Catch: Throwable -> L9
        if (r7 == null) goto L6;
        String r9 = r7[0];     // Catch: Throwable -> L9
    L7:
        com.yy.gslbsdk.util.a.e(r8, r9);     // Catch: Throwable -> L9
        goto L8
    L6:
        r9 = String.valueOf(-999);     // Catch: Throwable -> L9
    L8:
        return r7;
    }

    public static int c(String r17, g r18, int r19, String r20, String[] r21) {
        String[] r2 = r21;
        String r4 = "ips";
        if (r17 == null) goto L31;
        if (r18 == null) goto L31;
        JSONObject r8 = new JSONObject(r17);     // Catch: Exception -> L34
        r18.q(d(r8.getInt("s")));     // Catch: Exception -> L34
        r18.r(r8.getString("u"));     // Catch: Exception -> L34
        r18.s(r8.getString("v"));     // Catch: Exception -> L34
        r18.n(r8.optString("serve_id"));     // Catch: Exception -> L34
        r18.o(r20);     // Catch: Exception -> L34
        r18.p(r2);     // Catch: Exception -> L34
        LinkedHashMap<String, b> r0 = new LinkedHashMap();     // Catch: Exception -> L34
        JSONArray r9 = r8.getJSONArray("dns");     // Catch: Exception -> L34
        int r11 = 0;
    L9:
        if (r11 >= r9.length()) goto L22;
        JSONObject r12 = r9.getJSONObject(r11);     // Catch: Exception -> L34
        b r14 = new b();     // Catch: Exception -> L34
        r14.G(r8.getString("v"));     // Catch: Exception -> L34
        r14.F(r8.getString("u"));     // Catch: Exception -> L34
        r14.u(r12.getString("name"));     // Catch: Exception -> L34
        r14.z(r18.e());     // Catch: Exception -> L34
        r14.A(r18.f());     // Catch: Exception -> L34
        r14.B(r2);     // Catch: Exception -> L34
        r14.E(Math.max(r12.getInt(RemoteMessageConst.TTL), com.yy.gslbsdk.util.c.Q));     // Catch: Exception -> L34
        if (r12.isNull(r4) == true) goto L18;
        JSONArray r10 = r12.getJSONArray(r4);     // Catch: Exception -> L34
        ArrayList r15 = new ArrayList(r10.length());     // Catch: Exception -> L34
        int r3 = 0;
    L14:
        if (r3 >= r10.length()) goto L16;
        r15.add(r10.optString(r3));     // Catch: Exception -> L34
        r3 = r3 + 1;     // Catch: Exception -> L34
        goto L14
    L16:
        r14.w(r15);     // Catch: Exception -> L34
    L18:
        a r5 = new a();     // Catch: Exception -> L34
        JSONObject r6 = r12.getJSONObject("cmd");     // Catch: Exception -> L34
        r5.c(r6.getBoolean("pe"));     // Catch: Exception -> L34
        r5.d(r6.getBoolean("re"));     // Catch: Exception -> L34
        r14.r(r5);     // Catch: Exception -> L34
        if (r18.d() == null) goto L21;
        r14.x(r18.d().c());     // Catch: Exception -> L34
    L21:
        r14.C(r19);     // Catch: Exception -> L34
        r0.put(r14.e(), r14);     // Catch: Exception -> L34
        r11 = r11 + 1;     // Catch: Exception -> L34
        r2 = r21;
        r4 = r4;
        goto L9
    L22:
        r18.k(r0);     // Catch: Exception -> L34
        JSONObject r1 = r8.getJSONObject("httpdns");     // Catch: Exception -> L34
        d r7 = new d();     // Catch: Exception -> L34
        r7.d(r1.getInt("ver"));     // Catch: Exception -> L34
        r7.c(r1.getBoolean("re"));     // Catch: Exception -> L34
        r18.l(r7);     // Catch: Exception -> L34
        JSONArray r13 = r8.optJSONArray("rd1");     // Catch: Exception -> L34
        if (r13 == null) goto L28;
        int r16 = 0;
    L26:
        if (r16 >= r13.length()) goto L45;
        JSONObject r22 = r13.optJSONObject(r16);     // Catch: Exception -> L34
        HashMap r23 = new HashMap();     // Catch: Exception -> L34
        r23.put("dm", r22.optString("dm", ""));     // Catch: Exception -> L34
        r23.put("ut", r22.optString("ut", "0"));     // Catch: Exception -> L34
        r18.a(r23);     // Catch: Exception -> L34
        r16 = r16 + 1;     // Catch: Exception -> L34
        goto L26
    L45:
        return 0;
    L28:
        return 0;
    L31:
        if (r18 == null) goto L43;
        r18.q(5);     // Catch: Exception -> L34
        return 5;
    L43:
        return 5;
    L34:
        e = move-exception;
        com.yy.gslbsdk.util.e.b("HttpDNSProtocolMgr", "responseProtocolV2: " + e.getMessage());
        r18.q(3);
        return 3;
    }

    private static int d(int r2) {
        if (r2 != 0) goto L4;
        return 0;
    L4:
        if (r2 == 1) goto L18;
        if (r2 != 4) goto L7;
        return 7;
    L7:
        if (r2 != 1002) goto L9;
        return 5;
    L9:
        if (r2 == 2002) goto L12;
        return 8;
    L12:
        return 6;
    L18:
        return 4;
    }
}
