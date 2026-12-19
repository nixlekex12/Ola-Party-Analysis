package com.yy.socialplatform.platform.google.phonenum;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private static AtomicInteger a;
    public static final int b = 0;

    static {
        a = new AtomicInteger(255);
        b = a();
    }

    private static int a() {
        return a.incrementAndGet();
    }
}
