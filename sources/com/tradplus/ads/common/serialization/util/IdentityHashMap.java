package com.tradplus.ads.common.serialization.util;

import java.util.Arrays;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class IdentityHashMap<K, V> {
    private final Entry<K, V>[] buckets;
    private final int indexMask;

    protected static final class Entry<K, V> {
        public final int hashCode;
        public final K key;
        public final Entry<K, V> next;
        public V value;

        public Entry(K r1, V r2, int r3, Entry<K, V> r4) {
            this.key = r1;
            this.value = r2;
            this.next = r4;
            this.hashCode = r3;
        }
    }

    public IdentityHashMap() {
        this(Segment.SIZE);
    }

    public IdentityHashMap(int r2) {
        this.indexMask = r2 - 1;
        this.buckets = new Entry[r2];
    }

    public void clear() {
        Arrays.fill(this.buckets, null);
    }

    public Class findClass(String r6) {
        int r0 = 0;
    L3:
        Entry<K, V>[] r1 = this.buckets;
        if (r0 >= r1.length) goto L17;
        Entry<K, V> r2 = r1[r0];
        if (r2 == null) goto L16;
        Entry<K, V> r3 = r2;
    L9:
        if (r3 == null) goto L16;
        K r4 = r2.key;
        if ((r4 instanceof Class) == false) goto L15;
        Class r5 = (Class) r4;
        if (r5.getName().equals(r6) == false) goto L15;
        return r5;
    L15:
        r3 = r3.next;
    L16:
        r0 = r0 + 1;
        goto L3
    L17:
        return null;
    }

    public final V get(K r3) {
        int r0 = System.identityHashCode(r3) & this.indexMask;
        Entry<K, V> r1 = this.buckets[r0];
    L3:
        if (r1 == null) goto L9;
        if (r3 == r1.key) goto L7;
        r1 = r1.next;
        goto L3
    L7:
        return r1.value;
    L9:
        return null;
    }

    public boolean put(K r5, V r6) {
        int r0 = System.identityHashCode(r5);
        int r1 = this.indexMask & r0;
        Entry<K, V> r2 = this.buckets[r1];
    L3:
        if (r2 == null) goto L9;
        if (r5 == r2.key) goto L6;
        r2 = r2.next;
        goto L3
    L6:
        r2.value = r6;
        return true;
    L9:
        Entry<K, V> r3 = new Entry(r5, r6, r0, this.buckets[r1]);
        this.buckets[r1] = r3;
        return false;
    }

    public int size() {
        Entry<K, V>[] r0 = this.buckets;
        int r1 = r0.length;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L8;
        Entry<K, V> r4 = r0[r2];
    L5:
        if (r4 == null) goto L7;
        r3 = r3 + 1;
        r4 = r4.next;
        goto L5
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        return r3;
    }
}
