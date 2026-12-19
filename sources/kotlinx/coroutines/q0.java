package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public abstract class q0<T> extends kotlinx.coroutines.scheduling.g {

    @JvmField
    public int c;

    public q0(int r1) {
        this.c = r1;
    }

    public void c(@Nullable Object r1, @NotNull Throwable r2) {
    }

    @NotNull
    public abstract kotlin.coroutines.c<T> d();

    @Nullable
    public Throwable e(@Nullable Object r3) {
        if ((r3 instanceof x) == false) goto L5;
        x r4 = (x) r3;
    L6:
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.a;
    L5:
        r4 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T g(@Nullable Object r1) {
        return r1;
    }

    public final void h(@Nullable Throwable r3, @Nullable Throwable r4) {
        if (r3 != null) goto L5;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r3 == null) goto L8;
        if (r4 == null) goto L8;
        kotlin.e.a(r3, r4);
    L8:
        if (r3 != null) goto L10;
        r3 = r4;
    L10:
        Intrinsics.e(r3);
        d0.a(d().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", r3));
    }

    @Nullable
    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        kotlinx.coroutines.scheduling.h r0 = this.b;
        kotlin.coroutines.c<T> r1 = d();     // Catch: Throwable -> L38
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");     // Catch: Throwable -> L38
        kotlinx.coroutines.internal.h r2 = (kotlinx.coroutines.internal.h) r1;     // Catch: Throwable -> L38
        kotlin.coroutines.c<T> r3 = r2.f;     // Catch: Throwable -> L38
        Object r4 = r2.h;     // Catch: Throwable -> L38
        CoroutineContext r5 = r3.getContext();     // Catch: Throwable -> L38
        Object r6 = ThreadContextKt.c(r5, r4);     // Catch: Throwable -> L38
        if (r6 == ThreadContextKt.a) goto L7;
        k2<?> r7 = CoroutineContextKt.g(r3, r5, r6);     // Catch: Throwable -> L38
    L48:
        CoroutineContext r8 = r3.getContext();     // Catch: Throwable -> L32
        Object r9 = i();     // Catch: Throwable -> L32
        Throwable r10 = e(r9);     // Catch: Throwable -> L32
        if (r10 == null) goto L11;
    L13:
        l1 r11 = null;
    L14:
        if (r11 != null) goto L16;
    L19:
        if (r10 == null) goto L21;
        Result.a r12 = Result.Companion;     // Catch: Throwable -> L32
        Object r13 = Result.m826constructorimpl(kotlin.n.a(r10));     // Catch: Throwable -> L32
    L18:
        r3.resumeWith(r13);     // Catch: Throwable -> L32
        Unit r14 = Unit.a;     // Catch: Throwable -> L32
        if (r7 != null) goto L25;
    L26:
        ThreadContextKt.a(r5, r6);     // Catch: Throwable -> L38
    L45:
        r0.a();     // Catch: Throwable -> L29
        Object r15 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L29
    L31:
        h(null, Result.m829exceptionOrNullimpl(r15));
        return;
    L29:
        th = move-exception;
        Result.a r16 = Result.Companion;
        r15 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L31
    L25:
        if (r7.b1() == false) goto L45;
    L21:
        Result.a r17 = Result.Companion;     // Catch: Throwable -> L32
        r13 = Result.m826constructorimpl(g(r9));     // Catch: Throwable -> L32
        goto L18
    L16:
        if (r11.a() == true) goto L19;
        CancellationException r18 = r11.K();     // Catch: Throwable -> L32
        c(r9, r18);     // Catch: Throwable -> L32
        Result.a r19 = Result.Companion;     // Catch: Throwable -> L32
        r13 = Result.m826constructorimpl(kotlin.n.a(r18));     // Catch: Throwable -> L32
        goto L18
    L11:
        if (r0.b(this.c) == false) goto L13;
        r11 = (l1) r8.get(l1.d8);     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        if (r7 != null) goto L35;
    L36:
        ThreadContextKt.a(r5, r6);     // Catch: Throwable -> L38
    L37:
        throw th;     // Catch: Throwable -> L38
    L35:
        if (r7.b1() == false) goto L37;
    L7:
        r7 = null;
    L38:
        th = move-exception;
        Result.a r20 = Result.Companion;     // Catch: Throwable -> L41
        r0.a();     // Catch: Throwable -> L41
        Object r21 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L41
    L43:
        h(th, Result.m829exceptionOrNullimpl(r21));
        return;
    L41:
        th = move-exception;
        Result.a r22 = Result.Companion;
        r21 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L43
    }
}
