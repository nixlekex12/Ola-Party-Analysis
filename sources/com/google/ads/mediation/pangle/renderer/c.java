package com.google.ads.mediation.pangle.renderer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.google.ads.mediation.pangle.PangleConstants;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes2.dex */
public class c implements MediationInterstitialAd {
    private final MediationInterstitialAdConfiguration a;
    private final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> b;
    private final com.google.ads.mediation.pangle.b c;
    private final com.google.ads.mediation.pangle.e d;
    private final com.google.ads.mediation.pangle.a f;
    private final com.google.ads.mediation.pangle.c g;
    private MediationInterstitialAdCallback h;
    private PAGInterstitialAd i;

    class a implements com.google.ads.mediation.pangle.b.a {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ c c;

        /* JADX INFO: renamed from: com.google.ads.mediation.pangle.renderer.c$a$a, reason: collision with other inner class name */
        class C0346a implements PAGInterstitialAdLoadListener {
            final /* synthetic */ a a;

            C0346a(a r1) {
                this.a = r1;
            }

            public void a(PAGInterstitialAd r4) {
                c r0 = this.a.c;
                c.e(r0, (MediationInterstitialAdCallback) c.c(r0).onSuccess(this.a.c));
                c.f(this.a.c, r4);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            public /* bridge */ /* synthetic */ void onAdLoaded(PAGInterstitialAd r1) {
                a(r1);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
            public void onError(int r2, String r3) {
                AdError r4 = PangleConstants.b(r2, r3);
                Log.w(PangleMediationAdapter.TAG, r4.toString());
                c.c(this.a.c).onFailure(r4);
            }
        }

        a(c r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a() {
            PAGInterstitialRequest r0 = c.a(this.c).d();
            r0.setAdString(this.a);
            com.google.ads.mediation.pangle.d.a(r0, this.a, c.b(this.c));
            c.g(this.c).g(this.b, r0, new C0346a(this));
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b(@NonNull AdError r3) {
            Log.w(PangleMediationAdapter.TAG, r3.toString());
            c.c(this.c).onFailure(r3);
        }
    }

    class b implements PAGInterstitialAdInteractionListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (c.d(this.a) == null) goto L6;
            c.d(this.a).reportAdClicked();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            if (c.d(this.a) == null) goto L6;
            c.d(this.a).onAdClosed();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (c.d(this.a) == null) goto L6;
            c.d(this.a).onAdOpened();
            c.d(this.a).reportAdImpression();
            return;
        }
    }

    public c(@NonNull MediationInterstitialAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r2, @NonNull com.google.ads.mediation.pangle.b r3, com.google.ads.mediation.pangle.e r4, com.google.ads.mediation.pangle.a r5, @NonNull com.google.ads.mediation.pangle.c r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    static /* synthetic */ com.google.ads.mediation.pangle.a a(c r0) {
        return r0.f;
    }

    static /* synthetic */ MediationInterstitialAdConfiguration b(c r0) {
        return r0.a;
    }

    static /* synthetic */ MediationAdLoadCallback c(c r0) {
        return r0.b;
    }

    static /* synthetic */ MediationInterstitialAdCallback d(c r0) {
        return r0.h;
    }

    static /* synthetic */ MediationInterstitialAdCallback e(c r0, MediationInterstitialAdCallback r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ PAGInterstitialAd f(c r0, PAGInterstitialAd r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ com.google.ads.mediation.pangle.e g(c r0) {
        return r0.d;
    }

    public void h() {
        this.g.b(this.a.taggedForChildDirectedTreatment());
        Bundle r0 = this.a.getServerParameters();
        String r1 = r0.getString("placementid");
        if (TextUtils.isEmpty(r1) == false) goto L6;
        AdError r2 = PangleConstants.a(101, "Failed to load interstitial ad from Pangle. Missing or invalid Placement ID.");
        Log.e(PangleMediationAdapter.TAG, r2.toString());
        this.b.onFailure(r2);
        return;
    L6:
        String r3 = this.a.getBidResponse();
        Context r4 = this.a.getContext();
        String r5 = r0.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        this.c.b(r4, r5, new a(this, r3, r1));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(@NonNull Context r3) {
        this.i.setAdInteractionListener(new b(this));
        if ((r3 instanceof Activity) == false) goto L6;
        this.i.show((Activity) r3);
        return;
    L6:
        this.i.show(null);
    }
}
