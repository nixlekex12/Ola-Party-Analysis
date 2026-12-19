package com.yy.hiyo.bbs.home.ui;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class DiscoveryFollowPage$hideFollowGuideRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ DiscoveryFollowPage this$0;

    DiscoveryFollowPage$hideFollowGuideRunnable$2(DiscoveryFollowPage r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(DiscoveryFollowPage r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(DiscoveryFollowPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View r2 = DiscoveryFollowPage.mc(r1);
        if (r2 == null) goto L6;
        com.yy.weight.extensions.k.E(r2);
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final DiscoveryFollowPage r0 = this.this$0;
        return new b(r0);
    }
}
