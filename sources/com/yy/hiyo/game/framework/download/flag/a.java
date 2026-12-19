package com.yy.hiyo.game.framework.download.flag;

import android.content.SharedPreferences;
import com.yy.base.g;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class a {
    private static SharedPreferences a;

    public a() {
    }

    public static String a(String r4) {
        String r0 = "game_flag_md5_" + r4;
        if (b().contains(r0) == true) goto L9;
        if (d1.e(r0) == false) goto L9;
        String r5 = d1.p(r0, "");
        d1.t(r0);
        b().edit().putString(r0, r5).apply();
        return r5;
    L9:
        return b().getString("game_flag_md5_" + r4, "");
    }

    private static SharedPreferences b() {
        if (a != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = g1.a.e(g.b, "gamesp", 0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    public static String c(String r2) {
        String r3 = "game_flag_version_" + r2;
        if (b().contains(r3) == true) goto L9;
        if (d1.e(r3) == false) goto L9;
        String r0 = d1.p(r3, "");
        d1.t(r3);
        b().edit().putString(r3, r0).apply();
        return r0;
    L9:
        return b().getString(r3, "");
    }

    public static String d(String r2) {
        return b().getString(r2, "");
    }

    public static boolean e(String r3) {
        return b().getBoolean("is_gray_" + r3, false);
    }

    public static void f(String r1, String r2) {
        b().edit().putString(r1, r2).apply();
    }
}
