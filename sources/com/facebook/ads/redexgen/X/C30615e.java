package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.FullScreenAd;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedAdListener;
import com.facebook.ads.internal.api.InterstitialAdApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30615e implements InterstitialAdApi, Repairable {
    public static byte[] A04;
    public static String[] A05;
    public final InterstitialAd A00;
    public final AnonymousClass26 A01;
    public final FF A02;
    public final C3780Yn A03;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] - r6;
        if (A05[0].charAt(22) != '3') goto L8;
        A05[4] = "dLq0XFJawohP2A9uDPm8W8ZKhW9iXRhW";
        r7[r8] = (byte) (r3 - 126);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A04 = new byte[]{-32, -31, 17, 19, -31, -25, -29, -32, -71, -21, -26, -67, -66, -73, -24, -25, 37, 81, 32, 35, 40, 34, 81, 38, -49, -12, -6, -21, -8, -12, -25, -14, -90, -21, -8, -8, -11, -8, -76, -112, -29, 8, 14, -1, 12, 13, 14, 3, 14, 3, -5, 6, -70, -5, -2, -70, -2, -1, 13, 14, 12, 9, 19, -1, -2, -56, -19, -13, -28, -15, -14, -13, -24, -13, -24, -32, -21, -97, -32, -29, -97, -21, -18, -32, -29, -97, -15, -28, -16, -12, -28, -14, -13, -28, -29, -18, 19, 25, 10, 23, 24, 25, 14, 25, 14, 6, 17, -59, 6, 9, -59, 24, 13, 20, 28, -59, 8, 6, 17, 17, 10, 9, -10, -9, 5, 6, 4, 1, 11, -28, -17, -52, -17, -31, -28, -63, -28, 49, 38, 45, 53};
    }

    static {
        A05 = new String[]{"S822El9zG6GuADGrtluuLX363osWhxiG", "ZFI3hp6NIHNPBZ8p7tKJKM6DxTur89gU", "rKe2xKovfMLHVnc2kJBHIfRtW7KI2joW", "CTsEdbmp9bu3ZhSS7yZH02ALmjP1FNtP", "mPYAOoIIU9PuPwOlU3lFT13mhy9mIxzC", "", "", "HqZNdyzgU2LJRhG9zHJvoyCPzWSUAGCn"};
        A01();
    }

    public C30615e(Context r5, String r6, InterstitialAd r7) {
        this.A00 = r7;
        String r3 = UUID.randomUUID().toString();
        C3780Yn r2 = C30595c.A06(r5, r3);
        this.A03 = r2;
        C0S r1 = r2.A0E();
        String adId = AdPlacementType.INTERSTITIAL.toString();
        r1.A2s(adId, r6);
        AnonymousClass26 r4 = new AnonymousClass26(r2, r7, r6);
        this.A01 = r4;
        r2.A0L(this);
        this.A02 = new FF(r4, r3);
    }

    public final void A02(InterstitialAdListener r4) {
        C0S r1 = this.A03.A0E();
        if (r4 == null) goto L9;
        boolean r0 = true;
    L5:
        r1.A2l(r0);
        this.A01.A0E(r4);
        if (A05[0].charAt(22) != '3') goto L8;
        A05[4] = "rYQ6gTbtajntBm3fXVm84HcfyQ9ACN8J";
        return;
    L8:
        throw new RuntimeException();
    L9:
        r0 = false;
        goto L5
    }

    public final void A03(RewardData r2) {
        this.A02.A0E(r2);
    }

    public final void A04(RewardedAdListener r2) {
        this.A01.A0G(r2);
    }

    public final void A05(EnumSet<CacheFlag> r6, String r7) {
        String r4 = A00(65, 30, 1);
        String r3 = A00(16, 8, 113);
        AbstractC3399Jp.A05(A00(129, 8, 2), r4, r3);
        if (r7 != null) goto L7;
        this.A03.A0E().A2p();
    L5:
        this.A02.A0D(this.A00, r6, r7);
        this.A03.A0E().A2n();
        return;
    L7:
        this.A03.A0E().A2o();
        goto L5
    }

    @Override // com.facebook.ads.internal.api.InterstitialAdApi, com.facebook.ads.FullScreenAd
    public final /* bridge */ /* synthetic */ com.facebook.ads.Ad.LoadConfigBuilder buildLoadAdConfig() {
        return buildLoadAdConfig();
    }

    @Override // com.facebook.ads.internal.api.InterstitialAdApi, com.facebook.ads.FullScreenAd
    public final InterstitialAd.InterstitialAdLoadConfigBuilder buildLoadAdConfig() {
        return new C30625f(this);
    }

    @Override // com.facebook.ads.internal.api.InterstitialAdApi, com.facebook.ads.FullScreenAd
    public final /* bridge */ /* synthetic */ FullScreenAd.ShowConfigBuilder buildShowAdConfig() {
        return buildShowAdConfig();
    }

    @Override // com.facebook.ads.internal.api.InterstitialAdApi, com.facebook.ads.FullScreenAd
    public final InterstitialAd.InterstitialAdShowConfigBuilder buildShowAdConfig() {
        return new C30635g();
    }

    @Override // com.facebook.ads.Ad
    public final void destroy() {
        String r4 = A00(40, 25, 28);
        String r3 = A00(0, 8, 49);
        AbstractC3399Jp.A05(A00(122, 7, 20), r4, r3);
        if (C3369Ih.A1s(this.A03) == false) goto L5;
        return;
    L5:
        this.A02.A08();
        this.A03.A0E().A2t();
    }

    public final void finalize() {
        this.A02.A07();
    }

    @Override // com.facebook.ads.Ad
    public final String getPlacementId() {
        return this.A01.A0A();
    }

    @Override // com.facebook.ads.Ad
    public final boolean isAdInvalidated() {
        boolean r1 = this.A02.A0F();
        this.A03.A0E().A4s(r1);
        return r1;
    }

    @Override // com.facebook.ads.internal.api.InterstitialAdApi
    public final boolean isAdLoaded() {
        return this.A02.A0G();
    }

    @Override // com.facebook.ads.Ad
    public final void loadAd() {
        A05(CacheFlag.ALL, null);
    }

    @Override // com.facebook.ads.internal.api.InterstitialAdApi
    public final void loadAd(InterstitialAd.InterstitialLoadAdConfig r1) {
        ((C30625f) r1).A00();
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable r7) {
        if (this.A01.A02() == null) goto L6;
        this.A01.A02().onError(this.A00, new AdError(AdError.INTERNAL_ERROR_CODE, A00(24, 16, 8) + LW.A03(this.A03, r7)));
        return;
    }

    @Override // com.facebook.ads.internal.api.InterstitialAdApi, com.facebook.ads.Ad
    @Deprecated
    public final void setExtraHints(ExtraHints r3) {
        this.A01.A0I(r3.getHints());
        this.A01.A0J(r3.getMediationData());
    }

    @Override // com.facebook.ads.internal.api.InterstitialAdApi, com.facebook.ads.FullScreenAd
    public final boolean show() {
        String r4 = A00(95, 27, 39);
        String r3 = A00(8, 8, 7);
        AbstractC3399Jp.A05(A00(137, 4, 64), r4, r3);
        this.A03.A0E().A2y();
        boolean r1 = this.A02.A0H(this.A00, new C30635g());
        this.A03.A0E().A2x(r1);
        return r1;
    }

    @Override // com.facebook.ads.internal.api.InterstitialAdApi
    public final boolean show(InterstitialAd.InterstitialShowAdConfig r3) {
        this.A03.A0E().A2y();
        boolean r1 = this.A02.A0H(this.A00, r3);
        this.A03.A0E().A2x(r1);
        return r1;
    }
}
