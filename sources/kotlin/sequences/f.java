package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f<T, R, E> implements Sequence<E> {

    @NotNull
    private final Sequence<T> a;

    @NotNull
    private final Function1<T, R> b;

    @NotNull
    private final Function1<R, Iterator<E>> c;

    public static final class a implements Iterator<E>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final Iterator<T> a;

        @Nullable
        private Iterator<? extends E> b;
        final /* synthetic */ f<T, R, E> c;

        a(f<T, R, E> r1) {
            this.c = r1;
            this.a = f.c(r1).iterator();
        }

        private final boolean a() {
            Iterator<? extends E> r0 = this.b;
            if (r0 != null) goto L5;
        L7:
            boolean r1 = false;
        L8:
            if (r1 == false) goto L11;
            this.b = null;
        L11:
            if (this.b != null) goto L18;
            if (this.a.hasNext() == false) goto L14;
            T r2 = this.a.next();
            Iterator<? extends E> r3 = (Iterator) f.b(this.c).invoke(f.d(this.c).invoke(r2));
            if (r3.hasNext() == false) goto L11;
            this.b = r3;
            goto L18
        L14:
            return false;
        L18:
            return true;
        L5:
            if (r0.hasNext() == true) goto L7;
            r1 = true;
            goto L8
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return a();
        }

        @Override // java.util.Iterator
        public E next() {
            if (a() == false) goto L7;
            Iterator<? extends E> r0 = this.b;
            Intrinsics.e(r0);
            return r0.next();
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull Sequence<? extends T> r2, @NotNull Function1<? super T, ? extends R> r3, @NotNull Function1<? super R, ? extends Iterator<? extends E>> r4) {
        Intrinsics.checkNotNullParameter(r2, "sequence");
        Intrinsics.checkNotNullParameter(r3, "transformer");
        Intrinsics.checkNotNullParameter(r4, "iterator");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static final /* synthetic */ Function1 b(f r0) {
        return r0.c;
    }

    public static final /* synthetic */ Sequence c(f r0) {
        return r0.a;
    }

    public static final /* synthetic */ Function1 d(f r0) {
        return r0.b;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<E> iterator() {
        return new a(this);
    }
}
