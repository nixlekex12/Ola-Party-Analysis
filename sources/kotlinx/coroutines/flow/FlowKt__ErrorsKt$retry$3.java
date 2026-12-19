package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$3", f = "Errors.kt", l = {95}, m = "invokeSuspend")
final class FlowKt__ErrorsKt$retry$3 extends SuspendLambda implements kotlin.jvm.functions.o<e<Object>, Throwable, Long, kotlin.coroutines.c<? super Boolean>, Object> {
    final /* synthetic */ Function2<Throwable, kotlin.coroutines.c<? super Boolean>, Object> $predicate;
    final /* synthetic */ long $retries;
    /* synthetic */ long J$0;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__ErrorsKt$retry$3(long r1, Function2<? super Throwable, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r3, kotlin.coroutines.c<? super FlowKt__ErrorsKt$retry$3> r4) {
        this.$retries = r1;
        this.$predicate = r3;
        super(4, r4);
    }

    @Override // kotlin.jvm.functions.o
    public /* bridge */ /* synthetic */ Object invoke(e<Object> r7, Throwable r8, Long r9, kotlin.coroutines.c<? super Boolean> r10) {
        return invoke(r7, r8, r9.longValue(), r10);
    }

    @Nullable
    public final Object invoke(@NotNull e<Object> r4, @NotNull Throwable r5, long r6, @Nullable kotlin.coroutines.c<? super Boolean> r8) {
        FlowKt__ErrorsKt$retry$3 r7 = new FlowKt__ErrorsKt$retry$3(this.$retries, this.$predicate, r8);
        r7.L$0 = r5;
        r7.J$0 = r6;
        return r7.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        boolean r2 = true;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r8);
    L14:
        if (((Boolean) r8).booleanValue() == true) goto L18;
    L16:
        r2 = false;
    L18:
        return kotlin.coroutines.jvm.internal.a.a(r2);
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r8);
        Throwable r9 = (Throwable) this.L$0;
        if (this.J$0 >= this.$retries) goto L16;
        Function2<Throwable, kotlin.coroutines.c<? super Boolean>, Object> r3 = this.$predicate;
        this.label = 1;
        r8 = r3.invoke(r9, this);
        if (r8 != r0) goto L14;
        return r0;
    }
}
