package com.inmobi.ads.banner;

import com.inmobi.ads.AudioStatus;
import com.inmobi.ads.InMobiBanner;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface AudioListener {
    void onAudioStatusChanged(@NotNull InMobiBanner r1, @NotNull AudioStatus r2);
}
