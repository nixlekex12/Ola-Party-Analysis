package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e<T> implements Sequence<T> {

    @NotNull
    private final Sequence<T> a;
    private final boolean b;

    @NotNull
    private final Function1<T, Boolean> c;

    public static final class a implements Iterator<T>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final Iterator<T> a;
        private int b;

        @Nullable
        private T c;
        final /* synthetic */ e<T> d;

        a(e<T> r1) {
            this.d = r1;
            this.a = e.d(r1).iterator();
            this.b = -1;
        }

        private final void a() {
        L3:
            if (this.a.hasNext() == false) goto L9;
            T r0 = this.a.next();
            if (((Boolean) e.b(this.d).invoke(r0)).booleanValue() != e.c(this.d)) goto L3;
            this.c = r0;
            int r1 = 1;
        L7:
            this.b = r1;
            return;
        L9:
            r1 = 0;
            goto L7
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b != (-1)) goto L6;
            a();
        L6:
            if (this.b == 1) goto L10;
            return false;
        L10:
            return true;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.b != (-1)) goto L6;
            a();
        L6:
            if (this.b == 0) goto L10;
            T r0 = this.c;
            this.c = null;
            this.b = -1;
            return r0;
        L10:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Sequence<? extends T> r2, boolean r3, @NotNull Function1<? super T, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r2, "sequence");
        Intrinsics.checkNotNullParameter(r4, "predicate");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static final /* synthetic */ Function1 b(e r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean c(e r0) {
        return r0.b;
    }

    public static final /* synthetic */ Sequence d(e r0) {
        return r0.a;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
