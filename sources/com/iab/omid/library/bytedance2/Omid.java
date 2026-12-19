package com.iab.omid.library.bytedance2;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class Omid {
    private static b INSTANCE;

    static {
        INSTANCE = new b();
    }

    private Omid() {
    }

    public static void activate(Context r1) {
        INSTANCE.a(r1.getApplicationContext());
    }

    public static String getVersion() {
        return INSTANCE.a();
    }

    public static boolean isActive() {
        return INSTANCE.b();
    }

    public static void updateLastActivity() {
        INSTANCE.c();
    }
}
