package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b1 {

    @NotNull
    private static final kotlinx.coroutines.internal.d0 a = null;

    @NotNull
    private static final kotlinx.coroutines.internal.d0 b = null;

    static {
        a = new kotlinx.coroutines.internal.d0("REMOVED_TASK");
        b = new kotlinx.coroutines.internal.d0("CLOSED_EMPTY");
    }

    public static final /* synthetic */ kotlinx.coroutines.internal.d0 a() {
        return b;
    }

    public static final /* synthetic */ kotlinx.coroutines.internal.d0 b() {
        return a;
    }

    public static final long c(long r2) {
        return r2 / 1000000;
    }

    public static final long d(long r3) {
        if (r3 > 0) goto L6;
        return 0;
    L6:
        if (r3 < 9223372036854L) goto L9;
        return Long.MAX_VALUE;
    L9:
        return 1000000 * r3;
    }
}
