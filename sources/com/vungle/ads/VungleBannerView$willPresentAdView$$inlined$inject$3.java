package com.vungle.ads;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VungleBannerView$willPresentAdView$$inlined$inject$3 extends Lambda implements Function0<com.vungle.ads.internal.platform.d> {
    final /* synthetic */ Context $context;

    public VungleBannerView$willPresentAdView$$inlined$inject$3(Context r1) {
        this.$context = r1;
        super(0);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.platform.d, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.vungle.ads.internal.platform.d invoke() {
        return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.platform.d.class);
    }
}
