package kotlinx.coroutines.sync;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.u;
import kotlin.n;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SemaphoreKt {
    private static final int a = 0;

    @NotNull
    private static final d0 b = null;

    @NotNull
    private static final d0 c = null;

    @NotNull
    private static final d0 d = null;

    @NotNull
    private static final d0 e = null;
    private static final int f = 0;

    static {
        a = e0.g("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
        b = new d0("PERMIT");
        c = new d0("TAKEN");
        d = new d0("BROKEN");
        e = new d0("CANCELLED");
        f = e0.g("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
    }

    public static final /* synthetic */ c a(long r0, c r2) {
        return h(r0, r2);
    }

    public static final /* synthetic */ d0 b() {
        return d;
    }

    public static final /* synthetic */ d0 c() {
        return e;
    }

    public static final /* synthetic */ int d() {
        return a;
    }

    public static final /* synthetic */ d0 e() {
        return b;
    }

    public static final /* synthetic */ int f() {
        return f;
    }

    public static final /* synthetic */ d0 g() {
        return c;
    }

    private static final c h(long r2, c r4) {
        return new c(r2, r4, 0);
    }

    @Nullable
    public static final <T> Object i(@NotNull b r4, @NotNull Function0<? extends T> r5, @NotNull kotlin.coroutines.c<? super T> r6) {
        if ((r6 instanceof SemaphoreKt$withPermit$1) == false) goto L7;
        SemaphoreKt$withPermit$1 r0 = (SemaphoreKt$withPermit$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        r5 = (Function0) r0.L$1;
        r4 = (b) r0.L$0;
        n.b(r7);
    L23:
        T r8 = r5.invoke();     // Catch: Throwable -> L20
        u.b(1);
        r4.release();
        u.a(1);
        return r8;
    L20:
        th = move-exception;
        u.b(1);
        r4.release();
        u.a(1);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r7);
        r0.L$0 = r4;
        r0.L$1 = r5;
        r0.label = 1;
        if (r4.a(r0) != r2) goto L23;
        return r2;
    L7:
        r0 = new SemaphoreKt$withPermit$1(r6);
        goto L8
    }
}
