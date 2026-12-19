package kotlinx.coroutines;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class r0 {
    public static final <T> void a(@NotNull q0<? super T> r3, int r4) {
        kotlin.coroutines.c<? super T> r0 = r3.d();
        if (r4 != 4) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
    L15:
        d(r3, r0, r1);
        return;
    L8:
        if ((r0 instanceof kotlinx.coroutines.internal.h) == false) goto L15;
        if (b(r4) != b(r3.c)) goto L15;
        CoroutineDispatcher r5 = ((kotlinx.coroutines.internal.h) r0).d;
        CoroutineContext r2 = r0.getContext();
        if (r5.d0(r2) == false) goto L14;
        r5.b0(r2, r3);
        return;
    L14:
        e(r3);
        return;
    L5:
        r1 = false;
        goto L6
    }

    public static final boolean b(int r2) {
        if (r2 != 1) goto L5;
        return true;
    L5:
        if (r2 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    public static final boolean c(int r1) {
        if (r1 != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public static final <T> void d(@NotNull q0<? super T> r3, @NotNull kotlin.coroutines.c<? super T> r4, boolean r5) {
        Object r0 = r3.i();
        Throwable r1 = r3.e(r0);
        if (r1 == null) goto L5;
        Result.a r6 = Result.Companion;
        Object r7 = kotlin.n.a(r1);
    L6:
        Object r8 = Result.m826constructorimpl(r7);
        if (r5 == false) goto L23;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        kotlinx.coroutines.internal.h r9 = (kotlinx.coroutines.internal.h) r4;
        kotlin.coroutines.c<T> r10 = r9.f;
        Object r2 = r9.h;
        CoroutineContext r11 = r10.getContext();
        Object r12 = ThreadContextKt.c(r11, r2);
        if (r12 == ThreadContextKt.a) goto L11;
        k2<?> r13 = CoroutineContextKt.g(r10, r11, r12);
    L25:
        r9.f.resumeWith(r8);     // Catch: Throwable -> L17
        Unit r14 = Unit.a;     // Catch: Throwable -> L17
        if (r13 != null) goto L15;
    L16:
        ThreadContextKt.a(r11, r12);
        return;
    L15:
        if (r13.b1() == true) goto L16;
        return;
    L17:
        th = move-exception;
        if (r13 != null) goto L20;
    L21:
        ThreadContextKt.a(r11, r12);
    L22:
        throw th;
    L20:
        if (r13.b1() == false) goto L22;
    L11:
        r13 = null;
        goto L25
    L23:
        r4.resumeWith(r8);
        return;
    L5:
        Result.a r15 = Result.Companion;
        r7 = r3.g(r0);
        goto L6
    }

    private static final void e(q0<?> r4) {
        x0 r0 = g2.a.b();
        if (r0.m0() == false) goto L5;
        r0.i0(r4);
        return;
    L5:
        r0.k0(true);
        d(r4, r4.d(), true);     // Catch: Throwable -> L10
    L7:
        if (r0.p0() == true) goto L7;
    L13:
        r0.f0(true);
        return;
    L10:
        th = move-exception;
        r4.h(th, null);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r0.f0(true);
        throw th;
    }
}
