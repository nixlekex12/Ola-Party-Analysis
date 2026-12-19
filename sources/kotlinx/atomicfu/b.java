package kotlinx.atomicfu;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@JvmName
public final class b {
    @NotNull
    public static final a a(boolean r1) {
        return b(r1, f.a.a);
    }

    @NotNull
    public static final a b(boolean r1, @NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "trace");
        return new a(r1, r2);
    }

    @NotNull
    public static final c c(int r1) {
        return d(r1, f.a.a);
    }

    @NotNull
    public static final c d(int r1, @NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "trace");
        return new c(r1, r2);
    }

    @NotNull
    public static final d e(long r1) {
        return f(r1, f.a.a);
    }

    @NotNull
    public static final d f(long r1, @NotNull f r3) {
        Intrinsics.checkNotNullParameter(r3, "trace");
        return new d(r1, r3);
    }

    @NotNull
    public static final <T> e<T> g(T r1) {
        return h(r1, f.a.a);
    }

    @NotNull
    public static final <T> e<T> h(T r1, @NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "trace");
        return new e(r1, r2);
    }
}
