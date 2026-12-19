package com.yy.hiyo.channel.component.seat;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class SeatAnimationManager$bitmapRecycleTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ SeatAnimationManager this$0;

    SeatAnimationManager$bitmapRecycleTask$2(SeatAnimationManager r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(SeatAnimationManager r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(SeatAnimationManager r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("SeatAnimationManager", "bitmapRecycleTask,canBitmapRecycle=" + SeatAnimationManager.c(r3), new Object[0]);
        if (SeatAnimationManager.c(r3) == false) goto L9;
        Bitmap r0 = SeatAnimationManager.b(r3);
        if (r0 == null) goto L7;
        r0.recycle();
    L7:
        SeatAnimationManager.l(r3, null);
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
        final SeatAnimationManager r0 = this.this$0;
        return new f(r0);
    }
}
