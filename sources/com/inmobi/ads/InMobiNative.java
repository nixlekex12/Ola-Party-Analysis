package com.inmobi.ads;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import com.inmobi.media.g2;
import com.inmobi.media.h9;
import com.inmobi.media.k8;
import com.inmobi.media.kb;
import com.inmobi.media.l5;
import com.inmobi.media.l8;
import com.inmobi.media.n8;
import com.inmobi.media.od;
import com.inmobi.media.p7;
import com.inmobi.media.q9;
import com.inmobi.media.vc;
import com.inmobi.media.w3;
import com.inmobi.media.w5;
import com.inmobi.media.wc;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class InMobiNative {

    @NotNull
    public static final Companion Companion = null;
    public static final String j = null;

    @NotNull
    public q9 a;

    @NotNull
    public NativeCallbacks b;

    @Nullable
    public k8 c;

    @Nullable
    public VideoEventListener d;

    @Nullable
    public WeakReference<View> e;
    public boolean f;

    @NotNull
    public final kb g;

    @NotNull
    public WeakReference<Context> h;

    @Nullable
    public LockScreenListener i;

    @Metadata
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface LockScreenListener {
        void onActionRequired(@Nullable InMobiNative r1);
    }

    @Metadata
    public static final class NativeCallbacks extends h9 {
        private boolean b;

        public NativeCallbacks(@NotNull InMobiNative r2) {
            Intrinsics.checkNotNullParameter(r2, "inMobiNative");
            super(r2);
            this.b = true;
        }

        @Override // com.inmobi.media.h9, com.inmobi.ads.controllers.PublisherCallbacks
        public byte getType() {
            return 0;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdClicked(@NotNull Map<Object, ? extends Object> r3) {
            Intrinsics.checkNotNullParameter(r3, "params");
            InMobiNative r4 = getNativeRef().get();
            if (r4 != null) goto L5;
            String r5 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r5, "TAG");
            p7.a((byte) 1, r5, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            k8 r0 = r4.getMPubListener();
            if (r0 == null) goto L11;
            r0.a(r4);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdDismissed() {
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            String r1 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            p7.a((byte) 1, r1, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            k8 r2 = r0.getMPubListener();
            if (r2 == null) goto L11;
            r2.b(r0);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdDisplayed(@NotNull AdMetaInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "info");
            InMobiNative r4 = getNativeRef().get();
            if (r4 != null) goto L5;
            String r5 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r5, "TAG");
            p7.a((byte) 1, r5, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            k8 r0 = r4.getMPubListener();
            if (r0 == null) goto L11;
            r0.c(r4);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchFailed(@NotNull InMobiAdRequestStatus r2) {
            Intrinsics.checkNotNullParameter(r2, "status");
            onAdLoadFailed(r2);
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdFetchSuccessful(@NotNull AdMetaInfo r3) {
            Intrinsics.checkNotNullParameter(r3, "info");
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            String r4 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r4, "TAG");
            p7.a((byte) 1, r4, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            k8 r1 = r0.getMPubListener();
            if (r1 == null) goto L11;
            r1.onAdFetchSuccessful(r0, r3);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdImpressed() {
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            String r1 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            p7.a((byte) 1, r1, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            k8 r2 = r0.getMPubListener();
            if (r2 == null) goto L11;
            r2.e(r0);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdImpression(@Nullable od r4) {
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            k8 r1 = null;
        L6:
            if (r1 != null) goto L11;
            String r2 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            p7.a((byte) 1, r2, "Lost reference to InMobiNative! callback cannot be given");
            if (r4 == null) goto L17;
            r4.c();
            return;
        L17:
            return;
        L11:
            r1.onAdImpression(r0);
            if (r4 == null) goto L18;
            r4.d();
            return;
        L18:
            return;
        L5:
            r1 = r0.getMPubListener();
            goto L6
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdLoadFailed(@NotNull InMobiAdRequestStatus r4) {
            Intrinsics.checkNotNullParameter(r4, "status");
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L6;
            String r5 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r5, "TAG");
            p7.a((byte) 1, r5, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L6:
            if (this.b == true) goto L13;
            this.b = true;
            k8 r1 = r0.getMPubListener();
            if (r1 == null) goto L14;
            r1.onAdLoadFailed(r0, r4);
            return;
        L14:
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdLoadSucceeded(@NotNull AdMetaInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "info");
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L6;
            String r5 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r5, "TAG");
            p7.a((byte) 1, r5, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L6:
            if (this.b == true) goto L13;
            this.b = true;
            k8 r1 = r0.getMPubListener();
            if (r1 == null) goto L14;
            r1.onAdLoadSucceeded(r0, r4);
            return;
        L14:
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAdWillDisplay() {
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            String r1 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            p7.a((byte) 1, r1, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            LockScreenListener r2 = InMobiNative.access$getMLockScreenListener$p(r0);
            if (r2 == null) goto L9;
            r2.onActionRequired(r0);
        L9:
            k8 r3 = r0.getMPubListener();
            if (r3 == null) goto L15;
            r3.d(r0);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onAudioStateChanged(boolean r3) {
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            String r4 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r4, "TAG");
            p7.a((byte) 1, r4, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            VideoEventListener r1 = InMobiNative.access$getMVideoEventListener$p(r0);
            if (r1 == null) goto L11;
            r1.onAudioStateChanged(r0, r3);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onRequestPayloadCreated(@NotNull byte[] r3) {
            Intrinsics.checkNotNullParameter(r3, "request");
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            String r4 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r4, "TAG");
            p7.a((byte) 1, r4, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            k8 r1 = r0.getMPubListener();
            if (r1 == null) goto L11;
            r1.onRequestPayloadCreated(r3);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus r3) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            String r4 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r4, "TAG");
            p7.a((byte) 1, r4, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            k8 r1 = r0.getMPubListener();
            if (r1 == null) goto L11;
            r1.onRequestPayloadCreationFailed(r3);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onUserLeftApplication() {
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            String r1 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            p7.a((byte) 1, r1, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            LockScreenListener r2 = InMobiNative.access$getMLockScreenListener$p(r0);
            if (r2 == null) goto L9;
            r2.onActionRequired(r0);
        L9:
            k8 r3 = r0.getMPubListener();
            if (r3 == null) goto L15;
            r3.f(r0);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onVideoCompleted() {
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            String r1 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            p7.a((byte) 1, r1, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            VideoEventListener r2 = InMobiNative.access$getMVideoEventListener$p(r0);
            if (r2 == null) goto L11;
            r2.onVideoCompleted(r0);
            return;
        }

        @Override // com.inmobi.ads.controllers.PublisherCallbacks
        public void onVideoSkipped() {
            InMobiNative r0 = getNativeRef().get();
            if (r0 != null) goto L5;
            String r1 = InMobiNative.access$getTAG$cp();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            p7.a((byte) 1, r1, "Lost reference to InMobiNative! callback cannot be given");
            return;
        L5:
            VideoEventListener r2 = InMobiNative.access$getMVideoEventListener$p(r0);
            if (r2 == null) goto L11;
            r2.onVideoSkipped(r0);
            return;
        }

        public final void resetHasGivenCallbackFlag() {
            this.b = false;
        }
    }

    static {
        Companion = new Companion(null);
        j = "InMobiNative";
    }

    public InMobiNative(@NotNull Context r3, long r4, @NotNull NativeAdEventListener r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r6, "listener");
        kb r0 = new kb();
        this.g = r0;
        if (vc.q() == false) goto L6;
        r0.a = r4;
        this.h = new WeakReference(r3);
        this.c = new l8(r6);
        this.b = new NativeCallbacks(this);
        this.a = new q9(this.b);
        return;
    L6:
        String r5 = j;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        throw new SdkNotInitializedException(r5);
    }

    public static void a(InMobiNative r1, boolean r2, String r3, int r4) {
        if ((r4 & 1) == 0) goto L6;
        r2 = true;
    L6:
        if ((r4 & 2) == 0) goto L8;
        String r5 = "native";
    L9:
        Context r6 = r1.h.get();
        if (r6 == null) goto L14;
        r1.a.a(r1.g, r6, r2, r5);
        return;
    L14:
        return;
    L8:
        r5 = null;
        goto L9
    }

    public static final /* synthetic */ LockScreenListener access$getMLockScreenListener$p(InMobiNative r0) {
        return r0.i;
    }

    public static final /* synthetic */ VideoEventListener access$getMVideoEventListener$p(InMobiNative r0) {
        return r0.d;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return j;
    }

    public final boolean a(boolean r4) {
        if (r4 == false) goto L6;
    L8:
        boolean r5 = false;
    L10:
        if (r5 == false) goto L14;
        String r6 = j;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        String r2 = "Listener supplied is null, your call is ignored.";
    L12:
        p7.a((byte) 1, r6, r2);
        return false;
    L14:
        if (this.h.get() != null) goto L17;
        r6 = j;
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");
        r2 = "Context supplied is null, your call is ignored.";
        goto L12
    L17:
        return true;
    L6:
        if (this.c != null) goto L8;
        r5 = true;
        goto L10
    }

    public final void destroy() {
        WeakReference<View> r0 = this.e;     // Catch: Exception -> L10
        if (r0 != null) goto L5;
        View r1 = null;
    L6:
        if (r1 == null) goto L8;
        ((ViewGroup) r1).removeAllViews();     // Catch: Exception -> L10
    L8:
        this.a.y();     // Catch: Exception -> L10
        this.c = null;     // Catch: Exception -> L10
        this.d = null;     // Catch: Exception -> L10
        this.f = false;     // Catch: Exception -> L10
        return;
    L5:
        Intrinsics.e(r0);     // Catch: Exception -> L10
        r1 = r0.get();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        String r2 = j;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        p7.a((byte) 1, r2, "Failed to destroy ad; SDK encountered an unexpected error");
        w5.a.a(new g2(e));
    }

    @Nullable
    public final String getAdCtaText() {
        return this.a.z();
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "Could not get the ctaText; SDK encountered unexpected error");
        w5.a.a(new g2(e));
        return null;
    }

    @Nullable
    public final String getAdDescription() {
        return this.a.A();
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "Could not get the description; SDK encountered unexpected error");
        w5.a.a(new g2(e));
        return null;
    }

    @Nullable
    public final String getAdIconUrl() {
        return this.a.B();
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "Could not get the iconUrl; SDK encountered unexpected error");
        w5.a.a(new g2(e));
        return null;
    }

    @Nullable
    public final String getAdLandingPageUrl() {
        return this.a.C();
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "Could not get the adLandingPageUrl; SDK encountered unexpected error");
        w5.a.a(new g2(e));
        return null;
    }

    public final float getAdRating() {
        return this.a.D();
    L4:
        e = move-exception;
        w5.a.a(new g2(e));
        p7.a((byte) 1, "InMobi", "Could not get rating; SDK encountered an unexpected error");
        Intrinsics.checkNotNullExpressionValue(j, "TAG");
        Intrinsics.o("SDK encountered unexpected error in getAdRating(); ", e.getMessage());
        return 0.0f;
    }

    @Nullable
    public final String getAdTitle() {
        return this.a.E();
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "Could not get the ad title; SDK encountered unexpected error");
        w5.a.a(new g2(e));
        return null;
    }

    @Nullable
    public final JSONObject getCustomAdContent() {
        return this.a.F();
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "Could not get the ad customJson ; SDK encountered unexpected error");
        w5.a.a(new g2(e));
        return null;
    }

    @Nullable
    public final k8 getMPubListener() {
        return this.c;
    }

    @Nullable
    public final View getPrimaryViewOfWidth(@Nullable Context r6, @Nullable View r7, @Nullable ViewGroup r8, int r9) {
        if (r6 != null) goto L7;
        String r10 = j;     // Catch: Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");     // Catch: Exception -> L19
        p7.a((byte) 1, r10, "View can not be rendered using null context");     // Catch: Exception -> L19
        return null;
    L7:
        if (this.a.j() != null) goto L9;
        n8 r3 = null;
    L10:
        if (r3 != null) goto L13;
        String r11 = j;     // Catch: Exception -> L19
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");     // Catch: Exception -> L19
        p7.a((byte) 1, r11, "InMobiNative is not initialized. Ignoring InMobiNative.getPrimaryView()");     // Catch: Exception -> L19
        return null;
    L13:
        this.h = new WeakReference(r6);     // Catch: Exception -> L19
        r3.a(r6);     // Catch: Exception -> L19
        Intrinsics.e(r8);     // Catch: Exception -> L19
        WeakReference<View> r12 = new WeakReference(r3.a(r7, r8, r9));     // Catch: Exception -> L19
        this.e = r12;     // Catch: Exception -> L19
        View r13 = r12.get();     // Catch: Exception -> L19
        if (r13 != null) goto L17;
        Intrinsics.checkNotNullExpressionValue(j, "TAG");     // Catch: Exception -> L19
        return null;
    L17:
        this.f = true;     // Catch: Exception -> L19
        return r13;
    L9:
        r3 = (n8) this.a.j();     // Catch: Exception -> L19
    L19:
        e = move-exception;
        w5.a.a(new g2(e));
        p7.a((byte) 1, "InMobi", "Could not pause ad; SDK encountered an unexpected error");
        Intrinsics.checkNotNullExpressionValue(j, "TAG");
        Intrinsics.o("SDK encountered unexpected error in pausing ad; ", e.getMessage());
        return null;
    }

    public final void getSignals() {
        if (a(false) == false) goto L10;
        this.b.resetHasGivenCallbackFlag();
        Context r1 = this.h.get();
        if (r1 == null) goto L8;
        this.a.a(this.g, r1, false, "getToken");
    L8:
        this.a.a(this.b);
        return;
    }

    public final boolean isAppDownload() {
        return this.a.H();
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "Could not get isAppDownload; SDK encountered unexpected error");
        w5.a.a(new g2(e));
        return false;
    }

    public final boolean isReady() {
        return this.a.G();
    }

    @Nullable
    public final Boolean isVideo() {
        return this.a.I();
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "Could not get isVideo; SDK encountered unexpected error");
        w5.a.a(new g2(e));
        return null;
    }

    public final void load() {
    L15:
        e = move-exception;
        this.a.a(2192);
        k8 r2 = this.c;
        if (r2 == null) goto L20;
        r2.onAdLoadFailed(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
    L20:
        l5 r3 = this.a.p();
        if (r3 == null) goto L27;
        String r4 = j;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.a(r4, "Load failed with unexpected error: ", e);
        return;
    L27:
        return;
    L4:
        if (a(true) == true) goto L6;
        return;
    L6:
        this.b.resetHasGivenCallbackFlag();     // Catch: Exception -> L15
        if (this.f == false) goto L11;
        q9 r5 = this.a;     // Catch: Exception -> L15
        r5.a(r5.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));     // Catch: Exception -> L15
        String r6 = j;     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Exception -> L15
        p7.a((byte) 1, r6, "You can call load() on an instance of InMobiNative only once if the ad request has been successful. Ignoring InMobiNative.load()");     // Catch: Exception -> L15
        return;
    L11:
        if (Build.VERSION.SDK_INT < 29) goto L13;
        w3.b(this.h.get());     // Catch: Exception -> L15
    L13:
        this.g.e = "NonAB";     // Catch: Exception -> L15
        a(this, false, null, 3);     // Catch: Exception -> L15
        this.a.J();     // Catch: Exception -> L15
    }

    public final void load(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (a(true) == false) goto L6;
        this.h = new WeakReference(r2);
        load();
        return;
    }

    public final void load(@Nullable byte[] r4) {
        if (a(false) == true) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 29) goto L7;
        w3.b(this.h.get());
    L7:
        this.g.e = "AB";
        a(this, false, null, 3);
        this.b.resetHasGivenCallbackFlag();
        this.a.a(r4, this.b);
    }

    public final void pause() {
        this.a.K();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "Could not pause ad; SDK encountered an unexpected error");
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        Intrinsics.o("SDK encountered unexpected error in pausing ad; ", e.getMessage());
    }

    public final void reportAdClickAndOpenLandingPage() {
        this.a.L();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "reportAdClickAndOpenLandingPage failed; SDK encountered unexpected error");
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        w5.a.a(new g2(e));
    }

    public final void resume() {
        this.a.M();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        String r1 = j;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        p7.a((byte) 1, r1, "Could not resume ad; SDK encountered an unexpected error");
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        Intrinsics.o("SDK encountered unexpected error in resuming ad; ", e.getMessage());
    }

    public final void setContentUrl(@Nullable String r2) {
        this.g.f = r2;
    }

    public final void setExtras(@Nullable Map<String, String> r2) {
        if (r2 == null) goto L4;
        wc.a(r2.get("tp"));
        wc.b(r2.get("tp-v"));
    L4:
        this.g.c = r2;
    }

    public final void setKeywords(@Nullable String r2) {
        this.g.b = r2;
    }

    public final void setListener(@NotNull NativeAdEventListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.c = new l8(r2);
    }

    public final void setMPubListener(@Nullable k8 r1) {
        this.c = r1;
    }

    @VisibleForTesting
    public final void setPrimaryViewReturned(boolean r1) {
        this.f = r1;
    }

    public final void setVideoEventListener(@NotNull VideoEventListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.d = r2;
    }

    public final void showOnLockScreen(@NotNull LockScreenListener r7) {
        Intrinsics.checkNotNullParameter(r7, "lockScreenListener");
        if (this.h.get() != null) goto L10;
        String r8 = j;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        p7.a((byte) 1, r8, "InMobiNative is not initialized. Provided context is null. Ignoring showOnLockScreen");
        return;
    L10:
        q9 r0 = this.a;     // Catch: Exception -> L8
        kb r3 = this.g;     // Catch: Exception -> L8
        Context r4 = this.h.get();     // Catch: Exception -> L8
        Intrinsics.e(r4);     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r4, "mContextRef.get()!!");     // Catch: Exception -> L8
        r0.a(r3, r4);     // Catch: Exception -> L8
        this.i = r7;     // Catch: Exception -> L8
        return;
    L8:
        String r9 = j;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        p7.a((byte) 1, r9, "SDK encountered unexpected error in showOnLockScreen");
    }

    public final void takeAction() {
        this.a.N();     // Catch: Exception -> L4
        return;
    L4:
        String r0 = j;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        p7.a((byte) 1, r0, "SDK encountered unexpected error in takeAction");
    }
}
