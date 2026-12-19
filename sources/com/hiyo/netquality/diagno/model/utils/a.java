package com.hiyo.netquality.diagno.model.utils;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static final double a = 0.0d;

    static {
        a = 1.0d / Math.pow(10.0d, 6.0d);
    }

    public static int a(long r2) {
        return (int) ((b() - r2) * a);
    }

    @TargetApi(17)
    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
