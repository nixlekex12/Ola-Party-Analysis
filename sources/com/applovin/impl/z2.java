package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class z2 implements kl {
    private final List a;

    public z2(List r1) {
        this.a = r1;
    }

    @Override // com.applovin.impl.kl
    public int a() {
        return 1;
    }

    @Override // com.applovin.impl.kl
    public int a(long r4) {
        if (r4 >= 0) goto L5;
        return 0;
    L5:
        return -1;
    }

    @Override // com.applovin.impl.kl
    public long a(int r3) {
        if (r3 != 0) goto L4;
        boolean r4 = true;
    L5:
        a1.a(r4);
        return 0;
    L4:
        r4 = false;
        goto L5
    }

    @Override // com.applovin.impl.kl
    public List b(long r4) {
        if (r4 < 0) goto L6;
        return this.a;
    L6:
        return Collections.emptyList();
    }
}
