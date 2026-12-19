package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@SourceDebugExtension
public abstract class b<E> extends AbstractCollection<E> implements List<E> {

    @NotNull
    public static final a Companion = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(int r4, int r5, int r6) {
            if (r4 < 0) goto L10;
            if (r5 > r6) goto L10;
            if (r4 > r5) goto L8;
            return;
        L8:
            throw new IllegalArgumentException("startIndex: " + r4 + " > endIndex: " + r5);
        L10:
            throw new IndexOutOfBoundsException("startIndex: " + r4 + ", endIndex: " + r5 + ", size: " + r6);
        }

        public final void b(int r4, int r5) {
            if (r4 < 0) goto L6;
            if (r4 >= r5) goto L6;
            return;
        L6:
            throw new IndexOutOfBoundsException("index: " + r4 + ", size: " + r5);
        }

        public final void c(int r4, int r5) {
            if (r4 < 0) goto L6;
            if (r4 > r5) goto L6;
            return;
        L6:
            throw new IndexOutOfBoundsException("index: " + r4 + ", size: " + r5);
        }

        public final void d(int r4, int r5, int r6) {
            if (r4 < 0) goto L10;
            if (r5 > r6) goto L10;
            if (r4 > r5) goto L8;
            return;
        L8:
            throw new IllegalArgumentException("fromIndex: " + r4 + " > toIndex: " + r5);
        L10:
            throw new IndexOutOfBoundsException("fromIndex: " + r4 + ", toIndex: " + r5 + ", size: " + r6);
        }

        public final boolean e(@NotNull Collection<?> r4, @NotNull Collection<?> r5) {
            Intrinsics.checkNotNullParameter(r4, "c");
            Intrinsics.checkNotNullParameter(r5, "other");
            if (r4.size() == r5.size()) goto L5;
            return false;
        L5:
            Iterator<?> r6 = r5.iterator();
            Iterator<?> r7 = r4.iterator();
        L7:
            if (r7.hasNext() == false) goto L11;
            if (Intrinsics.c(r7.next(), r6.next()) == true) goto L7;
            return false;
        L11:
            return true;
        }

        public final int f(@NotNull Collection<?> r3) {
            Intrinsics.checkNotNullParameter(r3, "c");
            Iterator<?> r4 = r3.iterator();
            int r0 = 1;
        L4:
            if (r4.hasNext() == false) goto L10;
            Object r1 = r4.next();
            int r2 = r0 * 31;
            if (r1 == null) goto L8;
            int r5 = r1.hashCode();
        L9:
            r0 = r2 + r5;
            goto L4
        L8:
            r5 = 0;
            goto L9
        L10:
            return r0;
        }
    }

    /* JADX INFO: renamed from: kotlin.collections.b$b, reason: collision with other inner class name */
    private class C2788b implements Iterator<E>, kotlin.jvm.internal.markers.a {
        private int a;
        final /* synthetic */ b<E> b;

        public C2788b(b r1) {
            this.b = r1;
        }

        protected final int a() {
            return this.a;
        }

        protected final void b(int r1) {
            this.a = r1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a >= this.b.size()) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext() == false) goto L7;
            b<E> r0 = this.b;
            int r1 = this.a;
            this.a = r1 + 1;
            return r0.get(r1);
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private class c extends b<E>.C2788b implements ListIterator<E> {
        final /* synthetic */ b<E> c;

        public c(b r2, int r3) {
            this.c = r2;
            super(r2);
            b.Companion.c(r3, r2.size());
            b(r3);
        }

        @Override // java.util.ListIterator
        public void add(E r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (a() <= 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious() == false) goto L7;
            b<E> r0 = this.c;
            b(a() - 1);
            return r0.get(a());
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E r2) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private static final class d<E> extends b<E> implements RandomAccess {

        @NotNull
        private final b<E> a;
        private final int b;
        private int c;

        /* JADX WARN: Multi-variable type inference failed */
        public d(@NotNull b<? extends E> r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "list");
            this.a = r2;
            this.b = r3;
            b.Companion.d(r3, r4, r2.size());
            this.c = r4 - r3;
        }

        @Override // kotlin.collections.b, java.util.List
        public E get(int r3) {
            b.Companion.b(r3, this.c);
            return this.a.get(this.b + r3);
        }

        @Override // kotlin.collections.b, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.c;
        }
    }

    static {
        Companion = new a(null);
    }

    protected b() {
    }

    @Override // java.util.List
    public void add(int r1, E r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int r1, Collection<? extends E> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@Nullable Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof List) == true) goto L10;
        return false;
    L10:
        return Companion.e(this, (Collection) r2);
    }

    public abstract E get(int r1);

    @Override // kotlin.collections.AbstractCollection
    public abstract int getSize();

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return Companion.f(this);
    }

    @Override // java.util.List
    public int indexOf(E r4) {
        Iterator<E> r0 = iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (Intrinsics.c(r0.next(), r4) == true) goto L13;
        r1 = r1 + 1;
        goto L4
    L13:
        return r1;
    L9:
        return -1;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<E> iterator() {
        return new C2788b(this);
    }

    @Override // java.util.List
    public int lastIndexOf(E r3) {
        ListIterator<E> r0 = listIterator(size());
    L4:
        if (r0.hasPrevious() == false) goto L8;
        if (Intrinsics.c(r0.previous(), r3) == false) goto L4;
        return r0.nextIndex();
    L8:
        return -1;
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<E> listIterator() {
        return new c(this, 0);
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<E> listIterator(int r2) {
        return new c(this, r2);
    }

    @Override // java.util.List
    public E remove(int r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int r1, E r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public List<E> subList(int r2, int r3) {
        return new d(this, r2, r3);
    }
}
