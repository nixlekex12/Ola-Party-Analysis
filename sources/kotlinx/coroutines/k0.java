package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k0 {
    private static final boolean a = false;

    @NotNull
    private static final n0 b = null;

    static {
        a = kotlinx.coroutines.internal.e0.f("kotlinx.coroutines.main.delay", false);
        b = b();
    }

    @NotNull
    public static final n0 a() {
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final n0 b() {
        if (a == false) goto L5;
        v1 r0 = s0.c();
        if (kotlinx.coroutines.internal.u.c(r0) == true) goto L13;
        if ((r0 instanceof n0) == false) goto L13;
        return (n0) r0;
    L13:
        return j0.j;
    L5:
        return j0.j;
    }
}
