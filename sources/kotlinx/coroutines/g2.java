package kotlinx.coroutines;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class g2 {

    @NotNull
    public static final g2 a = null;

    @NotNull
    private static final ThreadLocal<x0> b = null;

    static {
        a = new g2();
        b = kotlinx.coroutines.internal.h0.a(new kotlinx.coroutines.internal.d0("ThreadLocalEventLoop"));
    }

    private g2() {
    }

    @Nullable
    public final x0 a() {
        return b.get();
    }

    @NotNull
    public final x0 b() {
        ThreadLocal<x0> r0 = b;
        x0 r1 = r0.get();
        if (r1 != null) goto L6;
        x0 r2 = a1.a();
        r0.set(r2);
        return r2;
    L6:
        return r1;
    }

    public final void c() {
        b.set(null);
    }

    public final void d(@NotNull x0 r2) {
        b.set(r2);
    }
}
