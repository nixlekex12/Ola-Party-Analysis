package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2", f = "_Sequences.kt", l = {2855}, m = "invokeSuspend")
final class SequencesKt___SequencesKt$zipWithNext$2 extends RestrictedSuspendLambda implements Function2<j<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Sequence<Object> $this_zipWithNext;
    final /* synthetic */ Function2<Object, Object, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    SequencesKt___SequencesKt$zipWithNext$2(Sequence<Object> r1, Function2<Object, Object, Object> r2, kotlin.coroutines.c<? super SequencesKt___SequencesKt$zipWithNext$2> r3) {
        this.$this_zipWithNext = r1;
        this.$transform = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        SequencesKt___SequencesKt$zipWithNext$2 r0 = new SequencesKt___SequencesKt$zipWithNext$2(this.$this_zipWithNext, this.$transform, r5);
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
        return ((SequencesKt___SequencesKt$zipWithNext$2) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        Object r2 = this.L$2;
        Iterator<Object> r3 = (Iterator) this.L$1;
        j r4 = (j) this.L$0;
        kotlin.n.b(r8);
        Object r9 = r2;
    L15:
        if (r3.hasNext() == false) goto L21;
        Object r5 = r3.next();
        Object r10 = this.$transform.invoke(r9, r5);
        this.L$0 = r4;
        this.L$1 = r3;
        this.L$2 = r5;
        this.label = 1;
        if (r4.b(r10, this) == r0) goto L18;
        r9 = r5;
        goto L15
    L18:
        return r0;
    L21:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r8);
        j r11 = (j) this.L$0;
        Iterator<Object> r6 = this.$this_zipWithNext.iterator();
        if (r6.hasNext() == false) goto L11;
        r4 = r11;
        r9 = r6.next();
        r3 = r6;
        goto L15
    L11:
        return Unit.a;
    }
}
