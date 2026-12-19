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
@DebugMetadata(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", f = "_Sequences.kt", l = {2377, 2381}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningReduceIndexed$1 extends RestrictedSuspendLambda implements Function2<j<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ kotlin.jvm.functions.n<Integer, Object, Object, Object> $operation;
    final /* synthetic */ Sequence<Object> $this_runningReduceIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    SequencesKt___SequencesKt$runningReduceIndexed$1(Sequence<Object> r1, kotlin.jvm.functions.n<? super Integer, Object, Object, Object> r2, kotlin.coroutines.c<? super SequencesKt___SequencesKt$runningReduceIndexed$1> r3) {
        this.$this_runningReduceIndexed = r1;
        this.$operation = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        SequencesKt___SequencesKt$runningReduceIndexed$1 r0 = new SequencesKt___SequencesKt$runningReduceIndexed$1(this.$this_runningReduceIndexed, this.$operation, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(j<Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull j<Object> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((SequencesKt___SequencesKt$runningReduceIndexed$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r11) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        int r3 = 1;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        int r2 = this.I$0;
        Object r4 = this.L$2;
        Iterator<Object> r5 = (Iterator) this.L$1;
        j r6 = (j) this.L$0;
        kotlin.n.b(r11);
        r3 = r2;
        Object r7 = r4;
    L17:
        if (r5.hasNext() == false) goto L26;
        kotlin.jvm.functions.n<Integer, Object, Object, Object> r8 = this.$operation;
        int r9 = r3 + 1;
        if (r3 >= 0) goto L21;
        r.v();
    L21:
        Object r10 = r8.invoke(kotlin.coroutines.jvm.internal.a.b(r3), r7, r5.next());
        this.L$0 = r6;
        this.L$1 = r5;
        this.L$2 = r10;
        this.I$0 = r9;
        this.label = 2;
        if (r6.b(r10, this) == r0) goto L23;
        r7 = r10;
        r3 = r9;
        goto L17
    L23:
        return r0;
    L26:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r7 = this.L$2;
        r5 = (Iterator) this.L$1;
        r6 = (j) this.L$0;
        kotlin.n.b(r11);
        goto L17
    L10:
        kotlin.n.b(r11);
        r6 = (j) this.L$0;
        r5 = this.$this_runningReduceIndexed.iterator();
        if (r5.hasNext() == false) goto L26;
        r7 = r5.next();
        this.L$0 = r6;
        this.L$1 = r5;
        this.L$2 = r7;
        this.label = 1;
        if (r6.b(r7, this) != r0) goto L17;
        return r0;
    }
}
