package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class BA {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public byte[] A04;
    public byte[] A05;
    public int[] A06;
    public int[] A07;
    public final MediaCodec.CryptoInfo A08;
    public final B9 A09;

    public BA() {
        B9 r3 = null;
        if (IF.A02 < 16) goto L10;
        MediaCodec.CryptoInfo r2 = A00();
    L5:
        this.A08 = r2;
        if (IF.A02 < 24) goto L8;
        r3 = new B9(r2, null);
    L8:
        this.A09 = r3;
        return;
    L10:
        r2 = null;
        goto L5
    }

    private MediaCodec.CryptoInfo A00() {
        return new MediaCodec.CryptoInfo();
    }

    private void A01() {
        MediaCodec.CryptoInfo r1 = this.A08;
        r1.numSubSamples = this.A03;
        MediaCodec.CryptoInfo r2 = this.A08;
        r2.numBytesOfClearData = this.A06;
        MediaCodec.CryptoInfo r3 = this.A08;
        r3.numBytesOfEncryptedData = this.A07;
        MediaCodec.CryptoInfo r4 = this.A08;
        r4.key = this.A05;
        MediaCodec.CryptoInfo r5 = this.A08;
        r5.iv = this.A04;
        MediaCodec.CryptoInfo r6 = this.A08;
        r6.mode = this.A02;
        if (IF.A02 < 24) goto L6;
        B9.A01(this.A09, this.A01, this.A00);
        return;
    }

    public final MediaCodec.CryptoInfo A02() {
        return this.A08;
    }

    public final void A03(int r3, int[] r4, int[] r5, byte[] r6, byte[] r7, int r8, int r9, int r10) {
        this.A03 = r3;
        this.A06 = r4;
        this.A07 = r5;
        this.A05 = r6;
        this.A04 = r7;
        this.A02 = r8;
        this.A01 = r9;
        this.A00 = r10;
        if (IF.A02 < 16) goto L6;
        A01();
        return;
    }
}
