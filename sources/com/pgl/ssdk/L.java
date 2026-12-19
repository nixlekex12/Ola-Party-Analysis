package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public class L {
    private static SharedPreferences a;

    public static SharedPreferences a(Context r2) {
        if (a != null) goto L6;
        a = r2.getSharedPreferences("ss_config", 0);
    L6:
        return a;
    }

    public static String a(Context r0, String r1, String r2) {
        SharedPreferences r3 = a(r0);
        if (r3 != null) goto L5;
        return r2;
    L5:
        return r3.getString(r1, r2);
    }

    public static void b(Context r0, String r1, String r2) {
        SharedPreferences r3 = a(r0);
        if (r3 == null) goto L6;
        r3.edit().putString(r1, r2).apply();
        return;
    }
}
