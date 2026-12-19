package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFold$1", f = "_Sequences.kt", l = {2290, 2294}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningFold$1 extends RestrictedSuspendLambda implements Function2<j<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Object $initial;
    final /* synthetic */ Function2<Object, Object, Object> $operation;
    final /* synthetic */ Sequence<Object> $this_runningFold;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    SequencesKt___SequencesKt$runningFold$1(Object r1, Sequence<Object> r2, Function2<Object, Object, Object> r3, kotlin.coroutines.c<? super SequencesKt___SequencesKt$runningFold$1> r4) {
        this.$initial = r1;
        this.$this_runningFold = r2;
        this.$operation = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r5, @NotNull kotlin.coroutines.c<?> r6) {
        SequencesKt___SequencesKt$runningFold$1 r0 = new SequencesKt___SequencesKt$runningFold$1(this.$initial, this.$this_runningFold, this.$operation, r6);
        r0.L$0 = r5;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(j<Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull j<Object> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((SequencesKt___SequencesKt$runningFold$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        Iterator<Object> r2 = (Iterator) this.L$2;
        Object r3 = this.L$1;
        j r4 = (j) this.L$0;
        kotlin.n.b(r8);
        Object r9 = r3;
    L16:
        if (r2.hasNext() == false) goto L21;
        Object r5 = r2.next();
        r9 = this.$operation.invoke(r9, r5);
        this.L$0 = r4;
        this.L$1 = r9;
        this.L$2 = r2;
        this.label = 2;
        if (r4.b(r9, this) != r0) goto L16;
        return r0;
    L21:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        j r6 = (j) this.L$0;
        kotlin.n.b(r8);
    L13:
        r9 = this.$initial;
        r4 = r6;
        r2 = this.$this_runningFold.iterator();
        goto L16
    L10:
        kotlin.n.b(r8);
        r6 = (j) this.L$0;
        Object r10 = this.$initial;
        this.L$0 = r6;
        this.label = 1;
        if (r6.b(r10, this) != r0) goto L13;
        return r0;
    }
}
