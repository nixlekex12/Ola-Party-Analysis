package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface b {
    void onAdClick(@Nullable String r1);

    void onAdEnd(@Nullable String r1);

    void onAdImpression(@Nullable String r1);

    void onAdLeftApplication(@Nullable String r1);

    void onAdRewarded(@Nullable String r1);

    void onAdStart(@Nullable String r1);

    void onFailure(@NotNull VungleError r1);
}
