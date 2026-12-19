package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1", f = "_Sequences.kt", l = {2348, 2351}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$runningReduce$1 extends RestrictedSuspendLambda implements Function2<j<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Function2<Object, Object, Object> $operation;
    final /* synthetic */ Sequence<Object> $this_runningReduce;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    SequencesKt___SequencesKt$runningReduce$1(Sequence<Object> r1, Function2<Object, Object, Object> r2, kotlin.coroutines.c<? super SequencesKt___SequencesKt$runningReduce$1> r3) {
        this.$this_runningReduce = r1;
        this.$operation = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        SequencesKt___SequencesKt$runningReduce$1 r0 = new SequencesKt___SequencesKt$runningReduce$1(this.$this_runningReduce, this.$operation, r5);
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
        return ((SequencesKt___SequencesKt$runningReduce$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L9;
        if (r1 == 1) goto L6;
        if (r1 == 2) goto L6;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L6:
        Object r2 = this.L$2;
        Iterator<Object> r3 = (Iterator) this.L$1;
        j r4 = (j) this.L$0;
        kotlin.n.b(r8);
    L17:
        if (r3.hasNext() == false) goto L22;
        r2 = this.$operation.invoke(r2, r3.next());
        this.L$0 = r4;
        this.L$1 = r3;
        this.L$2 = r2;
        this.label = 2;
        if (r4.b(r2, this) != r0) goto L17;
        return r0;
    L22:
        return Unit.a;
    L9:
        kotlin.n.b(r8);
        r4 = (j) this.L$0;
        Iterator<Object> r9 = this.$this_runningReduce.iterator();
        if (r9.hasNext() == false) goto L22;
        r2 = r9.next();
        this.L$0 = r4;
        this.L$1 = r9;
        this.L$2 = r2;
        this.label = 1;
        if (r4.b(r2, this) != r0) goto L14;
        return r0;
    L14:
        r3 = r9;
        goto L17
    }
}
