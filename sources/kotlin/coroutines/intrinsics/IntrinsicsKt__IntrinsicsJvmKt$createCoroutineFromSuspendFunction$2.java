package kotlin.coroutines.intrinsics;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2 extends ContinuationImpl {
    final /* synthetic */ Function1<c<Object>, Object> $block;
    private int label;

    /* JADX WARN: Multi-variable type inference failed */
    public IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2(c<Object> r1, CoroutineContext r2, Function1<? super c<Object>, ? extends Object> r3) {
        this.$block = r3;
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        super(r1, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    protected Object invokeSuspend(@NotNull Object r3) {
        int r0 = this.label;
        if (r0 == 0) goto L8;
        if (r0 != 1) goto L7;
        this.label = 2;
        n.b(r3);
        return r3;
    L7:
        throw new IllegalStateException("This coroutine had already completed".toString());
    L8:
        this.label = 1;
        n.b(r3);
        return this.$block.invoke(this);
    }
}
