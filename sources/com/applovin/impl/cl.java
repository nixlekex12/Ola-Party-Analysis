package com.applovin.impl;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class cl implements g5 {
    private final g5 a;
    private long b;
    private Uri c;
    private Map d;

    public cl(g5 r1) {
        this.a = (g5) a1.a(r1);
        this.c = Uri.EMPTY;
        this.d = Collections.emptyMap();
    }

    @Override // com.applovin.impl.e5
    public int a(byte[] r3, int r4, int r5) {
        int r6 = this.a.a(r3, r4, r5);
        if (r6 == (-1)) goto L5;
        this.b += (long) r6;
    L5:
        return r6;
    }

    @Override // com.applovin.impl.g5
    public long a(j5 r3) {
        this.c = r3.a;
        this.d = Collections.emptyMap();
        long r0 = this.a.a(r3);
        this.c = (Uri) a1.a(c());
        this.d = e();
        return r0;
    }

    @Override // com.applovin.impl.g5
    public void a(yo r2) {
        a1.a(r2);
        this.a.a(r2);
    }

    @Override // com.applovin.impl.g5
    public Uri c() {
        return this.a.c();
    }

    @Override // com.applovin.impl.g5
    public void close() {
        this.a.close();
    }

    @Override // com.applovin.impl.g5
    public Map e() {
        return this.a.e();
    }

    public long g() {
        return this.b;
    }

    public Uri h() {
        return this.c;
    }

    public Map i() {
        return this.d;
    }
}
