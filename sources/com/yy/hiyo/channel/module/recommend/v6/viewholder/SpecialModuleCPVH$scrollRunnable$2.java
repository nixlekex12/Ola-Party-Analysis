package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class SpecialModuleCPVH$scrollRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ SpecialModuleCPVH this$0;

    SpecialModuleCPVH$scrollRunnable$2(SpecialModuleCPVH r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(SpecialModuleCPVH r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(SpecialModuleCPVH r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (SpecialModuleCPVH.A(r3) == true) goto L5;
        return;
    L5:
        if (r3.E().d == null) goto L8;
        SpecialModuleCPVH.D(r3, SpecialModuleCPVH.B(r3) + 1);
        r3.E().d.smoothScrollBy(0, com.yy.base.utils.w0.d(80.0f));
    L8:
        if (SpecialModuleCPVH.B(r3) >= Integer.MAX_VALUE) goto L12;
        com.yy.base.taskexecutor.u.X(SpecialModuleCPVH.C(r3), 2500);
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
        final SpecialModuleCPVH r0 = this.this$0;
        return new o1(r0);
    }
}
