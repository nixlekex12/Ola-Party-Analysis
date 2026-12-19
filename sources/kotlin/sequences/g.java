package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class g<T> implements Sequence<T> {

    @NotNull
    private final Function0<T> a;

    @NotNull
    private final Function1<T, T> b;

    public static final class a implements Iterator<T>, kotlin.jvm.internal.markers.a {

        @Nullable
        private T a;
        private int b;
        final /* synthetic */ g<T> c;

        a(g<T> r1) {
            this.c = r1;
            this.b = -2;
        }

        private final void a() {
            if (this.b != (-2)) goto L5;
            T r0 = (T) g.b(this.c).invoke();
        L6:
            this.a = r0;
            if (r0 != null) goto L9;
            int r1 = 0;
        L10:
            this.b = r1;
            return;
        L9:
            r1 = 1;
            goto L10
        L5:
            Function1 r2 = g.c(this.c);
            T r3 = this.a;
            Intrinsics.e(r3);
            r0 = (T) r2.invoke(r3);
            goto L6
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b >= 0) goto L6;
            a();
        L6:
            if (this.b == 1) goto L10;
            return false;
        L10:
            return true;
        }

        @Override // java.util.Iterator
        @NotNull
        public T next() {
            if (this.b >= 0) goto L6;
            a();
        L6:
            if (this.b == 0) goto L10;
            T r0 = this.a;
            Intrinsics.f(r0, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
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
    public g(@NotNull Function0<? extends T> r2, @NotNull Function1<? super T, ? extends T> r3) {
        Intrinsics.checkNotNullParameter(r2, "getInitialValue");
        Intrinsics.checkNotNullParameter(r3, "getNextValue");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ Function0 b(g r0) {
        return r0.a;
    }

    public static final /* synthetic */ Function1 c(g r0) {
        return r0.b;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
