package kotlinx.coroutines.debug.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    @NotNull
    private static final d0 a = null;

    @NotNull
    private static final e b = null;

    @NotNull
    private static final e c = null;

    static {
        a = new d0("REHASH");
        b = new e(null);
        c = new e(Boolean.TRUE);
    }

    public static final /* synthetic */ d0 a() {
        return a;
    }

    public static final /* synthetic */ e b(Object r0) {
        return d(r0);
    }

    public static final /* synthetic */ Void c() {
        return e();
    }

    private static final e d(Object r1) {
        if (r1 != null) goto L5;
        return b;
    L5:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L8;
        return c;
    L8:
        return new e(r1);
    }

    private static final Void e() {
        throw new UnsupportedOperationException("not implemented");
    }
}
