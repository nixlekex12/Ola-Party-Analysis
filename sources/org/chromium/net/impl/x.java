package org.chromium.net.impl;

import java.nio.ByteBuffer;
import org.chromium.net.CronetException;
import org.chromium.net.d0;
import org.chromium.net.e0;

/* JADX INFO: loaded from: classes10.dex */
public final class x extends d0.b {
    private final d0.b a;

    public x(d0.b r1) {
        this.a = r1;
    }

    @Override // org.chromium.net.d0.b
    public void a(d0 r2, e0 r3) {
        this.a.a(r2, r3);
    }

    @Override // org.chromium.net.d0.b
    public void b(d0 r2, e0 r3, CronetException r4) {
        this.a.b(r2, r3, r4);
    }

    @Override // org.chromium.net.d0.b
    public void c(d0 r2, e0 r3, ByteBuffer r4) throws Exception {
        this.a.c(r2, r3, r4);
    }

    @Override // org.chromium.net.d0.b
    public void d(d0 r2, e0 r3, String r4) throws Exception {
        this.a.d(r2, r3, r4);
    }

    @Override // org.chromium.net.d0.b
    public void e(d0 r2, e0 r3) throws Exception {
        this.a.e(r2, r3);
    }

    @Override // org.chromium.net.d0.b
    public void f(d0 r2, e0 r3) {
        this.a.f(r2, r3);
    }
}
