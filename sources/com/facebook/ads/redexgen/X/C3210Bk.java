package com.facebook.ads.redexgen.X;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3210Bk implements InterfaceC3700Vi, Comparator<HO> {
    public long A00;
    public final long A01;
    public final TreeSet<HO> A02;

    public C3210Bk(long r2) {
        this.A01 = r2;
        this.A02 = new TreeSet(this);
    }

    private final int A00(HO r6, HO r7) {
        if ((r6.A00 - r7.A00) != 0) goto L7;
        return r6.A00(r7);
    L7:
        if (r6.A00 >= r7.A00) goto L10;
        return -1;
    L10:
        return 1;
    }

    private void A01(HK r6, long r7) {
    L3:
        if ((this.A00 + r7) <= this.A01) goto L7;
        if (this.A02.isEmpty() == true) goto L15;
        r6.AF9(this.A02.first());     // Catch: HI -> L8
        goto L3
    L15:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.HJ
    public final void ADB(HK r5, HO r6) {
        this.A02.add(r6);
        this.A00 += r6.A01;
        A01(r5, 0);
    }

    @Override // com.facebook.ads.redexgen.X.HJ
    public final void ADC(HK r5, HO r6) {
        this.A02.remove(r6);
        this.A00 -= r6.A01;
    }

    @Override // com.facebook.ads.redexgen.X.HJ
    public final void ADD(HK r1, HO r2, HO r3) {
        ADC(r1, r2);
        ADB(r1, r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3700Vi
    public final void ADE(HK r1, String r2, long r3, long r5) {
        A01(r1, r5);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(HO r2, HO r3) {
        return A00(r2, r3);
    }
}
