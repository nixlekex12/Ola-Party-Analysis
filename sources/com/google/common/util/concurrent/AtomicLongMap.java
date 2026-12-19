package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.Maps;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class AtomicLongMap<K> implements Serializable {

    @CheckForNull
    private transient Map<K, Long> asMap;
    private final ConcurrentHashMap<K, AtomicLong> map;

    class a implements com.google.common.base.g<AtomicLong, Long> {
        a(AtomicLongMap r1) {
        }

        public Long a(AtomicLong r3) {
            return Long.valueOf(r3.get());
        }

        @Override // com.google.common.base.g
        public /* bridge */ /* synthetic */ Long apply(AtomicLong r1) {
            return a(r1);
        }
    }

    private AtomicLongMap(ConcurrentHashMap<K, AtomicLong> r1) {
        this.map = (ConcurrentHashMap) com.google.common.base.o.p(r1);
    }

    public static <K> AtomicLongMap<K> create() {
        return new AtomicLongMap(new ConcurrentHashMap());
    }

    public static <K> AtomicLongMap<K> create(Map<? extends K, ? extends Long> r1) {
        AtomicLongMap<K> r0 = create();
        r0.putAll(r1);
        return r0;
    }

    private Map<K, Long> createAsMap() {
        return Collections.unmodifiableMap(Maps.D(this.map, new a(this)));
    }

    @CanIgnoreReturnValue
    public long addAndGet(K r7, long r8) {
    L2:
        AtomicLong r0 = this.map.get(r7);
        if (r0 != null) goto L7;
        r0 = this.map.putIfAbsent(r7, new AtomicLong(r8));
        if (r0 != null) goto L7;
        return r8;
    L7:
        long r1 = r0.get();
        if (r1 == 0) goto L10;
        long r3 = r1 + r8;
        if (r0.compareAndSet(r1, r3) == false) goto L7;
        return r3;
    L10:
        if (this.map.replace(r7, r0, new AtomicLong(r8)) == false) goto L2;
        return r8;
    }

    public Map<K, Long> asMap() {
        Map<K, Long> r0 = this.asMap;
        if (r0 != null) goto L6;
        Map<K, Long> r1 = createAsMap();
        this.asMap = r1;
        return r1;
    L6:
        return r0;
    }

    public void clear() {
        this.map.clear();
    }

    public boolean containsKey(Object r2) {
        return this.map.containsKey(r2);
    }

    @CanIgnoreReturnValue
    public long decrementAndGet(K r3) {
        return addAndGet(r3, -1);
    }

    public long get(K r3) {
        AtomicLong r4 = this.map.get(r3);
        if (r4 != null) goto L6;
        return 0;
    L6:
        return r4.get();
    }

    @CanIgnoreReturnValue
    public long getAndAdd(K r8, long r9) {
    L2:
        AtomicLong r0 = this.map.get(r8);
        if (r0 != null) goto L7;
        r0 = this.map.putIfAbsent(r8, new AtomicLong(r9));
        if (r0 != null) goto L7;
        return 0;
    L7:
        long r3 = r0.get();
        if (r3 == 0) goto L10;
        if (r0.compareAndSet(r3, r3 + r9) == false) goto L7;
        return r3;
    L10:
        if (this.map.replace(r8, r0, new AtomicLong(r9)) == false) goto L2;
        return 0;
    }

    @CanIgnoreReturnValue
    public long getAndDecrement(K r3) {
        return getAndAdd(r3, -1);
    }

    @CanIgnoreReturnValue
    public long getAndIncrement(K r3) {
        return getAndAdd(r3, 1);
    }

    @CanIgnoreReturnValue
    public long incrementAndGet(K r3) {
        return addAndGet(r3, 1);
    }

    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @CanIgnoreReturnValue
    public long put(K r7, long r8) {
    L2:
        AtomicLong r0 = this.map.get(r7);
        if (r0 != null) goto L7;
        r0 = this.map.putIfAbsent(r7, new AtomicLong(r8));
        if (r0 != null) goto L7;
        return 0;
    L7:
        long r3 = r0.get();
        if (r3 == 0) goto L10;
        if (r0.compareAndSet(r3, r8) == false) goto L7;
        return r3;
    L10:
        if (this.map.replace(r7, r0, new AtomicLong(r8)) == false) goto L2;
        return 0;
    }

    public void putAll(Map<? extends K, ? extends Long> r5) {
        Iterator<Map.Entry<? extends K, ? extends Long>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Map.Entry<? extends K, ? extends Long> r0 = r6.next();
        put(r0.getKey(), r0.getValue().longValue());
        goto L4
    }

    long putIfAbsent(K r7, long r8) {
    L2:
        AtomicLong r0 = this.map.get(r7);
        if (r0 != null) goto L7;
        r0 = this.map.putIfAbsent(r7, new AtomicLong(r8));
        if (r0 != null) goto L7;
        return 0;
    L7:
        long r3 = r0.get();
        if (r3 != 0) goto L12;
        if (this.map.replace(r7, r0, new AtomicLong(r8)) == false) goto L2;
        return 0;
    L12:
        return r3;
    }

    @CanIgnoreReturnValue
    public long remove(K r7) {
        AtomicLong r0 = this.map.get(r7);
        if (r0 != null) goto L5;
        return 0;
    L5:
        long r3 = r0.get();
        if (r3 == 0) goto L9;
        if (r0.compareAndSet(r3, 0) == false) goto L5;
    L9:
        this.map.remove(r7, r0);
        return r3;
    }

    boolean remove(K r6, long r7) {
        AtomicLong r0 = this.map.get(r6);
        if (r0 != null) goto L5;
        return false;
    L5:
        long r2 = r0.get();
        if (r2 == r7) goto L9;
        return false;
    L9:
        if (r2 != 0) goto L11;
    L14:
        this.map.remove(r6, r0);
        return true;
    L11:
        if (r0.compareAndSet(r2, 0) == true) goto L14;
        return false;
    }

    public void removeAllZeros() {
        Iterator<Map.Entry<K, AtomicLong>> r0 = this.map.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        AtomicLong r1 = r0.next().getValue();
        if (r1 == null) goto L4;
        if (r1.get() != 0) goto L4;
        r0.remove();
        goto L4
    }

    @CanIgnoreReturnValue
    @Beta
    public boolean removeIfZero(K r3) {
        return remove(r3, 0);
    }

    boolean replace(K r5, long r6, long r8) {
        if (r6 == 0) goto L5;
        AtomicLong r7 = this.map.get(r5);
        if (r7 != null) goto L12;
        return false;
    L12:
        return r7.compareAndSet(r6, r8);
    L5:
        if (putIfAbsent(r5, r8) != 0) goto L13;
        return true;
    L13:
        return false;
    }

    public int size() {
        return this.map.size();
    }

    public long sum() {
        Iterator<AtomicLong> r0 = this.map.values().iterator();
        long r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = r1 + r0.next().get();
        goto L4
    L6:
        return r1;
    }

    public String toString() {
        return this.map.toString();
    }
}
