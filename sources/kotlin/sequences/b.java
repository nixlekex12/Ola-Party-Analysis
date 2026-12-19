package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class b<T> implements Sequence<T>, c<T> {

    @NotNull
    private final Sequence<T> a;
    private final int b;

    public static final class a implements Iterator<T>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final Iterator<T> a;
        private int b;

        a(b<T> r2) {
            this.a = b.c(r2).iterator();
            this.b = b.b(r2);
        }

        private final void a() {
        L3:
            if (this.b <= 0) goto L7;
            if (this.a.hasNext() == false) goto L10;
            this.a.next();
            this.b--;
            goto L3
        L10:
            return;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            return this.a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Sequence<? extends T> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "sequence");
        this.a = r2;
        this.b = r3;
        if (r3 < 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L9;
        return;
    L9:
        throw new IllegalArgumentException(("count must be non-negative, but was " + r3 + '.').toString());
    L5:
        r4 = false;
        goto L6
    }

    public static final /* synthetic */ int b(b r0) {
        return r0.b;
    }

    public static final /* synthetic */ Sequence c(b r0) {
        return r0.a;
    }

    @Override // kotlin.sequences.c
    @NotNull
    public Sequence<T> a(int r3) {
        int r0 = this.b + r3;
        if (r0 >= 0) goto L6;
        return new b(this, r3);
    L6:
        return new b(this.a, r0);
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
