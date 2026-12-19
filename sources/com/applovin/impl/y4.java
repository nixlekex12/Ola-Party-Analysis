package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaCodec$CryptoInfo$Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class y4 {
    public byte[] a;
    public byte[] b;
    public int c;
    public int[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    private final MediaCodec.CryptoInfo i;
    private final b j;

    static /* synthetic */ class a {
    }

    private static final class b {
        private final MediaCodec.CryptoInfo a;
        private final MediaCodec$CryptoInfo$Pattern b;

        private b(MediaCodec.CryptoInfo r2) {
            this.a = r2;
            this.b = new MediaCodec$CryptoInfo$Pattern(0, 0);
        }

        /* synthetic */ b(MediaCodec.CryptoInfo r1, a r2) {
            this(r1);
        }

        private void a(int r2, int r3) {
            qa0.a(this.b, r2, r3);
            jx.a(this.a, this.b);
        }

        static /* synthetic */ void a(b r0, int r1, int r2) {
            r0.a(r1, r2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y4() {
        MediaCodec.CryptoInfo r0 = new MediaCodec.CryptoInfo();
        this.i = r0;
        b r2 = null;
        Object[] r3 = 0;
        if (yp.a < 24) goto L5;
        r2 = new b(r0, r3 == true ? 1 : 0);
    L5:
        this.j = r2;
    }

    public MediaCodec.CryptoInfo a() {
        return this.i;
    }

    public void a(int r4) {
        if (r4 != 0) goto L5;
        return;
    L5:
        if (this.d != null) goto L7;
        int[] r0 = new int[1];
        this.d = r0;
        this.i.numBytesOfClearData = r0;
    L7:
        int[] r1 = this.d;
        r1[0] = r1[0] + r4;
    }

    public void a(int r2, int[] r3, int[] r4, byte[] r5, byte[] r6, int r7, int r8, int r9) {
        this.f = r2;
        this.d = r3;
        this.e = r4;
        this.b = r5;
        this.a = r6;
        this.c = r7;
        this.g = r8;
        this.h = r9;
        MediaCodec.CryptoInfo r0 = this.i;
        r0.numSubSamples = r2;
        r0.numBytesOfClearData = r3;
        r0.numBytesOfEncryptedData = r4;
        r0.key = r5;
        r0.iv = r6;
        r0.mode = r7;
        if (yp.a < 24) goto L6;
        b.a((b) a1.a(this.j), r8, r9);
        return;
    }
}
