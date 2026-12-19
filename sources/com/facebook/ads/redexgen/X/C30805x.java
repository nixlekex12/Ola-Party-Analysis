package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.AdError;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.FullScreenAd;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.facebook.ads.internal.api.RewardedVideoAdApi;
import com.facebook.ads.internal.context.Repairable;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5x, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30805x implements RewardedVideoAdApi, Repairable {
    public static byte[] A04;
    public static String[] A05;
    public final com.facebook.ads.Ad A00;
    public final C2F A01;
    public final FE A02;
    public final C3780Yn A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 4);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{118, 114, 114, -92, -89, 114, 118, 117, -92, -89, -94, -42, -93, -42, -47, -46, -123, -127, -121, -124, -78, -126, 126, -123, 76, 77, 73, 122, 76, 123, 73, 78, 82, 119, 125, 110, 123, 119, 106, 117, 41, 110, 123, 123, 120, 123, 55, 19, -51, -32, -14, -36, -19, -33, -32, -33, -101, -15, -28, -33, -32, -22, -101, -36, -33, -101, -33, -32, -18, -17, -19, -22, -12, -32, -33, -81, -62, -44, -66, -49, -63, -62, -63, 125, -45, -58, -63, -62, -52, 125, -66, -63, 125, -55, -52, -66, -63, 125, -49, -62, -50, -46, -62, -48, -47, -62, -63, -63, -44, -26, -48, -31, -45, -44, -45, -113, -27, -40, -45, -44, -34, -113, -48, -45, -113, -30, -41, -34, -26, -113, -46, -48, -37, -37, -44, -45, -86, -85, -71, -70, -72, -75, -65, -84, -81, -95, -92, -127, -92, -43, -54, -47, -39};
    }

    static {
        A05 = new String[]{"q8F3UYcndC8Ej6EzPObAfC2CDIoe743", "WHSSbjkejcnDJnmz9i28DmVQ7s5doV", "7Ae3C11G9ZnRQnjC1YEsbkjNlyvjMOhJ", "xIErM25UzhDXOZX5lXVK71ghnZu2uIsx", "TpWxEHvEZyAqJcOvGEooXr2tQ3t7MLKT", "CpjtrdZmrEbCE1OZgZlStH8uGVShpb", "AnU5GMoet7ZaRK4jG6aRRqRoHnPXG1EV", "P"};
        A01();
    }

    public C30805x(Context r5, String r6, com.facebook.ads.Ad r7) {
        this.A00 = r7;
        String r3 = UUID.randomUUID().toString();
        C3780Yn r2 = C30595c.A07(r5, r3);
        this.A03 = r2;
        C0S r1 = r2.A0E();
        String adId = AdPlacementType.REWARDED_VIDEO.toString();
        r1.A2s(adId, r6);
        C2F r4 = new C2F(r2, r6, r7, new C3851aZ());
        this.A01 = r4;
        r2.A0L(this);
        this.A02 = new FE(r4, r3);
    }

    public final C30815y A02() {
        return new C30815y(this);
    }

    public final C30825z A03() {
        return new C30825z();
    }

    public final void A04() {
        if (C3369Ih.A1s(this.A03) == false) goto L5;
        return;
    L5:
        this.A02.A08();
        this.A03.A0E().A2t();
    }

    public final void A05(RewardData r2) {
        this.A02.A0E(r2);
    }

    public final void A06(RewardedVideoAdListener r3) {
        this.A01.A04 = r3;
        C0S r1 = this.A03.A0E();
        if (r3 == null) goto L7;
        boolean r0 = true;
    L5:
        r1.A2l(r0);
        return;
    L7:
        r0 = false;
        goto L5
    }

    public final void A07(String r5, AdExperienceType r6, boolean r7) {
        if (r5 != null) goto L6;
        this.A03.A0E().A2p();
    L4:
        this.A02.A0D(this.A00, r5, r6, r7);
        this.A03.A0E().A2n();
        return;
    L6:
        C3780Yn r3 = this.A03;
        if (A05[1].length() != 30) goto L9;
        A05[1] = "VbNMcinO8suVZXvBDeNnaTURWjAwCx";
        r3.A0E().A2o();
        goto L4
    L9:
        throw new RuntimeException();
    }

    public final boolean A08(RewardedVideoAd.RewardedVideoShowAdConfig r3) {
        this.A03.A0E().A2y();
        boolean r1 = this.A02.A0H(this.A00, r3);
        this.A03.A0E().A2x(r1);
        return r1;
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    public final /* bridge */ /* synthetic */ com.facebook.ads.Ad.LoadConfigBuilder buildLoadAdConfig() {
        return A02();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    public final /* bridge */ /* synthetic */ RewardedVideoAd.RewardedVideoAdLoadConfigBuilder buildLoadAdConfig() {
        return A02();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    public final /* bridge */ /* synthetic */ FullScreenAd.ShowConfigBuilder buildShowAdConfig() {
        return A03();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    public final /* bridge */ /* synthetic */ RewardedVideoAd.RewardedVideoAdShowConfigBuilder buildShowAdConfig() {
        return A03();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.Ad
    public final void destroy() {
        String r4 = A00(48, 27, 119);
        String r3 = A00(16, 8, 74);
        AbstractC3399Jp.A05(A00(136, 7, 66), r4, r3);
        A04();
    }

    public final void finalize() {
        this.A02.A07();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.Ad
    public final String getPlacementId() {
        return this.A01.A0D;
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final int getVideoDuration() {
        return this.A01.A00;
    }

    @Override // com.facebook.ads.Ad
    public final boolean isAdInvalidated() {
        boolean r1 = this.A02.A0F();
        this.A03.A0E().A4s(r1);
        return r1;
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final boolean isAdLoaded() {
        return this.A02.A0G();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.Ad
    public final void loadAd() {
        String r4 = A00(75, 32, 89);
        String r3 = A00(24, 8, 17);
        AbstractC3399Jp.A05(A00(143, 6, 60), r4, r3);
        A07(null, null, true);
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final void loadAd(RewardedVideoAd.RewardedVideoLoadAdConfig r1) {
        ((C30815y) r1).A00();
    }

    @Override // com.facebook.ads.internal.context.Repairable
    public final void repair(Throwable r7) {
        if (this.A01.A04 == null) goto L6;
        this.A01.A04.onError(this.A00, new AdError(AdError.INTERNAL_ERROR_CODE, A00(32, 16, 5) + LW.A03(this.A01.A0B, r7)));
        return;
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.Ad
    @Deprecated
    public final void setExtraHints(ExtraHints r3) {
        C2F r1 = this.A01;
        r1.A06 = r3.getHints();
        C2F r2 = this.A01;
        r2.A07 = r3.getMediationData();
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi, com.facebook.ads.FullScreenAd
    public final boolean show() {
        String r4 = A00(107, 29, 107);
        String r3 = A00(0, 8, 62);
        AbstractC3399Jp.A05(A00(149, 4, 94), r4, r3);
        return A08(new C30825z().withAppOrientation(-1).build());
    }

    @Override // com.facebook.ads.internal.api.RewardedVideoAdApi
    public final boolean show(RewardedVideoAd.RewardedVideoShowAdConfig r6) {
        String r4 = A00(107, 29, 107);
        String r3 = A00(8, 8, 108);
        AbstractC3399Jp.A05(A00(149, 4, 94), r4, r3);
        return A08(r6);
    }
}
