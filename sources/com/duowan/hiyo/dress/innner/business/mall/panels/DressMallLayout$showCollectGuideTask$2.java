package com.duowan.hiyo.dress.innner.business.mall.panels;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class DressMallLayout$showCollectGuideTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ DressMallLayout this$0;

    DressMallLayout$showCollectGuideTask$2(DressMallLayout r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(DressMallLayout r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(DressMallLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        DressMallLayout.V(r1);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final DressMallLayout r0 = this.this$0;
        return new g(r0);
    }
}
