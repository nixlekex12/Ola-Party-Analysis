package com.ycloud.gpuimagefilter.utils;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    public static int a = -1;
    private static AtomicInteger b;
    private static AtomicInteger c;
    private static AtomicInteger d;

    static {
        b = new AtomicInteger(0);
        c = new AtomicInteger(0);
        d = new AtomicInteger(0);
    }

    public static int a() {
        return b.getAndIncrement();
    }

    public static int b() {
        return d.getAndIncrement();
    }

    public static int c() {
        return c.getAndIncrement();
    }

    public static void d(int r1) {
        b.set(r1);
    }
}
