package com.google.ads.mediation.pangle.renderer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.google.ads.mediation.pangle.PangleConstants;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes2.dex */
public class a implements MediationAppOpenAd {
    private final MediationAppOpenAdConfiguration a;
    private final MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> b;
    private final com.google.ads.mediation.pangle.b c;
    private final com.google.ads.mediation.pangle.e d;
    private final com.google.ads.mediation.pangle.a f;
    private final com.google.ads.mediation.pangle.c g;
    private MediationAppOpenAdCallback h;
    private PAGAppOpenAd i;

    /* JADX INFO: renamed from: com.google.ads.mediation.pangle.renderer.a$a, reason: collision with other inner class name */
    class C0343a implements com.google.ads.mediation.pangle.b.a {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.google.ads.mediation.pangle.renderer.a$a$a, reason: collision with other inner class name */
        class C0344a implements PAGAppOpenAdLoadListener {
            final /* synthetic */ C0343a a;

            C0344a(C0343a r1) {
                this.a = r1;
            }

            public void a(PAGAppOpenAd r4) {
                a r0 = this.a.c;
                a.e(r0, (MediationAppOpenAdCallback) a.c(r0).onSuccess(this.a.c));
                a.f(this.a.c, r4);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            public /* bridge */ /* synthetic */ void onAdLoaded(PAGAppOpenAd r1) {
                a(r1);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
            public void onError(int r2, String r3) {
                AdError r4 = PangleConstants.b(r2, r3);
                Log.w(PangleMediationAdapter.TAG, r4.toString());
                a.c(this.a.c).onFailure(r4);
            }
        }

        C0343a(a r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a() {
            PAGAppOpenRequest r0 = a.a(this.c).b();
            r0.setAdString(this.a);
            com.google.ads.mediation.pangle.d.a(r0, this.a, a.b(this.c));
            a.g(this.c).e(this.b, r0, new C0344a(this));
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b(@NonNull AdError r3) {
            Log.w(PangleMediationAdapter.TAG, r3.toString());
            a.c(this.c).onFailure(r3);
        }
    }

    class b implements PAGAppOpenAdInteractionListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (a.d(this.a) == null) goto L6;
            a.d(this.a).reportAdClicked();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
            if (a.d(this.a) == null) goto L6;
            a.d(this.a).onAdClosed();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (a.d(this.a) == null) goto L6;
            a.d(this.a).onAdOpened();
            a.d(this.a).reportAdImpression();
            return;
        }
    }

    public a(@NonNull MediationAppOpenAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> r2, @NonNull com.google.ads.mediation.pangle.b r3, @NonNull com.google.ads.mediation.pangle.e r4, @NonNull com.google.ads.mediation.pangle.a r5, @NonNull com.google.ads.mediation.pangle.c r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    static /* synthetic */ com.google.ads.mediation.pangle.a a(a r0) {
        return r0.f;
    }

    static /* synthetic */ MediationAppOpenAdConfiguration b(a r0) {
        return r0.a;
    }

    static /* synthetic */ MediationAdLoadCallback c(a r0) {
        return r0.b;
    }

    static /* synthetic */ MediationAppOpenAdCallback d(a r0) {
        return r0.h;
    }

    static /* synthetic */ MediationAppOpenAdCallback e(a r0, MediationAppOpenAdCallback r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ PAGAppOpenAd f(a r0, PAGAppOpenAd r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ com.google.ads.mediation.pangle.e g(a r0) {
        return r0.d;
    }

    public void h() {
        this.g.b(this.a.taggedForChildDirectedTreatment());
        Bundle r0 = this.a.getServerParameters();
        String r1 = r0.getString("placementid");
        if (TextUtils.isEmpty(r1) == false) goto L6;
        AdError r2 = PangleConstants.a(101, "Failed to load app open ad from Pangle. Missing or invalid Placement ID.");
        Log.e(PangleMediationAdapter.TAG, r2.toString());
        this.b.onFailure(r2);
        return;
    L6:
        String r3 = this.a.getBidResponse();
        Context r4 = this.a.getContext();
        String r5 = r0.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        this.c.b(r4, r5, new C0343a(this, r3, r1));
    }

    @Override // com.google.android.gms.ads.mediation.MediationAppOpenAd
    public void showAd(@NonNull Context r3) {
        this.i.setAdInteractionListener(new b(this));
        if ((r3 instanceof Activity) == false) goto L6;
        this.i.show((Activity) r3);
        return;
    L6:
        this.i.show(null);
    }
}
