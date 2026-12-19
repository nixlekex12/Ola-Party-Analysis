package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3666Tz extends AbstractC30344c<SV> {
    public int A00;
    public int A01;
    public int A02;
    public MC A03;
    public RE A04;
    public String A05;
    public List<C3552Pp> A06;
    public final SparseBooleanArray A07;
    public final AbstractC3883b5 A08;
    public final C30856c A09;
    public final C3780Yn A0A;
    public final J2 A0B;
    public final V2 A0C;
    public final C3439Lg A0D;
    public final BQ A0E;
    public final KP A0F;

    public C3666Tz(C3780Yn r2, List<C3552Pp> r3, AbstractC3883b5 r4, J2 r5, V2 r6, MC r7, String r8, BQ r9, KP r10) {
        this.A07 = new SparseBooleanArray();
        this.A0A = r2;
        this.A0B = r5;
        this.A0C = r6;
        this.A09 = r6.A10();
        this.A04 = r6.A1A();
        this.A0D = r6.A19();
        this.A03 = r7;
        this.A08 = r4;
        this.A06 = r3;
        this.A05 = r8;
        this.A0E = r9;
        this.A0F = r10;
    }

    private final SV A01(ViewGroup r10, int r11) {
        return new SV(AbstractC3503Ns.A00(new OO(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0I(this.A0F).A0G(this.A0C).A0K(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A, this.A08.A0y());
    }

    private final void A02(SV r11, int r12) {
        C3552Pp r2 = this.A06.get(r12);
        r11.A0k(this.A04);
        r11.A0j(r2, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final /* bridge */ /* synthetic */ AnonymousClass56 A0C(ViewGroup r2, int r3) {
        return A01(r2, r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final /* bridge */ /* synthetic */ void A0D(AnonymousClass56 r1, int r2) {
        A02((SV) r1, r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final int A0E() {
        return this.A06.size();
    }

    public final void A0F(int r2, int r3, int r4) {
        if (r2 == this.A00) goto L9;
        boolean needsUpdate = true;
    L5:
        this.A00 = r2;
        this.A02 = r3;
        this.A01 = r4;
        if (needsUpdate == false) goto L10;
        A06();
        return;
    L10:
        return;
    L9:
        needsUpdate = false;
        goto L5
    }

    public final void A0G(RE r1) {
        this.A04 = r1;
    }
}
