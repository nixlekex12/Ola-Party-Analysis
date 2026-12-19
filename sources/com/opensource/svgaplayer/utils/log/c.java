package com.opensource.svgaplayer.utils.log;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    private static final double a = 0.0d;

    static {
        a = 1.0d / Math.pow(10.0d, 6.0d);
    }

    public static double a(long r2) {
        return (b() - r2) * a;
    }

    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
