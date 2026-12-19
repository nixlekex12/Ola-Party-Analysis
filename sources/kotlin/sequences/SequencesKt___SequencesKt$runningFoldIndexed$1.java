package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", f = "_Sequences.kt", l = {2318, 2323}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningFoldIndexed$1 extends RestrictedSuspendLambda implements Function2<j<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Object $initial;
    final /* synthetic */ kotlin.jvm.functions.n<Integer, Object, Object, Object> $operation;
    final /* synthetic */ Sequence<Object> $this_runningFoldIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    SequencesKt___SequencesKt$runningFoldIndexed$1(Object r1, Sequence<Object> r2, kotlin.jvm.functions.n<? super Integer, Object, Object, Object> r3, kotlin.coroutines.c<? super SequencesKt___SequencesKt$runningFoldIndexed$1> r4) {
        this.$initial = r1;
        this.$this_runningFoldIndexed = r2;
        this.$operation = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r5, @NotNull kotlin.coroutines.c<?> r6) {
        SequencesKt___SequencesKt$runningFoldIndexed$1 r0 = new SequencesKt___SequencesKt$runningFoldIndexed$1(this.$initial, this.$this_runningFoldIndexed, this.$operation, r6);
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
        return ((SequencesKt___SequencesKt$runningFoldIndexed$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r10) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        int r2 = this.I$0;
        Iterator<Object> r3 = (Iterator) this.L$2;
        Object r4 = this.L$1;
        j r5 = (j) this.L$0;
        kotlin.n.b(r10);
        int r11 = r2;
        Object r6 = r4;
    L16:
        if (r3.hasNext() == false) goto L25;
        Object r7 = r3.next();
        kotlin.jvm.functions.n<Integer, Object, Object, Object> r8 = this.$operation;
        int r9 = r11 + 1;
        if (r11 >= 0) goto L20;
        r.v();
    L20:
        Object r12 = r8.invoke(kotlin.coroutines.jvm.internal.a.b(r11), r6, r7);
        this.L$0 = r5;
        this.L$1 = r12;
        this.L$2 = r3;
        this.I$0 = r9;
        this.label = 2;
        if (r5.b(r12, this) == r0) goto L22;
        r6 = r12;
        r11 = r9;
        goto L16
    L22:
        return r0;
    L25:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        j r13 = (j) this.L$0;
        kotlin.n.b(r10);
    L13:
        r11 = 0;
        Object r14 = this.$initial;
        r5 = r13;
        r6 = r14;
        r3 = this.$this_runningFoldIndexed.iterator();
        goto L16
    L10:
        kotlin.n.b(r10);
        r13 = (j) this.L$0;
        Object r15 = this.$initial;
        this.L$0 = r13;
        this.label = 1;
        if (r13.b(r15, this) != r0) goto L13;
        return r0;
    }
}
