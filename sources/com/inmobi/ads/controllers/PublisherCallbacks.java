package com.inmobi.ads.controllers;

import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.od;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
@UiThread
public abstract class PublisherCallbacks {

    @NotNull
    public static final a Companion = null;
    public static final byte NORMAL_FLOW = 0;
    public static final byte PRELOAD_FLOW = 1;

    public static final class a {
        public a() {
        }
    }

    static {
        Companion = new a();
    }

    public PublisherCallbacks() {
    }

    public abstract byte getType();

    public abstract void onAdClicked(@NotNull Map<Object, ? extends Object> r1);

    public abstract void onAdDismissed();

    public void onAdDisplayFailed() {
    }

    public abstract void onAdDisplayed(@NotNull AdMetaInfo r1);

    public abstract void onAdFetchFailed(@NotNull InMobiAdRequestStatus r1);

    public void onAdFetchSuccessful(@NotNull AdMetaInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
    }

    public void onAdImpressed() {
    }

    public void onAdImpression(@Nullable od r1) {
    }

    public abstract void onAdLoadFailed(@NotNull InMobiAdRequestStatus r1);

    public abstract void onAdLoadSucceeded(@NotNull AdMetaInfo r1);

    public void onAdWillDisplay() {
    }

    public void onAudioStateChanged(boolean r1) {
    }

    public void onAudioStatusChanged(@NotNull com.inmobi.ads.banner.a r2) {
        Intrinsics.checkNotNullParameter(r2, "audioStatusInternal");
    }

    public void onImraidLog(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "log");
    }

    public abstract void onRequestPayloadCreated(@NotNull byte[] r1);

    public abstract void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus r1);

    public void onRewardsUnlocked(@NotNull Map<Object, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "rewards");
    }

    public abstract void onUserLeftApplication();

    public void onVideoCompleted() {
    }

    public void onVideoSkipped() {
    }
}
