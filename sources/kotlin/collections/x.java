package kotlin.collections;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class x extends w {
    public x() {
    }

    public static <T extends Comparable<? super T>> void y(@NotNull List<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (r2.size() <= 1) goto L6;
        Collections.sort(r2);
        return;
    }

    public static <T> void z(@NotNull List<T> r2, @NotNull Comparator<? super T> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "comparator");
        if (r2.size() <= 1) goto L6;
        Collections.sort(r2, r3);
        return;
    }
}
