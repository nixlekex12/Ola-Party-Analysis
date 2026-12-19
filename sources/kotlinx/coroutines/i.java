package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class i {
    @NotNull
    public static final <T> l0<T> a(@NotNull g0 r1, @NotNull CoroutineContext r2, @NotNull CoroutineStart r3, @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r4) {
        CoroutineContext r5 = CoroutineContextKt.e(r1, r2);
        if (r3.isLazy() == false) goto L5;
        m0 r6 = new t1(r5, r4);
    L6:
        ((a) r6).a1(r3, r6, r4);
        return (l0<T>) r6;
    L5:
        r6 = new m0(r5, true);
        goto L6
    }

    public static /* synthetic */ l0 b(g0 r0, CoroutineContext r1, CoroutineStart r2, Function2 r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = EmptyCoroutineContext.INSTANCE;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = CoroutineStart.DEFAULT;
    L9:
        return g.a(r0, r1, r2, r3);
    }

    @NotNull
    public static final l1 c(@NotNull g0 r1, @NotNull CoroutineContext r2, @NotNull CoroutineStart r3, @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r4) {
        CoroutineContext r5 = CoroutineContextKt.e(r1, r2);
        if (r3.isLazy() == false) goto L5;
        a r6 = new u1(r5, r4);
    L6:
        r6.a1(r3, r6, r4);
        return r6;
    L5:
        r6 = new c2(r5, true);
        goto L6
    }

    public static /* synthetic */ l1 d(g0 r0, CoroutineContext r1, CoroutineStart r2, Function2 r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = EmptyCoroutineContext.INSTANCE;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = CoroutineStart.DEFAULT;
    L9:
        return g.c(r0, r1, r2, r3);
    }

    @Nullable
    public static final <T> Object e(@NotNull CoroutineContext r8, @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r9, @NotNull kotlin.coroutines.c<? super T> r10) {
        CoroutineContext r0 = r10.getContext();
        CoroutineContext r11 = CoroutineContextKt.d(r0, r8);
        o1.f(r11);
        if (r11 != r0) goto L5;
        kotlinx.coroutines.internal.z r1 = new kotlinx.coroutines.internal.z(r11, r10);
        Object r12 = kotlinx.coroutines.intrinsics.b.c(r1, r1, r9);
    L15:
        if (r12 != kotlin.coroutines.intrinsics.a.d()) goto L17;
        kotlin.coroutines.jvm.internal.e.c(r10);
    L17:
        return r12;
    L5:
        kotlin.coroutines.d.b r2 = kotlin.coroutines.d.b8;
        if (Intrinsics.c(r11.get(r2), r0.get(r2)) == false) goto L13;
        k2 r3 = new k2(r11, r10);
        CoroutineContext r13 = r3.getContext();
        Object r4 = ThreadContextKt.c(r13, null);
        Object r14 = kotlinx.coroutines.intrinsics.b.c(r3, r3, r9);     // Catch: Throwable -> L10
        ThreadContextKt.a(r13, r4);
        r12 = r14;
    L10:
        th = move-exception;
        ThreadContextKt.a(r13, r4);
        throw th;
    L13:
        p0 r5 = new p0(r11, r10);
        kotlinx.coroutines.intrinsics.a.e(r9, r5, r5, null, 4, null);
        r12 = r5.b1();
        goto L15
    }
}
