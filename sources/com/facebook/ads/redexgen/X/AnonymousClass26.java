package com.facebook.ads.redexgen.X;

import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedAdListener;
import java.lang.ref.WeakReference;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.26, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass26 {
    public long A00;
    public InterstitialAd A01;
    public InterstitialAdListener A02;
    public RewardData A03;
    public RewardedAdListener A04;
    public String A05;
    public String A06;
    public String A07;
    public EnumSet<CacheFlag> A08;
    public final C8Z A09;
    public final C3780Yn A0A;
    public final String A0B;
    public final WeakReference<InterstitialAd> A0C;

    public AnonymousClass26(C3780Yn r2, InterstitialAd r3, String r4) {
        this(r2, r3, r4, new C3851aZ());
    }

    public AnonymousClass26(C3780Yn r3, InterstitialAd r4, String r5, C8Z r6) {
        this.A0A = r3;
        this.A0B = r5;
        this.A01 = r4;
        this.A0C = new WeakReference(r4);
        this.A00 = -1;
        r3.A0M(this);
        this.A09 = r6;
    }

    public final long A00() {
        return this.A00;
    }

    public final InterstitialAd A01() {
        InterstitialAd r0 = this.A01;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.A0C.get();
    }

    public final InterstitialAdListener A02() {
        return this.A02;
    }

    public final RewardData A03() {
        return this.A03;
    }

    public final RewardedAdListener A04() {
        return this.A04;
    }

    public final C3780Yn A05() {
        return this.A0A;
    }

    public final C8Z A06() {
        return this.A09;
    }

    public final String A07() {
        return this.A05;
    }

    public final String A08() {
        return this.A06;
    }

    public final String A09() {
        return this.A07;
    }

    public final String A0A() {
        return this.A0B;
    }

    public final EnumSet<CacheFlag> A0B() {
        return this.A08;
    }

    public final void A0C(long r1) {
        this.A00 = r1;
    }

    public final void A0D(InterstitialAd r2) {
        if (r2 == null) goto L4;
    L6:
        this.A01 = r2;
        return;
    L4:
        if (C3369Ih.A0p(this.A0A) == true) goto L6;
    }

    public final void A0E(InterstitialAdListener r1) {
        this.A02 = r1;
    }

    public final void A0F(RewardData r1) {
        this.A03 = r1;
    }

    public final void A0G(RewardedAdListener r1) {
        this.A04 = r1;
    }

    public final void A0H(String r1) {
        this.A05 = r1;
    }

    public final void A0I(String r1) {
        this.A06 = r1;
    }

    public final void A0J(String r1) {
        this.A07 = r1;
    }

    public final void A0K(EnumSet<CacheFlag> flags) {
        this.A08 = flags;
    }
}
