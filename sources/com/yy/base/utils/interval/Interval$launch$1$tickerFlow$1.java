package com.yy.base.utils.interval;

import kotlin.Unit;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "com.yy.base.utils.interval.Interval$launch$1$tickerFlow$1", f = "Interval.kt", l = {260, 262, 263}, m = "invokeSuspend")
final class Interval$launch$1$tickerFlow$1 extends SuspendLambda implements Function2<e<? super Unit>, c<? super Unit>, Object> {
    final /* synthetic */ long $delay;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ Interval this$0;

    Interval$launch$1$tickerFlow$1(long r1, Interval r3, c<? super Interval$launch$1$tickerFlow$1> r4) {
        this.$delay = r1;
        this.this$0 = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final c<Unit> create(@Nullable Object r5, @NotNull c<?> r6) {
        Interval$launch$1$tickerFlow$1 r0 = new Interval$launch$1$tickerFlow$1(this.$delay, this.this$0, r6);
        r0.L$0 = r5;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(e<? super Unit> r1, c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull e<? super Unit> r1, @Nullable c<? super Unit> r2) {
        return ((Interval$launch$1$tickerFlow$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0065 -> B:15:0x0040). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L11;
        if (r1 == 1) goto L7;
        if (r1 == 2) goto L10;
        if (r1 == 3) goto L7;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        e r2 = (e) this.L$0;
        n.b(r8);
        Interval$launch$1$tickerFlow$1 r9 = this;
    L18:
        long r4 = Interval.access$getUnit$p(r9.this$0).toMillis(Interval.access$getPeriod$p(r9.this$0));
        r9.L$0 = r2;
        r9.label = 3;
        if (DelayKt.b(r4, r9) == r0) goto L20;
    L15:
        Unit r5 = Unit.a;
        r9.L$0 = r2;
        r9.label = 2;
        if (r2.emit(r5, r9) != r0) goto L18;
        return r0;
    L20:
        return r0;
    L7:
        r2 = (e) this.L$0;
        n.b(r8);
    L14:
        r9 = this;
        goto L15
    L11:
        n.b(r8);
        r2 = (e) this.L$0;
        long r6 = this.$delay;
        this.L$0 = r2;
        this.label = 1;
        if (DelayKt.b(r6, this) != r0) goto L14;
        return r0;
    }
}
