package com.yy.hiyo.videodownload;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes9.dex */
public class i {
    private static AtomicLong a;

    static {
        a = new AtomicLong(1);
    }

    public static long a() {
        return a.getAndIncrement();
    }
}
