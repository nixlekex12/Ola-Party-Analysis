package com.facebook.ads.redexgen.X;

import com.facebook.ads.CacheFlag;
import java.util.EnumSet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FQ extends AbstractC3864am {
    public static String[] A00;

    static {
        A00 = new String[]{"Ze8NKKgwBfy46YDq5I0lzRS5nG7yrU8J", "E1ojaS3uTXsRavQORrTdUhX9c7MV5aHd", "ItCt9Q9mXWs9PIywah58uBD5YWxogfVc", "TvzxiXVOv8ol3X69Q34742hsr7pKLonV", "WogP6aaFjSX27EG5W88ejxN6ir7ZffIG", "o9NxBVrFd1YzPTzVCo2rgQ7Rf3HS8hqa", "2XopQN6Gw1", "j82AvX7B8A16DzVk8Gq1uvpNrrFgPLHx"};
    }

    public FQ(C3780Yn r1, C29751u r2) {
        super(r1, r2);
    }

    private C3862ak A00(Runnable r2) {
        return new C3862ak(this, r2);
    }

    public static /* synthetic */ void A01(FQ r0) {
        r0.A0I();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final C1F A0G() {
        C3900bM successfullyLoadedAdapter = (C3900bM) this.A01;
        if (successfullyLoadedAdapter != null) goto L5;
        return null;
    L5:
        return successfullyLoadedAdapter.A09();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final void A0M() {
        C3900bM interstitialAdapter = (C3900bM) this.A01;
        interstitialAdapter.A0B();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final void A0O(InterfaceC29440p r13, C8S r14, C8Q r15, C29761v r16) {
        C3900bM r4 = (C3900bM) r13;
        C3863al r3 = new C3863al(this, r16, r4);
        A0F().postDelayed(r3, r14.A05().A05());
        EnumSet<CacheFlag> r8 = this.A07.A0B;
        if (r8 != null) goto L7;
        r8 = CacheFlag.ALL;
        if (A00[7].charAt(1) == 'D') goto L10;
        A00[5] = "sZ24rCHUkfT3uSPodHZqWzeJet0EqBqU";
        goto L7
    L10:
        throw new RuntimeException();
    L7:
        r4.A0A(this.A0B, A00(r3), r16, r8, this.A07.A04, this.A07.A05, this.A07.A02);
    }
}
