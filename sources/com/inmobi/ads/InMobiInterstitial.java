package com.inmobi.ads;

import android.content.Context;
import android.os.Build;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.inmobi.ads.controllers.d;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.media.g2;
import com.inmobi.media.i6;
import com.inmobi.media.j6;
import com.inmobi.media.k6;
import com.inmobi.media.kb;
import com.inmobi.media.l6;
import com.inmobi.media.p7;
import com.inmobi.media.vc;
import com.inmobi.media.w3;
import com.inmobi.media.w5;
import com.inmobi.media.wc;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiInterstitial {

    @NotNull
    public static final a Companion = null;
    public Context a;
    public boolean b;

    @NotNull
    public final WeakReference<Context> c;

    @NotNull
    public final kb d;

    @NotNull
    public final b e;

    @NotNull
    public final PreloadManager f;
    public d mAdManager;
    public i6 mPubListener;

    public static final class a {
        public a() {
        }
    }

    @Metadata
    public static final class b extends l6 {
        public b(@NotNull InMobiInterstitial r2) {
            Intrinsics.checkNotNullParameter(r2, "interstitial");
            super(r2);
        }

        @Override // com.inmobi.media.l6, com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return 0;
        }

        @Override // com.inmobi.media.l6, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(@NotNull InMobiAdRequestStatus r3) {
            Intrinsics.checkNotNullParameter(r3, "status");
            InMobiInterstitial r0 = this.a.get();
            if (r0 == null) goto L7;
            r0.getMPubListener$media_release().onAdLoadFailed(r0, r3);
            return;
        }

        @Override // com.inmobi.media.l6, com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(@NotNull AdMetaInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "info");
            super.onAdFetchSuccessful(r4);
            InMobiInterstitial r5 = this.a.get();
            if (r5 == null) goto L11;
            r5.getMAdManager$media_release().B();     // Catch: IllegalStateException -> L6
            return;
        L6:
            e = move-exception;
            String r1 = InMobiInterstitial.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            p7.a((byte) 1, r1, e.getMessage());
            r5.getMPubListener$media_release().onAdLoadFailed(r5, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
    }

    public static final class c implements PreloadManager {

        @NotNull
        public final l6 a;
        public final /* synthetic */ InMobiInterstitial b;

        public c(InMobiInterstitial r2) {
            this.b = r2;
            this.a = new l6(r2);
        }

        @Override // com.inmobi.ads.PreloadManager
        public void load() {
            this.b.getMAdManager$media_release().B();     // Catch: IllegalStateException -> L4
            return;
        L4:
            e = move-exception;
            String r1 = InMobiInterstitial.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            p7.a((byte) 1, r1, e.getMessage());
            this.b.getMPubListener$media_release().onAdLoadFailed(this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }

        @Override // com.inmobi.ads.PreloadManager
        public void preload() {
            InMobiInterstitial.access$setMDidPubCalledLoad$p(this.b, true);
            InMobiInterstitial.access$getMPubSettings$p(this.b).e = "Preload";
            d r1 = this.b.getMAdManager$media_release();
            kb r2 = InMobiInterstitial.access$getMPubSettings$p(this.b);
            Context r0 = InMobiInterstitial.access$getMContext$p(this.b);
            if (r0 != null) goto L5;
            Intrinsics.x("mContext");
            r0 = null;
        L5:
            d.a(r1, r2, r0, false, null, 12, null);
            this.b.getMAdManager$media_release().c(this.a);
        }
    }

    static {
        Companion = new a();
    }

    public InMobiInterstitial(@NotNull Context r4, long r5, @NotNull InterstitialAdEventListener r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r7, "listener");
        kb r0 = new kb();
        this.d = r0;
        this.e = new b(this);
        this.f = new c(this);
        if (vc.q() == false) goto L6;
        Context r1 = r4.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context.applicationContext");
        this.a = r1;
        r0.a = r5;
        this.c = new WeakReference(r4);
        setMPubListener$media_release(new j6(r7));
        setMAdManager$media_release(new d());
        return;
    L6:
        Intrinsics.checkNotNullExpressionValue("InMobiInterstitial", "TAG");
        throw new SdkNotInitializedException("InMobiInterstitial");
    }

    public static final /* synthetic */ Context access$getMContext$p(InMobiInterstitial r0) {
        return r0.a;
    }

    public static final /* synthetic */ kb access$getMPubSettings$p(InMobiInterstitial r0) {
        return r0.d;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiInterstitial";
    }

    public static final /* synthetic */ void access$setMDidPubCalledLoad$p(InMobiInterstitial r0, boolean r1) {
        r0.b = r1;
    }

    public final void disableHardwareAcceleration() {
        this.d.d = true;
    }

    @NotNull
    public final d getMAdManager$media_release() {
        d r0 = this.mAdManager;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mAdManager");
        return null;
    }

    @NotNull
    public final i6 getMPubListener$media_release() {
        i6 r0 = this.mPubListener;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mPubListener");
        return null;
    }

    @NotNull
    public final PreloadManager getPreloadManager() {
        return this.f;
    }

    public final void getSignals() {
        this.d.e = "AB";
        d r0 = getMAdManager$media_release();
        kb r1 = this.d;
        Context r2 = this.a;
        if (r2 != null) goto L5;
        Intrinsics.x("mContext");
        r2 = null;
    L5:
        r0.a(r1, r2, false, "getToken");
        getMAdManager$media_release().a(this.e);
    }

    @VisibleForTesting
    public final void handledLoadFailedCallback(@NotNull InMobiAdRequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        getMPubListener$media_release().onAdLoadFailed(this, r2);
    }

    public final boolean isReady() {
        return getMAdManager$media_release().A();
    }

    @UiThread
    public final void load() {
        com.inmobi.ads.controllers.a r0 = null;
        this.b = true;     // Catch: Exception -> L12
        this.d.e = "NonAB";     // Catch: Exception -> L12
        d r4 = getMAdManager$media_release();     // Catch: Exception -> L12
        kb r5 = this.d;     // Catch: Exception -> L12
        Context r2 = this.a;     // Catch: Exception -> L12
        if (r2 != null) goto L6;
        Intrinsics.x("mContext");     // Catch: Exception -> L12
        Context r6 = null;
    L7:
        d.a(r4, r5, r6, false, null, 12, null);     // Catch: Exception -> L12
        if (Build.VERSION.SDK_INT < 29) goto L10;
        w3.b(this.c.get());     // Catch: Exception -> L12
    L10:
        loadAdUnit();     // Catch: Exception -> L12
        return;
    L6:
        r6 = r2;
    L12:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("InMobiInterstitial", "TAG");
        p7.a((byte) 1, "InMobiInterstitial", "Unable to load ad; SDK encountered an unexpected error");
        Intrinsics.checkNotNullExpressionValue("InMobiInterstitial", "TAG");
        Intrinsics.o("Load failed with unexpected error: ", e.getMessage());
        getMAdManager$media_release().a(2000);
        d r1 = getMAdManager$media_release();
        d r3 = getMAdManager$media_release();
        if (r3 == null) goto L17;
        r0 = r3.j();
    L17:
        r1.a(r0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        w5.a.a(new g2(e));
    }

    public final void load(@Nullable byte[] r10) {
        this.b = true;
        this.d.e = "AB";
        d r2 = getMAdManager$media_release();
        kb r3 = this.d;
        Context r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("mContext");
        r0 = null;
    L5:
        d.a(r2, r3, r0, false, null, 12, null);
        if (Build.VERSION.SDK_INT < 29) goto L8;
        w3.b(this.c.get());
    L8:
        getMAdManager$media_release().a(r10, this.e);
    }

    @VisibleForTesting
    public final void loadAdUnit() {
        getMAdManager$media_release().c(this.e);
    }

    public final void setContentUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "contentUrl");
        this.d.f = r2;
    }

    public final void setExtras(@Nullable Map<String, String> r2) {
        if (r2 == null) goto L4;
        wc.a(r2.get("tp"));
        wc.b(r2.get("tp-v"));
    L4:
        this.d.c = r2;
    }

    public final void setKeywords(@Nullable String r2) {
        this.d.b = r2;
    }

    public final void setListener(@NotNull InterstitialAdEventListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        setMPubListener$media_release(new j6(r2));
    }

    public final void setMAdManager$media_release(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mAdManager = r2;
    }

    public final void setMPubListener$media_release(@NotNull i6 r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mPubListener = r2;
    }

    public final void setWatermarkData(@NotNull WatermarkData r2) {
        Intrinsics.checkNotNullParameter(r2, "watermarkData");
        getMAdManager$media_release().a(r2);
    }

    @VisibleForTesting
    public final void setupAdUnit(@NotNull k6 r2) {
        Intrinsics.checkNotNullParameter(r2, "interstitialAdUnit");
        Context r0 = this.a;
        if (r0 != null) goto L5;
        Intrinsics.x("mContext");
        r0 = null;
    L5:
        r2.a(r0);
        r2.b(this.d.c);
        r2.d("activity");
        if (this.d.d == false) goto L9;
        r2.H0();
        return;
    }

    @UiThread
    public final void show() {
    L9:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("InMobiInterstitial", "TAG");
        p7.a((byte) 1, "InMobiInterstitial", "Unable to show ad; SDK encountered an unexpected error");
        Intrinsics.checkNotNullExpressionValue("InMobiInterstitial", "TAG");
        Intrinsics.o("Show failed with unexpected error: ", e.getMessage());
        w5.a.a(new g2(e));
        return;
    L4:
        if (this.b == true) goto L7;
        Intrinsics.checkNotNullExpressionValue("InMobiInterstitial", "TAG");     // Catch: Exception -> L9
        p7.a((byte) 1, "InMobiInterstitial", "load() must be called before trying to show the ad");     // Catch: Exception -> L9
        return;
    L7:
        getMAdManager$media_release().C();     // Catch: Exception -> L9
    }
}
