package com.yy.gslbsdk.cache;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static volatile SharedPreferences a;

    public b() {
    }

    public static SharedPreferences a(Context r3) {
        if (a != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = r3.getSharedPreferences("##GSLB_DUOWAN##", 0);     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }
}
