package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class h {
    public static final <T> T a(@NotNull CoroutineContext r4, @NotNull Function2<? super g0, ? super kotlin.coroutines.c<? super T>, ? extends Object> r5) throws InterruptedException {
        Thread r0 = Thread.currentThread();
        kotlin.coroutines.d r1 = (kotlin.coroutines.d) r4.get(kotlin.coroutines.d.b8);
        if (r1 != null) goto L6;
        x0 r2 = g2.a.b();
        d1 r3 = d1.a;
        r4 = r4.plus(r2);
    L19:
        e r6 = new e(CoroutineContextKt.e(r3, r4), r0, r2);
        r6.a1(CoroutineStart.DEFAULT, r6, r5);
        return (T) r6.b1();
    L6:
        x0 r7 = null;
        if ((r1 instanceof x0) == false) goto L9;
        x0 r8 = (x0) r1;
    L10:
        if (r8 != null) goto L12;
    L17:
        r2 = g2.a.a();
    L18:
        r3 = d1.a;
        goto L19
    L12:
        if (r8.q0() == false) goto L14;
        r7 = r8;
    L14:
        if (r7 == null) goto L17;
        r2 = r7;
        goto L18
    L9:
        r8 = null;
        goto L10
    }

    public static /* synthetic */ Object b(CoroutineContext r0, Function2 r1, int r2, Object r3) throws InterruptedException {
        if ((r2 & 1) == 0) goto L6;
        r0 = EmptyCoroutineContext.INSTANCE;
    L6:
        return g.e(r0, r1);
    }
}
