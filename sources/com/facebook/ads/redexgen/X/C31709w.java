package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31709w {
    public final int A00;
    public final long A01;
    public final long A02;
    public final AH A03;
    public final C3276Eo A04;
    public final TrackGroupArray A05;
    public final C3321Gk A06;
    public final Object A07;
    public final boolean A08;
    public volatile long A09;
    public volatile long A0A;

    public C31709w(AH r13, long r14, TrackGroupArray r16, C3321Gk r17) {
        this(r13, null, new C3276Eo(0), r14, -9223372036854775807L, 1, false, r16, r17);
    }

    public C31709w(AH r1, Object r2, C3276Eo r3, long r4, long r6, int r8, boolean r9, TrackGroupArray r10, C3321Gk r11) {
        this.A03 = r1;
        this.A07 = r2;
        this.A04 = r3;
        this.A02 = r4;
        this.A01 = r6;
        this.A0A = r4;
        this.A09 = r4;
        this.A00 = r8;
        this.A08 = r9;
        this.A05 = r10;
        this.A06 = r11;
    }

    public static void A00(C31709w r2, C31709w r3) {
        r3.A0A = r2.A0A;
        r3.A09 = r2.A09;
    }

    public final C31709w A01(int r14) {
        C31709w r1 = new C31709w(this.A03, this.A07, this.A04.A00(r14), this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, r1);
        return r1;
    }

    public final C31709w A02(int r13) {
        C31709w playbackInfo = new C31709w(this.A03, this.A07, this.A04, this.A02, this.A01, r13, this.A08, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C31709w A03(AH r13, Object r14) {
        C31709w playbackInfo = new C31709w(r13, r14, this.A04, this.A02, this.A01, this.A00, this.A08, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C31709w A04(C3276Eo r15, long r16, long r18) {
        long r8 = r18;
        AH r3 = this.A03;
        Object r4 = this.A07;
        if (r15.A01() == true) goto L5;
        r8 = -9223372036854775807L;
    L5:
        return new C31709w(r3, r4, r15, r16, r8, this.A00, this.A08, this.A05, this.A06);
    }

    public final C31709w A05(TrackGroupArray r13, C3321Gk r14) {
        C31709w playbackInfo = new C31709w(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, this.A08, r13, r14);
        A00(this, playbackInfo);
        return playbackInfo;
    }

    public final C31709w A06(boolean r13) {
        C31709w playbackInfo = new C31709w(this.A03, this.A07, this.A04, this.A02, this.A01, this.A00, r13, this.A05, this.A06);
        A00(this, playbackInfo);
        return playbackInfo;
    }
}
