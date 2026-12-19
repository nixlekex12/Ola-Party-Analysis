package com.vungle.ads;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class g0 extends c0 {
    public g0(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // com.vungle.ads.internal.AdInternal
    public boolean isValidAdTypeForPlacement(@NotNull com.vungle.ads.internal.model.i r2) {
        Intrinsics.checkNotNullParameter(r2, "placement");
        if (r2.isInterstitial() == false) goto L5;
    L8:
        return true;
    L5:
        if (r2.isAppOpen() == true) goto L8;
        return false;
    }
}
