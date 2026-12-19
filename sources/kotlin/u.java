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
public final class u implements Collection<t>, kotlin.jvm.internal.markers.a {

    @NotNull
    private final long[] a;

    private static final class a implements Iterator<t>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final long[] a;
        private int b;

        public a(@NotNull long[] r2) {
            Intrinsics.checkNotNullParameter(r2, "array");
            this.a = r2;
        }

        public long a() {
            int r0 = this.b;
            long[] r1 = this.a;
            if (r0 >= r1.length) goto L7;
            this.b = r0 + 1;
            return t.b(r1[r0]);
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
        public /* bridge */ /* synthetic */ t next() {
            return t.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @PublishedApi
    private /* synthetic */ u(long[] r1) {
        this.a = r1;
    }

    public static final /* synthetic */ u a(long[] r1) {
        return new u(r1);
    }

    @NotNull
    public static long[] b(int r0) {
        return d(new long[r0]);
    }

    @PublishedApi
    @NotNull
    public static long[] d(@NotNull long[] r1) {
        Intrinsics.checkNotNullParameter(r1, "storage");
        return r1;
    }

    public static boolean f(long[] r0, long r1) {
        return kotlin.collections.j.A(r0, r1);
    }

    public static boolean g(long[] r5, @NotNull Collection<t> r6) {
        Intrinsics.checkNotNullParameter(r6, "elements");
        if (r6.isEmpty() == false) goto L5;
    L4:
        return true;
    L5:
        Iterator<T> r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L4;
        Object r0 = r7.next();
        if ((r0 instanceof t) == true) goto L11;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == true) goto L7;
        return false;
    L11:
        if (kotlin.collections.j.A(r5, ((t) r0).f()) == false) goto L13;
        r1 = true;
        goto L14
    }

    public static boolean h(long[] r2, Object r3) {
        if ((r3 instanceof u) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r2, ((u) r3).q()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    public static final long i(long[] r2, int r3) {
        return t.b(r2[r3]);
    }

    public static int k(long[] r0) {
        return r0.length;
    }

    public static int l(long[] r0) {
        return Arrays.hashCode(r0);
    }

    public static boolean m(long[] r0) {
        if (r0.length != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public static Iterator<t> n(long[] r1) {
        return new a(r1);
    }

    public static final void o(long[] r0, int r1, long r2) {
        r0[r1] = r2;
    }

    public static String p(long[] r2) {
        return "ULongArray(storage=" + Arrays.toString(r2) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(t r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends t> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object r3) {
        if ((r3 instanceof t) == true) goto L7;
        return false;
    L7:
        return e(((t) r3).f());
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return g(this.a, r2);
    }

    public boolean e(long r2) {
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
    public Iterator<t> iterator() {
        return n(this.a);
    }

    public int j() {
        return k(this.a);
    }

    public final /* synthetic */ long[] q() {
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
