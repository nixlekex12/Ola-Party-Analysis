package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.RewardData;
import java.util.EnumSet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FF extends AbstractC3852aa {
    public static String[] A02;
    public static final AnonymousClass27 A03 = null;
    public C3845aT A00;
    public final AnonymousClass26 A01;

    static {
        A02 = new String[]{"Wdifh5HSN4RyvogFUrIVqQJQULlKdEei", "S34yOHPbjBOZXrhEKXqsFwPvtnd1qciy", "vu9eRI", "x0OqZ", "VYF0eZRg0jpnLcLhIoRoBnoO3djZf6SI", "33GTCt01Ki3rQT8tpwoWMPFpMqFvVQrj", "pa13jV0ykdfTm6Oo414mEZE7qu5xzGka", "tj8XsVszyFe6dIsjKXzcwTwgC3z6jHVp"};
        A03 = new C3840aO();
    }

    public FF(AnonymousClass26 r3, String r4) {
        super(r3.A05(), r4, A03.A4h(r3));
        this.A01 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3852aa
    public final void A08() {
        C3845aT r0 = this.A00;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        AnonymousClass21 r4 = this.A00;
        AnonymousClass20 r3 = AnonymousClass20.A04;
        if (A02[1].charAt(8) == 'f') goto L10;
        A02[4] = "bjBCaQy28rNQq0pISHtZZouKJ3cbndZJ";
        r4.AFw(r3);
        return;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3852aa
    public final void A09() {
        C3845aT r2 = new C3845aT(this.A01, this, A04());
        this.A00 = r2;
        r2.A0G(this.A01.A0B(), this.A01.A07());
    }

    public final void A0D(InterstitialAd r2, EnumSet<CacheFlag> cacheFlags, String r4) {
        if (this.A00.A5d() == false) goto L5;
        return;
    L5:
        this.A01.A0D(r2);
        C3845aT r0 = this.A00;
        if (r0 == null) goto L9;
        r0.A0G(cacheFlags, r4);
        return;
    L9:
        this.A01.A0K(cacheFlags);
        this.A01.A0H(r4);
        if (AbstractC3371Ik.A07(this.A02) == true) goto L12;
    L15:
        A09();
        return;
    L12:
        if (AbstractC3371Ik.A08(this.A02) == false) goto L15;
        A05();
    }

    public final void A0E(RewardData r4) {
        this.A01.A0F(r4);
        if (this.A01.A01 == false) goto L6;
        this.A01.A0F(1013, C2M.A00(new Bundle(), r4));
        return;
    }

    public final boolean A0F() {
        C3845aT r0 = this.A00;
        if (r0 == null) goto L7;
        return r0.A0H();
    L7:
        if (this.A01.A00() <= 0) goto L14;
        long r4 = C3438Lf.A00();
        long r1 = this.A01.A00();
        if (A02[0].charAt(6) == 'y') goto L16;
        A02[4] = "spPOKGUnJm6foAMMjUQWH3rPbfiGZlB3";
        if (r4 <= r1) goto L14;
        return true;
    L16:
        throw new RuntimeException();
    L14:
        return false;
    }

    public final boolean A0G() {
        C3845aT r0 = this.A00;
        if (r0 == null) goto L7;
        return r0.A0I();
    L7:
        if (this.A00.A5v() != AnonymousClass20.A06) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean A0H(InterstitialAd r5, InterstitialAd.InterstitialShowAdConfig r6) {
        if (this.A00.A5e() == false) goto L5;
        return false;
    L5:
        this.A01.A0D(r5);
        if (this.A01.A01 == false) goto L9;
        A0A(-1);
        return true;
    L9:
        C3845aT r0 = this.A00;
        if (r0 != null) goto L12;
        C3845aT r1 = new C3845aT(this.A01, this, A04());
        this.A00 = r1;
        r1.A0J();
        return false;
    L12:
        return r0.A0J();
    }
}
