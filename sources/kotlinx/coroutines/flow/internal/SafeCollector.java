package kotlinx.coroutines.flow.internal;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.o1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class SafeCollector<T> extends ContinuationImpl implements kotlinx.coroutines.flow.e<T> {

    @JvmField
    @NotNull
    public final CoroutineContext collectContext;

    @JvmField
    public final int collectContextSize;

    @JvmField
    @NotNull
    public final kotlinx.coroutines.flow.e<T> collector;

    @Nullable
    private kotlin.coroutines.c<? super Unit> completion;

    @Nullable
    private CoroutineContext lastEmissionContext;

    /* JADX WARN: Multi-variable type inference failed */
    public SafeCollector(@NotNull kotlinx.coroutines.flow.e<? super T> r3, @NotNull CoroutineContext r4) {
        super(l.a, EmptyCoroutineContext.INSTANCE);
        this.collector = r3;
        this.collectContext = r4;
        this.collectContextSize = ((Number) r4.fold(0, SafeCollector$collectContextSize$1.INSTANCE)).intValue();
    }

    private final void checkContext(CoroutineContext r2, CoroutineContext r3, T r4) {
        if ((r3 instanceof g) == false) goto L5;
        exceptionTransparencyViolated((g) r3, r4);
    L5:
        SafeCollector_commonKt.a(this, r2);
    }

    private final Object emit(kotlin.coroutines.c<? super Unit> r3, T r4) {
        CoroutineContext r0 = r3.getContext();
        o1.f(r0);
        CoroutineContext r1 = this.lastEmissionContext;
        if (r1 == r0) goto L5;
        checkContext(r0, r1, r4);
        this.lastEmissionContext = r0;
    L5:
        this.completion = r3;
        kotlin.jvm.functions.n r5 = SafeCollectorKt.a();
        kotlinx.coroutines.flow.e<T> r2 = this.collector;
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Intrinsics.f(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object r6 = r5.invoke(r2, r4, this);
        if (Intrinsics.c(r6, kotlin.coroutines.intrinsics.a.d()) == true) goto L8;
        this.completion = null;
    L8:
        return r6;
    }

    private final void exceptionTransparencyViolated(g r4, Object r5) {
        throw new IllegalStateException(kotlin.text.h.f("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + r4.a + ", but then emission attempt of value '" + r5 + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object emit(T r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
        Object r4 = emit(r3, r2);     // Catch: Throwable -> L11
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L7;
        kotlin.coroutines.jvm.internal.e.c(r3);
    L7:
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L10;
        return r4;
    L10:
        return Unit.a;
    L11:
        th = move-exception;
        this.lastEmissionContext = new g(th, r3.getContext());
        throw th;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.jvm.internal.c
    @Nullable
    public kotlin.coroutines.jvm.internal.c getCallerFrame() {
        kotlin.coroutines.c<? super Unit> r0 = this.completion;
        if ((r0 instanceof kotlin.coroutines.jvm.internal.c) == true) goto L7;
        return null;
    L7:
        return (kotlin.coroutines.jvm.internal.c) r0;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.c
    @NotNull
    public CoroutineContext getContext() {
        CoroutineContext r0 = this.lastEmissionContext;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.jvm.internal.c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public Object invokeSuspend(@NotNull Object r4) {
        Throwable r0 = Result.m829exceptionOrNullimpl(r4);
        if (r0 == null) goto L5;
        this.lastEmissionContext = new g(r0, getContext());
    L5:
        kotlin.coroutines.c<? super Unit> r1 = this.completion;
        if (r1 == null) goto L9;
        r1.resumeWith(r4);
    L9:
        return kotlin.coroutines.intrinsics.a.d();
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
