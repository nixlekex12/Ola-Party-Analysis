package com.vungle.ads.internal.network;

import androidx.annotation.Keep;
import kotlin.Metadata;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public interface VungleApi {
    @Nullable
    a<com.vungle.ads.internal.model.a> ads(@NotNull String r1, @NotNull String r2, @NotNull com.vungle.ads.internal.model.d r3);

    @Nullable
    a<com.vungle.ads.internal.model.f> config(@NotNull String r1, @NotNull String r2, @NotNull com.vungle.ads.internal.model.d r3);

    @NotNull
    a<Void> pingTPAT(@NotNull String r1, @NotNull String r2);

    @Nullable
    a<Void> ri(@NotNull String r1, @NotNull String r2, @NotNull com.vungle.ads.internal.model.d r3);

    @NotNull
    a<Void> sendAdMarkup(@NotNull String r1, @NotNull RequestBody r2);

    @NotNull
    a<Void> sendErrors(@NotNull String r1, @NotNull String r2, @NotNull RequestBody r3);

    @NotNull
    a<Void> sendMetrics(@NotNull String r1, @NotNull String r2, @NotNull RequestBody r3);

    void setAppId(@NotNull String r1);
}
