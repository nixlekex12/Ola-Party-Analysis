package com.huawei.secure.android.common.encrypt.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public b() {
    }

    private static String a(String r2) {
        return "SecurityComp10105310: " + r2;
    }

    public static void a(String r0, String r1) {
    }

    public static void a(String r0, String r1, Throwable r2) {
        Log.e(a(r0), r1, r2);
    }

    public static void b(String r0, String r1) {
        Log.e(a(r0), r1);
    }

    public static void c(String r0, String r1) {
        Log.i(a(r0), r1);
    }

    public static void d(String r0, String r1) {
    }

    public static void e(String r0, String r1) {
        Log.w(a(r0), r1);
    }
}
