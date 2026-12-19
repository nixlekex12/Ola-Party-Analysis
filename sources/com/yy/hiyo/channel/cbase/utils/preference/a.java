package com.yy.hiyo.channel.cbase.utils.preference;

import android.content.SharedPreferences;
import com.yy.appbase.account.b;
import com.yy.base.g;
import com.yy.base.utils.g1;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    private static SharedPreferences a;
    public static boolean b;
    public static boolean c;

    static {
    }

    public static boolean a() {
        return b().getBoolean("PermissionSetting", false);
    }

    public static SharedPreferences b() {
        long r0 = b.n();
        if (a != null) goto L6;
        a = g1.a.e(g.b, "voice_room" + r0, 0);
    L6:
        return a;
    }

    public static boolean c() {
        return b().getBoolean("VideoSetting", false);
    }

    public static void d(boolean r2) {
        b().edit().putBoolean("PermissionSetting", r2).apply();
    }

    public static void e(boolean r2) {
        b().edit().putBoolean("VideoSetting", r2).apply();
    }
}
