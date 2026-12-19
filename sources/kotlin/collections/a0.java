package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class a0 extends z {
    public a0() {
    }

    @NotNull
    public static <R> List<R> T(@NotNull Iterable<?> r1, @NotNull Class<R> r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "klass");
        return (List) U(r1, new ArrayList(), r2);
    }

    @NotNull
    public static final <C extends Collection<? super R>, R> C U(@NotNull Iterable<?> r2, @NotNull C r3, @NotNull Class<R> r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "destination");
        Intrinsics.checkNotNullParameter(r4, "klass");
        Iterator<?> r5 = r2.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Object r0 = r5.next();
        if (r4.isInstance(r0) == false) goto L4;
        r3.add(r0);
        goto L4
    L8:
        return r3;
    }

    public static <T> void V(@NotNull List<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Collections.reverse(r1);
    }
}
