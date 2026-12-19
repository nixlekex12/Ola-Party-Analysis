package com.yy.mediaframework.utils;

/* JADX INFO: loaded from: classes9.dex */
public class TimeUtil {
    public TimeUtil() {
    }

    public static int getTickCount() {
        return (int) (System.nanoTime() / 1000000);
    }

    public static long getTickCountLong() {
        return System.nanoTime() / 1000000;
    }
}
