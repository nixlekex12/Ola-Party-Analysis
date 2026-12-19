package com.duowan.sword.utils;

import android.os.Environment;

/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static long a() {
        return b.a(e());
    }

    public static long b() {
        return b.b(e());
    }

    public static long c() {
        return b.a(Environment.getDataDirectory().getAbsolutePath());
    }

    public static long d() {
        return b.b(Environment.getDataDirectory().getAbsolutePath());
    }

    public static String e() {
        if (f() == true) goto L5;
        return "";
    L5:
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    public static boolean f() {
        return "mounted".equals(Environment.getExternalStorageState());
    }
}
