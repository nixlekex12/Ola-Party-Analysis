package com.inmobi.ads.listeners;

import com.inmobi.ads.InMobiNative;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class VideoEventListener {
    public VideoEventListener() {
    }

    public void onAudioStateChanged(@NotNull InMobiNative r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "inMobiNative");
    }

    public void onVideoCompleted(@NotNull InMobiNative r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
    }

    public void onVideoSkipped(@NotNull InMobiNative r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
    }
}
