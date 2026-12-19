package com.duowan.hiyo.dress.innner.business.page;

import com.yy.base.logger.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class DressPageHandle$operateTimeoutTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ DressPageHandle this$0;

    DressPageHandle$operateTimeoutTask$2(DressPageHandle r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(DressPageHandle r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(DressPageHandle r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (DressPageHandle.C(r3) == null) goto L6;
        m.d("FTDressPageHandle", "operateTimeoutTask operating: " + DressPageHandle.C(r3), new Object[0]);
        DressPageHandle.W(r3, null);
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
        final DressPageHandle r0 = this.this$0;
        return new j(r0);
    }
}
