package com.inmobi.media;

import androidx.annotation.CallSuper;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class l6 extends PublisherCallbacks {

    @JvmField
    @NotNull
    public WeakReference<InMobiInterstitial> a;

    public l6(@NotNull InMobiInterstitial r2) {
        Intrinsics.checkNotNullParameter(r2, "interstitial");
        this.a = new WeakReference(r2);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public byte getType() {
        return 1;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdClicked(@NotNull Map<Object, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "params");
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.onAdClicked(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDismissed() {
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.a(r0);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayFailed() {
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.b(r0);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayed(@NotNull AdMetaInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.a(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchFailed(@NotNull InMobiAdRequestStatus r3) {
        Intrinsics.checkNotNullParameter(r3, "status");
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.a(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    @CallSuper
    public void onAdFetchSuccessful(@NotNull AdMetaInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.onAdFetchSuccessful(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdImpression(@Nullable od r3) {
        InMobiInterstitial r0 = this.a.get();
        if (r0 != null) goto L5;
        i6 r1 = null;
    L6:
        if (r1 != null) goto L10;
        if (r3 == null) goto L16;
        r3.c();
        return;
    L16:
        return;
    L10:
        r1.onAdImpression(r0);
        if (r3 == null) goto L17;
        r3.d();
        return;
    L17:
        return;
    L5:
        r1 = r0.getMPubListener$media_release();
        goto L6
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadFailed(@NotNull InMobiAdRequestStatus r3) {
        Intrinsics.checkNotNullParameter(r3, "status");
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.onAdLoadFailed(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadSucceeded(@NotNull AdMetaInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.onAdLoadSucceeded(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdWillDisplay() {
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.c(r0);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onImraidLog(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "log");
        InMobiInterstitial r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 != null) goto L8;
        return;
    L8:
        r1.onImraidLog(r0, r3);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreated(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "request");
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.onRequestPayloadCreated(r2);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "reason");
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.onRequestPayloadCreationFailed(r2);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRewardsUnlocked(@NotNull Map<Object, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "rewards");
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.a(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onUserLeftApplication() {
        InMobiInterstitial r0 = this.a.get();
        if (r0 == null) goto L10;
        i6 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.d(r0);
        return;
    L11:
        return;
    }
}
