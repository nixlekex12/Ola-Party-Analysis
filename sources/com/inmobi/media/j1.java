package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.listeners.AudioAdEventListener;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class j1 extends PublisherCallbacks {

    @NotNull
    private WeakReference<InMobiAudio> a;

    public j1(@NotNull InMobiAudio r2) {
        Intrinsics.checkNotNullParameter(r2, "audio");
        this.a = new WeakReference(r2);
    }

    @NotNull
    public final WeakReference<InMobiAudio> a() {
        return this.a;
    }

    public final void a(@NotNull WeakReference<InMobiAudio> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public byte getType() {
        throw null;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdClicked(@NotNull Map<Object, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "params");
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onAdClicked(r0, r3);
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDismissed() {
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onAdDismissed(r0);
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayFailed() {
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onAdDisplayFailed(r0);
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdDisplayed(@NotNull AdMetaInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        InMobiAudio r3 = this.a.get();
        if (r3 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r0 = r3.getMPubListener$media_release();
        if (r0 == null) goto L10;
        r0.onAdDisplayed(r3);
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchFailed(@NotNull InMobiAdRequestStatus r1) {
        throw null;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdFetchSuccessful(@NotNull AdMetaInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onAdFetchSuccessful(r0, r3);
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdImpression(@Nullable od r3) {
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        AudioAdEventListener r1 = null;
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
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onAdLoadFailed(r0, r3);
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAdLoadSucceeded(@NotNull AdMetaInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onAdLoadSucceeded(r0, r3);
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onAudioStatusChanged(@NotNull com.inmobi.ads.banner.a r4) {
        Intrinsics.checkNotNullParameter(r4, "audioStatusInternal");
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onAudioStatusChanged(r0, com.inmobi.ads.banner.a.b.a(r4));
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreated(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "request");
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onRequestPayloadCreated(r2);
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "reason");
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onRequestPayloadCreationFailed(r2);
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onRewardsUnlocked(@NotNull Map<Object, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r3, "rewards");
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onRewardsUnlocked(r0, r3);
        return;
    }

    @Override // com.inmobi.ads.controllers.PublisherCallbacks
    public void onUserLeftApplication() {
        InMobiAudio r0 = this.a.get();
        if (r0 != null) goto L5;
        return;
    L5:
        AudioAdEventListener r1 = r0.getMPubListener$media_release();
        if (r1 == null) goto L10;
        r1.onUserLeftApplication(r0);
        return;
    }
}
