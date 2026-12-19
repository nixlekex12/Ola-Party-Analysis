package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class xk implements kl {
    private final List a;
    private final List b;

    public xk(List r1, List r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.applovin.impl.kl
    public int a() {
        return this.b.size();
    }

    @Override // com.applovin.impl.kl
    public int a(long r2) {
        int r3 = yp.a(this.b, Long.valueOf(r2), false, false);
        if (r3 < this.b.size()) goto L7;
        return -1;
    L7:
        return r3;
    }

    @Override // com.applovin.impl.kl
    public long a(int r4) {
        boolean r0 = true;
        if (r4 < 0) goto L5;
        boolean r2 = true;
    L6:
        a1.a(r2);
        if (r4 < this.b.size()) goto L10;
        r0 = false;
    L10:
        a1.a(r0);
        return ((Long) this.b.get(r4)).longValue();
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.applovin.impl.kl
    public List b(long r3) {
        int r4 = yp.b(this.b, Long.valueOf(r3), true, false);
        if (r4 != (-1)) goto L7;
        return Collections.emptyList();
    L7:
        return (List) this.a.get(r4);
    }
}
