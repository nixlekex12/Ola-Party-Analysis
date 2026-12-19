package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import kotlin.Result;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public abstract class BaseContinuationImpl implements kotlin.coroutines.c<Object>, c, Serializable {

    @Nullable
    private final kotlin.coroutines.c<Object> completion;

    public BaseContinuationImpl(@Nullable kotlin.coroutines.c<Object> r1) {
        this.completion = r1;
    }

    @NotNull
    public kotlin.coroutines.c<Unit> create(@Nullable Object r1, @NotNull kotlin.coroutines.c<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @NotNull
    public kotlin.coroutines.c<Unit> create(@NotNull kotlin.coroutines.c<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // kotlin.coroutines.jvm.internal.c
    @Nullable
    public c getCallerFrame() {
        kotlin.coroutines.c<Object> r0 = this.completion;
        if ((r0 instanceof c) == true) goto L7;
        return null;
    L7:
        return (c) r0;
    }

    @Nullable
    public final kotlin.coroutines.c<Object> getCompletion() {
        return this.completion;
    }

    @Override // kotlin.coroutines.c
    @NotNull
    public abstract /* synthetic */ CoroutineContext getContext();

    @Override // kotlin.coroutines.jvm.internal.c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return d.d(this);
    }

    @Nullable
    protected abstract Object invokeSuspend(@NotNull Object r1);

    protected void releaseIntercepted() {
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(@NotNull Object r4) {
        kotlin.coroutines.c<Object> r0 = this;
    L3:
        e.b(r0);
        BaseContinuationImpl r1 = (BaseContinuationImpl) r0;
        kotlin.coroutines.c<Object> r2 = r1.completion;
        Intrinsics.e(r2);
        Object r5 = r1.invokeSuspend(r4);     // Catch: Throwable -> L9
        if (r5 == kotlin.coroutines.intrinsics.a.d()) goto L6;
        r4 = Result.m826constructorimpl(r5);     // Catch: Throwable -> L9
    L11:
        r1.releaseIntercepted();
        if ((r2 instanceof BaseContinuationImpl) == false) goto L14;
        r0 = r2;
        goto L3
    L14:
        r2.resumeWith(r4);
        return;
    L6:
        return;
    L9:
        th = move-exception;
        Result.a r3 = Result.Companion;
        r4 = Result.m826constructorimpl(n.a(th));
        goto L11
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("Continuation at ");
        Object r1 = getStackTraceElement();
        if (r1 != null) goto L6;
        r1 = getClass().getName();
    L6:
        r0.append(r1);
        return r0.toString();
    }
}
