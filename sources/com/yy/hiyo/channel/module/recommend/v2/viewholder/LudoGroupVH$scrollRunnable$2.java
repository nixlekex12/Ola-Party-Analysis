package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class LudoGroupVH$scrollRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ LudoGroupVH this$0;

    LudoGroupVH$scrollRunnable$2(LudoGroupVH r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(LudoGroupVH r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(LudoGroupVH r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (LudoGroupVH.C(r4) == false) goto L6;
        return;
    L6:
        if (r4.getData().a().size() > 1) goto L8;
        return;
    L8:
        LudoGroupVH.D(r4, LudoGroupVH.z(r4) + 1);
        if (LudoGroupVH.z(r4) < r4.getData().a().size()) goto L12;
        LudoGroupVH.D(r4, 0);
        LudoGroupVH.E(r4, LudoGroupVH.A(r4) + 1);
    L12:
        if (com.yy.base.utils.g.e() == false) goto L14;
        com.yy.base.logger.m.l("LudoGroupVH", "scrollToNext index = " + LudoGroupVH.z(r4) + " holder:%s view:%s %b", new Object[]{r4, r4.itemView, Boolean.valueOf(r4.I().b().isAttachedToWindow())});
    L14:
        LudoGroupVH.F(r4);
        com.yy.base.taskexecutor.u.X(LudoGroupVH.B(r4), 2000);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final LudoGroupVH r0 = this.this$0;
        return new l1(r0);
    }
}
