package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Synchronized {

    private static class SynchronizedAsMap<K, V> extends SynchronizedMap<K, Collection<V>> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient Set<Map.Entry<K, Collection<V>>> asMapEntrySet;

        @CheckForNull
        transient Collection<Collection<V>> asMapValues;

        SynchronizedAsMap(Map<K, Collection<V>> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public boolean containsValue(@CheckForNull Object r2) {
            return values().contains(r2);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<Map.Entry<K, Collection<V>>> entrySet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.asMapEntrySet != null) goto L7;
            this.asMapEntrySet = new SynchronizedAsMapEntries(delegate().entrySet(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Set<Map.Entry<K, Collection<V>>> r1 = this.asMapEntrySet;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        @CheckForNull
        public /* bridge */ /* synthetic */ Object get(@CheckForNull Object r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        @CheckForNull
        public Collection<V> get(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Collection r4 = (Collection) super.get(r3);     // Catch: Throwable -> L10
            if (r4 != null) goto L7;
            Collection<V> r5 = null;
        L8:
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r5;
        L7:
            r5 = Synchronized.d(r4, this.mutex);     // Catch: Throwable -> L10
        L10:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Collection<Collection<V>> values() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.asMapValues != null) goto L7;
            this.asMapValues = new SynchronizedAsMapValues(delegate().values(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Collection<Collection<V>> r1 = this.asMapValues;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }
    }

    private static class SynchronizedAsMapEntries<K, V> extends SynchronizedSet<Map.Entry<K, Collection<V>>> {
        private static final long serialVersionUID = 0;

        class a extends e1<Map.Entry<K, Collection<V>>, Map.Entry<K, Collection<V>>> {
            final /* synthetic */ SynchronizedAsMapEntries b;

            /* JADX INFO: renamed from: com.google.common.collect.Synchronized$SynchronizedAsMapEntries$a$a, reason: collision with other inner class name */
            class C0373a extends w<K, Collection<V>> {
                final /* synthetic */ Map.Entry a;
                final /* synthetic */ a b;

                C0373a(a r1, Map.Entry r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // com.google.common.collect.w
                protected Map.Entry<K, Collection<V>> a() {
                    return this.a;
                }

                public Collection<V> d() {
                    return Synchronized.d((Collection) this.a.getValue(), this.b.b.mutex);
                }

                @Override // com.google.common.collect.z
                protected /* bridge */ /* synthetic */ Object delegate() {
                    return a();
                }

                @Override // com.google.common.collect.w, java.util.Map.Entry
                public /* bridge */ /* synthetic */ Object getValue() {
                    return d();
                }
            }

            a(SynchronizedAsMapEntries r1, Iterator r2) {
                this.b = r1;
                super(r2);
            }

            @Override // com.google.common.collect.e1
            /* bridge */ /* synthetic */ Object a(Object r1) {
                return b((Map.Entry) r1);
            }

            Map.Entry<K, Collection<V>> b(Map.Entry<K, Collection<V>> r2) {
                return new C0373a(this, r2);
            }
        }

        SynchronizedAsMapEntries(Set<Map.Entry<K, Collection<V>>> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = Maps.f(delegate(), r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = n.a(delegate(), r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, java.util.Collection, java.util.Set
        public boolean equals(@CheckForNull Object r3) {
            if (r3 != this) goto L5;
            return true;
        L5:
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = Sets.a(delegate(), r3);     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r4;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, Collection<V>>> iterator() {
            return new a(this, super.iterator());
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = Maps.v(delegate(), r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = Iterators.r(delegate().iterator(), r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = Iterators.s(delegate().iterator(), r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Object[] r1 = m0.f(delegate());     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            T[] r4 = (T[]) m0.g(delegate(), r3);
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static class SynchronizedAsMapValues<V> extends SynchronizedCollection<Collection<V>> {
        private static final long serialVersionUID = 0;

        class a extends e1<Collection<V>, Collection<V>> {
            final /* synthetic */ SynchronizedAsMapValues b;

            a(SynchronizedAsMapValues r1, Iterator r2) {
                this.b = r1;
                super(r2);
            }

            @Override // com.google.common.collect.e1
            /* bridge */ /* synthetic */ Object a(Object r1) {
                return b((Collection) r1);
            }

            Collection<V> b(Collection<V> r2) {
                return Synchronized.d(r2, this.b.mutex);
            }
        }

        SynchronizedAsMapValues(Collection<Collection<V>> r2, @CheckForNull Object r3) {
            super(r2, r3, null);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Collection<V>> iterator() {
            return new a(this, super.iterator());
        }
    }

    @VisibleForTesting
    static class SynchronizedBiMap<K, V> extends SynchronizedMap<K, V> implements k<K, V> {
        private static final long serialVersionUID = 0;

        @RetainedWith
        @CheckForNull
        private transient k<V, K> inverse;

        @CheckForNull
        private transient Set<V> valueSet;

        private SynchronizedBiMap(k<K, V> r1, @CheckForNull Object r2, @CheckForNull k<V, K> r3) {
            super(r1, r2);
            this.inverse = r3;
        }

        /* synthetic */ SynchronizedBiMap(k r1, Object r2, k r3, a r4) {
            this(r1, r2, r3);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        k<K, V> delegate() {
            return (k) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Map delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.k
        @CheckForNull
        public V forcePut(K r3, V r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            V r5 = delegate().forcePut(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.k
        public k<V, K> inverse() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.inverse != null) goto L7;
            this.inverse = new SynchronizedBiMap(delegate().inverse(), this.mutex, this);     // Catch: Throwable -> L10
        L7:
            k<V, K> r1 = this.inverse;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return values();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<V> values() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.valueSet != null) goto L7;
            this.valueSet = Synchronized.n(delegate().values(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Set<V> r1 = this.valueSet;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }
    }

    @VisibleForTesting
    static class SynchronizedCollection<E> extends SynchronizedObject implements Collection<E> {
        private static final long serialVersionUID = 0;

        private SynchronizedCollection(Collection<E> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        /* synthetic */ SynchronizedCollection(Collection r1, Object r2, a r3) {
            this(r1, r2);
        }

        @Override // java.util.Collection
        public boolean add(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().add(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends E> r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().addAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Collection
        public void clear() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            delegate().clear();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public boolean contains(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().contains(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        public boolean containsAll(Collection<?> r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().containsAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        Collection<E> delegate() {
            return (Collection) super.delegate();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r1 = delegate().isEmpty();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        public Iterator<E> iterator() {
            return delegate().iterator();
        }

        public boolean remove(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().remove(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        public boolean removeAll(Collection<?> r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().removeAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        public boolean retainAll(Collection<?> r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().retainAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Collection
        public int size() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().size();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        public Object[] toArray() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Object[] r1 = delegate().toArray();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        public <T> T[] toArray(T[] r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            T[] r4 = (T[]) delegate().toArray(r3);
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static final class SynchronizedDeque<E> extends SynchronizedQueue<E> implements Deque<E> {
        private static final long serialVersionUID = 0;

        SynchronizedDeque(Deque<E> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // java.util.Deque
        public void addFirst(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            delegate().addFirst(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public void addLast(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            delegate().addLast(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedQueue, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedQueue, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedQueue, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        Deque<E> delegate() {
            return (Deque) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedQueue, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Queue delegate() {
            return delegate();
        }

        @Override // java.util.Deque
        public Iterator<E> descendingIterator() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Iterator<E> r1 = delegate().descendingIterator();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public E getFirst() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().getFirst();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public E getLast() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().getLast();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public boolean offerFirst(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().offerFirst(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public boolean offerLast(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().offerLast(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        @CheckForNull
        public E peekFirst() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().peekFirst();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        @CheckForNull
        public E peekLast() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().peekLast();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        @CheckForNull
        public E pollFirst() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().pollFirst();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        @CheckForNull
        public E pollLast() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().pollLast();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public E pop() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().pop();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public void push(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            delegate().push(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public E removeFirst() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().removeFirst();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public boolean removeFirstOccurrence(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().removeFirstOccurrence(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public E removeLast() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().removeLast();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Deque
        public boolean removeLastOccurrence(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().removeLastOccurrence(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }
    }

    @GwtIncompatible
    private static class SynchronizedEntry<K, V> extends SynchronizedObject implements Map.Entry<K, V> {
        private static final long serialVersionUID = 0;

        SynchronizedEntry(Map.Entry<K, V> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        Map.Entry<K, V> delegate() {
            return (Map.Entry) super.delegate();
        }

        @Override // java.util.Map.Entry
        public boolean equals(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().equals(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            K r1 = delegate().getKey();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            V r1 = delegate().getValue();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().hashCode();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map.Entry
        public V setValue(V r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            V r4 = delegate().setValue(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static class SynchronizedList<E> extends SynchronizedCollection<E> implements List<E> {
        private static final long serialVersionUID = 0;

        SynchronizedList(List<E> r2, @CheckForNull Object r3) {
            super(r2, r3, null);
        }

        @Override // java.util.List
        public void add(int r3, E r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            delegate().add(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.List
        public boolean addAll(int r3, Collection<? extends E> r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r5 = delegate().addAll(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        List<E> delegate() {
            return (List) super.delegate();
        }

        @Override // java.util.Collection, java.util.List
        public boolean equals(@CheckForNull Object r3) {
            if (r3 != this) goto L5;
            return true;
        L5:
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().equals(r3);     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r4;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // java.util.List
        public E get(int r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r4 = delegate().get(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Collection, java.util.List
        public int hashCode() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().hashCode();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.List
        public int indexOf(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r4 = delegate().indexOf(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.List
        public int lastIndexOf(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r4 = delegate().lastIndexOf(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator() {
            return delegate().listIterator();
        }

        @Override // java.util.List
        public ListIterator<E> listIterator(int r2) {
            return delegate().listIterator(r2);
        }

        @Override // java.util.List
        public E remove(int r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r4 = delegate().remove(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.List
        public E set(int r3, E r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r5 = delegate().set(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.List
        public List<E> subList(int r3, int r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            List<E> r5 = Synchronized.b(delegate().subList(r3, r4), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static class SynchronizedListMultimap<K, V> extends SynchronizedMultimap<K, V> implements i0<K, V> {
        private static final long serialVersionUID = 0;

        SynchronizedListMultimap(i0<K, V> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        i0<K, V> delegate() {
            return (i0) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ j0 delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection get(Object r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public List<V> get(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            List<V> r4 = Synchronized.b(delegate().get(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection removeAll(@CheckForNull Object r1) {
            return removeAll(r1);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public List<V> removeAll(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            List<V> r4 = delegate().removeAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection replaceValues(Object r1, Iterable r2) {
            return replaceValues(r1, r2);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public List<V> replaceValues(K r3, Iterable<? extends V> r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            List<V> r5 = delegate().replaceValues(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static class SynchronizedMap<K, V> extends SynchronizedObject implements Map<K, V> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient Set<Map.Entry<K, V>> entrySet;

        @CheckForNull
        transient Set<K> keySet;

        @CheckForNull
        transient Collection<V> values;

        SynchronizedMap(Map<K, V> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // java.util.Map
        public void clear() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            delegate().clear();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map
        public boolean containsKey(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().containsKey(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        public boolean containsValue(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().containsValue(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        Map<K, V> delegate() {
            return (Map) super.delegate();
        }

        public Set<Map.Entry<K, V>> entrySet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.entrySet != null) goto L7;
            this.entrySet = Synchronized.n(delegate().entrySet(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Set<Map.Entry<K, V>> r1 = this.entrySet;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        @Override // java.util.Map
        public boolean equals(@CheckForNull Object r3) {
            if (r3 != this) goto L5;
            return true;
        L5:
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().equals(r3);     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r4;
        L10:
            th = move-exception;
            throw th;
        }

        @CheckForNull
        public V get(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            V r4 = delegate().get(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map
        public int hashCode() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().hashCode();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r1 = delegate().isEmpty();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map
        public Set<K> keySet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.keySet != null) goto L7;
            this.keySet = Synchronized.n(delegate().keySet(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Set<K> r1 = this.keySet;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        @Override // java.util.Map
        @CheckForNull
        public V put(K r3, V r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            V r5 = delegate().put(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            delegate().putAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map
        @CheckForNull
        public V remove(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            V r4 = delegate().remove(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Map
        public int size() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().size();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        public Collection<V> values() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.values != null) goto L7;
            this.values = Synchronized.e(delegate().values(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Collection<V> r1 = this.values;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }
    }

    private static class SynchronizedMultimap<K, V> extends SynchronizedObject implements j0<K, V> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient Map<K, Collection<V>> asMap;

        @CheckForNull
        transient Collection<Map.Entry<K, V>> entries;

        @CheckForNull
        transient Set<K> keySet;

        @CheckForNull
        transient k0<K> keys;

        @CheckForNull
        transient Collection<V> valuesCollection;

        SynchronizedMultimap(j0<K, V> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // com.google.common.collect.j0
        public Map<K, Collection<V>> asMap() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.asMap != null) goto L7;
            this.asMap = new SynchronizedAsMap(delegate().asMap(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Map<K, Collection<V>> r1 = this.asMap;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        @Override // com.google.common.collect.j0
        public void clear() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            delegate().clear();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public boolean containsEntry(@CheckForNull Object r3, @CheckForNull Object r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r5 = delegate().containsEntry(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public boolean containsKey(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().containsKey(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public boolean containsValue(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().containsValue(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        j0<K, V> delegate() {
            return (j0) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.j0
        public Collection<Map.Entry<K, V>> entries() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.entries != null) goto L7;
            this.entries = Synchronized.d(delegate().entries(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Collection<Map.Entry<K, V>> r1 = this.entries;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        @Override // com.google.common.collect.j0
        public boolean equals(@CheckForNull Object r3) {
            if (r3 != this) goto L5;
            return true;
        L5:
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().equals(r3);     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r4;
        L10:
            th = move-exception;
            throw th;
        }

        public Collection<V> get(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Collection<V> r4 = Synchronized.d(delegate().get(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public int hashCode() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().hashCode();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public boolean isEmpty() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r1 = delegate().isEmpty();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public Set<K> keySet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.keySet != null) goto L7;
            this.keySet = Synchronized.c(delegate().keySet(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Set<K> r1 = this.keySet;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        @Override // com.google.common.collect.j0
        public k0<K> keys() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.keys != null) goto L7;
            this.keys = Synchronized.j(delegate().keys(), this.mutex);     // Catch: Throwable -> L10
        L7:
            k0<K> r1 = this.keys;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        @Override // com.google.common.collect.j0
        public boolean put(K r3, V r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r5 = delegate().put(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public boolean putAll(j0<? extends K, ? extends V> r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().putAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public boolean putAll(K r3, Iterable<? extends V> r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r5 = delegate().putAll(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public boolean remove(@CheckForNull Object r3, @CheckForNull Object r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r5 = delegate().remove(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        public Collection<V> removeAll(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Collection<V> r4 = delegate().removeAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        public Collection<V> replaceValues(K r3, Iterable<? extends V> r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Collection<V> r5 = delegate().replaceValues(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public int size() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().size();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.j0
        public Collection<V> values() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.valuesCollection != null) goto L7;
            this.valuesCollection = Synchronized.e(delegate().values(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Collection<V> r1 = this.valuesCollection;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }
    }

    private static class SynchronizedMultiset<E> extends SynchronizedCollection<E> implements k0<E> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient Set<E> elementSet;

        @CheckForNull
        transient Set<k0.a<E>> entrySet;

        SynchronizedMultiset(k0<E> r2, @CheckForNull Object r3) {
            super(r2, r3, null);
        }

        @Override // com.google.common.collect.k0
        public int add(E r3, int r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r5 = delegate().add(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.k0
        public int count(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r4 = delegate().count(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        k0<E> delegate() {
            return (k0) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.k0
        public Set<E> elementSet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.elementSet != null) goto L7;
            this.elementSet = Synchronized.c(delegate().elementSet(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Set<E> r1 = this.elementSet;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        @Override // com.google.common.collect.k0
        public Set<k0.a<E>> entrySet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.entrySet != null) goto L7;
            this.entrySet = Synchronized.c(delegate().entrySet(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Set<k0.a<E>> r1 = this.entrySet;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        @Override // java.util.Collection, com.google.common.collect.k0
        public boolean equals(@CheckForNull Object r3) {
            if (r3 != this) goto L5;
            return true;
        L5:
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().equals(r3);     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r4;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Collection, com.google.common.collect.k0
        public int hashCode() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().hashCode();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.k0
        public int remove(@CheckForNull Object r3, int r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r5 = delegate().remove(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.k0
        public int setCount(E r3, int r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r5 = delegate().setCount(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.k0
        public boolean setCount(E r3, int r4, int r5) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r6 = delegate().setCount(r3, r4, r5);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r6;
        L7:
            th = move-exception;
            throw th;
        }
    }

    @GwtIncompatible
    @VisibleForTesting
    static class SynchronizedNavigableMap<K, V> extends SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient NavigableSet<K> descendingKeySet;

        @CheckForNull
        transient NavigableMap<K, V> descendingMap;

        @CheckForNull
        transient NavigableSet<K> navigableKeySet;

        SynchronizedNavigableMap(NavigableMap<K, V> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> ceilingEntry(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map.Entry<K, V> r4 = Synchronized.f(delegate().ceilingEntry(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K ceilingKey(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            K r4 = delegate().ceilingKey(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Map delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        NavigableMap<K, V> delegate() {
            return (NavigableMap) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ SortedMap delegate() {
            return delegate();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            NavigableSet<K> r1 = this.descendingKeySet;     // Catch: Throwable -> L11
            if (r1 != null) goto L9;
            NavigableSet<K> r2 = Synchronized.l(delegate().descendingKeySet(), this.mutex);     // Catch: Throwable -> L11
            this.descendingKeySet = r2;     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
            return r2;
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            return r1;
        L11:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            NavigableMap<K, V> r1 = this.descendingMap;     // Catch: Throwable -> L11
            if (r1 != null) goto L9;
            NavigableMap<K, V> r2 = Synchronized.k(delegate().descendingMap(), this.mutex);     // Catch: Throwable -> L11
            this.descendingMap = r2;     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
            return r2;
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            return r1;
        L11:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> firstEntry() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map.Entry<K, V> r1 = Synchronized.f(delegate().firstEntry(), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> floorEntry(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map.Entry<K, V> r4 = Synchronized.f(delegate().floorEntry(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K floorKey(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            K r4 = delegate().floorKey(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K r3, boolean r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            NavigableMap<K, V> r5 = Synchronized.k(delegate().headMap(r3, r4), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(K r2) {
            return headMap(r2, false);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> higherEntry(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map.Entry<K, V> r4 = Synchronized.f(delegate().higherEntry(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K higherKey(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            K r4 = delegate().higherKey(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> lastEntry() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map.Entry<K, V> r1 = Synchronized.f(delegate().lastEntry(), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> lowerEntry(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map.Entry<K, V> r4 = Synchronized.f(delegate().lowerEntry(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public K lowerKey(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            K r4 = delegate().lowerKey(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            NavigableSet<K> r1 = this.navigableKeySet;     // Catch: Throwable -> L11
            if (r1 != null) goto L9;
            NavigableSet<K> r2 = Synchronized.l(delegate().navigableKeySet(), this.mutex);     // Catch: Throwable -> L11
            this.navigableKeySet = r2;     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
            return r2;
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            return r1;
        L11:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> pollFirstEntry() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map.Entry<K, V> r1 = Synchronized.f(delegate().pollFirstEntry(), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public Map.Entry<K, V> pollLastEntry() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map.Entry<K, V> r1 = Synchronized.f(delegate().pollLastEntry(), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K r3, boolean r4, K r5, boolean r6) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            NavigableMap<K, V> r7 = Synchronized.k(delegate().subMap(r3, r4, r5, r6), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r7;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(K r3, K r4) {
            return subMap(r3, true, r4, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K r3, boolean r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            NavigableMap<K, V> r5 = Synchronized.k(delegate().tailMap(r3, r4), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(K r2) {
            return tailMap(r2, true);
        }
    }

    @GwtIncompatible
    @VisibleForTesting
    static class SynchronizedNavigableSet<E> extends SynchronizedSortedSet<E> implements NavigableSet<E> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient NavigableSet<E> descendingSet;

        SynchronizedNavigableSet(NavigableSet<E> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E ceiling(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r4 = delegate().ceiling(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        NavigableSet<E> delegate() {
            return (NavigableSet) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Set delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ SortedSet delegate() {
            return delegate();
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return delegate().descendingIterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            NavigableSet<E> r1 = this.descendingSet;     // Catch: Throwable -> L11
            if (r1 != null) goto L9;
            NavigableSet<E> r2 = Synchronized.l(delegate().descendingSet(), this.mutex);     // Catch: Throwable -> L11
            this.descendingSet = r2;     // Catch: Throwable -> L11
            monitor-exit(r0);     // Catch: Throwable -> L11
            return r2;
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            return r1;
        L11:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E floor(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r4 = delegate().floor(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E r3, boolean r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            NavigableSet<E> r5 = Synchronized.l(delegate().headSet(r3, r4), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> headSet(E r2) {
            return headSet(r2, false);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E higher(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r4 = delegate().higher(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E lower(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r4 = delegate().lower(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E pollFirst() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().pollFirst();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public E pollLast() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().pollLast();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E r3, boolean r4, E r5, boolean r6) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            NavigableSet<E> r7 = Synchronized.l(delegate().subSet(r3, r4, r5, r6), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r7;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> subSet(E r3, E r4) {
            return subSet(r3, true, r4, false);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E r3, boolean r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            NavigableSet<E> r5 = Synchronized.l(delegate().tailSet(r3, r4), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> tailSet(E r2) {
            return tailSet(r2, true);
        }
    }

    static class SynchronizedObject implements Serializable {

        @GwtIncompatible
        private static final long serialVersionUID = 0;
        final Object delegate;
        final Object mutex;

        SynchronizedObject(Object r1, @CheckForNull Object r2) {
            this.delegate = com.google.common.base.o.p(r1);
            if (r2 != null) goto L5;
            r2 = this;
        L5:
            this.mutex = r2;
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream r2) throws IOException {
            Object r0 = this.mutex;
            monitor-enter(r0);
            r2.defaultWriteObject();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        Object delegate() {
            return this.delegate;
        }

        public String toString() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            String r1 = this.delegate.toString();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
        private static final long serialVersionUID = 0;

        SynchronizedQueue(Queue<E> r2, @CheckForNull Object r3) {
            super(r2, r3, null);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        Queue<E> delegate() {
            return (Queue) super.delegate();
        }

        @Override // java.util.Queue
        public E element() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().element();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Queue
        public boolean offer(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().offer(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Queue
        @CheckForNull
        public E peek() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().peek();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Queue
        @CheckForNull
        public E poll() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().poll();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Queue
        public E remove() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().remove();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static class SynchronizedRandomAccessList<E> extends SynchronizedList<E> implements RandomAccess {
        private static final long serialVersionUID = 0;

        SynchronizedRandomAccessList(List<E> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }
    }

    static class SynchronizedSet<E> extends SynchronizedCollection<E> implements Set<E> {
        private static final long serialVersionUID = 0;

        SynchronizedSet(Set<E> r2, @CheckForNull Object r3) {
            super(r2, r3, null);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        Set<E> delegate() {
            return (Set) super.delegate();
        }

        public boolean equals(@CheckForNull Object r3) {
            if (r3 != this) goto L5;
            return true;
        L5:
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().equals(r3);     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r4;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().hashCode();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static class SynchronizedSetMultimap<K, V> extends SynchronizedMultimap<K, V> implements w0<K, V> {
        private static final long serialVersionUID = 0;

        @CheckForNull
        transient Set<Map.Entry<K, V>> entrySet;

        SynchronizedSetMultimap(w0<K, V> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ j0 delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        w0<K, V> delegate() {
            return (w0) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection entries() {
            return entries();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public Set<Map.Entry<K, V>> entries() {
            Object r0 = this.mutex;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.entrySet != null) goto L7;
            this.entrySet = Synchronized.n(delegate().entries(), this.mutex);     // Catch: Throwable -> L10
        L7:
            Set<Map.Entry<K, V>> r1 = this.entrySet;     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection get(Object r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public Set<V> get(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Set<V> r4 = Synchronized.n(delegate().get(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection removeAll(@CheckForNull Object r1) {
            return removeAll(r1);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public Set<V> removeAll(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Set<V> r4 = delegate().removeAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection replaceValues(Object r1, Iterable r2) {
            return replaceValues(r1, r2);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public Set<V> replaceValues(K r3, Iterable<? extends V> r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Set<V> r5 = delegate().replaceValues(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }
    }

    static class SynchronizedSortedMap<K, V> extends SynchronizedMap<K, V> implements SortedMap<K, V> {
        private static final long serialVersionUID = 0;

        SynchronizedSortedMap(SortedMap<K, V> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // java.util.SortedMap
        @CheckForNull
        public Comparator<? super K> comparator() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Comparator<? super K> r1 = delegate().comparator();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Map delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, com.google.common.collect.Synchronized.SynchronizedObject
        SortedMap<K, V> delegate() {
            return (SortedMap) super.delegate();
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            K r1 = delegate().firstKey();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        public SortedMap<K, V> headMap(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            SortedMap<K, V> r4 = Synchronized.o(delegate().headMap(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            K r1 = delegate().lastKey();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        public SortedMap<K, V> subMap(K r3, K r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            SortedMap<K, V> r5 = Synchronized.o(delegate().subMap(r3, r4), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        public SortedMap<K, V> tailMap(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            SortedMap<K, V> r4 = Synchronized.o(delegate().tailMap(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }
    }

    static class SynchronizedSortedSet<E> extends SynchronizedSet<E> implements SortedSet<E> {
        private static final long serialVersionUID = 0;

        SynchronizedSortedSet(SortedSet<E> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // java.util.SortedSet
        @CheckForNull
        public Comparator<? super E> comparator() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Comparator<? super E> r1 = delegate().comparator();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Set delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection, com.google.common.collect.Synchronized.SynchronizedObject
        SortedSet<E> delegate() {
            return (SortedSet) super.delegate();
        }

        @Override // java.util.SortedSet
        public E first() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().first();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        public SortedSet<E> headSet(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            SortedSet<E> r4 = Synchronized.a(delegate().headSet(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.util.SortedSet
        public E last() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            E r1 = delegate().last();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        public SortedSet<E> subSet(E r3, E r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            SortedSet<E> r5 = Synchronized.a(delegate().subSet(r3, r4), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        public SortedSet<E> tailSet(E r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            SortedSet<E> r4 = Synchronized.a(delegate().tailSet(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static class SynchronizedSortedSetMultimap<K, V> extends SynchronizedSetMultimap<K, V> implements b1<K, V> {
        private static final long serialVersionUID = 0;

        SynchronizedSortedSetMultimap(b1<K, V> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        b1<K, V> delegate() {
            return (b1) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ j0 delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ w0 delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection get(Object r1) {
            return get(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Set get(Object r1) {
            return get(r1);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public SortedSet<V> get(K r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            SortedSet<V> r4 = Synchronized.a(delegate().get(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection removeAll(@CheckForNull Object r1) {
            return removeAll(r1);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Set removeAll(@CheckForNull Object r1) {
            return removeAll(r1);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public SortedSet<V> removeAll(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            SortedSet<V> r4 = delegate().removeAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Collection replaceValues(Object r1, Iterable r2) {
            return replaceValues(r1, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public /* bridge */ /* synthetic */ Set replaceValues(Object r1, Iterable r2) {
            return replaceValues(r1, r2);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.j0
        public SortedSet<V> replaceValues(K r3, Iterable<? extends V> r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            SortedSet<V> r5 = delegate().replaceValues(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.b1
        @CheckForNull
        public Comparator<? super V> valueComparator() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Comparator<? super V> r1 = delegate().valueComparator();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static final class SynchronizedTable<R, C, V> extends SynchronizedObject implements c1<R, C, V> {

        class a implements com.google.common.base.g<Map<C, V>, Map<C, V>> {
            final /* synthetic */ SynchronizedTable a;

            a(SynchronizedTable r1) {
                this.a = r1;
            }

            public Map<C, V> a(Map<C, V> r2) {
                return Synchronized.i(r2, this.a.mutex);
            }

            @Override // com.google.common.base.g
            public /* bridge */ /* synthetic */ Object apply(Object r1) {
                return a((Map) r1);
            }
        }

        class b implements com.google.common.base.g<Map<R, V>, Map<R, V>> {
            final /* synthetic */ SynchronizedTable a;

            b(SynchronizedTable r1) {
                this.a = r1;
            }

            public Map<R, V> a(Map<R, V> r2) {
                return Synchronized.i(r2, this.a.mutex);
            }

            @Override // com.google.common.base.g
            public /* bridge */ /* synthetic */ Object apply(Object r1) {
                return a((Map) r1);
            }
        }

        SynchronizedTable(c1<R, C, V> r1, @CheckForNull Object r2) {
            super(r1, r2);
        }

        @Override // com.google.common.collect.c1
        public Set<c1.a<R, C, V>> cellSet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Set<c1.a<R, C, V>> r1 = Synchronized.n(delegate().cellSet(), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public void clear() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            delegate().clear();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public Map<R, V> column(C r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map<R, V> r4 = Synchronized.i(delegate().column(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public Set<C> columnKeySet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Set<C> r1 = Synchronized.n(delegate().columnKeySet(), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public Map<C, Map<R, V>> columnMap() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map<C, Map<R, V>> r1 = Synchronized.i(Maps.D(delegate().columnMap(), new b(this)), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public boolean contains(@CheckForNull Object r3, @CheckForNull Object r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r5 = delegate().contains(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public boolean containsColumn(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().containsColumn(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public boolean containsRow(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().containsRow(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public boolean containsValue(@CheckForNull Object r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().containsValue(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        c1<R, C, V> delegate() {
            return (c1) super.delegate();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedObject
        /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.c1
        public boolean equals(@CheckForNull Object r3) {
            if (this != r3) goto L5;
            return true;
        L5:
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r4 = delegate().equals(r3);     // Catch: Throwable -> L10
            monitor-exit(r0);     // Catch: Throwable -> L10
            return r4;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        @CheckForNull
        public V get(@CheckForNull Object r3, @CheckForNull Object r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            V r5 = delegate().get(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public int hashCode() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().hashCode();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public boolean isEmpty() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            boolean r1 = delegate().isEmpty();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        @CheckForNull
        public V put(R r3, C r4, V r5) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            V r6 = delegate().put(r3, r4, r5);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r6;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public void putAll(c1<? extends R, ? extends C, ? extends V> r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            delegate().putAll(r3);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        @CheckForNull
        public V remove(@CheckForNull Object r3, @CheckForNull Object r4) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            V r5 = delegate().remove(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r5;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public Map<C, V> row(R r3) {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map<C, V> r4 = Synchronized.i(delegate().row(r3), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r4;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public Set<R> rowKeySet() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Set<R> r1 = Synchronized.n(delegate().rowKeySet(), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public Map<R, Map<C, V>> rowMap() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Map<R, Map<C, V>> r1 = Synchronized.i(Maps.D(delegate().rowMap(), new a(this)), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public int size() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            int r1 = delegate().size();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.google.common.collect.c1
        public Collection<V> values() {
            Object r0 = this.mutex;
            monitor-enter(r0);
            Collection<V> r1 = Synchronized.e(delegate().values(), this.mutex);     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return r1;
        L7:
            th = move-exception;
            throw th;
        }
    }

    static /* synthetic */ class a {
    }

    static /* synthetic */ SortedSet a(SortedSet r0, Object r1) {
        return p(r0, r1);
    }

    static /* synthetic */ List b(List r0, Object r1) {
        return h(r0, r1);
    }

    static /* synthetic */ Set c(Set r0, Object r1) {
        return r(r0, r1);
    }

    static /* synthetic */ Collection d(Collection r0, Object r1) {
        return q(r0, r1);
    }

    static /* synthetic */ Collection e(Collection r0, Object r1) {
        return g(r0, r1);
    }

    static /* synthetic */ Map.Entry f(Map.Entry r0, Object r1) {
        return m(r0, r1);
    }

    private static <E> Collection<E> g(Collection<E> r2, @CheckForNull Object r3) {
        return new SynchronizedCollection(r2, r3, null);
    }

    private static <E> List<E> h(List<E> r1, @CheckForNull Object r2) {
        if ((r1 instanceof RandomAccess) == false) goto L6;
        return new SynchronizedRandomAccessList(r1, r2);
    L6:
        return new SynchronizedList(r1, r2);
    }

    @VisibleForTesting
    static <K, V> Map<K, V> i(Map<K, V> r1, @CheckForNull Object r2) {
        return new SynchronizedMap(r1, r2);
    }

    static <E> k0<E> j(k0<E> r1, @CheckForNull Object r2) {
        if ((r1 instanceof SynchronizedMultiset) == false) goto L5;
    L9:
        return r1;
    L5:
        if ((r1 instanceof ImmutableMultiset) == true) goto L9;
        return new SynchronizedMultiset(r1, r2);
    }

    @GwtIncompatible
    static <K, V> NavigableMap<K, V> k(NavigableMap<K, V> r1, @CheckForNull Object r2) {
        return new SynchronizedNavigableMap(r1, r2);
    }

    @GwtIncompatible
    static <E> NavigableSet<E> l(NavigableSet<E> r1, @CheckForNull Object r2) {
        return new SynchronizedNavigableSet(r1, r2);
    }

    @CheckForNull
    @GwtIncompatible
    private static <K, V> Map.Entry<K, V> m(@CheckForNull Map.Entry<K, V> r1, @CheckForNull Object r2) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return new SynchronizedEntry(r1, r2);
    }

    @VisibleForTesting
    static <E> Set<E> n(Set<E> r1, @CheckForNull Object r2) {
        return new SynchronizedSet(r1, r2);
    }

    static <K, V> SortedMap<K, V> o(SortedMap<K, V> r1, @CheckForNull Object r2) {
        return new SynchronizedSortedMap(r1, r2);
    }

    private static <E> SortedSet<E> p(SortedSet<E> r1, @CheckForNull Object r2) {
        return new SynchronizedSortedSet(r1, r2);
    }

    private static <E> Collection<E> q(Collection<E> r1, @CheckForNull Object r2) {
        if ((r1 instanceof SortedSet) == false) goto L7;
        return p((SortedSet) r1, r2);
    L7:
        if ((r1 instanceof Set) == false) goto L11;
        return n((Set) r1, r2);
    L11:
        if ((r1 instanceof List) == false) goto L15;
        return h((List) r1, r2);
    L15:
        return g(r1, r2);
    }

    private static <E> Set<E> r(Set<E> r1, @CheckForNull Object r2) {
        if ((r1 instanceof SortedSet) == false) goto L7;
        return p((SortedSet) r1, r2);
    L7:
        return n(r1, r2);
    }
}
