package com.applovin.impl;

import java.nio.ByteBuffer;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public abstract class bk extends yj implements ll {
    private final String n;

    protected bk(String r3) {
        super(new ol[2], new pl[2]);
        this.n = r3;
        a(Segment.SHARE_MINIMUM);
    }

    private static /* synthetic */ void a(bk r0, wg r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void n(bk r0, wg r1) {
        a(r0, r1);
    }

    protected abstract kl a(byte[] r1, int r2, boolean r3);

    @Override // com.applovin.impl.yj
    protected /* bridge */ /* synthetic */ m5 a(n5 r1, wg r2, boolean r3) {
        return a((ol) r1, (pl) r2, r3);
    }

    @Override // com.applovin.impl.yj
    protected /* bridge */ /* synthetic */ m5 a(Throwable r1) {
        return b(r1);
    }

    protected final ml a(ol r9, pl r10, boolean r11) {
        ByteBuffer r0 = (ByteBuffer) a1.a(r9.c);     // Catch: ml -> L5
        kl r5 = a(r0.array(), r0.limit(), r11);     // Catch: ml -> L5
        r10.a(r9.f, r5, r9.j);     // Catch: ml -> L5
        r10.c(Integer.MIN_VALUE);     // Catch: ml -> L5
        return null;
    L5:
        e = move-exception;
        return e;
    }

    @Override // com.applovin.impl.ll
    public void a(long r1) {
    }

    protected final ml b(Throwable r3) {
        return new ml("Unexpected decode error", r3);
    }

    @Override // com.applovin.impl.yj
    protected /* bridge */ /* synthetic */ n5 f() {
        return n();
    }

    @Override // com.applovin.impl.yj
    protected /* bridge */ /* synthetic */ wg g() {
        return o();
    }

    protected final ol n() {
        return new ol();
    }

    protected final pl o() {
        return new ck(new ov(this));
    }
}
