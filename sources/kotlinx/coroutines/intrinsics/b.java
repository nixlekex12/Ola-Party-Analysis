package kotlinx.coroutines.intrinsics;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import kotlin.n;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.s1;
import kotlinx.coroutines.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class b {
    public static final <T> void a(@NotNull Function1<? super c<? super T>, ? extends Object> r3, @NotNull c<? super T> r4) {
        c r0 = e.a(r4);
        CoroutineContext r5 = r4.getContext();     // Catch: Throwable -> L13
        Object r1 = ThreadContextKt.c(r5, null);     // Catch: Throwable -> L13
        Object r6 = ((Function1) e0.f(r3, 1)).invoke(r0);     // Catch: Throwable -> L10
        ThreadContextKt.a(r5, r1);     // Catch: Throwable -> L13
        if (r6 == kotlin.coroutines.intrinsics.a.d()) goto L20;
    L15:
        r0.resumeWith(Result.m826constructorimpl(r6));
        return;
    L20:
        return;
    L10:
        th = move-exception;
        ThreadContextKt.a(r5, r1);     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        Result.a r7 = Result.Companion;
        r6 = n.a(th);
        goto L15
    }

    public static final <R, T> void b(@NotNull Function2<? super R, ? super c<? super T>, ? extends Object> r3, R r4, @NotNull c<? super T> r5) {
        c r0 = e.a(r5);
        CoroutineContext r6 = r5.getContext();     // Catch: Throwable -> L13
        Object r1 = ThreadContextKt.c(r6, null);     // Catch: Throwable -> L13
        Object r7 = ((Function2) e0.f(r3, 2)).invoke(r4, r0);     // Catch: Throwable -> L10
        ThreadContextKt.a(r6, r1);     // Catch: Throwable -> L13
        if (r7 == kotlin.coroutines.intrinsics.a.d()) goto L20;
    L15:
        r0.resumeWith(Result.m826constructorimpl(r7));
        return;
    L20:
        return;
    L10:
        th = move-exception;
        ThreadContextKt.a(r6, r1);     // Catch: Throwable -> L13
        throw th;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        Result.a r8 = Result.Companion;
        r7 = n.a(th);
        goto L15
    }

    @Nullable
    public static final <T, R> Object c(@NotNull z<? super T> r3, R r4, @NotNull Function2<? super R, ? super c<? super T>, ? extends Object> r5) {
        Object r6 = ((Function2) e0.f(r5, 2)).invoke(r4, r3);     // Catch: Throwable -> L5
    L8:
        if (r6 == kotlin.coroutines.intrinsics.a.d()) goto L21;
        Object r7 = r3.x0(r6);
        if (r7 == s1.b) goto L21;
        if ((r7 instanceof x) == true) goto L18;
        return s1.h(r7);
    L18:
        throw ((x) r7).a;
    L21:
        return kotlin.coroutines.intrinsics.a.d();
    L5:
        th = move-exception;
        r6 = new x(th, false, 2, null);
        goto L8
    }

    @Nullable
    public static final <T, R> Object d(@NotNull z<? super T> r3, R r4, @NotNull Function2<? super R, ? super c<? super T>, ? extends Object> r5) {
        boolean r0 = false;
        Object r6 = ((Function2) e0.f(r5, 2)).invoke(r4, r3);     // Catch: Throwable -> L5
    L8:
        if (r6 == kotlin.coroutines.intrinsics.a.d()) goto L32;
        Object r7 = r3.x0(r6);
        if (r7 == s1.b) goto L32;
        if ((r7 instanceof x) == false) goto L27;
        Throwable r8 = ((x) r7).a;
        if ((r8 instanceof TimeoutCancellationException) == true) goto L18;
    L19:
        r0 = true;
    L20:
        if (r0 == false) goto L22;
        throw r8;
    L22:
        if ((r6 instanceof x) == false) goto L29;
        throw ((x) r6).a;
    L29:
        return r6;
    L18:
        if (((TimeoutCancellationException) r8).coroutine == r3) goto L20;
    L27:
        r6 = s1.h(r7);
    L32:
        return kotlin.coroutines.intrinsics.a.d();
    L5:
        th = move-exception;
        r6 = new x(th, false, 2, null);
        goto L8
    }
}
