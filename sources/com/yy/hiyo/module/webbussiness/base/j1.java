package com.yy.hiyo.module.webbussiness.base;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes8.dex */
public class j1 {
    private static SharedPreferences a;

    public j1() {
    }

    public static String a(String r1) {
        return b(r1, "");
    }

    public static String b(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return r2;
    L6:
        if (com.yy.base.utils.d1.e(r1) == false) goto L10;
        String r3 = com.yy.base.utils.d1.o(r1);
        d(r1, r3);
        return r3;
    L10:
        return c().getString(r1, r2);
    }

    private static SharedPreferences c() {
        if (a != null) goto L15;
        monitor-enter(j1.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = com.yy.base.utils.g1.a.e(com.yy.base.g.b, "webstoragesp", 0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(j1.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    public static void d(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r2) == false) goto L9;
        c().edit().remove(r1).apply();
        return;
    L9:
        c().edit().putString(r1, r2).apply();
        if (com.yy.base.utils.d1.e(r1) == false) goto L13;
        com.yy.base.utils.d1.t(r1);
        return;
    }
}
