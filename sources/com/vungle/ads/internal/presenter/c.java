package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class c implements b {

    @NotNull
    private final b adPlayCallback;

    public c(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "adPlayCallback");
        this.adPlayCallback = r2;
    }

    @Override // com.vungle.ads.internal.presenter.b
    public void onAdClick(@Nullable String r2) {
        this.adPlayCallback.onAdClick(r2);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public void onAdEnd(@Nullable String r2) {
        this.adPlayCallback.onAdEnd(r2);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public void onAdImpression(@Nullable String r2) {
        this.adPlayCallback.onAdImpression(r2);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public void onAdLeftApplication(@Nullable String r2) {
        this.adPlayCallback.onAdLeftApplication(r2);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public void onAdRewarded(@Nullable String r2) {
        this.adPlayCallback.onAdRewarded(r2);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public void onAdStart(@Nullable String r2) {
        this.adPlayCallback.onAdStart(r2);
    }

    @Override // com.vungle.ads.internal.presenter.b
    public void onFailure(@NotNull VungleError r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        this.adPlayCallback.onFailure(r2);
    }
}
