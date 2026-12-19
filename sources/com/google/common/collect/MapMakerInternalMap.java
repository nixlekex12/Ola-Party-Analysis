package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Equivalence;
import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.common.collect.MapMakerInternalMap.h;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
class MapMakerInternalMap<K, V, E extends h<K, V, E>, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    static final v<Object, Object, d> UNSET_WEAK_VALUE_REFERENCE = null;
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient i<K, V, E, S> entryHelper;

    @CheckForNull
    transient Set<Map.Entry<K, V>> entrySet;
    final Equivalence<Object> keyEquivalence;

    @CheckForNull
    transient Set<K> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient Segment<K, V, E, S>[] segments;

    @CheckForNull
    transient Collection<V> values;

    static abstract class AbstractSerializationProxy<K, V> extends com.google.common.collect.t<K, V> implements Serializable {
        private static final long serialVersionUID = 3;
        final int concurrencyLevel;
        transient ConcurrentMap<K, V> delegate;
        final Equivalence<Object> keyEquivalence;
        final Strength keyStrength;
        final Equivalence<Object> valueEquivalence;
        final Strength valueStrength;

        AbstractSerializationProxy(Strength r1, Strength r2, Equivalence<Object> r3, Equivalence<Object> r4, int r5, ConcurrentMap<K, V> r6) {
            this.keyStrength = r1;
            this.valueStrength = r2;
            this.keyEquivalence = r3;
            this.valueEquivalence = r4;
            this.concurrencyLevel = r5;
            this.delegate = r6;
        }

        @Override // com.google.common.collect.t, com.google.common.collect.v, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.t, com.google.common.collect.v, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Map delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.t, com.google.common.collect.v, com.google.common.collect.z
        protected ConcurrentMap<K, V> delegate() {
            return this.delegate;
        }

        void readEntries(ObjectInputStream r4) throws IOException, ClassNotFoundException {
        L2:
            Object r0 = r4.readObject();
            if (r0 == null) goto L4;
            Object r1 = r4.readObject();
            this.delegate.put((K) r0, (V) r1);
            goto L2
        }

        MapMaker readMapMaker(ObjectInputStream r2) throws IOException {
            int r3 = r2.readInt();
            return new MapMaker().g(r3).j(this.keyStrength).k(this.valueStrength).h(this.keyEquivalence).a(this.concurrencyLevel);
        }

        void writeMapTo(ObjectOutputStream r4) throws IOException {
            r4.writeInt(this.delegate.size());
            Iterator<Map.Entry<K, V>> r0 = this.delegate.entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            Map.Entry<K, V> r1 = r0.next();
            r4.writeObject(r1.getKey());
            r4.writeObject(r1.getValue());
            goto L4
        L6:
            r4.writeObject(null);
        }
    }

    static abstract class Segment<K, V, E extends h<K, V, E>, S extends Segment<K, V, E, S>> extends ReentrantLock {
        volatile int count;

        @Weak
        final MapMakerInternalMap<K, V, E, S> map;
        final int maxSegmentSize;
        int modCount;
        final AtomicInteger readCount;

        @CheckForNull
        volatile AtomicReferenceArray<E> table;
        int threshold;

        Segment(MapMakerInternalMap<K, V, E, S> r2, int r3, int r4) {
            this.readCount = new AtomicInteger();
            this.map = r2;
            this.maxSegmentSize = r4;
            initTable(newEntryArray(r3));
        }

        static <K, V, E extends h<K, V, E>> boolean isCollected(E r0) {
            if (r0.getValue() != null) goto L5;
            return true;
        L5:
            return false;
        }

        abstract E castForTesting(h<K, V, ?> r1);

        void clear() {
            if (this.count == 0) goto L14;
            lock();
            AtomicReferenceArray<E> r0 = this.table;     // Catch: Throwable -> L11
            int r2 = 0;
        L7:
            if (r2 >= r0.length()) goto L9;
            r0.set(r2, null);     // Catch: Throwable -> L11
            r2 = r2 + 1;     // Catch: Throwable -> L11
            goto L7
        L9:
            maybeClearReferenceQueues();     // Catch: Throwable -> L11
            this.readCount.set(0);     // Catch: Throwable -> L11
            this.modCount++;     // Catch: Throwable -> L11
            this.count = 0;     // Catch: Throwable -> L11
            unlock();
            return;
        L11:
            th = move-exception;
            unlock();
            throw th;
        }

        <T> void clearReferenceQueue(ReferenceQueue<T> r2) {
        L3:
            if (r2.poll() != null) goto L3;
        }

        @CanIgnoreReturnValue
        boolean clearValueForTesting(K r9, int r10, v<K, V, ? extends h<K, V, ?>> r11) {
            lock();
            AtomicReferenceArray<E> r0 = this.table;     // Catch: Throwable -> L22
            int r1 = (r0.length() - 1) & r10;     // Catch: Throwable -> L22
            E r3 = r0.get(r1);     // Catch: Throwable -> L22
            h r4 = r3;
        L5:
            if (r4 == null) goto L20;
            Object r6 = r4.getKey();     // Catch: Throwable -> L22
            if (r4.getHash() != r10) goto L18;
            if (r6 == null) goto L18;
            if (this.map.keyEquivalence.equivalent(r9, r6) == false) goto L18;
            if (((u) r4).getValueReference() != r11) goto L16;
            r0.set(r1, (E) removeFromChain(r3, r4));     // Catch: Throwable -> L22
            unlock();
            return true;
        L16:
            unlock();
            return false;
        L18:
            r4 = r4.getNext();     // Catch: Throwable -> L22
            goto L5
        L20:
            unlock();
            return false;
        L22:
            th = move-exception;
            unlock();
            throw th;
        }

        boolean containsKey(Object r3, int r4) {
            boolean r1 = false;
            if (this.count == 0) goto L11;
            h r5 = getLiveEntry(r3, r4);     // Catch: Throwable -> L13
            if (r5 == null) goto L9;
            if (r5.getValue() == null) goto L9;
            r1 = true;
        L9:
            postReadCleanup();
            return r1;
        L11:
            postReadCleanup();
            return false;
        L13:
            th = move-exception;
            postReadCleanup();
            throw th;
        }

        @VisibleForTesting
        boolean containsValue(Object r8) {
        L20:
            th = move-exception;
            postReadCleanup();
            throw th;
        L3:
            if (this.count == 0) goto L18;
            AtomicReferenceArray<E> r0 = this.table;     // Catch: Throwable -> L20
            int r2 = r0.length();     // Catch: Throwable -> L20
            int r3 = 0;
        L5:
            if (r3 >= r2) goto L18;
            E r4 = r0.get(r3);     // Catch: Throwable -> L20
        L7:
            if (r4 == null) goto L17;
            V r5 = getLiveValue(r4);     // Catch: Throwable -> L20
            if (r5 != null) goto L12;
        L15:
            r4 = r4.getNext();     // Catch: Throwable -> L20
            goto L7
        L12:
            if (this.map.valueEquivalence().equivalent(r8, r5) == false) goto L15;
            postReadCleanup();
            return true;
        L17:
            r3 = r3 + 1;
        L18:
            postReadCleanup();
            return false;
        }

        E copyEntry(E r3, E r4) {
            return (E) this.map.entryHelper.c(self(), r3, r4);
        }

        E copyForTesting(h<K, V, ?> r3, @CheckForNull h<K, V, ?> r4) {
            return (E) this.map.entryHelper.c(self(), castForTesting(r3), castForTesting(r4));
        }

        @GuardedBy
        void drainKeyReferenceQueue(ReferenceQueue<K> r4) {
            int r0 = 0;
        L3:
            Reference<? extends K> r1 = r4.poll();
            if (r1 == null) goto L7;
            MapMakerInternalMap<K, V, E, S> r2 = this.map;
            r2.reclaimKey((h) r1);
            r0 = r0 + 1;
            if (r0 != 16) goto L3;
            return;
        }

        @GuardedBy
        void drainValueReferenceQueue(ReferenceQueue<V> r4) {
            int r0 = 0;
        L3:
            Reference<? extends V> r1 = r4.poll();
            if (r1 == null) goto L7;
            MapMakerInternalMap<K, V, E, S> r2 = this.map;
            r2.reclaimValue((v) r1);
            r0 = r0 + 1;
            if (r0 != 16) goto L3;
            return;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @GuardedBy
        void expand() {
            AtomicReferenceArray<E> r0 = this.table;
            int r1 = r0.length();
            if (r1 < 1073741824) goto L5;
            return;
        L5:
            int r2 = this.count;
            AtomicReferenceArray<E> r3 = newEntryArray(r1 << 1);
            this.threshold = (r3.length() * 3) / 4;
            int r4 = r3.length() - 1;
            int r5 = 0;
        L6:
            if (r5 >= r1) goto L26;
            E r6 = r0.get(r5);
            if (r6 == null) goto L25;
            h r7 = r6.getNext();
            int r8 = r6.getHash() & r4;
            if (r7 != null) goto L12;
            r3.set(r8, r6);
            goto L25
        L12:
            h r9 = r6;
        L13:
            if (r7 == null) goto L18;
            int r10 = r7.getHash() & r4;
            if (r10 == r8) goto L17;
            r9 = r7;
            r8 = r10;
        L17:
            r7 = r7.getNext();
            goto L13
        L18:
            r3.set(r8, r9);
        L19:
            if (r6 == r9) goto L25;
            int r11 = r6.getHash() & r4;
            h r12 = copyEntry(r6, (h) r3.get(r11));
            if (r12 == null) goto L23;
            r3.set(r11, r12);
        L24:
            r6 = r6.getNext();
            goto L19
        L23:
            r2 = r2 - 1;
        L25:
            r5 = r5 + 1;
            goto L6
        L26:
            this.table = r3;
            this.count = r2;
        }

        V get(Object r1, int r2) {
            h r3 = getLiveEntry(r1, r2);     // Catch: Throwable -> L11
            if (r3 != null) goto L6;
            postReadCleanup();
            return null;
        L6:
            V r4 = (V) r3.getValue();
            if (r4 != null) goto L9;
            tryDrainReferenceQueues();     // Catch: Throwable -> L11
        L9:
            postReadCleanup();
            return r4;
        L11:
            th = move-exception;
            postReadCleanup();
            throw th;
        }

        E getEntry(Object r4, int r5) {
            if (this.count == 0) goto L16;
            E r0 = (E) getFirst(r5);
        L5:
            if (r0 == null) goto L23;
            if (r0.getHash() != r5) goto L15;
            Object r1 = r0.getKey();
            if (r1 != null) goto L13;
            tryDrainReferenceQueues();
            goto L15
        L13:
            if (this.map.keyEquivalence.equivalent(r4, r1) == false) goto L15;
            return r0;
        L15:
            r0 = (E) r0.getNext();
            goto L5
        L23:
            return null;
        L16:
            return null;
        }

        E getFirst(int r3) {
            AtomicReferenceArray<E> r0 = this.table;
            return r0.get(r3 & (r0.length() - 1));
        }

        ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            throw new AssertionError();
        }

        E getLiveEntry(Object r1, int r2) {
            return (E) getEntry(r1, r2);
        }

        @CheckForNull
        V getLiveValue(E r3) {
            if (r3.getKey() != null) goto L6;
            tryDrainReferenceQueues();
            return null;
        L6:
            V r4 = (V) r3.getValue();
            if (r4 != null) goto L10;
            tryDrainReferenceQueues();
            return null;
        L10:
            return r4;
        }

        @CheckForNull
        V getLiveValueForTesting(h<K, V, ?> r1) {
            return getLiveValue(castForTesting(r1));
        }

        ReferenceQueue<V> getValueReferenceQueueForTesting() {
            throw new AssertionError();
        }

        v<K, V, E> getWeakValueReferenceForTesting(h<K, V, ?> r1) {
            throw new AssertionError();
        }

        void initTable(AtomicReferenceArray<E> r3) {
            int r0 = (r3.length() * 3) / 4;
            this.threshold = r0;
            if (r0 != this.maxSegmentSize) goto L5;
            this.threshold = r0 + 1;
        L5:
            this.table = r3;
        }

        void maybeClearReferenceQueues() {
        }

        @GuardedBy
        void maybeDrainReferenceQueues() {
        }

        AtomicReferenceArray<E> newEntryArray(int r2) {
            return new AtomicReferenceArray(r2);
        }

        E newEntryForTesting(K r3, int r4, @CheckForNull h<K, V, ?> r5) {
            return (E) this.map.entryHelper.e(self(), r3, r4, castForTesting(r5));
        }

        v<K, V, E> newWeakValueReferenceForTesting(h<K, V, ?> r1, V r2) {
            throw new AssertionError();
        }

        void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) != 0) goto L6;
            runCleanup();
            return;
        }

        @GuardedBy
        void preWriteCleanup() {
            runLockedCleanup();
        }

        V put(K r9, int r10, V r11, boolean r12) {
            lock();
            preWriteCleanup();     // Catch: Throwable -> L29
            int r0 = this.count + 1;     // Catch: Throwable -> L29
            if (r0 <= this.threshold) goto L6;
            expand();     // Catch: Throwable -> L29
            r0 = this.count + 1;     // Catch: Throwable -> L29
        L6:
            AtomicReferenceArray<E> r1 = this.table;     // Catch: Throwable -> L29
            int r2 = (r1.length() - 1) & r10;     // Catch: Throwable -> L29
            E r3 = r1.get(r2);     // Catch: Throwable -> L29
            h r4 = r3;
        L8:
            if (r4 == null) goto L26;
            Object r6 = r4.getKey();     // Catch: Throwable -> L29
            if (r4.getHash() != r10) goto L25;
            if (r6 == null) goto L25;
            if (this.map.keyEquivalence.equivalent(r9, r6) == false) goto L25;
            V r13 = (V) r4.getValue();
            if (r13 != null) goto L19;
            this.modCount++;     // Catch: Throwable -> L29
            setValue(r4, r11);     // Catch: Throwable -> L29
            this.count = this.count;     // Catch: Throwable -> L29
            unlock();
            return null;
        L19:
            if (r12 == false) goto L22;
            unlock();
            return r13;
        L22:
            this.modCount++;     // Catch: Throwable -> L29
            setValue(r4, r11);     // Catch: Throwable -> L29
            unlock();
            return r13;
        L25:
            r4 = r4.getNext();     // Catch: Throwable -> L29
            goto L8
        L26:
            this.modCount++;     // Catch: Throwable -> L29
            h r14 = this.map.entryHelper.e(self(), r9, r10, r3);     // Catch: Throwable -> L29
            setValue(r14, r11);     // Catch: Throwable -> L29
            r1.set(r2, (E) r14);     // Catch: Throwable -> L29
            this.count = r0;     // Catch: Throwable -> L29
            unlock();
            return null;
        L29:
            th = move-exception;
            unlock();
            throw th;
        }

        @CanIgnoreReturnValue
        boolean reclaimKey(E r5, int r6) {
            lock();
            AtomicReferenceArray<E> r0 = this.table;     // Catch: Throwable -> L13
            int r7 = r6 & (r0.length() - 1);     // Catch: Throwable -> L13
            E r1 = r0.get(r7);     // Catch: Throwable -> L13
            h r3 = r1;
        L4:
            if (r3 == null) goto L11;
            if (r3 == r5) goto L6;
            r3 = r3.getNext();     // Catch: Throwable -> L13
            goto L4
        L6:
            this.modCount++;     // Catch: Throwable -> L13
            h r8 = removeFromChain(r1, r3);     // Catch: Throwable -> L13
            int r2 = this.count - 1;     // Catch: Throwable -> L13
            r0.set(r7, (E) r8);     // Catch: Throwable -> L13
            this.count = r2;     // Catch: Throwable -> L13
            unlock();
            return true;
        L11:
            unlock();
            return false;
        L13:
            th = move-exception;
            unlock();
            throw th;
        }

        @CanIgnoreReturnValue
        boolean reclaimValue(K r9, int r10, v<K, V, E> r11) {
            lock();
            AtomicReferenceArray<E> r0 = this.table;     // Catch: Throwable -> L22
            int r1 = (r0.length() - 1) & r10;     // Catch: Throwable -> L22
            E r3 = r0.get(r1);     // Catch: Throwable -> L22
            h r4 = r3;
        L5:
            if (r4 == null) goto L20;
            Object r6 = r4.getKey();     // Catch: Throwable -> L22
            if (r4.getHash() != r10) goto L18;
            if (r6 == null) goto L18;
            if (this.map.keyEquivalence.equivalent(r9, r6) == false) goto L18;
            if (((u) r4).getValueReference() != r11) goto L16;
            this.modCount++;     // Catch: Throwable -> L22
            h r12 = removeFromChain(r3, r4);     // Catch: Throwable -> L22
            int r13 = this.count - 1;     // Catch: Throwable -> L22
            r0.set(r1, (E) r12);     // Catch: Throwable -> L22
            this.count = r13;     // Catch: Throwable -> L22
            unlock();
            return true;
        L16:
            unlock();
            return false;
        L18:
            r4 = r4.getNext();     // Catch: Throwable -> L22
            goto L5
        L20:
            unlock();
            return false;
        L22:
            th = move-exception;
            unlock();
            throw th;
        }

        @CanIgnoreReturnValue
        V remove(Object r8, int r9) {
            lock();
            preWriteCleanup();     // Catch: Throwable -> L25
            AtomicReferenceArray<E> r0 = this.table;     // Catch: Throwable -> L25
            int r1 = (r0.length() - 1) & r9;     // Catch: Throwable -> L25
            E r2 = r0.get(r1);     // Catch: Throwable -> L25
            h r3 = r2;
        L5:
            if (r3 == null) goto L23;
            Object r5 = r3.getKey();     // Catch: Throwable -> L25
            if (r3.getHash() != r9) goto L21;
            if (r5 == null) goto L21;
            if (this.map.keyEquivalence.equivalent(r8, r5) == false) goto L21;
            V r10 = (V) r3.getValue();
            if (r10 == null) goto L15;
        L16:
            this.modCount++;     // Catch: Throwable -> L25
            h r11 = removeFromChain(r2, r3);     // Catch: Throwable -> L25
            int r4 = this.count - 1;     // Catch: Throwable -> L25
            r0.set(r1, (E) r11);     // Catch: Throwable -> L25
            this.count = r4;     // Catch: Throwable -> L25
            unlock();
            return r10;
        L15:
            if (isCollected(r3) == true) goto L16;
            unlock();
            return null;
        L21:
            r3 = r3.getNext();     // Catch: Throwable -> L25
            goto L5
        L23:
            unlock();
            return null;
        L25:
            th = move-exception;
            unlock();
            throw th;
        }

        boolean remove(Object r9, int r10, Object r11) {
            lock();
            preWriteCleanup();     // Catch: Throwable -> L25
            AtomicReferenceArray<E> r0 = this.table;     // Catch: Throwable -> L25
            int r1 = (r0.length() - 1) & r10;     // Catch: Throwable -> L25
            E r3 = r0.get(r1);     // Catch: Throwable -> L25
            h r4 = r3;
        L4:
            boolean r5 = false;
            if (r4 == null) goto L23;
            Object r6 = r4.getKey();     // Catch: Throwable -> L25
            if (r4.getHash() != r10) goto L21;
            if (r6 == null) goto L21;
            if (this.map.keyEquivalence.equivalent(r9, r6) == false) goto L21;
            if (this.map.valueEquivalence().equivalent(r11, r4.getValue()) == false) goto L15;
            r5 = true;
        L16:
            this.modCount++;     // Catch: Throwable -> L25
            h r12 = removeFromChain(r3, r4);     // Catch: Throwable -> L25
            int r13 = this.count - 1;     // Catch: Throwable -> L25
            r0.set(r1, (E) r12);     // Catch: Throwable -> L25
            this.count = r13;     // Catch: Throwable -> L25
            unlock();
            return r5;
        L15:
            if (isCollected(r4) == true) goto L16;
            unlock();
            return false;
        L21:
            r4 = r4.getNext();     // Catch: Throwable -> L25
            goto L4
        L23:
            unlock();
            return false;
        L25:
            th = move-exception;
            unlock();
            throw th;
        }

        @GuardedBy
        boolean removeEntryForTesting(E r6) {
            int r0 = r6.getHash();
            AtomicReferenceArray<E> r1 = this.table;
            int r2 = r0 & (r1.length() - 1);
            E r3 = r1.get(r2);
            h r4 = r3;
        L3:
            if (r4 == null) goto L8;
            if (r4 == r6) goto L5;
            r4 = r4.getNext();
            goto L3
        L5:
            this.modCount++;
            h r7 = removeFromChain(r3, r4);
            int r5 = this.count - 1;
            r1.set(r2, (E) r7);
            this.count = r5;
            return true;
        L8:
            return false;
        }

        @GuardedBy
        E removeFromChain(E r4, E r5) {
            int r0 = this.count;
            E r1 = (E) r5.getNext();
        L3:
            if (r4 == r5) goto L9;
            h r2 = copyEntry(r4, r1);
            if (r2 == null) goto L7;
            r1 = (E) r2;
        L8:
            r4 = (E) r4.getNext();
            goto L3
        L7:
            r0 = r0 - 1;
            goto L8
        L9:
            this.count = r0;
            return r1;
        }

        E removeFromChainForTesting(h<K, V, ?> r1, h<K, V, ?> r2) {
            return (E) removeFromChain(castForTesting(r1), castForTesting(r2));
        }

        @CanIgnoreReturnValue
        boolean removeTableEntryForTesting(h<K, V, ?> r1) {
            return removeEntryForTesting(castForTesting(r1));
        }

        V replace(K r8, int r9, V r10) {
            lock();
            preWriteCleanup();     // Catch: Throwable -> L25
            AtomicReferenceArray<E> r0 = this.table;     // Catch: Throwable -> L25
            int r1 = (r0.length() - 1) & r9;     // Catch: Throwable -> L25
            E r2 = r0.get(r1);     // Catch: Throwable -> L25
            h r3 = r2;
        L5:
            if (r3 == null) goto L23;
            Object r5 = r3.getKey();     // Catch: Throwable -> L25
            if (r3.getHash() != r9) goto L21;
            if (r5 == null) goto L21;
            if (this.map.keyEquivalence.equivalent(r8, r5) == false) goto L21;
            V r11 = (V) r3.getValue();
            if (r11 == null) goto L14;
            this.modCount++;     // Catch: Throwable -> L25
            setValue(r3, r10);     // Catch: Throwable -> L25
            unlock();
            return r11;
        L14:
            if (isCollected(r3) == false) goto L16;
            this.modCount++;     // Catch: Throwable -> L25
            h r12 = removeFromChain(r2, r3);     // Catch: Throwable -> L25
            int r13 = this.count - 1;     // Catch: Throwable -> L25
            r0.set(r1, (E) r12);     // Catch: Throwable -> L25
            this.count = r13;     // Catch: Throwable -> L25
        L16:
            unlock();
            return null;
        L21:
            r3 = r3.getNext();     // Catch: Throwable -> L25
            goto L5
        L23:
            unlock();
            return null;
        L25:
            th = move-exception;
            unlock();
            throw th;
        }

        boolean replace(K r9, int r10, V r11, V r12) {
            lock();
            preWriteCleanup();     // Catch: Throwable -> L29
            AtomicReferenceArray<E> r0 = this.table;     // Catch: Throwable -> L29
            int r1 = (r0.length() - 1) & r10;     // Catch: Throwable -> L29
            E r3 = r0.get(r1);     // Catch: Throwable -> L29
            h r4 = r3;
        L5:
            if (r4 == null) goto L27;
            Object r6 = r4.getKey();     // Catch: Throwable -> L29
            if (r4.getHash() != r10) goto L25;
            if (r6 == null) goto L25;
            if (this.map.keyEquivalence.equivalent(r9, r6) == false) goto L25;
            Object r13 = r4.getValue();     // Catch: Throwable -> L29
            if (r13 != null) goto L19;
            if (isCollected(r4) == false) goto L16;
            this.modCount++;     // Catch: Throwable -> L29
            h r14 = removeFromChain(r3, r4);     // Catch: Throwable -> L29
            int r15 = this.count - 1;     // Catch: Throwable -> L29
            r0.set(r1, (E) r14);     // Catch: Throwable -> L29
            this.count = r15;     // Catch: Throwable -> L29
        L16:
            unlock();
            return false;
        L19:
            if (this.map.valueEquivalence().equivalent(r11, r13) == false) goto L23;
            this.modCount++;     // Catch: Throwable -> L29
            setValue(r4, r12);     // Catch: Throwable -> L29
            unlock();
            return true;
        L23:
            unlock();
            return false;
        L25:
            r4 = r4.getNext();     // Catch: Throwable -> L29
            goto L5
        L27:
            unlock();
            return false;
        L29:
            th = move-exception;
            unlock();
            throw th;
        }

        void runCleanup() {
            runLockedCleanup();
        }

        void runLockedCleanup() {
            if (tryLock() == true) goto L10;
            return;
        L10:
            maybeDrainReferenceQueues();     // Catch: Throwable -> L6
            this.readCount.set(0);     // Catch: Throwable -> L6
            unlock();
            return;
        L6:
            th = move-exception;
            unlock();
            throw th;
        }

        abstract S self();

        void setTableEntryForTesting(int r2, h<K, V, ?> r3) {
            this.table.set(r2, (E) castForTesting(r3));
        }

        void setValue(E r3, V r4) {
            this.map.entryHelper.a(self(), r3, r4);
        }

        void setValueForTesting(h<K, V, ?> r3, V r4) {
            this.map.entryHelper.a(self(), castForTesting(r3), r4);
        }

        void setWeakValueReferenceForTesting(h<K, V, ?> r1, v<K, V, ? extends h<K, V, ?>> r2) {
            throw new AssertionError();
        }

        void tryDrainReferenceQueues() {
            if (tryLock() == true) goto L10;
            return;
        L10:
            maybeDrainReferenceQueues();     // Catch: Throwable -> L6
            unlock();
            return;
        L6:
            th = move-exception;
            unlock();
            throw th;
        }
    }

    private static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        SerializationProxy(Strength r1, Strength r2, Equivalence<Object> r3, Equivalence<Object> r4, int r5, ConcurrentMap<K, V> r6) {
            super(r1, r2, r3, r4, r5, r6);
        }

        private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
            r2.defaultReadObject();
            this.delegate = readMapMaker(r2).i();
            readEntries(r2);
        }

        private Object readResolve() {
            return this.delegate;
        }

        private void writeObject(ObjectOutputStream r1) throws IOException {
            r1.defaultWriteObject();
            writeMapTo(r1);
        }
    }

    static abstract enum Strength extends Enum<Strength> {
        private static final /* synthetic */ Strength[] $VALUES = null;
        public static final Strength STRONG = null;
        public static final Strength WEAK = null;

        private static /* synthetic */ Strength[] $values() {
            return new Strength[]{STRONG, WEAK};
        }

        static {
            final String r1 = "STRONG";
            final int r2 = 0;
            STRONG = new AnonymousClass1(r1, r2);
            final String r3 = "WEAK";
            final int r4 = 1;
            WEAK = new AnonymousClass2(r3, r4);
            $VALUES = $values();
        }

        private Strength(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ Strength(String r1, int r2, a r3) {
            this(r1, r2);
        }

        public static Strength valueOf(String r1) {
            return (Strength) Enum.valueOf(Strength.class, r1);
        }

        public static Strength[] values() {
            return (Strength[]) $VALUES.clone();
        }

        abstract Equivalence<Object> defaultEquivalence();
    }

    static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, m<K>, StrongKeyDummyValueSegment<K>> {
        StrongKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker.Dummy, m<K>, StrongKeyDummyValueSegment<K>> r1, int r2, int r3) {
            super(r1, r2, r3);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ h castForTesting(h r1) {
            return castForTesting(r1);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public m<K> castForTesting(h<K, MapMaker.Dummy, ?> r1) {
            return (m) r1;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment self() {
            return self();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        StrongKeyDummyValueSegment<K> self() {
            return this;
        }
    }

    static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, n<K, V>, StrongKeyStrongValueSegment<K, V>> {
        StrongKeyStrongValueSegment(MapMakerInternalMap<K, V, n<K, V>, StrongKeyStrongValueSegment<K, V>> r1, int r2, int r3) {
            super(r1, r2, r3);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ h castForTesting(h r1) {
            return castForTesting(r1);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public n<K, V> castForTesting(h<K, V, ?> r1) {
            return (n) r1;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment self() {
            return self();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        StrongKeyStrongValueSegment<K, V> self() {
            return this;
        }
    }

    static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, o<K, V>, StrongKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<V> queueForValues;

        StrongKeyWeakValueSegment(MapMakerInternalMap<K, V, o<K, V>, StrongKeyWeakValueSegment<K, V>> r1, int r2, int r3) {
            super(r1, r2, r3);
            this.queueForValues = new ReferenceQueue();
        }

        static /* synthetic */ ReferenceQueue access$100(StrongKeyWeakValueSegment r0) {
            return r0.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ h castForTesting(h r1) {
            return castForTesting(r1);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public o<K, V> castForTesting(h<K, V, ?> r1) {
            return (o) r1;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public v<K, V, o<K, V>> getWeakValueReferenceForTesting(h<K, V, ?> r1) {
            return castForTesting(r1).getValueReference();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeDrainReferenceQueues() {
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public v<K, V, o<K, V>> newWeakValueReferenceForTesting(h<K, V, ?> r3, V r4) {
            return new w(this.queueForValues, r4, castForTesting(r3));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment self() {
            return self();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        StrongKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(h<K, V, ?> r2, v<K, V, ? extends h<K, V, ?>> r3) {
            o<K, V> r4 = castForTesting(r2);
            v r0 = o.a(r4);
            o.b(r4, r3);
            r0.clear();
        }
    }

    static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, r<K>, WeakKeyDummyValueSegment<K>> {
        private final ReferenceQueue<K> queueForKeys;

        WeakKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker.Dummy, r<K>, WeakKeyDummyValueSegment<K>> r1, int r2, int r3) {
            super(r1, r2, r3);
            this.queueForKeys = new ReferenceQueue();
        }

        static /* synthetic */ ReferenceQueue access$200(WeakKeyDummyValueSegment r0) {
            return r0.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ h castForTesting(h r1) {
            return castForTesting(r1);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public r<K> castForTesting(h<K, MapMaker.Dummy, ?> r1) {
            return (r) r1;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment self() {
            return self();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        WeakKeyDummyValueSegment<K> self() {
            return this;
        }
    }

    static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, s<K, V>, WeakKeyStrongValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;

        WeakKeyStrongValueSegment(MapMakerInternalMap<K, V, s<K, V>, WeakKeyStrongValueSegment<K, V>> r1, int r2, int r3) {
            super(r1, r2, r3);
            this.queueForKeys = new ReferenceQueue();
        }

        static /* synthetic */ ReferenceQueue access$300(WeakKeyStrongValueSegment r0) {
            return r0.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ h castForTesting(h r1) {
            return castForTesting(r1);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public s<K, V> castForTesting(h<K, V, ?> r1) {
            return (s) r1;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment self() {
            return self();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        WeakKeyStrongValueSegment<K, V> self() {
            return this;
        }
    }

    static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, t<K, V>, WeakKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;
        private final ReferenceQueue<V> queueForValues;

        WeakKeyWeakValueSegment(MapMakerInternalMap<K, V, t<K, V>, WeakKeyWeakValueSegment<K, V>> r1, int r2, int r3) {
            super(r1, r2, r3);
            this.queueForKeys = new ReferenceQueue();
            this.queueForValues = new ReferenceQueue();
        }

        static /* synthetic */ ReferenceQueue access$400(WeakKeyWeakValueSegment r0) {
            return r0.queueForKeys;
        }

        static /* synthetic */ ReferenceQueue access$500(WeakKeyWeakValueSegment r0) {
            return r0.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public /* bridge */ /* synthetic */ h castForTesting(h r1) {
            return castForTesting(r1);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public t<K, V> castForTesting(h<K, V, ?> r1) {
            return (t) r1;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public v<K, V, t<K, V>> getWeakValueReferenceForTesting(h<K, V, ?> r1) {
            return castForTesting(r1).getValueReference();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public v<K, V, t<K, V>> newWeakValueReferenceForTesting(h<K, V, ?> r3, V r4) {
            return new w(this.queueForValues, r4, castForTesting(r3));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* bridge */ /* synthetic */ Segment self() {
            return self();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        WeakKeyWeakValueSegment<K, V> self() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(h<K, V, ?> r2, v<K, V, ? extends h<K, V, ?>> r3) {
            t<K, V> r4 = castForTesting(r2);
            v r0 = t.a(r4);
            t.b(r4, r3);
            r0.clear();
        }
    }

    class a implements v<Object, Object, d> {
        a() {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public /* bridge */ /* synthetic */ h X0() {
            return c();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public /* bridge */ /* synthetic */ v a(ReferenceQueue<Object> r1, h r2) {
            return b(r1, (d) r2);
        }

        public v<Object, Object, d> b(ReferenceQueue<Object> r1, d r2) {
            return this;
        }

        public d c() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public void clear() {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public Object get() {
            return null;
        }
    }

    static abstract class b<K, V, E extends h<K, V, E>> implements h<K, V, E> {
        final K a;
        final int b;

        @CheckForNull
        final E c;

        b(K r1, int r2, @CheckForNull E r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public int getHash() {
            return this.b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public E getNext() {
            return this.c;
        }
    }

    static abstract class c<K, V, E extends h<K, V, E>> extends WeakReference<K> implements h<K, V, E> {
        final int a;

        @CheckForNull
        final E b;

        c(ReferenceQueue<K> r1, K r2, int r3, @CheckForNull E r4) {
            super(r2, r1);
            this.a = r3;
            this.b = r4;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public int getHash() {
            return this.a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public K getKey() {
            return get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public E getNext() {
            return this.b;
        }
    }

    static final class d implements h<Object, Object, d> {
        private d() {
            throw new AssertionError();
        }

        public d a() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public int getHash() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public /* bridge */ /* synthetic */ h getNext() {
            return a();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public Object getValue() {
            throw new AssertionError();
        }
    }

    final class e extends MapMakerInternalMap<K, V, E, S>.g<Map.Entry<K, V>> {
        e(MapMakerInternalMap r1) {
            super(r1);
        }

        public Map.Entry<K, V> f() {
            return c();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return f();
        }
    }

    final class f extends l<Map.Entry<K, V>> {
        final /* synthetic */ MapMakerInternalMap a;

        f(MapMakerInternalMap r1) {
            this.a = r1;
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r4) {
            if ((r4 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            Map.Entry r5 = (Map.Entry) r4;
            Object r0 = r5.getKey();
            if (r0 != null) goto L8;
            return false;
        L8:
            Object r1 = this.a.get(r0);
            if (r1 != null) goto L11;
            return false;
        L11:
            if (this.a.valueEquivalence().equivalent(r5.getValue(), r1) == false) goto L15;
            return true;
        L15:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e(this.a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r4) {
            if ((r4 instanceof Map.Entry) == true) goto L5;
            return false;
        L5:
            Map.Entry r5 = (Map.Entry) r4;
            Object r0 = r5.getKey();
            if (r0 != null) goto L8;
            return false;
        L8:
            if (this.a.remove(r0, r5.getValue()) == false) goto L12;
            return true;
        L12:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size();
        }
    }

    abstract class g<T> implements Iterator<T> {
        int a;
        int b;

        @CheckForNull
        Segment<K, V, E, S> c;

        @CheckForNull
        AtomicReferenceArray<E> d;

        @CheckForNull
        E f;

        @CheckForNull
        MapMakerInternalMap<K, V, E, S>.x g;

        @CheckForNull
        MapMakerInternalMap<K, V, E, S>.x h;
        final /* synthetic */ MapMakerInternalMap i;

        g(MapMakerInternalMap r1) {
            this.i = r1;
            this.a = r1.segments.length - 1;
            this.b = -1;
            a();
        }

        final void a() {
            this.g = null;
            if (d() == false) goto L6;
            return;
        L6:
            if (e() == false) goto L8;
            return;
        L8:
            int r0 = this.a;
            if (r0 < 0) goto L14;
            Segment<K, V, E, S>[] r1 = this.i.segments;
            this.a = r0 - 1;
            Segment<K, V, E, S> r2 = r1[r0];
            this.c = r2;
            if (r2.count == 0) goto L8;
            AtomicReferenceArray<E> r3 = this.c.table;
            this.d = r3;
            this.b = r3.length() - 1;
            if (e() == false) goto L8;
            return;
        }

        boolean b(E r4) {
            Object r0 = r4.getKey();     // Catch: Throwable -> L9
            Object r5 = this.i.getLiveValue(r4);     // Catch: Throwable -> L9
            if (r5 == null) goto L8;
            this.g = new x(this.i, r0, r5);     // Catch: Throwable -> L9
            boolean r6 = true;
        L6:
            this.c.postReadCleanup();
            return r6;
        L8:
            r6 = false;
        L9:
            th = move-exception;
            this.c.postReadCleanup();
            throw th;
        }

        MapMakerInternalMap<K, V, E, S>.x c() {
            MapMakerInternalMap<K, V, E, S>.x r0 = this.g;
            if (r0 == null) goto L7;
            this.h = r0;
            a();
            return this.h;
        L7:
            throw new NoSuchElementException();
        }

        boolean d() {
            E r0 = this.f;
            if (r0 == null) goto L11;
        L4:
            this.f = (E) r0.getNext();
            E r1 = this.f;
            if (r1 == null) goto L15;
            if (b(r1) == true) goto L8;
            r0 = this.f;
            goto L4
        L8:
            return true;
        L15:
            return false;
        L11:
            return false;
        }

        boolean e() {
        L2:
            int r0 = this.b;
            if (r0 < 0) goto L12;
            AtomicReferenceArray<E> r1 = this.d;
            this.b = r0 - 1;
            E r2 = r1.get(r0);
            this.f = r2;
            if (r2 == null) goto L2;
            if (b(r2) == true) goto L10;
            if (d() == false) goto L2;
            return true;
        L10:
            return true;
        L12:
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.g == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.h == null) goto L5;
            boolean r0 = true;
        L6:
            com.google.common.collect.m.e(r0);
            this.i.remove(this.h.getKey());
            this.h = null;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    interface h<K, V, E extends h<K, V, E>> {
        int getHash();

        K getKey();

        E getNext();

        V getValue();
    }

    interface i<K, V, E extends h<K, V, E>, S extends Segment<K, V, E, S>> {
        void a(S r1, E r2, V r3);

        Strength b();

        E c(S r1, E r2, @CheckForNull E r3);

        Strength d();

        E e(S r1, K r2, int r3, @CheckForNull E r4);

        S f(MapMakerInternalMap<K, V, E, S> r1, int r2, int r3);
    }

    final class j extends MapMakerInternalMap<K, V, E, S>.g<K> {
        j(MapMakerInternalMap r1) {
            super(r1);
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    final class k extends l<K> {
        final /* synthetic */ MapMakerInternalMap a;

        k(MapMakerInternalMap r1) {
            this.a = r1;
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r2) {
            return this.a.containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new j(this.a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r2) {
            if (this.a.remove(r2) == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size();
        }
    }

    private static abstract class l<E> extends AbstractSet<E> {
        private l() {
        }

        /* synthetic */ l(a r1) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return MapMakerInternalMap.access$900(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] r2) {
            return (T[]) MapMakerInternalMap.access$900(this).toArray(r2);
        }
    }

    static final class m<K> extends b<K, MapMaker.Dummy, m<K>> {

        static final class a<K> implements i<K, MapMaker.Dummy, m<K>, StrongKeyDummyValueSegment<K>> {
            private static final a<?> a = null;

            static {
                a = new a();
            }

            a() {
            }

            static <K> a<K> h() {
                return (a<K>) a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ void a(Segment r1, h r2, MapMaker.Dummy r3) {
                k((StrongKeyDummyValueSegment) r1, (m) r2, r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength b() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h c(Segment r1, h r2, @CheckForNull h r3) {
                return g((StrongKeyDummyValueSegment) r1, (m) r2, (m) r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength d() {
                return Strength.STRONG;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h e(Segment r1, Object r2, int r3, @CheckForNull h r4) {
                return i((StrongKeyDummyValueSegment) r1, r2, r3, (m) r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment f(MapMakerInternalMap r1, int r2, int r3) {
                return j(r1, r2, r3);
            }

            public m<K> g(StrongKeyDummyValueSegment<K> r1, m<K> r2, @CheckForNull m<K> r3) {
                return r2.a(r3);
            }

            public m<K> i(StrongKeyDummyValueSegment<K> r1, K r2, int r3, @CheckForNull m<K> r4) {
                return new m(r2, r3, r4);
            }

            public StrongKeyDummyValueSegment<K> j(MapMakerInternalMap<K, MapMaker.Dummy, m<K>, StrongKeyDummyValueSegment<K>> r2, int r3, int r4) {
                return new StrongKeyDummyValueSegment(r2, r3, r4);
            }

            public void k(StrongKeyDummyValueSegment<K> r1, m<K> r2, MapMaker.Dummy r3) {
            }
        }

        m(K r1, int r2, @CheckForNull m<K> r3) {
            super(r1, r2, r3);
        }

        m<K> a(m<K> r4) {
            return new m(this.a, this.b, r4);
        }

        public MapMaker.Dummy b() {
            return MapMaker.Dummy.VALUE;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public /* bridge */ /* synthetic */ Object getValue() {
            return b();
        }
    }

    static final class n<K, V> extends b<K, V, n<K, V>> {

        @CheckForNull
        private volatile V d;

        static final class a<K, V> implements i<K, V, n<K, V>, StrongKeyStrongValueSegment<K, V>> {
            private static final a<?, ?> a = null;

            static {
                a = new a();
            }

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ void a(Segment r1, h r2, Object r3) {
                k((StrongKeyStrongValueSegment) r1, (n) r2, r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength b() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h c(Segment r1, h r2, @CheckForNull h r3) {
                return g((StrongKeyStrongValueSegment) r1, (n) r2, (n) r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength d() {
                return Strength.STRONG;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h e(Segment r1, Object r2, int r3, @CheckForNull h r4) {
                return i((StrongKeyStrongValueSegment) r1, r2, r3, (n) r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment f(MapMakerInternalMap r1, int r2, int r3) {
                return j(r1, r2, r3);
            }

            public n<K, V> g(StrongKeyStrongValueSegment<K, V> r1, n<K, V> r2, @CheckForNull n<K, V> r3) {
                return r2.a(r3);
            }

            public n<K, V> i(StrongKeyStrongValueSegment<K, V> r1, K r2, int r3, @CheckForNull n<K, V> r4) {
                return new n(r2, r3, r4);
            }

            public StrongKeyStrongValueSegment<K, V> j(MapMakerInternalMap<K, V, n<K, V>, StrongKeyStrongValueSegment<K, V>> r2, int r3, int r4) {
                return new StrongKeyStrongValueSegment(r2, r3, r4);
            }

            public void k(StrongKeyStrongValueSegment<K, V> r1, n<K, V> r2, V r3) {
                r2.b(r3);
            }
        }

        n(K r1, int r2, @CheckForNull n<K, V> r3) {
            super(r1, r2, r3);
        }

        n<K, V> a(n<K, V> r4) {
            n<K, V> r0 = new n(this.a, this.b, r4);
            r0.d = this.d;
            return r0;
        }

        void b(V r1) {
            this.d = r1;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        @CheckForNull
        public V getValue() {
            return this.d;
        }
    }

    static final class o<K, V> extends b<K, V, o<K, V>> implements u<K, V, o<K, V>> {
        private volatile v<K, V, o<K, V>> d;

        static final class a<K, V> implements i<K, V, o<K, V>, StrongKeyWeakValueSegment<K, V>> {
            private static final a<?, ?> a = null;

            static {
                a = new a();
            }

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ void a(Segment r1, h r2, Object r3) {
                k((StrongKeyWeakValueSegment) r1, (o) r2, r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength b() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h c(Segment r1, h r2, @CheckForNull h r3) {
                return g((StrongKeyWeakValueSegment) r1, (o) r2, (o) r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength d() {
                return Strength.WEAK;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h e(Segment r1, Object r2, int r3, @CheckForNull h r4) {
                return i((StrongKeyWeakValueSegment) r1, r2, r3, (o) r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment f(MapMakerInternalMap r1, int r2, int r3) {
                return j(r1, r2, r3);
            }

            public o<K, V> g(StrongKeyWeakValueSegment<K, V> r2, o<K, V> r3, @CheckForNull o<K, V> r4) {
                if (Segment.isCollected(r3) == false) goto L7;
                return null;
            L7:
                return r3.c(StrongKeyWeakValueSegment.access$100(r2), r4);
            }

            public o<K, V> i(StrongKeyWeakValueSegment<K, V> r1, K r2, int r3, @CheckForNull o<K, V> r4) {
                return new o(r2, r3, r4);
            }

            public StrongKeyWeakValueSegment<K, V> j(MapMakerInternalMap<K, V, o<K, V>, StrongKeyWeakValueSegment<K, V>> r2, int r3, int r4) {
                return new StrongKeyWeakValueSegment(r2, r3, r4);
            }

            public void k(StrongKeyWeakValueSegment<K, V> r1, o<K, V> r2, V r3) {
                r2.d(r3, StrongKeyWeakValueSegment.access$100(r1));
            }
        }

        o(K r1, int r2, @CheckForNull o<K, V> r3) {
            super(r1, r2, r3);
            this.d = MapMakerInternalMap.unsetWeakValueReference();
        }

        static /* synthetic */ v a(o r0) {
            return r0.d;
        }

        static /* synthetic */ v b(o r0, v r1) {
            r0.d = r1;
            return r1;
        }

        o<K, V> c(ReferenceQueue<V> r4, o<K, V> r5) {
            o<K, V> r0 = new o(this.a, this.b, r5);
            r0.d = this.d.a(r4, r0);
            return r0;
        }

        void d(V r3, ReferenceQueue<V> r4) {
            v<K, V, o<K, V>> r0 = this.d;
            this.d = new w(r4, r3, this);
            r0.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public V getValue() {
            return this.d.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.u
        public v<K, V, o<K, V>> getValueReference() {
            return this.d;
        }
    }

    final class p extends MapMakerInternalMap<K, V, E, S>.g<V> {
        p(MapMakerInternalMap r1) {
            super(r1);
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    final class q extends AbstractCollection<V> {
        final /* synthetic */ MapMakerInternalMap a;

        q(MapMakerInternalMap r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object r2) {
            return this.a.containsValue(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new p(this.a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return MapMakerInternalMap.access$900(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] r2) {
            return (T[]) MapMakerInternalMap.access$900(this).toArray(r2);
        }
    }

    static final class r<K> extends c<K, MapMaker.Dummy, r<K>> {

        static final class a<K> implements i<K, MapMaker.Dummy, r<K>, WeakKeyDummyValueSegment<K>> {
            private static final a<?> a = null;

            static {
                a = new a();
            }

            a() {
            }

            static <K> a<K> h() {
                return (a<K>) a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ void a(Segment r1, h r2, MapMaker.Dummy r3) {
                k((WeakKeyDummyValueSegment) r1, (r) r2, r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength b() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h c(Segment r1, h r2, @CheckForNull h r3) {
                return g((WeakKeyDummyValueSegment) r1, (r) r2, (r) r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength d() {
                return Strength.STRONG;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h e(Segment r1, Object r2, int r3, @CheckForNull h r4) {
                return i((WeakKeyDummyValueSegment) r1, r2, r3, (r) r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment f(MapMakerInternalMap r1, int r2, int r3) {
                return j(r1, r2, r3);
            }

            public r<K> g(WeakKeyDummyValueSegment<K> r2, r<K> r3, @CheckForNull r<K> r4) {
                if (r3.getKey() != null) goto L7;
                return null;
            L7:
                return r3.a(WeakKeyDummyValueSegment.access$200(r2), r4);
            }

            public r<K> i(WeakKeyDummyValueSegment<K> r2, K r3, int r4, @CheckForNull r<K> r5) {
                return new r(WeakKeyDummyValueSegment.access$200(r2), r3, r4, r5);
            }

            public WeakKeyDummyValueSegment<K> j(MapMakerInternalMap<K, MapMaker.Dummy, r<K>, WeakKeyDummyValueSegment<K>> r2, int r3, int r4) {
                return new WeakKeyDummyValueSegment(r2, r3, r4);
            }

            public void k(WeakKeyDummyValueSegment<K> r1, r<K> r2, MapMaker.Dummy r3) {
            }
        }

        r(ReferenceQueue<K> r1, K r2, int r3, @CheckForNull r<K> r4) {
            super(r1, r2, r3, r4);
        }

        r<K> a(ReferenceQueue<K> r4, r<K> r5) {
            return new r(r4, getKey(), this.a, r5);
        }

        public MapMaker.Dummy b() {
            return MapMaker.Dummy.VALUE;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public /* bridge */ /* synthetic */ Object getValue() {
            return b();
        }
    }

    static final class s<K, V> extends c<K, V, s<K, V>> {

        @CheckForNull
        private volatile V c;

        static final class a<K, V> implements i<K, V, s<K, V>, WeakKeyStrongValueSegment<K, V>> {
            private static final a<?, ?> a = null;

            static {
                a = new a();
            }

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ void a(Segment r1, h r2, Object r3) {
                k((WeakKeyStrongValueSegment) r1, (s) r2, r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength b() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h c(Segment r1, h r2, @CheckForNull h r3) {
                return g((WeakKeyStrongValueSegment) r1, (s) r2, (s) r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength d() {
                return Strength.STRONG;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h e(Segment r1, Object r2, int r3, @CheckForNull h r4) {
                return i((WeakKeyStrongValueSegment) r1, r2, r3, (s) r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment f(MapMakerInternalMap r1, int r2, int r3) {
                return j(r1, r2, r3);
            }

            public s<K, V> g(WeakKeyStrongValueSegment<K, V> r2, s<K, V> r3, @CheckForNull s<K, V> r4) {
                if (r3.getKey() != null) goto L7;
                return null;
            L7:
                return r3.a(WeakKeyStrongValueSegment.access$300(r2), r4);
            }

            public s<K, V> i(WeakKeyStrongValueSegment<K, V> r2, K r3, int r4, @CheckForNull s<K, V> r5) {
                return new s(WeakKeyStrongValueSegment.access$300(r2), r3, r4, r5);
            }

            public WeakKeyStrongValueSegment<K, V> j(MapMakerInternalMap<K, V, s<K, V>, WeakKeyStrongValueSegment<K, V>> r2, int r3, int r4) {
                return new WeakKeyStrongValueSegment(r2, r3, r4);
            }

            public void k(WeakKeyStrongValueSegment<K, V> r1, s<K, V> r2, V r3) {
                r2.b(r3);
            }
        }

        s(ReferenceQueue<K> r1, K r2, int r3, @CheckForNull s<K, V> r4) {
            super(r1, r2, r3, r4);
        }

        s<K, V> a(ReferenceQueue<K> r4, s<K, V> r5) {
            s<K, V> r0 = new s(r4, getKey(), this.a, r5);
            r0.b(this.c);
            return r0;
        }

        void b(V r1) {
            this.c = r1;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        @CheckForNull
        public V getValue() {
            return this.c;
        }
    }

    static final class t<K, V> extends c<K, V, t<K, V>> implements u<K, V, t<K, V>> {
        private volatile v<K, V, t<K, V>> c;

        static final class a<K, V> implements i<K, V, t<K, V>, WeakKeyWeakValueSegment<K, V>> {
            private static final a<?, ?> a = null;

            static {
                a = new a();
            }

            a() {
            }

            static <K, V> a<K, V> h() {
                return (a<K, V>) a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ void a(Segment r1, h r2, Object r3) {
                k((WeakKeyWeakValueSegment) r1, (t) r2, r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength b() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h c(Segment r1, h r2, @CheckForNull h r3) {
                return g((WeakKeyWeakValueSegment) r1, (t) r2, (t) r3);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength d() {
                return Strength.WEAK;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ h e(Segment r1, Object r2, int r3, @CheckForNull h r4) {
                return i((WeakKeyWeakValueSegment) r1, r2, r3, (t) r4);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment f(MapMakerInternalMap r1, int r2, int r3) {
                return j(r1, r2, r3);
            }

            public t<K, V> g(WeakKeyWeakValueSegment<K, V> r3, t<K, V> r4, @CheckForNull t<K, V> r5) {
                if (r4.getKey() != null) goto L6;
                return null;
            L6:
                if (Segment.isCollected(r4) == false) goto L9;
                return null;
            L9:
                return r4.c(WeakKeyWeakValueSegment.access$400(r3), WeakKeyWeakValueSegment.access$500(r3), r5);
            }

            public t<K, V> i(WeakKeyWeakValueSegment<K, V> r2, K r3, int r4, @CheckForNull t<K, V> r5) {
                return new t(WeakKeyWeakValueSegment.access$400(r2), r3, r4, r5);
            }

            public WeakKeyWeakValueSegment<K, V> j(MapMakerInternalMap<K, V, t<K, V>, WeakKeyWeakValueSegment<K, V>> r2, int r3, int r4) {
                return new WeakKeyWeakValueSegment(r2, r3, r4);
            }

            public void k(WeakKeyWeakValueSegment<K, V> r1, t<K, V> r2, V r3) {
                r2.d(r3, WeakKeyWeakValueSegment.access$500(r1));
            }
        }

        t(ReferenceQueue<K> r1, K r2, int r3, @CheckForNull t<K, V> r4) {
            super(r1, r2, r3, r4);
            this.c = MapMakerInternalMap.unsetWeakValueReference();
        }

        static /* synthetic */ v a(t r0) {
            return r0.c;
        }

        static /* synthetic */ v b(t r0, v r1) {
            r0.c = r1;
            return r1;
        }

        t<K, V> c(ReferenceQueue<K> r4, ReferenceQueue<V> r5, t<K, V> r6) {
            t<K, V> r0 = new t(r4, getKey(), this.a, r6);
            r0.c = this.c.a(r5, r0);
            return r0;
        }

        void d(V r3, ReferenceQueue<V> r4) {
            v<K, V, t<K, V>> r0 = this.c;
            this.c = new w(r4, r3, this);
            r0.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public V getValue() {
            return this.c.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.u
        public v<K, V, t<K, V>> getValueReference() {
            return this.c;
        }
    }

    interface u<K, V, E extends h<K, V, E>> extends h<K, V, E> {
        v<K, V, E> getValueReference();
    }

    interface v<K, V, E extends h<K, V, E>> {
        E X0();

        v<K, V, E> a(ReferenceQueue<V> r1, E r2);

        void clear();

        @CheckForNull
        V get();
    }

    static final class w<K, V, E extends h<K, V, E>> extends WeakReference<V> implements v<K, V, E> {

        @Weak
        final E a;

        w(ReferenceQueue<V> r1, V r2, E r3) {
            super(r2, r1);
            this.a = r3;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public E X0() {
            return this.a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public v<K, V, E> a(ReferenceQueue<V> r3, E r4) {
            return new w(r3, get(), r4);
        }
    }

    final class x extends com.google.common.collect.b<K, V> {
        final K a;
        V b;
        final /* synthetic */ MapMakerInternalMap c;

        x(MapMakerInternalMap r1, K r2, V r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public boolean equals(@CheckForNull Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L10;
            Map.Entry r5 = (Map.Entry) r4;
            if (this.a.equals(r5.getKey()) == true) goto L7;
            return false;
        L7:
            if (this.b.equals(r5.getValue()) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V setValue(V r3) {
            V r0 = (V) this.c.put(this.a, r3);
            this.b = r3;
            return r0;
        }
    }

    static {
        UNSET_WEAK_VALUE_REFERENCE = new a();
    }

    private MapMakerInternalMap(MapMaker r5, i<K, V, E, S> r6) {
        this.concurrencyLevel = Math.min(r5.b(), 65536);
        this.keyEquivalence = r5.d();
        this.entryHelper = r6;
        int r7 = Math.min(r5.c(), 1073741824);
        int r8 = 0;
        int r0 = 1;
        int r1 = 1;
        int r2 = 0;
    L4:
        if (r1 >= this.concurrencyLevel) goto L6;
        r2 = r2 + 1;
        r1 = r1 << 1;
        goto L4
    L6:
        this.segmentShift = 32 - r2;
        this.segmentMask = r1 - 1;
        this.segments = newSegmentArray(r1);
        int r3 = r7 / r1;
        if ((r1 * r3) >= r7) goto L9;
        r3 = r3 + 1;
    L9:
        if (r0 >= r3) goto L11;
        r0 = r0 << 1;
    L11:
        Segment<K, V, E, S>[] r9 = this.segments;
        if (r8 >= r9.length) goto L14;
        r9[r8] = createSegment(r0, -1);
        r8 = r8 + 1;
        goto L11
    }

    static /* synthetic */ ArrayList access$900(Collection r0) {
        return toArrayList(r0);
    }

    static <K, V> MapMakerInternalMap<K, V, ? extends h<K, V, ?>, ?> create(MapMaker r3) {
        Strength r0 = r3.e();
        Strength r1 = Strength.STRONG;
        if (r0 != r1) goto L9;
        if (r3.f() != r1) goto L9;
        return new MapMakerInternalMap(r3, n.a.h());
    L9:
        if (r3.e() == r1) goto L11;
    L14:
        Strength r2 = r3.e();
        Strength r4 = Strength.WEAK;
        if (r2 != r4) goto L21;
        if (r3.f() != r1) goto L21;
        return new MapMakerInternalMap(r3, s.a.h());
    L21:
        if (r3.e() != r4) goto L27;
        if (r3.f() != r4) goto L27;
        return new MapMakerInternalMap(r3, t.a.h());
    L27:
        throw new AssertionError();
    L11:
        if (r3.f() != Strength.WEAK) goto L14;
        return new MapMakerInternalMap(r3, o.a.h());
    }

    static <K> MapMakerInternalMap<K, MapMaker.Dummy, ? extends h<K, MapMaker.Dummy, ?>, ?> createWithDummyValues(MapMaker r3) {
        Strength r0 = r3.e();
        Strength r1 = Strength.STRONG;
        if (r0 == r1) goto L5;
    L8:
        Strength r2 = r3.e();
        Strength r4 = Strength.WEAK;
        if (r2 != r4) goto L15;
        if (r3.f() != r1) goto L15;
        return new MapMakerInternalMap(r3, r.a.h());
    L15:
        if (r3.f() != r4) goto L19;
        throw new IllegalArgumentException("Map cannot have both weak and dummy values");
    L19:
        throw new AssertionError();
    L5:
        if (r3.f() != r1) goto L8;
        return new MapMakerInternalMap(r3, m.a.h());
    }

    static int rehash(int r2) {
        int r3 = r2 + ((r2 << 15) ^ (-12931));
        int r4 = r3 ^ (r3 >>> 10);
        int r5 = r4 + (r4 << 3);
        int r6 = r5 ^ (r5 >>> 6);
        int r7 = r6 + ((r6 << 2) + (r6 << 14));
        return r7 ^ (r7 >>> 16);
    }

    private static <E> ArrayList<E> toArrayList(Collection<E> r2) {
        ArrayList<E> r0 = new ArrayList(r2.size());
        Iterators.a(r0, r2.iterator());
        return r0;
    }

    static <K, V, E extends h<K, V, E>> v<K, V, E> unsetWeakValueReference() {
        return (v<K, V, E>) UNSET_WEAK_VALUE_REFERENCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Segment<K, V, E, S>[] r0 = this.segments;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0[r2].clear();
        r2 = r2 + 1;
        goto L3
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        int r0 = hash(r3);
        return segmentFor(r0).containsKey(r3, r0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object r17) {
        if (r17 != null) goto L5;
        return false;
    L5:
        Segment<K, V, E, S>[] r3 = this.segments;
        long r4 = -1;
        int r6 = 0;
    L7:
        if (r6 >= 3) goto L28;
        long r7 = 0;
        int r9 = r3.length;
        int r10 = 0;
    L9:
        if (r10 >= r9) goto L25;
        Segment<K, V, E, S> r11 = r3[r10];
        int r12 = r11.count;
        AtomicReferenceArray<E> r13 = r11.table;
        int r14 = 0;
    L12:
        if (r14 >= r13.length()) goto L23;
        E r15 = r13.get(r14);
    L14:
        if (r15 == null) goto L22;
        V r16 = r11.getLiveValue(r15);
        if (r16 == null) goto L21;
        if (valueEquivalence().equivalent(r17, r16) == false) goto L21;
        return true;
    L21:
        r15 = r15.getNext();
        goto L14
    L22:
        r14 = r14 + 1;
        goto L12
    L23:
        r7 = r7 + ((long) r11.modCount);
        r10 = r10 + 1;
        goto L9
    L25:
        if (r7 == r4) goto L38;
        r6 = r6 + 1;
        r4 = r7;
        goto L7
    L38:
        return false;
    L28:
        return false;
    }

    @VisibleForTesting
    E copyEntry(E r2, E r3) {
        return (E) segmentFor(r2.getHash()).copyEntry(r2, r3);
    }

    Segment<K, V, E, S> createSegment(int r2, int r3) {
        return this.entryHelper.f(this, r2, r3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> r0 = this.entrySet;
        if (r0 != null) goto L7;
        f r1 = new f(this);
        this.entrySet = r1;
        return r1;
    L7:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(@CheckForNull Object r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r0 = hash(r3);
        return segmentFor(r0).get(r3, r0);
    }

    E getEntry(@CheckForNull Object r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r0 = hash(r3);
        return (E) segmentFor(r0).getEntry(r3, r0);
    }

    V getLiveValue(E r2) {
        if (r2.getKey() != null) goto L7;
        return null;
    L7:
        return (V) r2.getValue();
    }

    int hash(Object r2) {
        return rehash(this.keyEquivalence.hash(r2));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V, E, S>[] r0 = this.segments;
        long r5 = 0;
        int r4 = 0;
    L4:
        if (r4 >= r0.length) goto L10;
        if (r0[r4].count != 0) goto L7;
        r5 = r5 + ((long) r0[r4].modCount);
        r4 = r4 + 1;
        goto L4
    L7:
        return false;
    L10:
        if (r5 == 0) goto L22;
        int r7 = 0;
    L13:
        if (r7 >= r0.length) goto L19;
        if (r0[r7].count != 0) goto L16;
        r5 = r5 - ((long) r0[r7].modCount);
        r7 = r7 + 1;
        goto L13
    L16:
        return false;
    L19:
        if (r5 != 0) goto L27;
        return true;
    L27:
        return false;
    L22:
        return true;
    }

    @VisibleForTesting
    boolean isLiveForTesting(h<K, V, ?> r2) {
        if (segmentFor(r2.getHash()).getLiveValueForTesting(r2) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> r0 = this.keySet;
        if (r0 != null) goto L7;
        k r1 = new k(this);
        this.keySet = r1;
        return r1;
    L7:
        return r0;
    }

    @VisibleForTesting
    Strength keyStrength() {
        return this.entryHelper.b();
    }

    final Segment<K, V, E, S>[] newSegmentArray(int r1) {
        return new Segment[r1];
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    public V put(K r4, V r5) {
        com.google.common.base.o.p(r4);
        com.google.common.base.o.p(r5);
        int r0 = hash(r4);
        return segmentFor(r0).put(r4, r0, r5, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> r3) {
        Iterator<Map.Entry<? extends K, ? extends V>> r4 = r3.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Map.Entry<? extends K, ? extends V> r0 = r4.next();
        put(r0.getKey(), r0.getValue());
        goto L4
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public V putIfAbsent(K r4, V r5) {
        com.google.common.base.o.p(r4);
        com.google.common.base.o.p(r5);
        int r0 = hash(r4);
        return segmentFor(r0).put(r4, r0, r5, true);
    }

    void reclaimKey(E r3) {
        int r0 = r3.getHash();
        segmentFor(r0).reclaimKey(r3, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void reclaimValue(v<K, V, E> r4) {
        h r0 = r4.X0();
        int r1 = r0.getHash();
        segmentFor(r1).reclaimValue(r0.getKey(), r1, r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    public V remove(@CheckForNull Object r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r0 = hash(r3);
        return segmentFor(r0).remove(r3, r0);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object r3, @CheckForNull Object r4) {
        if (r3 == null) goto L7;
        if (r4 == null) goto L9;
        int r0 = hash(r3);
        return segmentFor(r0).remove(r3, r0, r4);
    L9:
        return false;
    L7:
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public V replace(K r3, V r4) {
        com.google.common.base.o.p(r3);
        com.google.common.base.o.p(r4);
        int r0 = hash(r3);
        return segmentFor(r0).replace(r3, r0, r4);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CanIgnoreReturnValue
    public boolean replace(K r3, @CheckForNull V r4, V r5) {
        com.google.common.base.o.p(r3);
        com.google.common.base.o.p(r5);
        if (r4 != null) goto L6;
        return false;
    L6:
        int r0 = hash(r3);
        return segmentFor(r0).replace(r3, r0, r4, r5);
    }

    Segment<K, V, E, S> segmentFor(int r3) {
        return this.segments[(r3 >>> this.segmentShift) & this.segmentMask];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Segment<K, V, E, S>[] r0 = this.segments;
        long r1 = 0;
        int r3 = 0;
    L4:
        if (r3 >= r0.length) goto L7;
        r1 = r1 + ((long) r0[r3].count);
        r3 = r3 + 1;
        goto L4
    L7:
        return Ints.k(r1);
    }

    @VisibleForTesting
    Equivalence<Object> valueEquivalence() {
        return this.entryHelper.d().defaultEquivalence();
    }

    @VisibleForTesting
    Strength valueStrength() {
        return this.entryHelper.d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> r0 = this.values;
        if (r0 != null) goto L7;
        q r1 = new q(this);
        this.values = r1;
        return r1;
    L7:
        return r0;
    }

    Object writeReplace() {
        return new SerializationProxy(this.entryHelper.b(), this.entryHelper.d(), this.keyEquivalence, this.entryHelper.d().defaultEquivalence(), this.concurrencyLevel, this);
    }
}
