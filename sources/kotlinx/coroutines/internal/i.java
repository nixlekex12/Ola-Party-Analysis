package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.g2;
import kotlinx.coroutines.k2;
import kotlinx.coroutines.l1;
import kotlinx.coroutines.x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class i {

    @NotNull
    private static final d0 a = null;

    @JvmField
    @NotNull
    public static final d0 b = null;

    static {
        a = new d0("UNDEFINED");
        b = new d0("REUSABLE_CLAIMED");
    }

    public static final /* synthetic */ d0 a() {
        return a;
    }

    @InternalCoroutinesApi
    public static final <T> void b(@NotNull kotlin.coroutines.c<? super T> r6, @NotNull Object r7, @Nullable Function1<? super Throwable, Unit> r8) {
        if ((r6 instanceof h) == false) goto L43;
        h r9 = (h) r6;
        Object r10 = kotlinx.coroutines.a0.b(r7, r8);
        if (r9.d.d0(r9.getContext()) == false) goto L7;
        r9.g = r10;
        r9.c = 1;
        r9.d.b0(r9.getContext(), r9);
        return;
    L7:
        x0 r0 = g2.a.b();
        if (r0.m0() == false) goto L10;
        r9.g = r10;
        r9.c = 1;
        r0.i0(r9);
        return;
    L10:
        r0.k0(true);
        l1 r3 = (l1) r9.getContext().get(l1.d8);     // Catch: Throwable -> L37
        if (r3 != null) goto L14;
    L16:
        boolean r11 = false;
    L17:
        if (r11 == true) goto L35;
        kotlin.coroutines.c<T> r12 = r9.f;     // Catch: Throwable -> L37
        Object r4 = r9.h;     // Catch: Throwable -> L37
        CoroutineContext r5 = r12.getContext();     // Catch: Throwable -> L37
        Object r13 = ThreadContextKt.c(r5, r4);     // Catch: Throwable -> L37
        if (r13 == ThreadContextKt.a) goto L22;
        k2<?> r14 = CoroutineContextKt.g(r12, r5, r13);     // Catch: Throwable -> L37
    L47:
        r9.f.resumeWith(r7);     // Catch: Throwable -> L28
        Unit r15 = Unit.a;     // Catch: Throwable -> L28
        if (r14 != null) goto L26;
    L27:
        ThreadContextKt.a(r5, r13);     // Catch: Throwable -> L37
        goto L35
    L26:
        if (r14.b1() == false) goto L35;
    L28:
        th = move-exception;
        if (r14 != null) goto L31;
    L32:
        ThreadContextKt.a(r5, r13);     // Catch: Throwable -> L37
    L33:
        throw th;     // Catch: Throwable -> L37
    L31:
        if (r14.b1() == false) goto L33;
    L22:
        r14 = null;
    L35:
        if (r0.p0() == true) goto L35;
    L39:
        r0.f0(true);
        return;
    L14:
        if (r3.a() == true) goto L16;
        CancellationException r16 = r3.K();     // Catch: Throwable -> L37
        r9.c(r10, r16);     // Catch: Throwable -> L37
        Result.a r17 = Result.Companion;     // Catch: Throwable -> L37
        r9.resumeWith(Result.m826constructorimpl(kotlin.n.a(r16)));     // Catch: Throwable -> L37
        r11 = true;
    L37:
        th = move-exception;
        r9.h(th, null);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        r0.f0(true);
        throw th;
    L43:
        r6.resumeWith(r7);
    }

    public static /* synthetic */ void c(kotlin.coroutines.c r0, Object r1, Function1 r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        b(r0, r1, r2);
    }

    public static final boolean d(@NotNull h<? super Unit> r5) {
        Unit r0 = Unit.a;
        x0 r1 = g2.a.b();
        if (r1.n0() == false) goto L6;
        return false;
    L6:
        if (r1.m0() == false) goto L8;
        r5.g = r0;
        r5.c = 1;
        r1.i0(r5);
        return true;
    L8:
        r1.k0(true);
        r5.run();     // Catch: Throwable -> L13
    L10:
        if (r1.p0() == true) goto L10;
    L16:
        r1.f0(true);
        return false;
    L13:
        th = move-exception;
        r5.h(th, null);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        r1.f0(true);
        throw th;
    }
}
