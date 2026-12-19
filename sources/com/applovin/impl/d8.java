package com.applovin.impl;

import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class d8 {
    public static final String a = null;
    private static final HashSet b = null;
    private static String c;

    static {
        a = "ExoPlayerLib/2.15.1 (Linux; Android " + Build.VERSION.RELEASE + ") ExoPlayerLib/2.15.1";
        b = new HashSet();
        c = "goog.exo.core";
    }

    public static synchronized String a() {
        monitor-enter(d8.class);
        String r1 = c;     // Catch: Throwable -> L7
        monitor-exit(d8.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void a(String r3) {
        monitor-enter(d8.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (b.add(r3) == false) goto L7;
        c += ", " + r3;     // Catch: Throwable -> L9
    L7:
        monitor-exit(d8.class);
    }
}
