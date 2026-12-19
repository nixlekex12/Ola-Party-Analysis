package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractBiMap<K, V> extends v<K, V> implements k<K, V>, Serializable {

    @GwtIncompatible
    private static final long serialVersionUID = 0;
    private transient Map<K, V> delegate;

    @CheckForNull
    private transient Set<Map.Entry<K, V>> entrySet;

    @RetainedWith
    transient AbstractBiMap<V, K> inverse;

    @CheckForNull
    private transient Set<K> keySet;

    @CheckForNull
    private transient Set<V> valueSet;

    static class Inverse<K, V> extends AbstractBiMap<K, V> {

        @GwtIncompatible
        private static final long serialVersionUID = 0;

        Inverse(Map<K, V> r2, AbstractBiMap<V, K> r3) {
            super(r2, r3, null);
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream r1) throws IOException, ClassNotFoundException {
            r1.defaultReadObject();
            setInverse((AbstractBiMap) r1.readObject());
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream r2) throws IOException {
            r2.defaultWriteObject();
            r2.writeObject(inverse());
        }

        @Override // com.google.common.collect.AbstractBiMap
        @ParametricNullness
        K checkKey(@ParametricNullness K r2) {
            return this.inverse.checkValue(r2);
        }

        @Override // com.google.common.collect.AbstractBiMap
        @ParametricNullness
        V checkValue(@ParametricNullness V r2) {
            return this.inverse.checkKey(r2);
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return super.delegate();
        }

        @GwtIncompatible
        Object readResolve() {
            return inverse().inverse();
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.v, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    class a implements Iterator<Map.Entry<K, V>> {

        @CheckForNull
        Map.Entry<K, V> a;
        final /* synthetic */ Iterator b;
        final /* synthetic */ AbstractBiMap c;

        a(AbstractBiMap r1, Iterator r2) {
            this.c = r1;
            this.b = r2;
        }

        public Map.Entry<K, V> a() {
            Map.Entry<K, V> r0 = (Map.Entry) this.b.next();
            this.a = r0;
            return new b(this.c, r0);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b.hasNext();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return a();
        }

        @Override // java.util.Iterator
        public void remove() {
            Map.Entry<K, V> r0 = this.a;
            if (r0 == null) goto L7;
            V r1 = r0.getValue();
            this.b.remove();
            AbstractBiMap.access$600(this.c, r1);
            this.a = null;
            return;
        L7:
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
    }

    class b extends w<K, V> {
        private final Map.Entry<K, V> a;
        final /* synthetic */ AbstractBiMap b;

        b(AbstractBiMap r1, Map.Entry<K, V> r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.common.collect.w
        protected Map.Entry<K, V> a() {
            return this.a;
        }

        @Override // com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return a();
        }

        @Override // com.google.common.collect.w, java.util.Map.Entry
        public V setValue(V r6) {
            this.b.checkValue(r6);
            com.google.common.base.o.w(this.b.entrySet().contains(this), "entry no longer in map");
            if (com.google.common.base.l.a(r6, getValue()) == false) goto L5;
            return r6;
        L5:
            com.google.common.base.o.k(!this.b.containsValue(r6), "value already present: %s", r6);
            V r0 = this.a.setValue(r6);
            com.google.common.base.o.w(com.google.common.base.l.a(r6, this.b.get(getKey())), "entry no longer in map");
            AbstractBiMap.access$500(this.b, getKey(), true, r0, r6);
            return r0;
        }
    }

    private class c extends b0<Map.Entry<K, V>> {
        final Set<Map.Entry<K, V>> a;
        final /* synthetic */ AbstractBiMap b;

        private c(AbstractBiMap r1) {
            this.b = r1;
            this.a = AbstractBiMap.access$100(r1).entrySet();
        }

        /* synthetic */ c(AbstractBiMap r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public void clear() {
            this.b.clear();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return Maps.f(delegate(), r2);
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
        protected Set<Map.Entry<K, V>> delegate() {
            return this.a;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return this.b.entrySetIterator();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r3) {
            if (this.a.contains(r3) == true) goto L5;
            return false;
        L5:
            if ((r3 instanceof Map.Entry) == false) goto L11;
            Map.Entry r4 = (Map.Entry) r3;
            AbstractBiMap.access$100(this.b.inverse).remove(r4.getValue());
            this.a.remove(r4);
            return true;
        L11:
            return false;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> r1) {
            return standardRemoveAll(r1);
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> r1) {
            return standardRetainAll(r1);
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] r1) {
            return (T[]) standardToArray(r1);
        }
    }

    private class d extends b0<K> {
        final /* synthetic */ AbstractBiMap a;

        private d(AbstractBiMap r1) {
            this.a = r1;
        }

        /* synthetic */ d(AbstractBiMap r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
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
        protected Set<K> delegate() {
            return AbstractBiMap.access$100(this.a).keySet();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return Maps.m(this.a.entrySet().iterator());
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r2) {
            if (contains(r2) == true) goto L6;
            return false;
        L6:
            AbstractBiMap.access$200(this.a, r2);
            return true;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> r1) {
            return standardRemoveAll(r1);
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> r1) {
            return standardRetainAll(r1);
        }
    }

    private class e extends b0<V> {
        final Set<V> a;
        final /* synthetic */ AbstractBiMap b;

        private e(AbstractBiMap r1) {
            this.b = r1;
            this.a = r1.inverse.keySet();
        }

        /* synthetic */ e(AbstractBiMap r1, a r2) {
            this(r1);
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
        protected Set<V> delegate() {
            return this.a;
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return Maps.L(this.b.entrySet().iterator());
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] r1) {
            return (T[]) standardToArray(r1);
        }

        @Override // com.google.common.collect.z
        public String toString() {
            return standardToString();
        }
    }

    private AbstractBiMap(Map<K, V> r1, AbstractBiMap<V, K> r2) {
        this.delegate = r1;
        this.inverse = r2;
    }

    /* synthetic */ AbstractBiMap(Map r1, AbstractBiMap r2, a r3) {
        this(r1, r2);
    }

    AbstractBiMap(Map<K, V> r1, Map<V, K> r2) {
        setDelegates(r1, r2);
    }

    static /* synthetic */ Map access$100(AbstractBiMap r0) {
        return r0.delegate;
    }

    static /* synthetic */ Object access$200(AbstractBiMap r0, Object r1) {
        return r0.removeFromBothMaps(r1);
    }

    static /* synthetic */ void access$500(AbstractBiMap r0, Object r1, boolean r2, Object r3, Object r4) {
        r0.updateInverseMap(r1, r2, r3, r4);
    }

    static /* synthetic */ void access$600(AbstractBiMap r0, Object r1) {
        r0.removeFromInverseMap(r1);
    }

    @CheckForNull
    private V putInBothMaps(@ParametricNullness K r3, @ParametricNullness V r4, boolean r5) {
        checkKey(r3);
        checkValue(r4);
        boolean r0 = containsKey(r3);
        if (r0 == true) goto L5;
    L7:
        if (r5 == false) goto L9;
        inverse().remove(r4);
    L10:
        V r6 = this.delegate.put(r3, r4);
        updateInverseMap(r3, r0, r6, r4);
        return r6;
    L9:
        com.google.common.base.o.k(!containsValue(r4), "value already present: %s", r4);
        goto L10
    L5:
        if (com.google.common.base.l.a(r4, get(r3)) == false) goto L7;
        return r4;
    }

    @ParametricNullness
    @CanIgnoreReturnValue
    private V removeFromBothMaps(@CheckForNull Object r2) {
        V r3 = (V) l0.a(this.delegate.remove(r2));
        removeFromInverseMap(r3);
        return r3;
    }

    private void removeFromInverseMap(@ParametricNullness V r2) {
        this.inverse.delegate.remove(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateInverseMap(@ParametricNullness K r1, boolean r2, @CheckForNull V r3, @ParametricNullness V r4) {
        if (r2 == false) goto L4;
        removeFromInverseMap(l0.a(r3));
    L4:
        this.inverse.delegate.put(r4, r1);
    }

    @ParametricNullness
    @CanIgnoreReturnValue
    K checkKey(@ParametricNullness K r1) {
        return r1;
    }

    @ParametricNullness
    @CanIgnoreReturnValue
    V checkValue(@ParametricNullness V r1) {
        return r1;
    }

    @Override // com.google.common.collect.v, java.util.Map
    public void clear() {
        this.delegate.clear();
        this.inverse.delegate.clear();
    }

    @Override // com.google.common.collect.v, java.util.Map
    public boolean containsValue(@CheckForNull Object r2) {
        return this.inverse.containsKey(r2);
    }

    @Override // com.google.common.collect.v, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.v, com.google.common.collect.z
    protected Map<K, V> delegate() {
        return this.delegate;
    }

    @Override // com.google.common.collect.v, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> r0 = this.entrySet;
        if (r0 != null) goto L6;
        c r1 = new c(this, null);
        this.entrySet = r1;
        return r1;
    L6:
        return r0;
    }

    Iterator<Map.Entry<K, V>> entrySetIterator() {
        return new a(this, this.delegate.entrySet().iterator());
    }

    @Override // com.google.common.collect.k
    @CanIgnoreReturnValue
    @CheckForNull
    public V forcePut(@ParametricNullness K r2, @ParametricNullness V r3) {
        return putInBothMaps(r2, r3, true);
    }

    @Override // com.google.common.collect.k
    public k<V, K> inverse() {
        return this.inverse;
    }

    @Override // com.google.common.collect.v, java.util.Map
    public Set<K> keySet() {
        Set<K> r0 = this.keySet;
        if (r0 != null) goto L6;
        d r1 = new d(this, null);
        this.keySet = r1;
        return r1;
    L6:
        return r0;
    }

    AbstractBiMap<V, K> makeInverse(Map<V, K> r2) {
        return new Inverse(r2, this);
    }

    @Override // com.google.common.collect.v, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness K r2, @ParametricNullness V r3) {
        return putInBothMaps(r2, r3, false);
    }

    @Override // com.google.common.collect.v, java.util.Map
    public void putAll(Map<? extends K, ? extends V> r3) {
        Iterator<Map.Entry<? extends K, ? extends V>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<? extends K, ? extends V> r0 = r4.next();
        put(r0.getKey(), r0.getValue());
        goto L4
    }

    @Override // com.google.common.collect.v, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object r2) {
        if (containsKey(r2) == true) goto L7;
        return null;
    L7:
        return removeFromBothMaps(r2);
    }

    void setDelegates(Map<K, V> r4, Map<V, K> r5) {
        boolean r1 = true;
        if (this.delegate != null) goto L5;
        boolean r0 = true;
    L6:
        com.google.common.base.o.v(r0);
        if (this.inverse != null) goto L9;
        boolean r2 = true;
    L10:
        com.google.common.base.o.v(r2);
        com.google.common.base.o.d(r4.isEmpty());
        com.google.common.base.o.d(r5.isEmpty());
        if (r4 != r5) goto L14;
        r1 = false;
    L14:
        com.google.common.base.o.d(r1);
        this.delegate = r4;
        this.inverse = makeInverse(r5);
        return;
    L9:
        r2 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    void setInverse(AbstractBiMap<V, K> r1) {
        this.inverse = r1;
    }

    @Override // com.google.common.collect.v, java.util.Map
    public /* bridge */ /* synthetic */ Collection values() {
        return values();
    }

    @Override // com.google.common.collect.v, java.util.Map
    public Set<V> values() {
        Set<V> r0 = this.valueSet;
        if (r0 != null) goto L6;
        e r1 = new e(this, null);
        this.valueSet = r1;
        return r1;
    L6:
        return r0;
    }
}
