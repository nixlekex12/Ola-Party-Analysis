package com.bytedance.adsdk.lottie;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class IP<K, V> {
    IP<K, V>.icD icD;

    final class icD implements Set<K> {
        final /* synthetic */ IP pvs;

        icD(IP r1) {
            this.pvs = r1;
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
            this.pvs.vG();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object r2) {
            if (this.pvs.pvs(r2) < 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> r2) {
            return IP.pvs(this.pvs.icD(), r2);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object r1) {
            return IP.pvs(this, r1);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int r0 = this.pvs.pvs() - 1;
            int r2 = 0;
        L3:
            if (r0 < 0) goto L9;
            Object r3 = this.pvs.pvs(r0, 0);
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
            if (this.pvs.pvs() != 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new pvs(this.pvs, 0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object r2) {
            int r3 = this.pvs.pvs(r2);
            if (r3 < 0) goto L6;
            this.pvs.pvs(r3);
            return true;
        L6:
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> r2) {
            return IP.icD(this.pvs.icD(), r2);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> r2) {
            return IP.vG(this.pvs.icD(), r2);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return this.pvs.pvs();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return this.pvs.icD(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] r3) {
            return (T[]) this.pvs.pvs(r3, 0);
        }
    }

    final class pvs<T> implements Iterator<T> {
        boolean Jd;
        final /* synthetic */ IP NB;
        int icD;
        final int pvs;
        int vG;

        pvs(IP r1, int r2) {
            this.NB = r1;
            this.pvs = r2;
            this.icD = r1.pvs();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.vG >= this.icD) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext() == false) goto L7;
            T r0 = (T) this.NB.pvs(this.vG, this.pvs);
            this.vG++;
            this.Jd = true;
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.Jd == false) goto L7;
            int r0 = this.vG - 1;
            this.vG = r0;
            this.icD--;
            this.Jd = false;
            this.NB.pvs(r0);
            return;
        L7:
            throw new IllegalStateException();
        }
    }

    IP() {
    }

    public static <K, V> boolean icD(Map<K, V> r2, Collection<?> r3) {
        int r0 = r2.size();
        Iterator<?> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        r2.remove(r4.next());
        goto L4
    L7:
        if (r0 == r2.size()) goto L10;
        return true;
    L10:
        return false;
    }

    public static <K, V> boolean pvs(Map<K, V> r1, Collection<?> r2) {
        Iterator<?> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r1.containsKey(r3.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    public static <T> boolean pvs(Set<T> r4, Object r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L13;
        Set r6 = (Set) r5;
        if (r4.size() != r6.size()) goto L13;
        if (r4.containsAll(r6) == false) goto L13;
        return true;
    L13:
        return false;
    }

    public static <K, V> boolean vG(Map<K, V> r3, Collection<?> r4) {
        int r0 = r3.size();
        Iterator<K> r1 = r3.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        if (r4.contains(r1.next()) == true) goto L4;
        r1.remove();
        goto L4
    L9:
        if (r0 == r3.size()) goto L12;
        return true;
    L12:
        return false;
    }

    public Set<K> Jd() {
        if (this.icD != null) goto L6;
        this.icD = new icD(this);
    L6:
        return this.icD;
    }

    protected abstract Map<K, V> icD();

    public Object[] icD(int r5) {
        int r0 = pvs();
        Object[] r1 = new Object[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = pvs(r2, r5);
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    protected abstract int pvs();

    protected abstract int pvs(Object r1);

    protected abstract Object pvs(int r1, int r2);

    protected abstract void pvs(int r1);

    public <T> T[] pvs(T[] r4, int r5) {
        int r0 = pvs();
        if (r4.length >= r0) goto L5;
        r4 = (T[]) ((Object[]) Array.newInstance(r4.getClass().getComponentType(), r0));
    L5:
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L9;
        T[] r6 = r4;
        r6[r1] = pvs(r1, r5);
        r1 = r1 + 1;
        goto L6
    L9:
        if (r4.length <= r0) goto L11;
        r4[r0] = null;
    L11:
        return r4;
    }

    protected abstract void vG();
}
