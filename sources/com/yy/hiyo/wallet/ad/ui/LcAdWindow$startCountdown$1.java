package com.yy.hiyo.wallet.ad.ui;

import kotlin.Unit;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.ui.LcAdWindow$startCountdown$1", f = "LcAdWindow.kt", l = {87}, m = "invokeSuspend")
final class LcAdWindow$startCountdown$1 extends SuspendLambda implements Function2<g0, c<? super Unit>, Object> {
    final /* synthetic */ int $time;
    int I$0;
    int label;
    final /* synthetic */ LcAdWindow this$0;

    LcAdWindow$startCountdown$1(int r1, LcAdWindow r2, c<? super LcAdWindow$startCountdown$1> r3) {
        this.$time = r1;
        this.this$0 = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final c<Unit> create(@Nullable Object r3, @NotNull c<?> r4) {
        return new LcAdWindow$startCountdown$1(this.$time, this.this$0, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable c<? super Unit> r2) {
        return ((LcAdWindow$startCountdown$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r6) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        int r2 = this.I$0;
        n.b(r6);
    L14:
        LcAdWindow.Ec(this.this$0, r2);
    L17:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r6);
        int r7 = this.$time - 1;
        if (r7 < 0) goto L15;
        this.I$0 = r7;
        this.label = 1;
        if (DelayKt.b(1000, this) != r0) goto L13;
        return r0;
    L13:
        r2 = r7;
        goto L14
    L15:
        LcAdWindow.Cc(this.this$0);
        goto L17
    }
}
