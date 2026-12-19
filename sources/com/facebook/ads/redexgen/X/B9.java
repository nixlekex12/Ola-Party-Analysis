package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import android.media.MediaCodec$CryptoInfo$Pattern;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class B9 {
    public final MediaCodec$CryptoInfo$Pattern A00;
    public final MediaCodec.CryptoInfo A01;

    public B9(MediaCodec.CryptoInfo r3) {
        this.A01 = r3;
        this.A00 = new MediaCodec$CryptoInfo$Pattern(0, 0);
    }

    public /* synthetic */ B9(MediaCodec.CryptoInfo r1, B8 r2) {
        this(r1);
    }

    private void A00(int r3, int r4) {
        this.A00.set(r3, r4);
        this.A01.setPattern(this.A00);
    }

    public static /* synthetic */ void A01(B9 r0, int r1, int r2) {
        r0.A00(r1, r2);
    }
}
