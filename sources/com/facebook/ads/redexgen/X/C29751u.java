package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdExperienceType;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29751u {
    public int A00;
    public long A01;
    public RewardData A02;
    public JL A03;
    public String A04;
    public String A05;
    public boolean A06;
    public final C8Z A07;
    public final EnumC3388Je A08;
    public final EnumC3390Jg A09;
    public final String A0A;
    public final EnumSet<CacheFlag> A0B;
    public final int A0C;
    public final AdPlacementType A0D;

    public C29751u(String r9, EnumC3390Jg r10, AdPlacementType r11, EnumC3388Je r12, int r13, C8Z r14) {
        this(r9, r10, r11, r12, r13, EnumSet.of(CacheFlag.NONE), r14);
    }

    public C29751u(String r2, EnumC3390Jg r3, AdPlacementType r4, EnumC3388Je r5, int r6, EnumSet<CacheFlag> cacheFlags, C8Z r8) {
        this.A0A = r2;
        this.A0D = r4;
        this.A08 = r5;
        this.A0C = r6;
        this.A0B = cacheFlags;
        this.A09 = r3;
        this.A00 = -1;
        this.A07 = r8;
    }

    public final AdPlacementType A00() {
        AdPlacementType r0 = this.A0D;
        if (r0 == null) goto L5;
        return r0;
    L5:
        EnumC3388Je r1 = this.A08;
        if (r1 != null) goto L10;
        return AdPlacementType.NATIVE;
    L10:
        if (r1 != EnumC3388Je.A07) goto L14;
        return AdPlacementType.INTERSTITIAL;
    L14:
        return AdPlacementType.BANNER;
    }

    public final K1 A01(C3780Yn r14, C3395Jl r15, AdExperienceType r16) {
        String r4 = this.A0A;
        EnumC3388Je r0 = this.A08;
        String r11 = null;
        if (r0 == null) goto L10;
        LQ r5 = new LQ(r0.A03(), this.A08.A02());
    L5:
        EnumC3390Jg r6 = this.A09;
        int r7 = this.A0C;
        String r9 = LW.A01(C3369Ih.A0J(r14));
        String r10 = this.A04;
        if (r16 == null) goto L9;
        r11 = r16.getAdExperienceType();
    L9:
        return new K1(r14, r4, r5, r6, r7, r15, r9, r10, r11, this.A07);
    L10:
        r5 = null;
        goto L5
    }

    public final void A02(int r1) {
        this.A00 = r1;
    }

    public final void A03(long r1) {
        this.A01 = r1;
    }

    public final void A04(RewardData r1) {
        this.A02 = r1;
    }

    public final void A05(JL r1) {
        this.A03 = r1;
    }

    public final void A06(String r1) {
        this.A04 = r1;
    }

    public final void A07(String r1) {
        this.A05 = r1;
    }

    public final void A08(boolean r1) {
        this.A06 = r1;
    }
}
