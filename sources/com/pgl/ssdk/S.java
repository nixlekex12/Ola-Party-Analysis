package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.location.LocationRequest;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class S {
    public static int a = 504;
    public static String b = null;
    public static String c = "";
    private static Context d;

    public static synchronized Object a(byte[] r3) {
        monitor-enter(S.class);
        if (r3 == null) goto L12;
        Object r4 = com.pgl.ssdk.ces.a.meta(302, d, r3);     // Catch: Throwable -> L8
        monitor-exit(S.class);
        return r4;
    L8:
        th = move-exception;
        throw th;
    L12:
        monitor-exit(S.class);
        return null;
    }

    public static String a() {
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L16
        r1.put("os", "Android");     // Catch: Throwable -> L16
        r1.put("version", "6.1.0.0.overseas-rc.2");     // Catch: Throwable -> L16
        String r2 = c;     // Catch: Throwable -> L16
        if (r2 != null) goto L7;
    L19:
        r1.put("token_id", b());     // Catch: Throwable -> L12
    L14:
        r1.put("code", a);     // Catch: Throwable -> L16
        return Base64.encodeToString(r1.toString().getBytes(), 2);
    L12:
        r1.put("token_id", "");     // Catch: Throwable -> L16
        goto L14
    L7:
        if (r2.length() <= 0) goto L19;
        r1.put("token_id", c);     // Catch: Throwable -> L16
    L21:
        return "";
    }

    public static void a(Context r3, String r4) {
        if (d != null) goto L5;
        d = r3;
    L5:
        int r0 = a;
        if (r0 != 102) goto L8;
        return;
    L8:
        if (r0 != 202) goto L10;
        return;
    L10:
        if (r0 == 200) goto L15;
        System.currentTimeMillis();
        b = r4;
        a = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
        AbstractC3974c.a(new T(r3, null));
        return;
    }

    public static synchronized String b() {
        monitor-enter(S.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(c) == false) goto L7;
        c = (String) com.pgl.ssdk.ces.a.meta(303, d, null);     // Catch: Throwable -> L10
    L7:
        String r1 = c;     // Catch: Throwable -> L10
        monitor-exit(S.class);
        return r1;
    }

    public static void c() {
        Context r0 = d;
        if (r0 == null) goto L6;
        a = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
        AbstractC3974c.a(new T(r0, null));
        com.pgl.ssdk.ces.c.g().a();
        C3992v.a();
        return;
    }
}
