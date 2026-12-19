package com.applovin.impl;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class ic {
    private static final AtomicLong h = null;
    public final long a;
    public final j5 b;
    public final Uri c;
    public final Map d;
    public final long e;
    public final long f;
    public final long g;

    static {
        h = new AtomicLong();
    }

    public ic(long r13, j5 r15, long r16) {
        this(r13, r15, r15.a, Collections.emptyMap(), r16, 0, 0);
    }

    public ic(long r1, j5 r3, Uri r4, Map r5, long r6, long r8, long r10) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r10;
    }

    public static long a() {
        return h.getAndIncrement();
    }
}
