package com.applovin.impl;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class lp implements kl {
    private final hp a;
    private final long[] b;
    private final Map c;
    private final Map d;
    private final Map f;

    public lp(hp r1, Map r2, Map r3, Map r4) {
        this.a = r1;
        this.d = r3;
        this.f = r4;
        if (r2 == null) goto L5;
        Map r5 = Collections.unmodifiableMap(r2);
    L6:
        this.c = r5;
        this.b = r1.b();
        return;
    L5:
        r5 = Collections.emptyMap();
        goto L6
    }

    @Override // com.applovin.impl.kl
    public int a() {
        return this.b.length;
    }

    @Override // com.applovin.impl.kl
    public int a(long r3) {
        int r4 = yp.a(this.b, r3, false, false);
        if (r4 < this.b.length) goto L7;
        return -1;
    L7:
        return r4;
    }

    @Override // com.applovin.impl.kl
    public long a(int r4) {
        return this.b[r4];
    }

    @Override // com.applovin.impl.kl
    public List b(long r7) {
        return this.a.a(r7, this.c, this.d, this.f);
    }
}
