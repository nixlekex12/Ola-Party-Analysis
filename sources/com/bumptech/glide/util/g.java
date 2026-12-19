package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final double a = 0.0d;

    static {
        a = 1.0d / Math.pow(10.0d, 6.0d);
    }

    public static double a(long r2) {
        return (b() - r2) * a;
    }

    @TargetApi(17)
    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
