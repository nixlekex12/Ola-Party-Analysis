package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", l = {332}, m = "invokeSuspend")
final class SequencesKt__SequencesKt$flatMapIndexed$1 extends RestrictedSuspendLambda implements Function2<j<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Function1<Object, Iterator<Object>> $iterator;
    final /* synthetic */ Sequence<Object> $source;
    final /* synthetic */ Function2<Integer, Object, Object> $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    SequencesKt__SequencesKt$flatMapIndexed$1(Sequence<Object> r1, Function2<? super Integer, Object, Object> r2, Function1<Object, ? extends Iterator<Object>> r3, kotlin.coroutines.c<? super SequencesKt__SequencesKt$flatMapIndexed$1> r4) {
        this.$source = r1;
        this.$transform = r2;
        this.$iterator = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r5, @NotNull kotlin.coroutines.c<?> r6) {
        SequencesKt__SequencesKt$flatMapIndexed$1 r0 = new SequencesKt__SequencesKt$flatMapIndexed$1(this.$source, this.$transform, this.$iterator, r6);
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
        return ((SequencesKt__SequencesKt$flatMapIndexed$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r9) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        int r2 = this.I$0;
        Iterator<Object> r3 = (Iterator) this.L$1;
        j r4 = (j) this.L$0;
        kotlin.n.b(r9);
    L11:
        if (r3.hasNext() == false) goto L20;
        Object r5 = r3.next();
        Function2<Integer, Object, Object> r6 = this.$transform;
        int r7 = r2 + 1;
        if (r2 >= 0) goto L15;
        r.v();
    L15:
        Object r8 = r6.invoke(kotlin.coroutines.jvm.internal.a.b(r2), r5);
        Iterator<Object> r10 = this.$iterator.invoke(r8);
        this.L$0 = r4;
        this.L$1 = r3;
        this.I$0 = r7;
        this.label = 1;
        if (r4.d(r10, this) == r0) goto L17;
        r2 = r7;
        goto L11
    L17:
        return r0;
    L20:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r9);
        j r11 = (j) this.L$0;
        r2 = 0;
        r3 = this.$source.iterator();
        r4 = r11;
        goto L11
    }
}
