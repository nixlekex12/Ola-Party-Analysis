package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
@DebugMetadata(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.kt", l = {114}, m = "invokeSuspend")
final class LifecycleCoroutineScope$launchWhenResumed$1 extends SuspendLambda implements Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> $block;
    int label;
    final /* synthetic */ j this$0;

    /* JADX WARN: Multi-variable type inference failed */
    LifecycleCoroutineScope$launchWhenResumed$1(j r1, Function2<? super kotlinx.coroutines.g0, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r2, kotlin.coroutines.c<? super LifecycleCoroutineScope$launchWhenResumed$1> r3) {
        this.this$0 = r1;
        this.$block = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        return new LifecycleCoroutineScope$launchWhenResumed$1(this.this$0, this.$block, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((LifecycleCoroutineScope$launchWhenResumed$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r4) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r4);
    L12:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r4);
        Lifecycle r5 = this.this$0.a();
        Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> r2 = this.$block;
        this.label = 1;
        if (PausingDispatcherKt.b(r5, r2, this) != r0) goto L12;
        return r0;
    }
}
