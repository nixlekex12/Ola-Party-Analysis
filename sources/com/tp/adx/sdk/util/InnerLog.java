package com.tp.adx.sdk.util;

import android.util.Log;
import com.tp.adx.common.m;

/* JADX INFO: loaded from: classes4.dex */
public class InnerLog {
    public InnerLog() {
    }

    public static void d(String r1) {
        d("InnerSDK", r1);
    }

    public static void d(String r0, String r1) {
        boolean r2 = m.c().a;
    }

    public static void e(String r1) {
        e("InnerSDK", r1);
    }

    public static void e(String r1, String r2) {
        if (m.c().a == false) goto L6;
        Log.e(r1, r2);
        return;
    }

    public static void i(String r1) {
        i("InnerSDK", r1);
    }

    public static void i(String r1, String r2) {
        if (m.c().a == false) goto L6;
        Log.i(r1, r2);
        return;
    }

    public static void v(String r1) {
        v("InnerSDK", r1);
    }

    public static void v(String r0, String r1) {
        boolean r2 = m.c().a;
    }

    public static void w(String r1) {
        w("InnerSDK", r1);
    }

    public static void w(String r1, String r2) {
        if (m.c().a == false) goto L6;
        Log.w(r1, r2);
        return;
    }
}
