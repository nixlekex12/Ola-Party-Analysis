package com.google.ads.mediation.pangle.renderer;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.google.ads.mediation.pangle.PangleConstants;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d extends UnifiedNativeAdMapper {
    private final MediationNativeAdConfiguration a;
    private final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> b;
    private final com.google.ads.mediation.pangle.b c;
    private final com.google.ads.mediation.pangle.e d;
    private final com.google.ads.mediation.pangle.a f;
    private final com.google.ads.mediation.pangle.c g;
    private MediationNativeAdCallback h;
    private PAGNativeAd i;

    class a implements com.google.ads.mediation.pangle.b.a {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ d c;

        /* JADX INFO: renamed from: com.google.ads.mediation.pangle.renderer.d$a$a, reason: collision with other inner class name */
        class C0347a implements PAGNativeAdLoadListener {
            final /* synthetic */ a a;

            C0347a(a r1) {
                this.a = r1;
            }

            public void a(PAGNativeAd r3) {
                d.d(this.a.c, r3);
                d r4 = this.a.c;
                d.f(r4, (MediationNativeAdCallback) d.c(r4).onSuccess(this.a.c));
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            public /* bridge */ /* synthetic */ void onAdLoaded(PAGNativeAd r1) {
                a(r1);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
            public void onError(int r2, String r3) {
                AdError r4 = PangleConstants.b(r2, r3);
                Log.w(PangleMediationAdapter.TAG, r4.toString());
                d.c(this.a.c).onFailure(r4);
            }
        }

        a(d r1, String r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a() {
            PAGNativeRequest r0 = d.a(this.c).e();
            r0.setAdString(this.a);
            com.google.ads.mediation.pangle.d.a(r0, this.a, d.b(this.c));
            d.g(this.c).h(this.b, r0, new C0347a(this));
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b(@NonNull AdError r3) {
            Log.w(PangleMediationAdapter.TAG, r3.toString());
            d.c(this.c).onFailure(r3);
        }
    }

    class b implements PAGNativeAdInteractionListener {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdClicked() {
            if (d.e(this.a) == null) goto L6;
            d.e(this.a).reportAdClicked();
            return;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdDismissed() {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
        public void onAdShowed() {
            if (d.e(this.a) == null) goto L6;
            d.e(this.a).reportAdImpression();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            d.h(this.a).showPrivacyActivity();
        }
    }

    /* JADX INFO: renamed from: com.google.ads.mediation.pangle.renderer.d$d, reason: collision with other inner class name */
    public class C0348d extends NativeAd.Image {
        private final Drawable a;
        private final Uri b;
        private final double c;
        final /* synthetic */ d d;

        private C0348d(d r1, Drawable r2, Uri r3, double r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        /* synthetic */ C0348d(d r1, Drawable r2, Uri r3, double r4, a r6) {
            this(r1, r2, r3, r4);
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        @NonNull
        public Drawable getDrawable() {
            return this.a;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public double getScale() {
            return this.c;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        @NonNull
        public Uri getUri() {
            return this.b;
        }
    }

    public d(@NonNull MediationNativeAdConfiguration r1, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> r2, @NonNull com.google.ads.mediation.pangle.b r3, @NonNull com.google.ads.mediation.pangle.e r4, @NonNull com.google.ads.mediation.pangle.a r5, @NonNull com.google.ads.mediation.pangle.c r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    static /* synthetic */ com.google.ads.mediation.pangle.a a(d r0) {
        return r0.f;
    }

    static /* synthetic */ MediationNativeAdConfiguration b(d r0) {
        return r0.a;
    }

    static /* synthetic */ MediationAdLoadCallback c(d r0) {
        return r0.b;
    }

    static /* synthetic */ void d(d r0, PAGNativeAd r1) {
        r0.i(r1);
    }

    static /* synthetic */ MediationNativeAdCallback e(d r0) {
        return r0.h;
    }

    static /* synthetic */ MediationNativeAdCallback f(d r0, MediationNativeAdCallback r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ com.google.ads.mediation.pangle.e g(d r0) {
        return r0.d;
    }

    static /* synthetic */ PAGNativeAd h(d r0) {
        return r0.i;
    }

    private void i(PAGNativeAd r9) {
        this.i = r9;
        PAGNativeAdData r10 = r9.getNativeAdData();
        setHeadline(r10.getTitle());
        setBody(r10.getDescription());
        setCallToAction(r10.getButtonText());
        if (r10.getIcon() == null) goto L5;
        setIcon(new C0348d(this, null, Uri.parse(r10.getIcon().getImageUrl()), 1.0d, null));
    L5:
        setOverrideClickHandling(true);
        setMediaView(r10.getMediaView());
        setAdChoicesContent(r10.getAdLogoView());
    }

    public void j() {
        this.g.b(this.a.taggedForChildDirectedTreatment());
        Bundle r0 = this.a.getServerParameters();
        String r1 = r0.getString("placementid");
        if (TextUtils.isEmpty(r1) == false) goto L6;
        AdError r2 = PangleConstants.a(101, "Failed to load native ad from Pangle. Missing or invalid Placement ID.");
        Log.e(PangleMediationAdapter.TAG, r2.toString());
        this.b.onFailure(r2);
        return;
    L6:
        String r3 = this.a.getBidResponse();
        Context r4 = this.a.getContext();
        String r5 = r0.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        this.c.b(r4, r5, new a(this, r3, r1));
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void trackViews(@NonNull View r7, @NonNull Map<String, View> r8, @NonNull Map<String, View> r9) {
        HashMap r10 = new HashMap(r8);
        r10.remove("3011");
        r10.remove("3012");
        View r11 = (View) r10.get("3002");
        ArrayList r3 = new ArrayList();
        if (r11 == null) goto L5;
        r3.add(r11);
    L5:
        ArrayList r2 = new ArrayList(r10.values());
        this.i.registerViewForInteraction((ViewGroup) r7, r2, r3, null, new b(this));
        getAdChoicesContent().setOnClickListener(new c(this));
    }
}
