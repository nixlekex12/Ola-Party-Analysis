package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.AdInternal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class f0 extends z {
    public f0(@NotNull Context r2, @NotNull String r3, @NotNull AdConfig r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "placementId");
        Intrinsics.checkNotNullParameter(r4, "adConfig");
        super(r2, r3, r4);
    }

    public /* synthetic */ f0(Context r1, String r2, AdConfig r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = new AdConfig();
    L5:
        this(r1, r2, r3);
    }

    @Override // com.vungle.ads.BaseAd
    @NotNull
    public g0 constructAdInternal$vungle_ads_release(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new g0(r2);
    }

    @Override // com.vungle.ads.BaseAd
    public /* bridge */ /* synthetic */ AdInternal constructAdInternal$vungle_ads_release(Context r1) {
        return constructAdInternal$vungle_ads_release(r1);
    }
}
