package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class hl implements kl {
    private final z4[] a;
    private final long[] b;

    public hl(z4[] r1, long[] r2) {
        this.a = r1;
        this.b = r2;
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
        boolean r0 = true;
        if (r4 < 0) goto L5;
        boolean r2 = true;
    L6:
        a1.a(r2);
        if (r4 < this.b.length) goto L10;
        r0 = false;
    L10:
        a1.a(r0);
        return this.b[r4];
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.applovin.impl.kl
    public List b(long r4) {
        int r5 = yp.b(this.b, r4, true, false);
        if (r5 == (-1)) goto L10;
        z4 r6 = this.a[r5];
        if (r6 == z4.s) goto L10;
        return Collections.singletonList(r6);
    L10:
        return Collections.emptyList();
    }
}
