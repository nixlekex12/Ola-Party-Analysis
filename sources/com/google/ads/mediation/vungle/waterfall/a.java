package com.google.ads.mediation.vungle.waterfall;

import com.google.ads.mediation.vungle.b;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.vungle.ads.AdConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.google.ads.mediation.vungle.renderers.a {
    public a(@NotNull MediationAppOpenAdConfiguration r2, @NotNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> r3, @NotNull b r4) {
        Intrinsics.checkNotNullParameter(r2, "mediationAppOpenAdConfiguration");
        Intrinsics.checkNotNullParameter(r3, "mediationAdLoadCallback");
        Intrinsics.checkNotNullParameter(r4, "vungleFactory");
        super(r2, r3, r4);
    }

    @Override // com.google.ads.mediation.vungle.renderers.a
    @Nullable
    public String f(@NotNull MediationAppOpenAdConfiguration r2) {
        Intrinsics.checkNotNullParameter(r2, "mediationAppOpenAdConfiguration");
        return null;
    }

    @Override // com.google.ads.mediation.vungle.renderers.a
    public void g(@NotNull AdConfig r2, @NotNull MediationAppOpenAdConfiguration r3) {
        Intrinsics.checkNotNullParameter(r2, "adConfig");
        Intrinsics.checkNotNullParameter(r3, "mediationAppOpenAdConfiguration");
    }
}
