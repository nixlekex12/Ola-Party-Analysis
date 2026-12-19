package kotlinx.coroutines;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TimeoutKt {
    @NotNull
    public static final TimeoutCancellationException a(long r2, @NotNull n0 r4, @NotNull l1 r5) {
        if ((r4 instanceof o0) == false) goto L5;
        o0 r6 = (o0) r4;
    L6:
        if (r6 == null) goto L9;
        kotlin.time.a.C2795a r0 = kotlin.time.a.b;
        String r7 = r6.i(kotlin.time.c.s(r2, DurationUnit.MILLISECONDS));
        if (r7 == null) goto L9;
    L11:
        return new TimeoutCancellationException(r7, r5);
    L9:
        r7 = "Timed out waiting for " + r2 + " ms";
        goto L11
    L5:
        r6 = null;
        goto L6
    }

    private static final <U, T extends U> Object b(i2<U, ? super T> r4, Function2<? super g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r5) {
        o1.e(r4, DelayKt.c(r4.d.getContext()).O(r4.f, r4, r4.getContext()));
        return kotlinx.coroutines.intrinsics.b.d(r4, r4, r5);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlinx.coroutines.i2] */
    @Nullable
    public static final <T> Object c(long r7, @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r9, @NotNull kotlin.coroutines.c<? super T> r10) {
        if ((r10 instanceof TimeoutKt$withTimeoutOrNull$1) == false) goto L7;
        TimeoutKt$withTimeoutOrNull$1 r0 = (TimeoutKt$withTimeoutOrNull$1) r10;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        Ref$ObjectRef r8 = (Ref$ObjectRef) r0.L$1;
        Function2 r12 = (Function2) r0.L$0;
        kotlin.n.b(r11);     // Catch: TimeoutCancellationException -> L14
        return r11;
    L14:
        e = e;
    L32:
        if (e.coroutine != r8.element) goto L34;
        return null;
    L34:
        throw e;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r11);
        if (r7 > 0) goto L21;
        return null;
    L21:
        Ref$ObjectRef r13 = new Ref$ObjectRef();
        r0.L$0 = r9;     // Catch: TimeoutCancellationException -> L29
        r0.L$1 = r13;     // Catch: TimeoutCancellationException -> L29
        r0.J$0 = r7;     // Catch: TimeoutCancellationException -> L29
        r0.label = 1;     // Catch: TimeoutCancellationException -> L29
        ?? r4 = (T) new i2(r7, r0);
        r13.element = r4;     // Catch: TimeoutCancellationException -> L29
        Object r14 = b(r4, r9);     // Catch: TimeoutCancellationException -> L29
        if (r14 != kotlin.coroutines.intrinsics.a.d()) goto L25;
        kotlin.coroutines.jvm.internal.e.c(r0);     // Catch: TimeoutCancellationException -> L29
    L25:
        if (r14 != r2) goto L28;
        return r2;
    L28:
        return r14;
    L29:
        e = e;
        r8 = r13;
    L7:
        r0 = new TimeoutKt$withTimeoutOrNull$1(r10);
        goto L8
    }
}
