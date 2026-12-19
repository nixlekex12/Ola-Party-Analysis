package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class e0<T> implements Iterable<IndexedValue<? extends T>>, kotlin.jvm.internal.markers.a {

    @NotNull
    private final Function0<Iterator<T>> a;

    /* JADX WARN: Multi-variable type inference failed */
    public e0(@NotNull Function0<? extends Iterator<? extends T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "iteratorFactory");
        this.a = r2;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<IndexedValue<T>> iterator() {
        return new f0(this.a.invoke());
    }
}
