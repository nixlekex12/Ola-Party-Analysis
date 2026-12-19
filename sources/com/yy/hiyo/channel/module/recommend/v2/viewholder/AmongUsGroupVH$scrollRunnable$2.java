package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class AmongUsGroupVH$scrollRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ AmongUsGroupVH this$0;

    AmongUsGroupVH$scrollRunnable$2(AmongUsGroupVH r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(AmongUsGroupVH r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(AmongUsGroupVH r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (AmongUsGroupVH.D(r3) == false) goto L6;
        return;
    L6:
        if (r3.getData().a().size() > 1) goto L8;
        return;
    L8:
        AmongUsGroupVH.E(r3, AmongUsGroupVH.z(r3) + 1);
        if (AmongUsGroupVH.z(r3) < r3.getData().a().size()) goto L11;
        AmongUsGroupVH.E(r3, 0);
        AmongUsGroupVH.F(r3, AmongUsGroupVH.A(r3) + 1);
    L11:
        AmongUsGroupVH.G(r3);
        com.yy.base.taskexecutor.u.X(AmongUsGroupVH.B(r3), 2000);
        com.yy.base.taskexecutor.u.X(AmongUsGroupVH.C(r3), 5000);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final AmongUsGroupVH r0 = this.this$0;
        return new c(r0);
    }
}
