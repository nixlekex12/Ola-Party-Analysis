package kotlin;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@ExperimentalUnsignedTypes
@JvmInline
@SourceDebugExtension
public final class x implements Collection<w>, kotlin.jvm.internal.markers.a {

    @NotNull
    private final short[] a;

    private static final class a implements Iterator<w>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final short[] a;
        private int b;

        public a(@NotNull short[] r2) {
            Intrinsics.checkNotNullParameter(r2, "array");
            this.a = r2;
        }

        public short a() {
            int r0 = this.b;
            short[] r1 = this.a;
            if (r0 >= r1.length) goto L7;
            this.b = r0 + 1;
            return w.b(r1[r0]);
        L7:
            throw new NoSuchElementException(String.valueOf(this.b));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b >= this.a.length) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ w next() {
            return w.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @PublishedApi
    private /* synthetic */ x(short[] r1) {
        this.a = r1;
    }

    public static final /* synthetic */ x a(short[] r1) {
        return new x(r1);
    }

    @NotNull
    public static short[] b(int r0) {
        return d(new short[r0]);
    }

    @PublishedApi
    @NotNull
    public static short[] d(@NotNull short[] r1) {
        Intrinsics.checkNotNullParameter(r1, "storage");
        return r1;
    }

    public static boolean f(short[] r0, short r1) {
        return kotlin.collections.j.C(r0, r1);
    }

    public static boolean g(short[] r4, @NotNull Collection<w> r5) {
        Intrinsics.checkNotNullParameter(r5, "elements");
        if (r5.isEmpty() == false) goto L5;
    L4:
        return true;
    L5:
        Iterator<T> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L4;
        Object r0 = r6.next();
        if ((r0 instanceof w) == true) goto L11;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == true) goto L7;
        return false;
    L11:
        if (kotlin.collections.j.C(r4, ((w) r0).f()) == false) goto L13;
        r1 = true;
        goto L14
    }

    public static boolean h(short[] r2, Object r3) {
        if ((r3 instanceof x) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r2, ((x) r3).q()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    public static final short i(short[] r0, int r1) {
        return w.b(r0[r1]);
    }

    public static int k(short[] r0) {
        return r0.length;
    }

    public static int l(short[] r0) {
        return Arrays.hashCode(r0);
    }

    public static boolean m(short[] r0) {
        if (r0.length != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public static Iterator<w> n(short[] r1) {
        return new a(r1);
    }

    public static final void o(short[] r0, int r1, short r2) {
        r0[r1] = r2;
    }

    public static String p(short[] r2) {
        return "UShortArray(storage=" + Arrays.toString(r2) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(w r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends w> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object r2) {
        if ((r2 instanceof w) == true) goto L7;
        return false;
    L7:
        return e(((w) r2).f());
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return g(this.a, r2);
    }

    public boolean e(short r2) {
        return f(this.a, r2);
    }

    @Override // java.util.Collection
    public boolean equals(Object r2) {
        return h(this.a, r2);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return l(this.a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m(this.a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<w> iterator() {
        return n(this.a);
    }

    public int j() {
        return k(this.a);
    }

    public final /* synthetic */ short[] q() {
        return this.a;
    }

    @Override // java.util.Collection
    public boolean remove(Object r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ int size() {
        return j();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.q.a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "array");
        return (T[]) kotlin.jvm.internal.q.b(this, r2);
    }

    public String toString() {
        return p(this.a);
    }
}
