package io.objectbox.kotlin;

import io.objectbox.reactive.d;
import io.objectbox.reactive.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.j;
import kotlinx.coroutines.channels.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@DebugMetadata(c = "io.objectbox.kotlin.FlowKt$toFlow$1", f = "Flow.kt", l = {TJ.FLAG_FORCESSE2}, m = "invokeSuspend")
final class FlowKt$toFlow$1 extends SuspendLambda implements Function2<m<Object>, c<? super Unit>, Object> {
    final /* synthetic */ k<Object> $this_toFlow;
    private /* synthetic */ Object L$0;
    int label;

    FlowKt$toFlow$1(k<Object> r1, c<? super FlowKt$toFlow$1> r2) {
        this.$this_toFlow = r1;
        super(2, r2);
    }

    public static /* synthetic */ void e(m r0, Object r1) {
        invokeSuspend$lambda$0(r0, r1);
    }

    private static final void invokeSuspend$lambda$0(m r0, Object r1) {
        j.w(r0, r1);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final c<Unit> create(@Nullable Object r3, @NotNull c<?> r4) {
        FlowKt$toFlow$1 r0 = new FlowKt$toFlow$1(this.$this_toFlow, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(m<Object> r1, c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull m<Object> r1, @Nullable c<? super Unit> r2) {
        return ((FlowKt$toFlow$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r5) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        n.b(r5);
    L12:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r5);
        final m r6 = (m) this.L$0;
        final d r2 = this.$this_toFlow.e(new a(r6));
        Function0<Unit> r3 = new AnonymousClass1(r2);
        this.label = 1;
        if (ProduceKt.a(r6, r3, this) != r0) goto L12;
        return r0;
    }
}
