package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class g implements Comparator<Comparable<? super Object>> {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    public int a(@NotNull Comparable<Object> r2, @NotNull Comparable<Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "a");
        Intrinsics.checkNotNullParameter(r3, "b");
        return r3.compareTo(r2);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Comparable<? super Object> r1, Comparable<? super Object> r2) {
        return a(r1, r2);
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<Comparable<? super Object>> reversed() {
        return f.a;
    }
}
