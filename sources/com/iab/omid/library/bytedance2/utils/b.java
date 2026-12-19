package com.iab.omid.library.bytedance2.utils;

import android.os.Build;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static String a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    public static String b() {
        return "Android";
    }

    public static String c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    public static JSONObject d() {
        JSONObject r0 = new JSONObject();
        c.a(r0, "deviceType", a());
        c.a(r0, "osVersion", c());
        c.a(r0, "os", b());
        return r0;
    }
}
