package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class ConcurrentHashMultiset<E> extends com.google.common.collect.d<E> implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient ConcurrentMap<E, AtomicInteger> countMap;

    class a extends b0<E> {
        final /* synthetic */ Set a;

        a(ConcurrentHashMultiset r1, Set r2) {
            this.a = r2;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            if (r2 != null) goto L4;
        L6:
            return false;
        L4:
            if (n.c(this.a, r2) == false) goto L6;
            return true;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> r1) {
            return standardContainsAll(r1);
        }

        @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected Set<E> delegate() {
            return this.a;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r2) {
            if (r2 != null) goto L4;
        L6:
            return false;
        L4:
            if (n.d(this.a, r2) == false) goto L6;
            return true;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> r1) {
            return standardRemoveAll(r1);
        }
    }

    class b extends AbstractIterator<k0.a<E>> {
        private final Iterator<Map.Entry<E, AtomicInteger>> c;
        final /* synthetic */ ConcurrentHashMultiset d;

        b(ConcurrentHashMultiset r1) {
            this.d = r1;
            this.c = ConcurrentHashMultiset.access$100(r1).entrySet().iterator();
        }

        @Override // com.google.common.collect.AbstractIterator
        @CheckForNull
        protected /* bridge */ /* synthetic */ Object a() {
            return d();
        }

        @CheckForNull
        protected k0.a<E> d() {
        L3:
            if (this.c.hasNext() == false) goto L5;
            Map.Entry<E, AtomicInteger> r0 = this.c.next();
            int r1 = r0.getValue().get();
            if (r1 == 0) goto L3;
            return Multisets.g(r0.getKey(), r1);
        L5:
            return b();
        }
    }

    class c extends u<k0.a<E>> {

        @CheckForNull
        private k0.a<E> a;
        final /* synthetic */ Iterator b;
        final /* synthetic */ ConcurrentHashMultiset c;

        c(ConcurrentHashMultiset r1, Iterator r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // com.google.common.collect.u
        protected Iterator<k0.a<E>> a() {
            return this.b;
        }

        public k0.a<E> d() {
            k0.a<E> r0 = (k0.a) super.next();
            this.a = r0;
            return r0;
        }

        @Override // com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return a();
        }

        @Override // com.google.common.collect.u, java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return d();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.a == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.base.o.w(r0, "no calls to next() since the last call to remove()");
            this.c.setCount(this.a.getElement(), 0);
            this.a = null;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    private class d extends com.google.common.collect.d<E>.b {
        final /* synthetic */ ConcurrentHashMultiset b;

        private d(ConcurrentHashMultiset r1) {
            this.b = r1;
            super(r1);
        }

        /* synthetic */ d(ConcurrentHashMultiset r1, a r2) {
            this(r1);
        }

        private List<k0.a<E>> c() {
            ArrayList r0 = Lists.m(size());
            Iterators.a(r0, iterator());
            return r0;
        }

        @Override // com.google.common.collect.d.b, com.google.common.collect.Multisets.d
        /* bridge */ /* synthetic */ k0 a() {
            return b();
        }

        ConcurrentHashMultiset<E> b() {
            return this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return c().toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] r2) {
            return (T[]) c().toArray(r2);
        }
    }

    private static class e {
        static final v0.b<ConcurrentHashMultiset> a = null;

        static {
            a = v0.a(ConcurrentHashMultiset.class, "countMap");
        }
    }

    @VisibleForTesting
    ConcurrentHashMultiset(ConcurrentMap<E, AtomicInteger> r3) {
        com.google.common.base.o.k(r3.isEmpty(), "the backing map (%s) must be empty", r3);
        this.countMap = r3;
    }

    static /* synthetic */ ConcurrentMap access$100(ConcurrentHashMultiset r0) {
        return r0.countMap;
    }

    public static <E> ConcurrentHashMultiset<E> create() {
        return new ConcurrentHashMultiset(new ConcurrentHashMap());
    }

    public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> r1) {
        ConcurrentHashMultiset<E> r0 = create();
        g0.a(r0, r1);
        return r0;
    }

    @Beta
    public static <E> ConcurrentHashMultiset<E> create(ConcurrentMap<E, AtomicInteger> r1) {
        return new ConcurrentHashMultiset(r1);
    }

    private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
        r2.defaultReadObject();
        ConcurrentMap r3 = (ConcurrentMap) r2.readObject();
        e.a.b(this, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<E> snapshot() {
        ArrayList r0 = Lists.m(size());
        Iterator<E> r1 = entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        k0.a r2 = (k0.a) r1.next();
        Object r3 = r2.getElement();
        int r4 = r2.getCount();
    L6:
        if (r4 <= 0) goto L4;
        r0.add(r3);
        r4 = r4 - 1;
        goto L6
    L8:
        return r0;
    }

    private void writeObject(ObjectOutputStream r2) throws IOException {
        r2.defaultWriteObject();
        r2.writeObject(this.countMap);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public int add(E r5, int r6) {
        com.google.common.base.o.p(r5);
        if (r6 == 0) goto L5;
        m.d(r6, "occurrences");
    L7:
        AtomicInteger r0 = (AtomicInteger) Maps.x(this.countMap, r5);
        if (r0 != null) goto L12;
        r0 = this.countMap.putIfAbsent(r5, new AtomicInteger(r6));
        if (r0 != null) goto L12;
        return 0;
    L12:
        int r2 = r0.get();
        if (r2 == 0) goto L19;
        if (r0.compareAndSet(r2, com.google.common.math.c.a(r2, r6)) == false) goto L12;
        return r2;
    L17:
        StringBuilder r1 = new StringBuilder(65);
        r1.append("Overflow adding ");
        r1.append(r6);
        r1.append(" occurrences to a count of ");
        r1.append(r2);
        throw new IllegalArgumentException(r1.toString());
    L19:
        AtomicInteger r3 = new AtomicInteger(r6);
        if (this.countMap.putIfAbsent(r5, r3) == null) goto L23;
        if (this.countMap.replace(r5, r0, r3) == false) goto L7;
    L23:
        return 0;
    L5:
        return count(r5);
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.countMap.clear();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ boolean contains(@CheckForNull Object r1) {
        return super.contains(r1);
    }

    @Override // com.google.common.collect.k0
    public int count(@CheckForNull Object r2) {
        AtomicInteger r3 = (AtomicInteger) Maps.x(this.countMap, r2);
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.get();
    }

    @Override // com.google.common.collect.d
    Set<E> createElementSet() {
        return new a(this, this.countMap.keySet());
    }

    @Override // com.google.common.collect.d
    @Deprecated
    public Set<k0.a<E>> createEntrySet() {
        return new d(this, null);
    }

    @Override // com.google.common.collect.d
    int distinctElements() {
        return this.countMap.size();
    }

    @Override // com.google.common.collect.d
    Iterator<E> elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.d
    Iterator<k0.a<E>> entryIterator() {
        return new c(this, new b(this));
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.countMap.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.k0
    public Iterator<E> iterator() {
        return Multisets.i(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public int remove(@CheckForNull Object r6, int r7) {
        if (r7 == 0) goto L4;
        m.d(r7, "occurrences");
        AtomicInteger r0 = (AtomicInteger) Maps.x(this.countMap, r6);
        if (r0 != null) goto L8;
        return 0;
    L8:
        int r2 = r0.get();
        if (r2 == 0) goto L15;
        int r3 = Math.max(0, r2 - r7);
        if (r0.compareAndSet(r2, r3) == false) goto L8;
        if (r3 != 0) goto L14;
        this.countMap.remove(r6, r0);
    L14:
        return r2;
    L15:
        return 0;
    L4:
        return count(r6);
    }

    @CanIgnoreReturnValue
    public boolean removeExactly(@CheckForNull Object r6, int r7) {
        if (r7 != 0) goto L5;
        return true;
    L5:
        m.d(r7, "occurrences");
        AtomicInteger r1 = (AtomicInteger) Maps.x(this.countMap, r6);
        if (r1 != null) goto L8;
        return false;
    L8:
        int r3 = r1.get();
        if (r3 < r7) goto L10;
        int r4 = r3 - r7;
        if (r1.compareAndSet(r3, r4) == false) goto L8;
        if (r4 != 0) goto L15;
        this.countMap.remove(r6, r1);
    L15:
        return true;
    L10:
        return false;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public int setCount(E r5, int r6) {
        com.google.common.base.o.p(r5);
        m.b(r6, "count");
    L3:
        AtomicInteger r0 = (AtomicInteger) Maps.x(this.countMap, r5);
        if (r0 != null) goto L10;
        if (r6 == 0) goto L6;
        r0 = this.countMap.putIfAbsent(r5, new AtomicInteger(r6));
        if (r0 != null) goto L10;
        return 0;
    L6:
        return 0;
    L10:
        int r2 = r0.get();
        if (r2 == 0) goto L12;
        if (r0.compareAndSet(r2, r6) == false) goto L10;
        if (r6 != 0) goto L23;
        this.countMap.remove(r5, r0);
    L23:
        return r2;
    L12:
        if (r6 == 0) goto L13;
        AtomicInteger r3 = new AtomicInteger(r6);
        if (this.countMap.putIfAbsent(r5, r3) == null) goto L18;
        if (this.countMap.replace(r5, r0, r3) == false) goto L3;
    L18:
        return 0;
    L13:
        return 0;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.k0
    @CanIgnoreReturnValue
    public boolean setCount(E r5, int r6, int r7) {
        com.google.common.base.o.p(r5);
        m.b(r6, "oldCount");
        m.b(r7, "newCount");
        AtomicInteger r0 = (AtomicInteger) Maps.x(this.countMap, r5);
        if (r0 != null) goto L12;
        if (r6 == 0) goto L6;
        return false;
    L6:
        if (r7 != 0) goto L9;
        return true;
    L9:
        if (this.countMap.putIfAbsent(r5, new AtomicInteger(r7)) != null) goto L30;
        return true;
    L30:
        return false;
    L12:
        int r3 = r0.get();
        if (r3 != r6) goto L29;
        if (r3 != 0) goto L25;
        if (r7 != 0) goto L18;
        this.countMap.remove(r5, r0);
        return true;
    L18:
        AtomicInteger r8 = new AtomicInteger(r7);
        if (this.countMap.putIfAbsent(r5, r8) != null) goto L21;
    L22:
        return true;
    L21:
        if (this.countMap.replace(r5, r0, r8) == true) goto L22;
        return false;
    L25:
        if (r0.compareAndSet(r3, r7) == false) goto L29;
        if (r7 != 0) goto L28;
        this.countMap.remove(r5, r0);
    L28:
        return true;
    L29:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
    public int size() {
        Iterator<AtomicInteger> r0 = this.countMap.values().iterator();
        long r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L7;
        r1 = r1 + ((long) r0.next().get());
        goto L4
    L7:
        return Ints.k(r1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return snapshot().toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] r2) {
        return (T[]) snapshot().toArray(r2);
    }
}
