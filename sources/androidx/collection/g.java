package androidx.collection;

import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class g<K, V> {

    @Nullable
    g<K, V>.b a;

    @Nullable
    g<K, V>.c b;

    @Nullable
    g<K, V>.e c;

    final class a<T> implements Iterator<T> {
        final int a;
        int b;
        int c;
        boolean d;
        final /* synthetic */ g f;

        a(g r1, int r2) {
            this.f = r1;
            this.a = r2;
            this.b = r1.d();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.c >= this.b) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext() == false) goto L7;
            T r0 = (T) this.f.b(this.c, this.a);
            this.c++;
            this.d = true;
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.d == false) goto L7;
            int r0 = this.c - 1;
            this.c = r0;
            this.b--;
            this.d = false;
            this.f.h(r0);
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    final class b implements Set<Map.Entry<K, V>> {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        public boolean a(Map.Entry<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object r1) {
            return a((Map.Entry) r1);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> r5) {
            int r0 = this.a.d();
            Iterator<? extends Map.Entry<K, V>> r6 = r5.iterator();
        L4:
            if (r6.hasNext() == false) goto L7;
            Map.Entry<K, V> r1 = r6.next();
            this.a.g(r1.getKey(), r1.getValue());
            goto L4
        L7:
            if (r0 == this.a.d()) goto L9;
            return true;
        L9:
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            this.a.a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object r4) {
            if ((r4 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            Map.Entry r5 = (Map.Entry) r4;
            int r0 = this.a.e(r5.getKey());
            if (r0 >= 0) goto L9;
            return false;
        L9:
            return androidx.collection.d.c(this.a.b(r0, 1), r5.getValue());
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> r2) {
            Iterator<?> r3 = r2.iterator();
        L4:
            if (r3.hasNext() == false) goto L9;
            if (contains(r3.next()) == true) goto L4;
            return false;
        L9:
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object r1) {
            return g.k(this, r1);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int r0 = this.a.d() - 1;
            int r3 = 0;
        L3:
            if (r0 < 0) goto L12;
            Object r4 = this.a.b(r0, 0);
            Object r5 = this.a.b(r0, 1);
            if (r4 != null) goto L7;
            int r6 = 0;
        L8:
            if (r5 != null) goto L10;
            int r7 = 0;
        L11:
            r3 = r3 + (r6 ^ r7);
            r0 = r0 - 1;
            goto L3
        L10:
            r7 = r5.hashCode();
            goto L11
        L7:
            r6 = r4.hashCode();
            goto L8
        L12:
            return r3;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            if (this.a.d() != 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d(this.a);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return this.a.d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] r1) {
            throw new UnsupportedOperationException();
        }
    }

    final class c implements Set<K> {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            this.a.a();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object r2) {
            if (this.a.e(r2) < 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> r2) {
            return g.j(this.a.c(), r2);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object r1) {
            return g.k(this, r1);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int r0 = this.a.d() - 1;
            int r2 = 0;
        L3:
            if (r0 < 0) goto L9;
            Object r3 = this.a.b(r0, 0);
            if (r3 != null) goto L7;
            int r4 = 0;
        L8:
            r2 = r2 + r4;
            r0 = r0 - 1;
            goto L3
        L7:
            r4 = r3.hashCode();
            goto L8
        L9:
            return r2;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            if (this.a.d() != 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new a(this.a, 0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object r2) {
            int r3 = this.a.e(r2);
            if (r3 < 0) goto L6;
            this.a.h(r3);
            return true;
        L6:
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> r2) {
            return g.o(this.a.c(), r2);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> r2) {
            return g.p(this.a.c(), r2);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return this.a.d();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return this.a.q(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] r3) {
            return (T[]) this.a.r(r3, 0);
        }
    }

    final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {
        int a;
        int b;
        boolean c;
        final /* synthetic */ g d;

        d(g r1) {
            this.d = r1;
            this.a = r1.d() - 1;
            this.b = -1;
        }

        public Map.Entry<K, V> a() {
            if (hasNext() == false) goto L7;
            this.b++;
            this.c = true;
            return this;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object r5) {
            if (this.c == false) goto L14;
            if ((r5 instanceof Map.Entry) == true) goto L7;
            return false;
        L7:
            Map.Entry r6 = (Map.Entry) r5;
            if (androidx.collection.d.c(r6.getKey(), this.d.b(this.b, 0)) == true) goto L10;
            return false;
        L10:
            if (androidx.collection.d.c(r6.getValue(), this.d.b(this.b, 1)) == false) goto L16;
            return true;
        L16:
            return false;
        L14:
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (this.c == false) goto L7;
            return (K) this.d.b(this.b, 0);
        L7:
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (this.c == false) goto L7;
            return (V) this.d.b(this.b, 1);
        L7:
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b >= this.a) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (this.c == false) goto L14;
            int r2 = 0;
            Object r0 = this.d.b(this.b, 0);
            Object r1 = this.d.b(this.b, 1);
            if (r0 != null) goto L7;
            int r3 = 0;
        L8:
            if (r1 == null) goto L12;
            r2 = r1.hashCode();
        L12:
            return r3 ^ r2;
        L7:
            r3 = r0.hashCode();
            goto L8
        L14:
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.c == false) goto L7;
            this.d.h(this.b);
            this.b--;
            this.a--;
            this.c = false;
            return;
        L7:
            throw new IllegalStateException();
        }

        @Override // java.util.Map.Entry
        public V setValue(V r3) {
            if (this.c == false) goto L7;
            return (V) this.d.i(this.b, r3);
        L7:
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + ContainerUtils.KEY_VALUE_DELIMITER + getValue();
        }
    }

    final class e implements Collection<V> {
        final /* synthetic */ g a;

        e(g r1) {
            this.a = r1;
        }

        @Override // java.util.Collection
        public boolean add(V r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            this.a.a();
        }

        @Override // java.util.Collection
        public boolean contains(Object r2) {
            if (this.a.f(r2) < 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> r2) {
            Iterator<?> r3 = r2.iterator();
        L4:
            if (r3.hasNext() == false) goto L9;
            if (contains(r3.next()) == true) goto L4;
            return false;
        L9:
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            if (this.a.d() != 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new a(this.a, 1);
        }

        @Override // java.util.Collection
        public boolean remove(Object r2) {
            int r3 = this.a.f(r2);
            if (r3 < 0) goto L6;
            this.a.h(r3);
            return true;
        L6:
            return false;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> r6) {
            int r0 = this.a.d();
            int r1 = 0;
            boolean r2 = false;
        L3:
            if (r1 >= r0) goto L8;
            if (r6.contains(this.a.b(r1, 1)) == false) goto L7;
            this.a.h(r1);
            r1 = r1 - 1;
            r0 = r0 - 1;
            r2 = true;
        L7:
            r1 = r1 + 1;
            goto L3
        L8:
            return r2;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> r6) {
            int r0 = this.a.d();
            int r1 = 0;
            boolean r2 = false;
        L3:
            if (r1 >= r0) goto L8;
            if (r6.contains(this.a.b(r1, 1)) == true) goto L7;
            this.a.h(r1);
            r1 = r1 - 1;
            r0 = r0 - 1;
            r2 = true;
        L7:
            r1 = r1 + 1;
            goto L3
        L8:
            return r2;
        }

        @Override // java.util.Collection
        public int size() {
            return this.a.d();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return this.a.q(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] r3) {
            return (T[]) this.a.r(r3, 1);
        }
    }

    g() {
    }

    public static <K, V> boolean j(Map<K, V> r1, Collection<?> r2) {
        Iterator<?> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r1.containsKey(r3.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    public static <T> boolean k(Set<T> r4, Object r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L15;
        Set r6 = (Set) r5;
        if (r4.size() != r6.size()) goto L13;
        if (r4.containsAll(r6) == false) goto L13;
        return true;
    L13:
        return false;
    L15:
        return false;
    }

    public static <K, V> boolean o(Map<K, V> r2, Collection<?> r3) {
        int r0 = r2.size();
        Iterator<?> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r2.remove(r4.next());
        goto L4
    L7:
        if (r0 == r2.size()) goto L9;
        return true;
    L9:
        return false;
    }

    public static <K, V> boolean p(Map<K, V> r3, Collection<?> r4) {
        int r0 = r3.size();
        Iterator<K> r1 = r3.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        if (r4.contains(r1.next()) == true) goto L4;
        r1.remove();
        goto L4
    L9:
        if (r0 == r3.size()) goto L11;
        return true;
    L11:
        return false;
    }

    protected abstract void a();

    protected abstract Object b(int r1, int r2);

    protected abstract Map<K, V> c();

    protected abstract int d();

    protected abstract int e(Object r1);

    protected abstract int f(Object r1);

    protected abstract void g(K r1, V r2);

    protected abstract void h(int r1);

    protected abstract V i(int r1, V r2);

    public Set<Map.Entry<K, V>> l() {
        if (this.a != null) goto L6;
        this.a = new b(this);
    L6:
        return this.a;
    }

    public Set<K> m() {
        if (this.b != null) goto L6;
        this.b = new c(this);
    L6:
        return this.b;
    }

    public Collection<V> n() {
        if (this.c != null) goto L6;
        this.c = new e(this);
    L6:
        return this.c;
    }

    public Object[] q(int r5) {
        int r0 = d();
        Object[] r1 = new Object[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = b(r2, r5);
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    public <T> T[] r(T[] r4, int r5) {
        int r0 = d();
        if (r4.length >= r0) goto L5;
        r4 = (T[]) ((Object[]) Array.newInstance(r4.getClass().getComponentType(), r0));
    L5:
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L9;
        T[] r6 = r4;
        r6[r1] = b(r1, r5);
        r1 = r1 + 1;
        goto L6
    L9:
        if (r4.length <= r0) goto L11;
        r4[r0] = null;
    L11:
        return r4;
    }
}
