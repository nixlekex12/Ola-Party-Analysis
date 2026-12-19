package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class AmongUsGroupVH$preloadRunnable$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ AmongUsGroupVH this$0;

    AmongUsGroupVH$preloadRunnable$2(AmongUsGroupVH r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(AmongUsGroupVH r0) {
        invoke$lambda$1(r0);
    }

    private static final void invoke$lambda$1(AmongUsGroupVH r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        boolean r1 = true;
        if (r4.getData().a().size() > 1) goto L5;
        return;
    L5:
        if (AmongUsGroupVH.A(r4) >= 1) goto L21;
        int r0 = AmongUsGroupVH.z(r4) + 1;
        if (r0 >= 0) goto L10;
    L12:
        r1 = false;
    L13:
        if (r1 == false) goto L20;
        com.yy.appbase.recommend.bean.c r5 = r4.getData().a().get(r0);
        ArrayList r2 = new ArrayList();
        r2.clear();
        r2.addAll(r5.getGirlsOnSeatAvatar());
        r2.addAll(r5.getBoysOnSeatAvatar());
        Iterator r6 = r2.iterator();
    L16:
        if (r6.hasNext() == false) goto L22;
        com.yy.base.imageloader.g.d0(((String) r6.next()) + com.yy.base.utils.x1.s(75));
        goto L16
    L22:
        return;
    L20:
        return;
    L10:
        if (r0 >= r4.getData().a().size()) goto L12;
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
        return new b(r0);
    }
}
