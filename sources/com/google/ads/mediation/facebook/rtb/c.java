package com.google.ads.mediation.facebook.rtb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.MediaView;
import com.facebook.ads.MediaViewListener;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.ads.mediation.facebook.g;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c extends UnifiedNativeAdMapper {
    private final MediationNativeAdConfiguration a;
    private final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> b;
    private NativeAdBase c;
    private MediationNativeAdCallback d;
    private MediaView f;
    private final g g;

    class a implements MediaViewListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.facebook.ads.MediaViewListener
        public void onComplete(MediaView r1) {
            if (c.b(this.a) == null) goto L6;
            c.b(this.a).onVideoComplete();
            return;
        }

        @Override // com.facebook.ads.MediaViewListener
        public void onEnterFullscreen(MediaView r1) {
        }

        @Override // com.facebook.ads.MediaViewListener
        public void onExitFullscreen(MediaView r1) {
        }

        @Override // com.facebook.ads.MediaViewListener
        public void onFullscreenBackground(MediaView r1) {
        }

        @Override // com.facebook.ads.MediaViewListener
        public void onFullscreenForeground(MediaView r1) {
        }

        @Override // com.facebook.ads.MediaViewListener
        public void onPause(MediaView r1) {
        }

        @Override // com.facebook.ads.MediaViewListener
        public void onPlay(MediaView r1) {
        }

        @Override // com.facebook.ads.MediaViewListener
        public void onVolumeChange(MediaView r1, float r2) {
        }
    }

    private class b extends NativeAd.Image {
        private Drawable a;
        private Uri b;
        final /* synthetic */ c c;

        public b(c r1) {
            this.c = r1;
        }

        public b(c r1, Drawable r2) {
            this.c = r1;
            this.a = r2;
        }

        public b(c r1, Uri r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        @Nullable
        public Drawable getDrawable() {
            return this.a;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        public double getScale() {
            return 1.0d;
        }

        @Override // com.google.android.gms.ads.formats.NativeAd.Image
        @NonNull
        public Uri getUri() {
            return this.b;
        }
    }

    /* JADX INFO: renamed from: com.google.ads.mediation.facebook.rtb.c$c, reason: collision with other inner class name */
    private interface InterfaceC0342c {
        void a(AdError r1);

        void b();
    }

    private class d implements AdListener, NativeAdListener {
        private final WeakReference<Context> a;
        private final NativeAdBase b;
        final /* synthetic */ c c;

        class a implements InterfaceC0342c {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.google.ads.mediation.facebook.rtb.c.InterfaceC0342c
            public void a(AdError r3) {
                Log.w(FacebookMediationAdapter.TAG, r3.getMessage());
                c.a(this.a.c).onFailure(r3);
            }

            @Override // com.google.ads.mediation.facebook.rtb.c.InterfaceC0342c
            public void b() {
                c r0 = this.a.c;
                c.c(r0, (MediationNativeAdCallback) c.a(r0).onSuccess(this.a.c));
            }
        }

        d(c r1, Context r2, NativeAdBase r3) {
            this.c = r1;
            this.b = r3;
            this.a = new WeakReference(r2);
        }

        @Override // com.facebook.ads.AdListener
        public void onAdClicked(Ad r1) {
            c.b(this.c).reportAdClicked();
            c.b(this.c).onAdOpened();
            c.b(this.c).onAdLeftApplication();
        }

        @Override // com.facebook.ads.AdListener
        public void onAdLoaded(Ad r4) {
            if (r4 == this.b) goto L6;
            AdError r5 = new AdError(106, "Ad Loaded is not a Native Ad.", "com.google.ads.mediation.facebook");
            Log.e(FacebookMediationAdapter.TAG, r5.getMessage());
            c.a(this.c).onFailure(r5);
            return;
        L6:
            Context r6 = this.a.get();
            if (r6 != null) goto L10;
            AdError r7 = new AdError(107, "Context is null.", "com.google.ads.mediation.facebook");
            Log.e(FacebookMediationAdapter.TAG, r7.getMessage());
            c.a(this.c).onFailure(r7);
            return;
        L10:
            this.c.e(r6, new a(this));
        }

        @Override // com.facebook.ads.AdListener
        public void onError(Ad r2, com.facebook.ads.AdError r3) {
            AdError r4 = FacebookMediationAdapter.getAdError(r3);
            Log.w(FacebookMediationAdapter.TAG, r4.getMessage());
            c.a(this.c).onFailure(r4);
        }

        @Override // com.facebook.ads.AdListener
        public void onLoggingImpression(Ad r1) {
        }

        @Override // com.facebook.ads.NativeAdListener
        public void onMediaDownloaded(Ad r1) {
        }
    }

    public c(@NonNull MediationNativeAdConfiguration r1, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> r2, g r3) {
        this.b = r2;
        this.a = r1;
        this.g = r3;
    }

    static /* bridge */ /* synthetic */ MediationAdLoadCallback a(c r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ MediationNativeAdCallback b(c r0) {
        return r0.d;
    }

    static /* bridge */ /* synthetic */ void c(c r0, MediationNativeAdCallback r1) {
        r0.d = r1;
    }

    private boolean d(NativeAdBase r5) {
        if (r5.getAdHeadline() != null) goto L5;
    L11:
        boolean r0 = false;
    L13:
        if ((r5 instanceof NativeBannerAd) == false) goto L15;
        return r0;
    L15:
        if (r0 == true) goto L17;
    L21:
        return false;
    L17:
        if (r5.getAdCoverImage() == null) goto L21;
        if (this.f == null) goto L21;
        return true;
    L5:
        if (r5.getAdBodyText() == null) goto L11;
        if (r5.getAdIcon() == null) goto L11;
        if (r5.getAdCallToAction() == null) goto L11;
        r0 = true;
        goto L13
    }

    public void e(@NonNull Context r4, @NonNull InterfaceC0342c r5) {
        if (d(this.c) == true) goto L6;
        AdError r6 = new AdError(108, "Ad from Meta Audience Network doesn't have all required assets.", "com.google.ads.mediation.facebook");
        Log.w(FacebookMediationAdapter.TAG, r6.getMessage());
        r5.a(r6);
        return;
    L6:
        setHeadline(this.c.getAdHeadline());
        if (this.c.getAdCoverImage() == null) goto L9;
        ArrayList r0 = new ArrayList();
        r0.add(new b(this, Uri.parse(this.c.getAdCoverImage().getUrl())));
        setImages(r0);
    L9:
        setBody(this.c.getAdBodyText());
        if (this.c.getPreloadedIconViewDrawable() == null) goto L12;
        setIcon(new b(this, this.c.getPreloadedIconViewDrawable()));
    L17:
        setCallToAction(this.c.getAdCallToAction());
        setAdvertiser(this.c.getAdvertiserName());
        this.f.setListener(new a(this));
        setHasVideoContent(true);
        setMediaView(this.f);
        Bundle r1 = new Bundle();
        r1.putCharSequence("id", this.c.getId());
        r1.putCharSequence("social_context", this.c.getAdSocialContext());
        setExtras(r1);
        setAdChoicesContent(new AdOptionsView(r4, this.c, null));
        r5.b();
        return;
    L12:
        if (this.c.getAdIcon() != null) goto L14;
        b r2 = new b(this);
    L15:
        setIcon(r2);
        goto L17
    L14:
        r2 = new b(this, Uri.parse(this.c.getAdIcon().getUrl()));
        goto L15
    }

    public void f() {
        String r0 = FacebookMediationAdapter.getPlacementID(this.a.getServerParameters());
        if (TextUtils.isEmpty(r0) == false) goto L6;
        AdError r1 = new AdError(101, "Failed to request ad. PlacementID is null or empty.", "com.google.ads.mediation.facebook");
        Log.e(FacebookMediationAdapter.TAG, r1.getMessage());
        this.b.onFailure(r1);
        return;
    L6:
        FacebookMediationAdapter.setMixedAudience(this.a);
        this.f = this.g.b(this.a.getContext());
        this.c = NativeAdBase.fromBidPayload(this.a.getContext(), r0, this.a.getBidResponse());     // Catch: Exception -> L13
        if (TextUtils.isEmpty(this.a.getWatermark()) == true) goto L11;
        this.c.setExtraHints(new ExtraHints.Builder().mediationData(this.a.getWatermark()).build());
    L11:
        NativeAdBase r2 = this.c;
        r2.loadAd(r2.buildLoadAdConfig().withAdListener(new d(this, this.a.getContext(), this.c)).withBid(this.a.getBidResponse()).withMediaCacheFlag(NativeAdBase.MediaCacheFlag.ALL).withPreloadedIconView(-1, -1).build());
        return;
    L13:
        e = move-exception;
        AdError r3 = new AdError(109, "Failed to create native ad from bid payload: " + e.getMessage(), "com.google.ads.mediation.facebook");
        Log.w(FacebookMediationAdapter.TAG, r3.getMessage());
        this.b.onFailure(r3);
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void trackViews(@NonNull View r4, @NonNull Map<String, View> r5, @NonNull Map<String, View> r6) {
        setOverrideClickHandling(true);
        ArrayList r0 = new ArrayList(r5.values());
        View r7 = r5.get("3003");
        NativeAdBase r1 = this.c;
        if ((r1 instanceof NativeBannerAd) == false) goto L13;
        if (r7 != null) goto L8;
        Log.w(FacebookMediationAdapter.TAG, "Missing or invalid native ad icon asset. Meta Audience Network impression recording might be impacted for this ad.");
        return;
    L8:
        if ((r7 instanceof ImageView) == true) goto L11;
        Log.w(FacebookMediationAdapter.TAG, String.format("Native ad icon asset is rendered with an incompatible class type. Meta Audience Network impression recording might be impacted for this ad. Expected: ImageView, actual: %s.", new Object[]{r7.getClass()}));
        return;
    L11:
        ((NativeBannerAd) r1).registerViewForInteraction(r4, (ImageView) r7, r0);
        return;
    L13:
        if ((r1 instanceof com.facebook.ads.NativeAd) == false) goto L18;
        com.facebook.ads.NativeAd r2 = (com.facebook.ads.NativeAd) r1;
        if ((r7 instanceof ImageView) == false) goto L17;
        r2.registerViewForInteraction(r4, this.f, (ImageView) r7, r0);
        return;
    L17:
        Log.w(FacebookMediationAdapter.TAG, "Native icon asset is not of type ImageView. Calling registerViewForInteraction() without a reference to the icon view.");
        r2.registerViewForInteraction(r4, this.f, r0);
        return;
    L18:
        Log.w(FacebookMediationAdapter.TAG, "Native ad type is not of type NativeAd or NativeBannerAd. It is not currently supported by the Meta Audience Network Adapter. Meta Audience Network impression recording might be impacted for this ad.");
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    public void untrackView(@NonNull View r2) {
        NativeAdBase r0 = this.c;
        if (r0 == null) goto L5;
        r0.unregisterView();
    L5:
        super.untrackView(r2);
    }
}
