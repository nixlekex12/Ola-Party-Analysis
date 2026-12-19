package com.vungle.ads;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
final class VungleBannerView$impressionTracker$2 extends Lambda implements Function0<com.vungle.ads.internal.e> {
    final /* synthetic */ Context $context;

    VungleBannerView$impressionTracker$2(Context r1) {
        this.$context = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.vungle.ads.internal.e invoke() {
        return new com.vungle.ads.internal.e(this.$context);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.vungle.ads.internal.e invoke() {
        return invoke();
    }
}
