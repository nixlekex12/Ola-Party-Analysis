package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.banner.AudioListener;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class r1 extends PublisherCallbacks {

    @NotNull
    private WeakReference<InMobiBanner> a;

    public r1(@NotNull InMobiBanner r2) {
        Intrinsics.checkNotNullParameter(r2, "banner");
        this.a = new WeakReference(r2);
    }

    @NotNull
    public final WeakReference<InMobiBanner> a() {
        return this.a;
    }

    public final void a(@NotNull WeakReference<InMobiBanner> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public byte getType() {
        return 1;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdClicked(@NotNull Map<Object, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "params");
        InMobiBanner r0 = this.a.get();
        if (r0 == null) goto L10;
        n1 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.onAdClicked(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDismissed() {
        InMobiBanner r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        n1 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L9;
        r1.a(r0);
    L9:
        r0.scheduleRefresh$media_release();
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayed(@NotNull AdMetaInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        InMobiBanner r3 = this.a.get();
        if (r3 == null) goto L10;
        n1 r0 = r3.getMPubListener$media_release();
        if (r0 == null) goto L11;
        r0.b(r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchFailed(@NotNull InMobiAdRequestStatus r3) {
        Intrinsics.checkNotNullParameter(r3, "status");
        InMobiBanner r0 = this.a.get();
        if (r0 == null) goto L10;
        n1 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.a(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchSuccessful(@NotNull AdMetaInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        InMobiBanner r0 = this.a.get();
        if (r0 == null) goto L10;
        n1 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.onAdFetchSuccessful(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdImpression(@Nullable od r3) {
        InMobiBanner r0 = this.a.get();
        if (r0 != null) goto L5;
        n1 r1 = null;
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
        Intrinsics.checkNotNullExpressionValue(r1.class.getSimpleName(), "BannerPreloadCallbacks::class.java.simpleName");
        InMobiBanner r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        n1 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L9;
        r1.onAdLoadFailed(r0, r3);
    L9:
        r0.scheduleRefresh$media_release();
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadSucceeded(@NotNull AdMetaInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        InMobiBanner r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        com.inmobi.ads.controllers.c r1 = r0.getMAdManager$media_release();
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.C() == true) goto L18;
        if (r1.y() == false) goto L18;
        r0.swapAdUnitsAndDisplayAd$media_release();
        n1 r2 = r0.getMPubListener$media_release();
        if (r2 == null) goto L16;
        r2.onAdLoadSucceeded(r0, r4);
    L16:
        r0.scheduleRefresh$media_release();
        return;
    L18:
        if (r1.C() == false) goto L23;
        com.inmobi.ads.controllers.a r5 = r1.j();
        if (r5 == null) goto L31;
        short r3 = 2173;
    L27:
        r5.b(r3);
        return;
    L31:
        return;
    L23:
        r5 = r1.j();
        if (r5 == null) goto L32;
        r3 = 2174;
        goto L27
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAudioStatusChanged(@NotNull com.inmobi.ads.banner.a r4) {
        Intrinsics.checkNotNullParameter(r4, "audioStatusInternal");
        InMobiBanner r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAudioStatusInternal$media_release(r4);
        AudioListener r1 = r0.getMAudioListener$media_release();
        if (r1 == null) goto L10;
        r1.onAudioStatusChanged(r0, com.inmobi.ads.banner.a.b.a(r4));
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onImraidLog(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "log");
        InMobiBanner r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        n1 r1 = r0.getMPubListener$media_release();
        if (r1 != null) goto L8;
        return;
    L8:
        r1.onImraidLog(r0, r3);
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreated(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "request");
        InMobiBanner r0 = this.a.get();
        if (r0 == null) goto L10;
        n1 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.onRequestPayloadCreated(r2);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "reason");
        InMobiBanner r0 = this.a.get();
        if (r0 == null) goto L10;
        n1 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.onRequestPayloadCreationFailed(r2);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRewardsUnlocked(@NotNull Map<Object, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "rewards");
        InMobiBanner r0 = this.a.get();
        if (r0 == null) goto L10;
        n1 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.a(r0, r3);
        return;
    L11:
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onUserLeftApplication() {
        InMobiBanner r0 = this.a.get();
        if (r0 == null) goto L10;
        n1 r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L11;
        r1.c(r0);
        return;
    L11:
        return;
    }
}
