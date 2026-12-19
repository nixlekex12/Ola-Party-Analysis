package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.huawei.hms.android.HwBuildEx;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W8 implements InterfaceC3316Gf {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final long A05;
    public final InterfaceC3326Gp A06;
    public final InterfaceC3339Hd A07;

    public W8(InterfaceC3326Gp r11) {
        this(r11, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 25000, 25000, 0.75f, 0.75f, 2000, InterfaceC3339Hd.A00);
    }

    public W8(InterfaceC3326Gp r1, int r2, int r3, int r4, float r5, float r6, long r7, InterfaceC3339Hd r9) {
        this.A06 = r1;
        this.A03 = r2;
        this.A02 = r3;
        this.A04 = r4;
        this.A00 = r5;
        this.A01 = r6;
        this.A05 = r7;
        this.A07 = r9;
    }

    private final C3215Bp A00(TrackGroup r18, int... r19) {
        return new C3215Bp(r18, r19, this.A06, this.A03, this.A02, this.A04, this.A00, this.A01, this.A05, this.A07);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3316Gf
    public final /* bridge */ /* synthetic */ InterfaceC3317Gg A4o(TrackGroup r2, int[] r3) {
        return A00(r2, r3);
    }
}
