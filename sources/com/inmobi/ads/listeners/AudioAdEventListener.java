package com.inmobi.ads.listeners;

import com.inmobi.ads.AudioStatus;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.media.k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class AudioAdEventListener extends k<InMobiAudio> {
    public AudioAdEventListener() {
    }

    public void onAdDismissed(@NotNull InMobiAudio r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
    }

    public void onAdDisplayFailed(@NotNull InMobiAudio r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
    }

    public void onAdDisplayed(@NotNull InMobiAudio r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
    }

    public void onAdFetchFailed(@NotNull InMobiAudio r2, @NotNull InMobiAdRequestStatus r3) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "status");
    }

    public void onAudioStatusChanged(@NotNull InMobiAudio r2, @NotNull AudioStatus r3) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "audioStatus");
    }

    public void onRewardsUnlocked(@NotNull InMobiAudio r2, @NotNull Map<Object, ? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        Intrinsics.checkNotNullParameter(r3, "rewards");
    }

    public void onUserLeftApplication(@NotNull InMobiAudio r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
    }
}
