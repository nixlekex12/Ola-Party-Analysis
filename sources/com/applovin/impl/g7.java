package com.applovin.impl;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class g7 implements ro {
    private final byte[] a;

    public g7() {
        this.a = new byte[4096];
    }

    @Override // com.applovin.impl.ro
    public /* synthetic */ int a(e5 r1, int r2, boolean r3) {
        return j60.a(this, r1, r2, r3);
    }

    @Override // com.applovin.impl.ro
    public int a(e5 r2, int r3, boolean r4, int r5) {
        int r6 = Math.min(this.a.length, r3);
        int r7 = r2.a(this.a, 0, r6);
        if (r7 != (-1)) goto L8;
        if (r4 == false) goto L7;
        return -1;
    L7:
        throw new EOFException();
    L8:
        return r7;
    }

    @Override // com.applovin.impl.ro
    public void a(long r1, int r3, int r4, int r5, ro.a r6) {
    }

    @Override // com.applovin.impl.ro
    public void a(d9 r1) {
    }

    @Override // com.applovin.impl.ro
    public /* synthetic */ void a(yg r1, int r2) {
        j60.b(this, r1, r2);
    }

    @Override // com.applovin.impl.ro
    public void a(yg r1, int r2, int r3) {
        r1.g(r2);
    }
}
