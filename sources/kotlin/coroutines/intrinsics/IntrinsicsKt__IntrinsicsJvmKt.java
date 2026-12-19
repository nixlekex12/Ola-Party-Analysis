package kotlin.coroutines.intrinsics;

import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class IntrinsicsKt__IntrinsicsJvmKt {
    public IntrinsicsKt__IntrinsicsJvmKt() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin
    @NotNull
    public static <T> c<Unit> a(@NotNull final Function1<? super c<? super T>, ? extends Object> r2, @NotNull c<? super T> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "completion");
        final c<?> r4 = e.a(r3);
        if ((r2 instanceof BaseContinuationImpl) == true) goto L10;
        final CoroutineContext r0 = r4.getContext();
        if (r0 != EmptyCoroutineContext.INSTANCE) goto L9;
        return new IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1(r4, r2);
    L9:
        return new IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$2(r4, r0, r2);
    L10:
        return ((BaseContinuationImpl) r2).create(r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin
    @NotNull
    public static <R, T> c<Unit> b(@NotNull final Function2<? super R, ? super c<? super T>, ? extends Object> r2, final R r3, @NotNull c<? super T> r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r4, "completion");
        final c<?> r5 = e.a(r4);
        if ((r2 instanceof BaseContinuationImpl) == true) goto L10;
        final CoroutineContext r0 = r5.getContext();
        if (r0 != EmptyCoroutineContext.INSTANCE) goto L9;
        return new IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3(r5, r2, r3);
    L9:
        return new IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4(r5, r0, r2, r3);
    L10:
        return ((BaseContinuationImpl) r2).create(r3, r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin
    @NotNull
    public static <T> c<T> c(@NotNull c<? super T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if ((r1 instanceof ContinuationImpl) == false) goto L5;
        ContinuationImpl r0 = (ContinuationImpl) r1;
    L6:
        if (r0 == null) goto L12;
        c<T> r2 = (c<T>) r0.intercepted();
        if (r2 != null) goto L11;
        return r1;
    L11:
        return r2;
    L12:
        return r1;
    L5:
        r0 = null;
        goto L6
    }
}
