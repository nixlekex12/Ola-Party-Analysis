package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class q2 {
    private long a;
    private long b;
    private boolean c;

    q2() {
    }

    private long a(long r7) {
        return this.a + Math.max(0, ((this.b - 529) * 1000000) / r7);
    }

    public long a(d9 r3) {
        return a(r3.A);
    }

    public long a(d9 r7, n5 r8) {
        if (this.b != 0) goto L6;
        this.a = r8.f;
    L6:
        if (this.c == true) goto L8;
        ByteBuffer r0 = (ByteBuffer) a1.a(r8.c);
        int r1 = 0;
        int r4 = 0;
    L11:
        if (r1 >= 4) goto L13;
        r4 = (r4 << 8) | (r0.get(r1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r1 = r1 + 1;
        goto L11
    L13:
        int r2 = of.d(r4);
        if (r2 != (-1)) goto L17;
        this.c = true;
        this.b = 0;
        this.a = r8.f;
        kc.d("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return r8.f;
    L17:
        long r9 = a(r7.A);
        this.b += (long) r2;
        return r9;
    L8:
        return r8.f;
    }

    public void a() {
        this.a = 0;
        this.b = 0;
        this.c = false;
    }
}
