package kotlinx.coroutines.sync;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.u;
import kotlin.n;
import kotlinx.coroutines.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MutexKt {

    @NotNull
    private static final d0 a = null;

    @NotNull
    private static final d0 b = null;

    static {
        a = new d0("NO_OWNER");
        b = new d0("ALREADY_LOCKED_BY_OWNER");
    }

    @NotNull
    public static final a a(boolean r1) {
        return new MutexImpl(r1);
    }

    public static /* synthetic */ a b(boolean r0, int r1, Object r2) {
        if ((r1 & 1) == 0) goto L6;
        r0 = false;
    L6:
        return a(r0);
    }

    public static final /* synthetic */ d0 c() {
        return a;
    }

    public static final /* synthetic */ d0 d() {
        return b;
    }

    @Nullable
    public static final <T> Object e(@NotNull a r4, @Nullable Object r5, @NotNull Function0<? extends T> r6, @NotNull kotlin.coroutines.c<? super T> r7) {
        if ((r7 instanceof MutexKt$withLock$1) == false) goto L7;
        MutexKt$withLock$1 r0 = (MutexKt$withLock$1) r7;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        r6 = (Function0) r0.L$2;
        r5 = r0.L$1;
        r4 = (a) r0.L$0;
        n.b(r8);
    L23:
        T r9 = r6.invoke();     // Catch: Throwable -> L20
        u.b(1);
        r4.c(r5);
        u.a(1);
        return r9;
    L20:
        th = move-exception;
        u.b(1);
        r4.c(r5);
        u.a(1);
        throw th;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r8);
        r0.L$0 = r4;
        r0.L$1 = r5;
        r0.L$2 = r6;
        r0.label = 1;
        if (r4.b(r5, r0) != r2) goto L23;
        return r2;
    L7:
        r0 = new MutexKt$withLock$1(r7);
        goto L8
    }
}
