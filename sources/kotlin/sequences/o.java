package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class o<T, R> implements Sequence<R> {

    @NotNull
    private final Sequence<T> a;

    @NotNull
    private final Function1<T, R> b;

    public static final class a implements Iterator<R>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final Iterator<T> a;
        final /* synthetic */ o<T, R> b;

        a(o<T, R> r1) {
            this.b = r1;
            this.a = o.b(r1).iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) o.c(this.b).invoke(this.a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o(@NotNull Sequence<? extends T> r2, @NotNull Function1<? super T, ? extends R> r3) {
        Intrinsics.checkNotNullParameter(r2, "sequence");
        Intrinsics.checkNotNullParameter(r3, "transformer");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ Sequence b(o r0) {
        return r0.a;
    }

    public static final /* synthetic */ Function1 c(o r0) {
        return r0.b;
    }

    @NotNull
    public final <E> Sequence<E> d(@NotNull Function1<? super R, ? extends Iterator<? extends E>> r4) {
        Intrinsics.checkNotNullParameter(r4, "iterator");
        return new f(this.a, this.b, r4);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<R> iterator() {
        return new a(this);
    }
}
