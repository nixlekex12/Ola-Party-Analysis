package com.google.ads.mediation.facebook.rtb;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdView;
import com.facebook.ads.ExtraHints;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.ads.mediation.facebook.g;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class a implements MediationBannerAd, AdListener {
    private final MediationBannerAdConfiguration a;
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> b;
    private AdView c;
    private FrameLayout d;
    private MediationBannerAdCallback f;
    private final g g;

    public a(MediationBannerAdConfiguration r1, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r2, g r3) {
        this.a = r1;
        this.b = r2;
        this.g = r3;
    }

    public void a() {
        String r0 = FacebookMediationAdapter.getPlacementID(this.a.getServerParameters());
        if (TextUtils.isEmpty(r0) == false) goto L6;
        AdError r1 = new AdError(101, "Failed to request ad. PlacementID is null or empty.", "com.google.ads.mediation.facebook");
        Log.e(FacebookMediationAdapter.TAG, r1.getMessage());
        this.b.onFailure(r1);
        return;
    L6:
        FacebookMediationAdapter.setMixedAudience(this.a);
        this.c = this.g.c(this.a.getContext(), r0, this.a.getBidResponse());     // Catch: Exception -> L13
        if (TextUtils.isEmpty(this.a.getWatermark()) == true) goto L11;
        this.c.setExtraHints(new ExtraHints.Builder().mediationData(this.a.getWatermark()).build());
    L11:
        Context r2 = this.a.getContext();
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(this.a.getAdSize().getWidthInPixels(r2), -2);
        this.d = new FrameLayout(r2);
        this.c.setLayoutParams(r3);
        this.d.addView(this.c);
        AdView r4 = this.c;
        r4.loadAd(r4.buildLoadAdConfig().withAdListener(this).withBid(this.a.getBidResponse()).build());
        return;
    L13:
        e = move-exception;
        AdError r5 = new AdError(111, "Failed to create banner ad: " + e.getMessage(), "com.google.ads.mediation.facebook");
        Log.e(FacebookMediationAdapter.TAG, r5.getMessage());
        this.b.onFailure(r5);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    @NonNull
    public View getView() {
        return this.d;
    }

    @Override // com.facebook.ads.AdListener
    public void onAdClicked(Ad r1) {
        MediationBannerAdCallback r2 = this.f;
        if (r2 == null) goto L6;
        r2.reportAdClicked();
        this.f.onAdOpened();
        this.f.onAdLeftApplication();
        return;
    }

    @Override // com.facebook.ads.AdListener
    public void onAdLoaded(Ad r1) {
        this.f = this.b.onSuccess(this);
    }

    @Override // com.facebook.ads.AdListener
    public void onError(Ad r2, com.facebook.ads.AdError r3) {
        AdError r4 = FacebookMediationAdapter.getAdError(r3);
        Log.w(FacebookMediationAdapter.TAG, r4.getMessage());
        this.b.onFailure(r4);
    }

    @Override // com.facebook.ads.AdListener
    public void onLoggingImpression(Ad r1) {
        MediationBannerAdCallback r2 = this.f;
        if (r2 == null) goto L6;
        r2.reportAdImpression();
        return;
    }
}
