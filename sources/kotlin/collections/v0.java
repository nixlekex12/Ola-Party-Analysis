package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class v0 extends u0 {
    public v0() {
    }

    @NotNull
    public static <T> Set<T> i(@NotNull Set<? extends T> r3, @NotNull Iterable<? extends T> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "elements");
        Collection<?> r5 = y.C(r4);
        if (r5.isEmpty() == false) goto L7;
        return r.Z0(r3);
    L7:
        if ((r5 instanceof Set) == false) goto L15;
        LinkedHashSet r0 = new LinkedHashSet();
        Iterator<T> r6 = r3.iterator();
    L10:
        if (r6.hasNext() == false) goto L14;
        T r1 = r6.next();
        if (r5.contains(r1) == true) goto L10;
        r0.add(r1);
        goto L10
    L14:
        return r0;
    L15:
        LinkedHashSet r2 = new LinkedHashSet(r3);
        r2.removeAll(r5);
        return r2;
    }

    @NotNull
    public static <T> Set<T> j(@NotNull Set<? extends T> r2, @NotNull Iterable<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "elements");
        Integer r0 = u.x(r3);
        if (r0 == null) goto L5;
        int r1 = r0.intValue();
        int r4 = r2.size() + r1;
    L6:
        LinkedHashSet r5 = new LinkedHashSet(j0.d(r4));
        r5.addAll(r2);
        r.A(r5, r3);
        return r5;
    L5:
        r4 = r2.size() * 2;
        goto L6
    }

    @NotNull
    public static <T> Set<T> k(@NotNull Set<? extends T> r2, T r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        LinkedHashSet r0 = new LinkedHashSet(j0.d(r2.size() + 1));
        r0.addAll(r2);
        r0.add(r3);
        return r0;
    }
}
