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
public final class q implements Collection<p>, kotlin.jvm.internal.markers.a {

    @NotNull
    private final byte[] a;

    private static final class a implements Iterator<p>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final byte[] a;
        private int b;

        public a(@NotNull byte[] r2) {
            Intrinsics.checkNotNullParameter(r2, "array");
            this.a = r2;
        }

        public byte a() {
            int r0 = this.b;
            byte[] r1 = this.a;
            if (r0 >= r1.length) goto L7;
            this.b = r0 + 1;
            return p.b(r1[r0]);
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
        public /* bridge */ /* synthetic */ p next() {
            return p.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @PublishedApi
    private /* synthetic */ q(byte[] r1) {
        this.a = r1;
    }

    public static final /* synthetic */ q a(byte[] r1) {
        return new q(r1);
    }

    @NotNull
    public static byte[] b(int r0) {
        return d(new byte[r0]);
    }

    @PublishedApi
    @NotNull
    public static byte[] d(@NotNull byte[] r1) {
        Intrinsics.checkNotNullParameter(r1, "storage");
        return r1;
    }

    public static boolean f(byte[] r0, byte r1) {
        return kotlin.collections.j.x(r0, r1);
    }

    public static boolean g(byte[] r4, @NotNull Collection<p> r5) {
        Intrinsics.checkNotNullParameter(r5, "elements");
        if (r5.isEmpty() == false) goto L5;
    L4:
        return true;
    L5:
        Iterator<T> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L4;
        Object r0 = r6.next();
        if ((r0 instanceof p) == true) goto L11;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == true) goto L7;
        return false;
    L11:
        if (kotlin.collections.j.x(r4, ((p) r0).f()) == false) goto L13;
        r1 = true;
        goto L14
    }

    public static boolean h(byte[] r2, Object r3) {
        if ((r3 instanceof q) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r2, ((q) r3).q()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    public static final byte i(byte[] r0, int r1) {
        return p.b(r0[r1]);
    }

    public static int k(byte[] r0) {
        return r0.length;
    }

    public static int l(byte[] r0) {
        return Arrays.hashCode(r0);
    }

    public static boolean m(byte[] r0) {
        if (r0.length != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public static Iterator<p> n(byte[] r1) {
        return new a(r1);
    }

    public static final void o(byte[] r0, int r1, byte r2) {
        r0[r1] = r2;
    }

    public static String p(byte[] r2) {
        return "UByteArray(storage=" + Arrays.toString(r2) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(p r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends p> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object r2) {
        if ((r2 instanceof p) == true) goto L7;
        return false;
    L7:
        return e(((p) r2).f());
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return g(this.a, r2);
    }

    public boolean e(byte r2) {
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
    public Iterator<p> iterator() {
        return n(this.a);
    }

    public int j() {
        return k(this.a);
    }

    public final /* synthetic */ byte[] q() {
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
