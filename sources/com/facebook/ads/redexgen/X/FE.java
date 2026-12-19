package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FE extends AbstractC3852aa {
    public static String[] A02;
    public C3842aQ A00;
    public final C2F A01;

    static {
        A02 = new String[]{"6CKGqR2K2MH05agWbJN3ka4F1ij3xhtD", "25gFyXHUhXKi43K8KJ4chgoS7w07JQQZ", "vjdmG7Wc53PSGoj25veSMfUO8xL7SxfR", "TQa00i6LjIP9KGMZzj8Rx2HUQjG1dRa1", "ap4e45gngLG", "PTi4Abr85pNMPfkRgyZo1NxbOs1aDg0f", "O7pu2EfbMgektne8Y3vUNLOEHbflJ4Uv", "IlEhKaiOmMN"};
    }

    public FE(C2F r3, String r4) {
        super(r3.A0B, r4, A00(r3));
        this.A01 = r3;
    }

    public static C3834aI A00(C2F r1) {
        return new C3834aI(r1);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3852aa
    public final void A08() {
        if (this.A01.A01 == false) goto L5;
        this.A05.A56();
    L5:
        C3842aQ r0 = this.A00;
        if (r0 == null) goto L8;
        r0.destroy();
    L8:
        this.A00.AFw(AnonymousClass20.A04);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3852aa
    public final void A09() {
        C3842aQ r3 = new C3842aQ(this.A01, this, A04());
        this.A00 = r3;
        r3.A0J(this.A01.A05, this.A01.A02, this.A01.A08);
    }

    public final void A0D(com.facebook.ads.Ad r4, String r5, AdExperienceType r6, boolean r7) {
        if (this.A00.A5d() == false) goto L5;
        return;
    L5:
        this.A01.A03(r4);
        C3842aQ r0 = this.A00;
        if (r0 == null) goto L13;
        r0.A0J(r5, r6, r7);
        String[] r2 = A02;
        String r1 = r2[7];
        String r3 = r2[4];
        if (r1.length() != r3.length()) goto L10;
        String[] r8 = A02;
        r8[5] = "snzzAybKLkKRz85P4BzzU6VwJ24uwEo8";
        r8[1] = "iwkpZYLOXs3iYxZlCgOD0Nxy0vDnSGoK";
        return;
    L10:
        throw new RuntimeException();
    L13:
        this.A01.A05 = r5;
        this.A01.A02 = r6;
        this.A01.A08 = r7;
        if (AbstractC3371Ik.A07(this.A02) == true) goto L16;
    L19:
        A09();
        return;
    L16:
        if (AbstractC3371Ik.A09(this.A02) == false) goto L19;
        A05();
    }

    public final void A0E(RewardData r4) {
        this.A01.A03 = r4;
        if (this.A01.A01 == false) goto L6;
        this.A01.A0F(AdError.INTERNAL_ERROR_2003, C2M.A00(new Bundle(), r4));
        return;
    L6:
        C3842aQ r0 = this.A00;
        if (r0 == null) goto L10;
        r0.A0I(r4);
        return;
    }

    public final boolean A0F() {
        C3842aQ r0 = this.A00;
        if (r0 == null) goto L7;
        return r0.A0K();
    L7:
        if (this.A01.A01 > 0) goto L9;
    L12:
        return false;
    L9:
        if (C3438Lf.A00() <= this.A01.A01) goto L12;
        return true;
    }

    public final boolean A0G() {
        C3842aQ r0 = this.A00;
        if (r0 == null) goto L7;
        return r0.A0L();
    L7:
        if (this.A00.A5v() != AnonymousClass20.A06) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean A0H(com.facebook.ads.Ad r8, RewardedVideoAd.RewardedVideoShowAdConfig r9) {
        int r6 = ((C30825z) r9).A00();
        long r2 = ((C30825z) r9).A01();
        if (this.A00.A5e() == false) goto L5;
        return false;
    L5:
        this.A01.A03(r8);
        if (this.A01.A01 == false) goto L9;
        A0A(r6);
        return true;
    L9:
        C3842aQ r0 = this.A00;
        if (r0 != null) goto L12;
        C3842aQ r1 = new C3842aQ(this.A01, this, A04());
        this.A00 = r1;
        r1.A0M(r6, r2);
        return false;
    L12:
        return r0.A0M(r6, r2);
    }
}
