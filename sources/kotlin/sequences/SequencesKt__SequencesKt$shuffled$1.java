package kotlin.sequences;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", f = "Sequences.kt", l = {145}, m = "invokeSuspend")
final class SequencesKt__SequencesKt$shuffled$1 extends RestrictedSuspendLambda implements Function2<j<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Random $random;
    final /* synthetic */ Sequence<Object> $this_shuffled;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    SequencesKt__SequencesKt$shuffled$1(Sequence<Object> r1, Random r2, kotlin.coroutines.c<? super SequencesKt__SequencesKt$shuffled$1> r3) {
        this.$this_shuffled = r1;
        this.$random = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        SequencesKt__SequencesKt$shuffled$1 r0 = new SequencesKt__SequencesKt$shuffled$1(this.$this_shuffled, this.$random, r5);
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
        return ((SequencesKt__SequencesKt$shuffled$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        List r2 = (List) this.L$1;
        j r3 = (j) this.L$0;
        kotlin.n.b(r8);
    L11:
        if ((!r2.isEmpty()) == false) goto L19;
        int r4 = this.$random.nextInt(r2.size());
        Object r5 = r.J(r2);
        if (r4 >= r2.size()) goto L15;
        r5 = r2.set(r4, r5);
    L15:
        this.L$0 = r3;
        this.L$1 = r2;
        this.label = 1;
        if (r3.b(r5, this) != r0) goto L11;
        return r0;
    L19:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r8);
        j r9 = (j) this.L$0;
        r2 = k.D(this.$this_shuffled);
        r3 = r9;
        goto L11
    }
}
