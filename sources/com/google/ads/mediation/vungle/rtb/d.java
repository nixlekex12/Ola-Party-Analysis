package com.google.ads.mediation.vungle.rtb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ui.view.MediaView;
import com.vungle.ads.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d extends UnifiedNativeAdMapper implements u0 {
    private final MediationNativeAdConfiguration a;
    private final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> b;
    private MediationNativeAdCallback c;
    private NativeAd d;
    private MediaView f;
    private String g;
    private final com.google.ads.mediation.vungle.b h;

    class a implements com.google.ads.mediation.vungle.c.a {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ d e;

        a(d r1, Context r2, String r3, int r4, String r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a() {
            d r0 = this.e;
            d.f(r0, d.d(r0).d(this.a, this.b));
            d.c(this.e).setAdOptionsPosition(this.c);
            d.c(this.e).setAdListener(this.e);
            d.e(this.e, new MediaView(this.a));
            if (TextUtils.isEmpty(this.d) == true) goto L5;
            d.c(this.e).getAdConfig().setWatermark(this.d);
        L5:
            d.c(this.e).load(d.b(this.e));
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b(AdError r2) {
            d.a(this.e).onFailure(r2);
        }
    }

    private static class b extends com.google.android.gms.ads.formats.NativeAd.Image {
        private Uri a;

        public b(Uri r1) {
            this.a = r1;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Drawable getDrawable() {
            return null;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public double getScale() {
            return 1.0d;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public Uri getUri() {
            return this.a;
        }
    }

    public d(@NonNull MediationNativeAdConfiguration r1, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> r2, com.google.ads.mediation.vungle.b r3) {
        this.a = r1;
        this.b = r2;
        this.h = r3;
    }

    static /* bridge */ /* synthetic */ MediationAdLoadCallback a(d r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ String b(d r0) {
        return r0.g;
    }

    static /* bridge */ /* synthetic */ NativeAd c(d r0) {
        return r0.d;
    }

    static /* bridge */ /* synthetic */ com.google.ads.mediation.vungle.b d(d r0) {
        return r0.h;
    }

    static /* bridge */ /* synthetic */ void e(d r0, MediaView r1) {
        r0.f = r1;
    }

    static /* bridge */ /* synthetic */ void f(d r0, NativeAd r1) {
        r0.d = r1;
    }

    private void g() {
        setHeadline(this.d.getAdTitle());
        setBody(this.d.getAdBodyText());
        setCallToAction(this.d.getAdCallToActionText());
        Double r0 = this.d.getAdStarRating();
        if (r0 == null) goto L5;
        setStarRating(r0);
    L5:
        setAdvertiser(this.d.getAdSponsoredText());
        setMediaView(this.f);
        String r1 = this.d.getAppIcon();
        if (TextUtils.isEmpty(r1) == true) goto L11;
        if (r1.startsWith("file://") == false) goto L11;
        setIcon(new b(Uri.parse(r1)));
    L11:
        if (TextUtils.isEmpty(this.g) == false) goto L13;
        setOverrideImpressionRecording(true);
    L13:
        setOverrideClickHandling(true);
    }

    public void h() {
        Bundle r0 = this.a.getServerParameters();
        NativeAdOptions r1 = this.a.getNativeAdOptions();
        Context r2 = this.a.getContext();
        String r9 = r0.getString(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        if (TextUtils.isEmpty(r9) == false) goto L6;
        AdError r3 = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or invalid app ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        this.b.onFailure(r3);
        return;
    L6:
        String r6 = r0.getString("placementID");
        if (TextUtils.isEmpty(r6) == false) goto L10;
        AdError r4 = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or Invalid placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
        this.b.onFailure(r4);
        return;
    L10:
        this.g = this.a.getBidResponse();
        int r5 = r1.getAdChoicesPlacement();
        if (r5 == 0) goto L17;
        if (r5 == 2) goto L16;
        if (r5 == 3) goto L15;
        int r7 = 1;
    L18:
        String r8 = this.a.getWatermark();
        com.google.ads.mediation.vungle.c.a().b(r9, r2, new a(this, r2, r6, r7, r8));
        return;
    L15:
        r7 = 2;
        goto L18
    L16:
        r7 = 3;
        goto L18
    L17:
        r7 = 0;
        goto L18
    }

    @Override // com.vungle.ads.u0, com.vungle.ads.r
    public void onAdClicked(@NonNull BaseAd r1) {
        MediationNativeAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.reportAdClicked();
        this.c.onAdOpened();
        return;
    }

    @Override // com.vungle.ads.u0, com.vungle.ads.r
    public void onAdEnd(@NonNull BaseAd r1) {
    }

    @Override // com.vungle.ads.u0, com.vungle.ads.r
    public void onAdFailedToLoad(@NonNull BaseAd r1, @NonNull VungleError r2) {
        AdError r3 = VungleMediationAdapter.getAdError(r2);
        this.b.onFailure(r3);
    }

    @Override // com.vungle.ads.u0, com.vungle.ads.r
    public void onAdFailedToPlay(@NonNull BaseAd r1, @NonNull VungleError r2) {
        AdError r3 = VungleMediationAdapter.getAdError(r2);
        Log.w(VungleMediationAdapter.TAG, r3.toString());
    }

    @Override // com.vungle.ads.u0, com.vungle.ads.r
    public void onAdImpression(@NonNull BaseAd r1) {
        MediationNativeAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.reportAdImpression();
        return;
    }

    @Override // com.vungle.ads.u0, com.vungle.ads.r
    public void onAdLeftApplication(@NonNull BaseAd r1) {
        MediationNativeAdCallback r2 = this.c;
        if (r2 == null) goto L6;
        r2.onAdLeftApplication();
        return;
    }

    @Override // com.vungle.ads.u0, com.vungle.ads.r
    public void onAdLoaded(@NonNull BaseAd r1) {
        g();
        this.c = this.b.onSuccess(this);
    }

    @Override // com.vungle.ads.u0, com.vungle.ads.r
    public void onAdStart(@NonNull BaseAd r1) {
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void trackViews(@NonNull View r6, @NonNull Map<String, View> r7, @NonNull Map<String, View> r8) {
        super.trackViews(r6, r7, r8);
        if ((r6 instanceof ViewGroup) == true) goto L5;
        return;
    L5:
        ViewGroup r9 = (ViewGroup) r6;
        NativeAd r10 = this.d;
        if (r10 != null) goto L8;
        return;
    L8:
        if (r10.canPlayAd().booleanValue() == false) goto L30;
        View r11 = r9.getChildAt(r9.getChildCount() - 1);
        if ((r11 instanceof FrameLayout) == true) goto L13;
        return;
    L13:
        ArrayList r12 = new ArrayList();
        Iterator<Map.Entry<String, View>> r13 = r7.entrySet().iterator();
        ImageView r0 = null;
        View r1 = null;
    L15:
        if (r13.hasNext() == false) goto L20;
        Map.Entry<String, View> r2 = r13.next();
        r12.add(r2.getValue());
        if (r2.getKey().equals("3003") == false) goto L15;
        r1 = r2.getValue();
        goto L15
    L20:
        if ((r1 instanceof ImageView) == false) goto L22;
        r0 = (ImageView) r1;
    L22:
        this.d.registerViewForInteraction((FrameLayout) r11, this.f, r0, r12);
        return;
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void untrackView(@NonNull View r1) {
        super.untrackView(r1);
        NativeAd r2 = this.d;
        if (r2 != null) goto L5;
        return;
    L5:
        r2.unregisterView();
    }
}
