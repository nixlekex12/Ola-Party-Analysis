package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeAdsManager;
import com.facebook.ads.internal.api.NativeAdsManagerApi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30695m implements NativeAdsManagerApi {
    public static final String A0A = null;
    public int A00;
    public NativeAdsManager.Listener A01;
    public C3858ag A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final C3780Yn A07;
    public final String A08;
    public final List<NativeAd> A09;

    static {
        A0A = NativeAdsManager.class.getSimpleName();
    }

    public C30695m(Context r3, String r4, int r5) {
        this.A07 = C30595c.A03(r3);
        this.A08 = r4;
        this.A06 = Math.max(r5, 0);
        this.A09 = new ArrayList(r5);
        this.A00 = -1;
        this.A04 = false;
        this.A05 = false;
    }

    public final NativeAdsManager.Listener A00() {
        return this.A01;
    }

    public final C3858ag A01() {
        return this.A02;
    }

    public final void A02() {
        this.A09.clear();
    }

    public final void A03(int r1) {
        this.A00 = r1;
    }

    public final void A04(NativeAd r2) {
        this.A09.add(r2);
    }

    public final void A05(boolean r1) {
        this.A04 = r1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdsManagerApi
    public final void disableAutoRefresh() {
        this.A05 = true;
        C3858ag r0 = this.A02;
        if (r0 == null) goto L6;
        r0.A06();
        return;
    }

    @Override // com.facebook.ads.internal.api.NativeAdsManagerApi
    public final int getUniqueNativeAdCount() {
        return this.A09.size();
    }

    @Override // com.facebook.ads.internal.api.NativeAdsManagerApi
    public final boolean isLoaded() {
        return this.A04;
    }

    @Override // com.facebook.ads.internal.api.NativeAdsManagerApi
    public final void loadAds() {
        loadAds(NativeAdBase.MediaCacheFlag.ALL);
    }

    @Override // com.facebook.ads.internal.api.NativeAdsManagerApi
    public final void loadAds(NativeAdBase.MediaCacheFlag r8) {
        EnumC3390Jg r4 = EnumC3390Jg.A05;
        int r6 = this.A06;
        C3858ag r0 = this.A02;
        C3858ag r1 = new C3858ag(this.A07, this.A08, r4, null, r6);
        this.A02 = r1;
        if (this.A05 == false) goto L5;
        r1.A06();
    L5:
        this.A02.A09(this.A03);
        this.A02.A08(new ZA(this, this.A07, r8));
        this.A02.A07();
    }

    @Override // com.facebook.ads.internal.api.NativeAdsManagerApi
    public final NativeAd nextNativeAd() {
        return nextNativeAd(null);
    }

    @Override // com.facebook.ads.internal.api.NativeAdsManagerApi
    public final NativeAd nextNativeAd(NativeAdListener r5) {
        if (this.A09.size() != 0) goto L6;
        return null;
    L6:
        int r3 = this.A00;
        this.A00 = r3 + 1;
        List<NativeAd> r1 = this.A09;
        int pos = r1.size();
        NativeAd r2 = r1.get(r3 % pos);
        if (r5 == null) goto L9;
        ((V2) r2.getInternalNativeAd()).A1R(r2, r5);
    L9:
        int pos2 = this.A09.size();
        if (r3 >= pos2) goto L12;
        return r2;
    L12:
        return new NativeAd(this.A07, r2);
    }

    @Override // com.facebook.ads.internal.api.NativeAdsManagerApi
    public final void setExtraHints(String r1) {
        this.A03 = r1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdsManagerApi
    public final void setListener(NativeAdsManager.Listener r1) {
        this.A01 = r1;
    }
}
