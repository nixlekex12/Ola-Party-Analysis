package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.IndexedValue;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h<T> implements Sequence<IndexedValue<? extends T>> {

    @NotNull
    private final Sequence<T> a;

    public static final class a implements Iterator<IndexedValue<? extends T>>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final Iterator<T> a;
        private int b;

        a(h<T> r1) {
            this.a = h.b(r1).iterator();
        }

        @NotNull
        public IndexedValue<T> a() {
            int r1 = this.b;
            this.b = r1 + 1;
            if (r1 >= 0) goto L6;
            r.v();
        L6:
            return new IndexedValue(r1, this.a.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull Sequence<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "sequence");
        this.a = r2;
    }

    public static final /* synthetic */ Sequence b(h r0) {
        return r0.a;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<IndexedValue<T>> iterator() {
        return new a(this);
    }
}
