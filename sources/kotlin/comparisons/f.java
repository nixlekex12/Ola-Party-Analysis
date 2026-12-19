package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class f implements Comparator<Comparable<? super Object>> {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    public int a(@NotNull Comparable<Object> r2, @NotNull Comparable<Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "a");
        Intrinsics.checkNotNullParameter(r3, "b");
        return r2.compareTo(r3);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Comparable<? super Object> r1, Comparable<? super Object> r2) {
        return a(r1, r2);
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<Comparable<? super Object>> reversed() {
        return g.a;
    }
}
