package com.google.ads.mediation.vungle.rtb;

import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.vungle.ads.AdConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.google.ads.mediation.vungle.renderers.a {
    public a(@NotNull MediationAppOpenAdConfiguration r2, @NotNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> r3, @NotNull com.google.ads.mediation.vungle.b r4) {
        Intrinsics.checkNotNullParameter(r2, "mediationAppOpenAdConfiguration");
        Intrinsics.checkNotNullParameter(r3, "mediationAdLoadCallback");
        Intrinsics.checkNotNullParameter(r4, "vungleFactory");
        super(r2, r3, r4);
    }

    @Override // com.google.ads.mediation.vungle.renderers.a
    @NotNull
    public String f(@NotNull MediationAppOpenAdConfiguration r2) {
        Intrinsics.checkNotNullParameter(r2, "mediationAppOpenAdConfiguration");
        String r3 = r2.getBidResponse();
        Intrinsics.checkNotNullExpressionValue(r3, "mediationAppOpenAdConfiguration.bidResponse");
        return r3;
    }

    @Override // com.google.ads.mediation.vungle.renderers.a
    public void g(@NotNull AdConfig r2, @NotNull MediationAppOpenAdConfiguration r3) {
        Intrinsics.checkNotNullParameter(r2, "adConfig");
        Intrinsics.checkNotNullParameter(r3, "mediationAppOpenAdConfiguration");
        String r4 = r3.getWatermark();
        Intrinsics.checkNotNullExpressionValue(r4, "mediationAppOpenAdConfiguration.watermark");
        if (r4.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        r2.setWatermark(r4);
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }
}
