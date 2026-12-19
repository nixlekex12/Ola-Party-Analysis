package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata
@DebugMetadata(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", l = {162}, m = "invokeSuspend")
final class PausingDispatcherKt$whenStateAtLeast$2<T> extends SuspendLambda implements Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super T>, Object> {
    final /* synthetic */ Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super T>, Object> $block;
    final /* synthetic */ Lifecycle.State $minState;
    final /* synthetic */ Lifecycle $this_whenStateAtLeast;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    PausingDispatcherKt$whenStateAtLeast$2(Lifecycle r1, Lifecycle.State r2, Function2<? super kotlinx.coroutines.g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r3, kotlin.coroutines.c<? super PausingDispatcherKt$whenStateAtLeast$2> r4) {
        this.$this_whenStateAtLeast = r1;
        this.$minState = r2;
        this.$block = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r5, @NotNull kotlin.coroutines.c<?> r6) {
        PausingDispatcherKt$whenStateAtLeast$2 r0 = new PausingDispatcherKt$whenStateAtLeast$2(this.$this_whenStateAtLeast, this.$minState, this.$block, r6);
        r0.L$0 = r5;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, Object r2) {
        return invoke(r1, (kotlin.coroutines.c) r2);
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.g0 r1, @Nullable kotlin.coroutines.c<? super T> r2) {
        return ((PausingDispatcherKt$whenStateAtLeast$2) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L12;
        if (r1 != 1) goto L11;
        LifecycleController r2 = (LifecycleController) this.L$0;
        kotlin.n.b(r8);     // Catch: Throwable -> L8
    L19:
        r2.c();
        return r8;
    L8:
        th = th;
    L23:
        r2.c();
        throw th;
    L11:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L12:
        kotlin.n.b(r8);
        l1 r9 = (l1) ((kotlinx.coroutines.g0) this.L$0).F().get(l1.d8);
        if (r9 == null) goto L26;
        v r3 = new v();
        LifecycleController r4 = new LifecycleController(this.$this_whenStateAtLeast, this.$minState, r3.c, r9);
        Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super T>, Object> r10 = this.$block;     // Catch: Throwable -> L21
        this.L$0 = r4;     // Catch: Throwable -> L21
        this.label = 1;     // Catch: Throwable -> L21
        r8 = kotlinx.coroutines.g.g(r3, r10, this);     // Catch: Throwable -> L21
        if (r8 != r0) goto L18;
        return r0;
    L18:
        r2 = r4;
    L21:
        th = th;
        r2 = r4;
        goto L23
    L26:
        throw new IllegalStateException("when[State] methods should have a parent job".toString());
    }
}
