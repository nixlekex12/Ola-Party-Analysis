package com.yy.hiyo.newhome.homgdialog.ad;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class HomeAdRankService$runnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ HomeAdRankService this$0;

    HomeAdRankService$runnable$2(HomeAdRankService r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(HomeAdRankService r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(HomeAdRankService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        HomeAdRankService.s(r1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final HomeAdRankService r0 = this.this$0;
        return new j(r0);
    }
}
