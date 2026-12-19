package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c4 {
    private static final int[] a = null;
    private static final int[] b = null;
    private static final int[] c = null;
    private static final int[] d = null;

    static {
        a = new int[]{7, 4, 2, 1, 11};
        b = new int[]{5, 6, 12, 10, 3, 9, 8, 14};
        c = new int[]{15, 13};
        d = new int[]{20};
    }

    public static String a(com.applovin.impl.sdk.k r2) {
        if (((Boolean) r2.a(oj.q3)).booleanValue() == false) goto L5;
        String r0 = "5.0/ad";
    L7:
        return a((String) r2.a(oj.J0), r0, r2);
    L5:
        r0 = "4.0/ad";
        goto L7
    }

    public static String a(String r1, com.applovin.impl.sdk.k r2) {
        return a((String) r2.a(oj.L0), r1, r2);
    }

    public static String a(String r2, String r3, com.applovin.impl.sdk.k r4) {
        if (r2 == null) goto L14;
        if (r2.length() < 4) goto L14;
        if (r3 == null) goto L12;
        if (r4 == null) goto L10;
        return r2 + r3;
    L10:
        throw new IllegalArgumentException("No sdk specified");
    L12:
        throw new IllegalArgumentException("No endpoint specified");
    L14:
        throw new IllegalArgumentException("Invalid domain specified");
    }

    public static void a(int r2, com.applovin.impl.sdk.k r3) {
        if (r2 != 401) goto L6;
        com.applovin.impl.sdk.t.h("AppLovinSdk", "SDK key \"" + r3.d0() + "\" is rejected by AppLovin. Please make sure the SDK key is correct.");
        return;
    L6:
        if (r2 != 418) goto L9;
        r3.h0().a(oj.f, Boolean.TRUE);
        r3.h0().e();
        return;
    L9:
        if (r2 < 400) goto L16;
        if (r2 >= 500) goto L16;
        if (((Boolean) r3.a(oj.h)).booleanValue() == false) goto L23;
    L19:
        r3.U0();
        return;
    L23:
        return;
    L16:
        if (r2 == (-1)) goto L18;
        return;
    L18:
        if (((Boolean) r3.a(oj.h)).booleanValue() == true) goto L19;
    }

    public static void a(JSONObject r4, com.applovin.impl.sdk.k r5) {
        JSONObject r6 = JsonUtils.getJSONObject(r4, "filesystem_values", null);
        if (r6 == null) goto L17;
        SharedPreferences.Editor r7 = PreferenceManager.getDefaultSharedPreferences(com.applovin.impl.sdk.k.k()).edit();
        Iterator<String> r1 = r6.keys();
    L6:
        if (r1.hasNext() == false) goto L10;
        String r2 = r1.next();
        Object r3 = JsonUtils.getObject(r6, r2, null);
        if (r3 == null) goto L6;
        sj.a(r2, r3, null, r7);
        goto L6
    L10:
        r7.apply();
        return;
    }

    public static void a(JSONObject r0, boolean r1, com.applovin.impl.sdk.k r2) {
        r2.o().a(r0, r1);
    }

    private static boolean a(int r4, int[] r5) {
        int r0 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r5[r2] == r4) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static boolean a(Context r1) {
        if (r1.getSystemService("connectivity") == null) goto L10;
        NetworkInfo r2 = b(r1);
        if (r2 != null) goto L7;
        return false;
    L7:
        return r2.isConnected();
    L10:
        return true;
    }

    public static byte[] a(InputStream r3, com.applovin.impl.sdk.k r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        byte[] r5 = new byte[((Integer) r4.a(oj.j3)).intValue()];
    L6:
        int r1 = r3.read(r5);
        if (r1 <= 0) goto L10;
        r0.write(r5, 0, r1);
        goto L6
    L10:
        return r0.toByteArray();
    }

    private static NetworkInfo b(Context r1) {
        ConnectivityManager r2 = (ConnectivityManager) r1.getSystemService("connectivity");
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.getActiveNetworkInfo();
    }

    public static String b(com.applovin.impl.sdk.k r2) {
        if (((Boolean) r2.a(oj.q3)).booleanValue() == false) goto L5;
        String r0 = "5.0/ad";
    L7:
        return a((String) r2.a(oj.I0), r0, r2);
    L5:
        r0 = "4.0/ad";
        goto L7
    }

    public static String b(String r1, com.applovin.impl.sdk.k r2) {
        return a((String) r2.a(oj.K0), r1, r2);
    }

    public static void b(JSONObject r2, com.applovin.impl.sdk.k r3) {
        String r4 = JsonUtils.getString(r2, "persisted_data", null);
        if (StringUtils.isValidString(r4) == false) goto L8;
        r3.b(qj.H, r4);
        r3.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        r3.L().d("ConnectionUtils", "Updated persisted data");
        return;
    L9:
        return;
    }

    public static Map c(com.applovin.impl.sdk.k r3) {
        HashMap r0 = new HashMap();
        String r1 = (String) r3.a(oj.k);
        if (StringUtils.isValidString(r1) == false) goto L7;
        String r2 = RemoteMessageConst.DEVICE_TOKEN;
    L5:
        r0.put(r2, r1);
    L10:
        if (r3.y() == null) goto L12;
        Map r4 = r3.y().a();
    L13:
        r0.putAll(zp.a(r4));
        return r0;
    L12:
        r4 = r3.x().e();
        goto L13
    L7:
        if (((Boolean) r3.a(oj.j5)).booleanValue() == true) goto L10;
        r1 = r3.d0();
        r2 = "api_key";
        goto L5
    }

    public static void c(JSONObject r3, com.applovin.impl.sdk.k r4) {
        if (r3 == null) goto L19;
        if (r4 == null) goto L17;
    L11:
        e = move-exception;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L24;
        r4.L().a("ConnectionUtils", "Unable to parse settings out of API response", e);
        return;
    L24:
        return;
    L6:
        if (r3.has("settings") == false) goto L22;
        pj r1 = r4.h0();     // Catch: JSONException -> L11
        if (r3.isNull("settings") == true) goto L23;
        r1.a(r3.getJSONObject("settings"));     // Catch: JSONException -> L11
        r1.e();     // Catch: JSONException -> L11
        return;
    L23:
        return;
    L22:
        return;
    L17:
        throw new IllegalArgumentException("No sdk specified");
    L19:
        throw new IllegalArgumentException("No response specified");
    }

    public static String d(com.applovin.impl.sdk.k r2) {
        return a((String) r2.a(oj.J0), "4.0/ad", r2);
    }

    public static String e(com.applovin.impl.sdk.k r2) {
        return a((String) r2.a(oj.I0), "4.0/ad", r2);
    }

    public static Long f(com.applovin.impl.sdk.k r7) {
        b4.d r8 = r7.r().a();
        if (r8 != null) goto L5;
        return null;
    L5:
        double r1 = zp.c(r8.b());
        double r3 = zp.d(r8.a());
        if (r3 != 0.0d) goto L9;
        return null;
    L9:
        return Long.valueOf((long) (r1 / r3));
    }

    public static String g(com.applovin.impl.sdk.k r3) {
        NetworkInfo r4 = b(com.applovin.impl.sdk.k.k());
        if (r4 == null) goto L22;
        int r1 = r4.getType();
        int r5 = r4.getSubtype();
        if (r1 != 1) goto L7;
        return "wifi";
    L7:
        if (r1 == 0) goto L9;
        return "unknown";
    L9:
        if (a(r5, a) == false) goto L12;
        return "2g";
    L12:
        if (a(r5, b) == false) goto L15;
        return "3g";
    L15:
        if (a(r5, c) == false) goto L18;
        return "4g";
    L18:
        if (a(r5, d) == false) goto L20;
        return "5g";
    L20:
        return "mobile";
    L22:
        return "unknown";
    }

    public static int h(com.applovin.impl.sdk.k r3) {
        NetworkInfo r4 = b(com.applovin.impl.sdk.k.k());
        if (r4 == null) goto L27;
        int r1 = r4.getType();
        int r5 = r4.getSubtype();
        if (r1 != 1) goto L8;
        return 2;
    L8:
        if (r1 != 0) goto L27;
        if (a(r5, a) == false) goto L14;
        return 4;
    L14:
        if (a(r5, b) == false) goto L18;
        return 5;
    L18:
        if (a(r5, c) == false) goto L22;
        return 6;
    L22:
        if (a(r5, d) == false) goto L25;
        return 7;
    L25:
        return 3;
    L27:
        return 0;
    }
}
