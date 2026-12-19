package com.google.ads.mediation.vungle.rtb;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleError;
import com.vungle.ads.w0;
import com.vungle.ads.y0;

/* JADX INFO: loaded from: classes2.dex */
public class e implements MediationRewardedAd, y0 {

    @NonNull
    private final MediationRewardedAdConfiguration a;

    @NonNull
    private final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> b;

    @Nullable
    private MediationRewardedAdCallback c;
    private w0 d;
    private final com.google.ads.mediation.vungle.b f;

    class a implements com.google.ads.mediation.vungle.c.a {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ AdConfig c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ e f;

        a(e r1, Context r2, String r3, AdConfig r4, String r5, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a() {
            e r0 = this.f;
            e.d(r0, e.c(r0).e(this.a, this.b, this.c));
            e.b(this.f).setAdListener(this.f);
            if (TextUtils.isEmpty(this.d) == true) goto L5;
            e.b(this.f).setUserId(this.d);
        L5:
            e.b(this.f).load(this.e);
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b(AdError r3) {
            Log.w(VungleMediationAdapter.TAG, r3.toString());
            e.a(this.f).onFailure(r3);
        }
    }

    public e(@NonNull MediationRewardedAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r2, com.google.ads.mediation.vungle.b r3) {
        this.a = r1;
        this.b = r2;
        this.f = r3;
    }

    static /* bridge */ /* synthetic */ MediationAdLoadCallback a(e r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ w0 b(e r0) {
        return r0.d;
    }

    static /* bridge */ /* synthetic */ com.google.ads.mediation.vungle.b c(e r0) {
        return r0.f;
    }

    static /* bridge */ /* synthetic */ void d(e r0, w0 r1) {
        r0.d = r1;
    }

    public void e() {
        Bundle r0 = this.a.getMediationExtras();
        Bundle r1 = this.a.getServerParameters();
        String r8 = r0.getString("userId");
        String r2 = r1.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        if (TextUtils.isEmpty(r2) == false) goto L6;
        AdError r3 = new AdError(101, "Failed to load bidding rewarded ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r3.toString());
        this.b.onFailure(r3);
        return;
    L6:
        String r6 = r1.getString("placementID");
        if (TextUtils.isEmpty(r6) == false) goto L10;
        AdError r4 = new AdError(101, "Failed to load bidding rewarded ad from Liftoff Monetize. Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r4.toString());
        this.b.onFailure(r4);
        return;
    L10:
        String r9 = this.a.getBidResponse();
        AdConfig r7 = this.f.a();
        if (r0.containsKey("adOrientation") == false) goto L13;
        r7.setAdOrientation(r0.getInt("adOrientation", 2));
    L13:
        String r5 = this.a.getWatermark();
        if (TextUtils.isEmpty(r5) == true) goto L16;
        r7.setWatermark(r5);
    L16:
        Context r10 = this.a.getContext();
        com.google.ads.mediation.vungle.c.a().b(r2, r10, new a(this, r10, r6, r7, r8, r9));
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdClicked(@NonNull BaseAd r1) {
        MediationRewardedAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.reportAdClicked();
        return;
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdEnd(@NonNull BaseAd r1) {
        MediationRewardedAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.onAdClosed();
        return;
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdFailedToLoad(@NonNull BaseAd r2, @NonNull VungleError r3) {
        AdError r4 = VungleMediationAdapter.getAdError(r3);
        Log.w(VungleMediationAdapter.TAG, r4.toString());
        this.b.onFailure(r4);
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdFailedToPlay(@NonNull BaseAd r2, @NonNull VungleError r3) {
        AdError r4 = VungleMediationAdapter.getAdError(r3);
        Log.w(VungleMediationAdapter.TAG, r4.toString());
        MediationRewardedAdCallback r5 = this.c;
        if (r5 == null) goto L6;
        r5.onAdFailedToShow(r4);
        return;
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdImpression(@NonNull BaseAd r1) {
        MediationRewardedAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.onVideoStart();
        this.c.reportAdImpression();
        return;
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdLeftApplication(@NonNull BaseAd r1) {
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdLoaded(@NonNull BaseAd r1) {
        this.c = this.b.onSuccess(this);
    }

    @Override // com.vungle.ads.y0
    public void onAdRewarded(@NonNull BaseAd r4) {
        MediationRewardedAdCallback r5 = this.c;
        if (r5 == null) goto L6;
        r5.onVideoComplete();
        this.c.onUserEarnedReward(new VungleMediationAdapter.c("vungle", 1));
        return;
    }

    @Override // com.vungle.ads.y0, com.vungle.ads.d0, com.vungle.ads.r
    public void onAdStart(@NonNull BaseAd r1) {
        MediationRewardedAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.onAdOpened();
        return;
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(@NonNull Context r4) {
        w0 r0 = this.d;
        if (r0 == null) goto L6;
        r0.play(r4);
        return;
    L6:
        if (this.c == null) goto L10;
        AdError r5 = new AdError(107, "Failed to show bidding rewardedad from Liftoff Monetize.", "com.google.ads.mediation.vungle");
        Log.w(VungleMediationAdapter.TAG, r5.toString());
        this.c.onAdFailedToShow(r5);
        return;
    }
}
