package kotlin;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class d<T, R> extends c<T, R> implements kotlin.coroutines.c<R> {

    @NotNull
    private kotlin.jvm.functions.n<? super c<?, ?>, Object, ? super kotlin.coroutines.c<Object>, ? extends Object> a;

    @Nullable
    private Object b;

    @Nullable
    private kotlin.coroutines.c<Object> c;

    @NotNull
    private Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull kotlin.jvm.functions.n<? super c<T, R>, ? super T, ? super kotlin.coroutines.c<? super R>, ? extends Object> r2, T r3) {
        Intrinsics.checkNotNullParameter(r2, "block");
        super(null);
        this.a = r2;
        this.b = r3;
        Intrinsics.f(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.c = this;
        this.d = b.a();
    }

    @Override // kotlin.c
    @Nullable
    public Object b(T r2, @NotNull kotlin.coroutines.c<? super R> r3) {
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.c = r3;
        this.b = r2;
        Object r4 = kotlin.coroutines.intrinsics.a.d();
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r3);
    L5:
        return r4;
    }

    public final R c() {
    L2:
        R r0 = (R) this.d;
        kotlin.coroutines.c<Object> r1 = this.c;
        if (r1 == null) goto L4;
        if (Result.m828equalsimpl0(b.a(), r0) == false) goto L15;
        kotlin.jvm.functions.n<? super c<?, ?>, Object, ? super kotlin.coroutines.c<Object>, ? extends Object> r2 = this.a;     // Catch: Throwable -> L12
        Object r3 = this.b;     // Catch: Throwable -> L12
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlin.Function3<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.startCoroutineUninterceptedOrReturn, P of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.startCoroutineUninterceptedOrReturn, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.startCoroutineUninterceptedOrReturn>, kotlin.Any?>");     // Catch: Throwable -> L12
        Object r4 = ((kotlin.jvm.functions.n) e0.f(r2, 3)).invoke(this, r3, r1);     // Catch: Throwable -> L12
        if (r4 == kotlin.coroutines.intrinsics.a.d()) goto L2;
    L14:
        r0 = (R) Result.m826constructorimpl(r4);
    L16:
        r1.resumeWith(r0);
    L12:
        th = move-exception;
        Result.a r5 = Result.Companion;
        r4 = n.a(th);
        goto L14
    L15:
        this.d = b.a();
        goto L16
    L4:
        n.b(r0);
        return r0;
    }

    @Override // kotlin.coroutines.c
    @NotNull
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // kotlin.coroutines.c
    public void resumeWith(@NotNull Object r2) {
        this.c = null;
        this.d = r2;
    }
}
