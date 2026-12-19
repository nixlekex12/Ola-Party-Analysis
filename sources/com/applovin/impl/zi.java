package com.applovin.impl;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class zi implements vq, t2 {
    private final AtomicBoolean a;
    private final AtomicBoolean b;
    private final bi c;
    private final i9 d;
    private final fo f;
    private final fo g;
    private final float[] h;
    private final float[] i;
    private int j;
    private SurfaceTexture k;
    private volatile int l;
    private int m;
    private byte[] n;

    public zi() {
        this.a = new AtomicBoolean();
        this.b = new AtomicBoolean(true);
        this.c = new bi();
        this.d = new i9();
        this.f = new fo();
        this.g = new fo();
        this.h = new float[16];
        this.i = new float[16];
        this.l = 0;
        this.m = -1;
    }

    private /* synthetic */ void a(SurfaceTexture r2) {
        this.a.set(true);
    }

    public static /* synthetic */ void a(zi r0, SurfaceTexture r1) {
        r0.a(r1);
    }

    private void a(byte[] r3, int r4, long r5) {
        byte[] r0 = this.n;
        int r1 = this.m;
        this.n = r3;
        if (r4 != (-1)) goto L5;
        r4 = this.l;
    L5:
        this.m = r4;
        if (r1 == r4) goto L8;
    L10:
        zh r6 = null;
        byte[] r7 = this.n;
        if (r7 == null) goto L13;
        r6 = ai.a(r7, this.m);
    L13:
        if (r6 != null) goto L15;
    L17:
        r6 = zh.a(this.m);
    L18:
        this.g.a(r5, r6);
        return;
    L15:
        if (bi.a(r6) == false) goto L17;
    L8:
        if (Arrays.equals(r0, this.n) == false) goto L10;
    }

    @Override // com.applovin.impl.t2
    public void a() {
        this.f.a();
        this.d.a();
        this.b.set(true);
    }

    public void a(int r1) {
        this.l = r1;
    }

    @Override // com.applovin.impl.vq
    public void a(long r1, long r3, d9 r5, MediaFormat r6) {
        this.f.a(r3, Long.valueOf(r1));
        a(r5.w, r5.x, r3);
    }

    @Override // com.applovin.impl.t2
    public void a(long r2, float[] r4) {
        this.d.a(r2, r4);
    }

    public void a(float[] r9, boolean r10) {
        GLES20.glClear(16384);
        z9.a();
        if (this.a.compareAndSet(true, false) == false) goto L13;
        ((SurfaceTexture) a1.a(this.k)).updateTexImage();
        z9.a();
        if (this.b.compareAndSet(true, false) == false) goto L7;
        Matrix.setIdentityM(this.h, 0);
    L7:
        long r0 = this.k.getTimestamp();
        Long r2 = (Long) this.f.b(r0);
        if (r2 == null) goto L10;
        this.d.a(this.h, r2.longValue());
    L10:
        zh r1 = (zh) this.g.c(r0);
        if (r1 == null) goto L13;
        this.c.b(r1);
    L13:
        Matrix.multiplyMM(this.i, 0, r9, 0, this.h, 0);
        this.c.a(this.j, this.i, r10);
    }

    public SurfaceTexture b() {
        GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
        z9.a();
        this.c.a();
        z9.a();
        this.j = z9.b();
        SurfaceTexture r0 = new SurfaceTexture(this.j);
        this.k = r0;
        r0.setOnFrameAvailableListener(new qb0(this));
        return this.k;
    }
}
