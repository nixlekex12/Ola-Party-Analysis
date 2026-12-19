package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", l = {955, 957}, m = "invokeSuspend")
@SourceDebugExtension
final class JobSupport$children$1 extends RestrictedSuspendLambda implements Function2<kotlin.sequences.j<? super l1>, kotlin.coroutines.c<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ r1 this$0;

    JobSupport$children$1(r1 r1, kotlin.coroutines.c<? super JobSupport$children$1> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        JobSupport$children$1 r0 = new JobSupport$children$1(this.this$0, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlin.sequences.j<? super l1> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlin.sequences.j<? super l1> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((JobSupport$children$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006d -> B:27:0x0083). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0080 -> B:27:0x0083). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        LockFreeLinkedListNode r2 = (LockFreeLinkedListNode) this.L$2;
        kotlinx.coroutines.internal.o r3 = (kotlinx.coroutines.internal.o) this.L$1;
        kotlin.sequences.j r4 = (kotlin.sequences.j) this.L$0;
        kotlin.n.b(r8);
        JobSupport$children$1 r9 = this;
    L27:
        r2 = r2.j();
    L21:
        if (Intrinsics.c(r2, r3) == true) goto L29;
        if ((r2 instanceof s) == false) goto L27;
        t r5 = ((s) r2).f;
        r9.L$0 = r4;
        r9.L$1 = r3;
        r9.L$2 = r2;
        r9.label = 2;
        if (r4.b(r5, r9) != r0) goto L27;
        return r0;
    L29:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        kotlin.n.b(r8);
        goto L29
    L10:
        kotlin.n.b(r8);
        kotlin.sequences.j r10 = (kotlin.sequences.j) this.L$0;
        Object r6 = this.this$0.p0();
        if ((r6 instanceof s) == false) goto L16;
        t r7 = ((s) r6).f;
        this.label = 1;
        if (r10.b(r7, this) != r0) goto L29;
        return r0;
    L16:
        if ((r6 instanceof f1) == false) goto L29;
        w1 r11 = ((f1) r6).getList();
        if (r11 == null) goto L29;
        Object r12 = r11.i();
        Intrinsics.f(r12, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        LockFreeLinkedListNode r13 = (LockFreeLinkedListNode) r12;
        r4 = r10;
        r9 = this;
        r3 = r11;
        r2 = r13;
        goto L21
    }
}
