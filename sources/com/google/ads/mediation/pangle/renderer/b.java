package com.google.ads.mediation.pangle.renderer;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.google.ads.mediation.pangle.PangleConstants;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b implements MediationBannerAd, PAGBannerAdInteractionListener {
    private final MediationBannerAdConfiguration a;
    private final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> b;
    private final com.google.ads.mediation.pangle.b c;
    private final com.google.ads.mediation.pangle.e d;
    private final com.google.ads.mediation.pangle.a f;
    private final com.google.ads.mediation.pangle.c g;
    private MediationBannerAdCallback h;

    @VisibleForTesting
    FrameLayout i;

    class a implements com.google.ads.mediation.pangle.b.a {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ b d;

        /* JADX INFO: renamed from: com.google.ads.mediation.pangle.renderer.b$a$a, reason: collision with other inner class name */
        class C0345a implements PAGBannerAdLoadListener {
            final /* synthetic */ a a;

            C0345a(a r1) {
                this.a = r1;
            }

            public void a(PAGBannerAd r3) {
                r3.setAdInteractionListener(this.a.d);
                this.a.d.i.addView(r3.getBannerView());
                b r4 = this.a.d;
                b.d(r4, (MediationBannerAdCallback) b.b(r4).onSuccess(this.a.d));
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            public /* bridge */ /* synthetic */ void onAdLoaded(PAGBannerAd r1) {
                a(r1);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
            public void onError(int r2, String r3) {
                AdError r4 = PangleConstants.b(r2, r3);
                Log.w(PangleMediationAdapter.TAG, r4.toString());
                b.b(this.a.d).onFailure(r4);
            }
        }

        a(b r1, Context r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a() {
            AdSize r0 = MediationUtils.findClosestSize(this.a, b.a(this.d).getAdSize(), b.f());
            if (r0 != null) goto L6;
            AdError r1 = PangleConstants.a(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "Failed to request banner ad from Pangle. Invalid banner size.");
            Log.w(PangleMediationAdapter.TAG, r1.toString());
            b.b(this.d).onFailure(r1);
            return;
        L6:
            b r2 = this.d;
            r2.i = new FrameLayout(this.a);
            PAGBannerRequest r3 = b.c(this.d).c(new PAGBannerSize(r0.getWidth(), r0.getHeight()));
            r3.setAdString(this.b);
            com.google.ads.mediation.pangle.d.a(r3, this.b, b.a(this.d));
            b.e(this.d).f(this.c, r3, new C0345a(this));
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b(@NonNull AdError r3) {
            Log.w(PangleMediationAdapter.TAG, r3.toString());
            b.b(this.d).onFailure(r3);
        }
    }

    public b(@NonNull MediationBannerAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r2, @NonNull com.google.ads.mediation.pangle.b r3, @NonNull com.google.ads.mediation.pangle.e r4, @NonNull com.google.ads.mediation.pangle.a r5, @NonNull com.google.ads.mediation.pangle.c r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    static /* synthetic */ MediationBannerAdConfiguration a(b r0) {
        return r0.a;
    }

    static /* synthetic */ MediationAdLoadCallback b(b r0) {
        return r0.b;
    }

    static /* synthetic */ com.google.ads.mediation.pangle.a c(b r0) {
        return r0.f;
    }

    static /* synthetic */ MediationBannerAdCallback d(b r0, MediationBannerAdCallback r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ com.google.ads.mediation.pangle.e e(b r0) {
        return r0.d;
    }

    @VisibleForTesting
    static List<AdSize> f() {
        ArrayList r0 = new ArrayList(3);
        r0.add(new AdSize(320, 50));
        r0.add(new AdSize(300, 250));
        r0.add(new AdSize(728, 90));
        return r0;
    }

    public void g() {
        this.g.b(this.a.taggedForChildDirectedTreatment());
        Bundle r0 = this.a.getServerParameters();
        String r1 = r0.getString("placementid");
        if (TextUtils.isEmpty(r1) == false) goto L6;
        AdError r2 = PangleConstants.a(101, "Failed to load banner ad from Pangle. Missing or invalid Placement ID.");
        Log.e(PangleMediationAdapter.TAG, r2.toString());
        this.b.onFailure(r2);
        return;
    L6:
        String r3 = this.a.getBidResponse();
        Context r4 = this.a.getContext();
        String r5 = r0.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        this.c.b(r4, r5, new a(this, r4, r3, r1));
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAd
    @NonNull
    public View getView() {
        return this.i;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        MediationBannerAdCallback r0 = this.h;
        if (r0 == null) goto L6;
        r0.reportAdClicked();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        MediationBannerAdCallback r0 = this.h;
        if (r0 == null) goto L6;
        r0.reportAdImpression();
        return;
    }
}
