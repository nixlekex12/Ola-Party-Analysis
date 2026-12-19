package com.yy.game.gamemodule.cloudgame.widget;

import android.animation.ObjectAnimator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class FunctionContainer$mInitialTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ FunctionContainer this$0;

    FunctionContainer$mInitialTask$2(FunctionContainer r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(FunctionContainer r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(FunctionContainer r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ObjectAnimator r2 = FunctionContainer.Cc(r1);
        if (r2 == null) goto L6;
        r2.reverse();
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
        final FunctionContainer r0 = this.this$0;
        return new j(r0);
    }
}
