package com.yy.socialplatform.platform.google.ad.appopen;

import com.google.android.gms.ads.AdValue;
import com.yy.socialplatform.platform.google.ad.GoogleAdHelperKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class GoogleAppOpenAdManager$cacheAd$1 extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ com.yy.socialplatformbase.callback.a $callback;
    final /* synthetic */ String $placementId;

    GoogleAppOpenAdManager$cacheAd$1(String r1, com.yy.socialplatformbase.callback.a r2) {
        this.$placementId = r1;
        this.$callback = r2;
        super(1);
    }

    public static /* synthetic */ void a(com.yy.socialplatformbase.data.a r0, a r1, AdValue r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(com.yy.socialplatformbase.data.a r1, a r2, AdValue r3) {
        Intrinsics.checkNotNullParameter(r1, "$entity");
        Intrinsics.checkNotNullParameter(r2, "$it");
        Intrinsics.checkNotNullParameter(r3, "adValue");
        GoogleAdHelperKt.a(r3, r1, r2.a().getResponseInfo());
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull final a r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        final com.yy.socialplatformbase.data.a r0 = new com.yy.socialplatformbase.data.a(this.$placementId, r4);
        r0.l(true);
        r4.a().setOnPaidEventListener(new c(r0, r4));
        com.yy.socialplatformbase.callback.a r5 = this.$callback;
        if (r5 == null) goto L6;
        r5.n(r0);
        return;
    }
}
