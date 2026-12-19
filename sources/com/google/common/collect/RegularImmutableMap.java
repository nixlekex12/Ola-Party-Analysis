package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {
    static final ImmutableMap<Object, Object> EMPTY = null;
    private static final long serialVersionUID = 0;

    @VisibleForTesting
    final transient Object[] alternatingKeysAndValues;

    @CheckForNull
    private final transient Object hashTable;
    private final transient int size;

    static class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        private final transient Object[] alternatingKeysAndValues;
        private final transient int keyOffset;
        private final transient ImmutableMap<K, V> map;
        private final transient int size;

        EntrySet(ImmutableMap<K, V> r1, Object[] r2, int r3, int r4) {
            this.map = r1;
            this.alternatingKeysAndValues = r2;
            this.keyOffset = r3;
            this.size = r4;
        }

        static /* synthetic */ int access$000(EntrySet r0) {
            return r0.size;
        }

        static /* synthetic */ Object[] access$100(EntrySet r0) {
            return r0.alternatingKeysAndValues;
        }

        static /* synthetic */ int access$200(EntrySet r0) {
            return r0.keyOffset;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r4) {
            if ((r4 instanceof Map.Entry) == false) goto L10;
            Map.Entry r5 = (Map.Entry) r4;
            Object r0 = r5.getKey();
            Object r6 = r5.getValue();
            if (r6 != null) goto L7;
            return false;
        L7:
            if (r6.equals(this.map.get(r0)) == false) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }

        @Override // com.google.common.collect.ImmutableCollection
        int copyIntoArray(Object[] r2, int r3) {
            return asList().copyIntoArray(r2, r3);
        }

        @Override // com.google.common.collect.ImmutableSet
        ImmutableList<Map.Entry<K, V>> createAsList() {
            return new AnonymousClass1(this);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public h1<Map.Entry<K, V>> iterator() {
            return asList().iterator();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.size;
        }
    }

    static final class KeySet<K> extends ImmutableSet<K> {
        private final transient ImmutableList<K> list;
        private final transient ImmutableMap<K, ?> map;

        KeySet(ImmutableMap<K, ?> r1, ImmutableList<K> r2) {
            this.map = r1;
            this.list = r2;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public ImmutableList<K> asList() {
            return this.list;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            if (this.map.get(r2) == null) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.common.collect.ImmutableCollection
        int copyIntoArray(Object[] r2, int r3) {
            return asList().copyIntoArray(r2, r3);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public h1<K> iterator() {
            return asList().iterator();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.map.size();
        }
    }

    static final class KeysOrValuesAsList extends ImmutableList<Object> {
        private final transient Object[] alternatingKeysAndValues;
        private final transient int offset;
        private final transient int size;

        KeysOrValuesAsList(Object[] r1, int r2, int r3) {
            this.alternatingKeysAndValues = r1;
            this.offset = r2;
            this.size = r3;
        }

        @Override // java.util.List
        public Object get(int r3) {
            com.google.common.base.o.n(r3, this.size);
            Object r4 = this.alternatingKeysAndValues[(r3 * 2) + this.offset];
            Objects.requireNonNull(r4);
            return r4;
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.size;
        }
    }

    static {
        EMPTY = new RegularImmutableMap(null, new Object[0], 0);
    }

    private RegularImmutableMap(@CheckForNull Object r1, Object[] r2, int r3) {
        this.hashTable = r1;
        this.alternatingKeysAndValues = r2;
        this.size = r3;
    }

    static <K, V> RegularImmutableMap<K, V> create(int r1, Object[] r2) {
        return create(r1, r2, null);
    }

    static <K, V> RegularImmutableMap<K, V> create(int r4, Object[] r5, ImmutableMap.b<K, V> r6) {
        if (r4 != 0) goto L6;
        return (RegularImmutableMap) EMPTY;
    L6:
        if (r4 != 1) goto L9;
        Object r7 = r5[0];
        Objects.requireNonNull(r7);
        Object r8 = r5[1];
        Objects.requireNonNull(r8);
        m.a(r7, r8);
        return new RegularImmutableMap(null, r5, 1);
    L9:
        com.google.common.base.o.s(r4, r5.length >> 1);
        Object r2 = createHashTable(r5, r4, ImmutableSet.chooseTableSize(r4), 0);
        if ((r2 instanceof Object[]) == false) goto L17;
        Object[] r3 = (Object[]) r2;
        ImmutableMap.b.a r9 = (ImmutableMap.b.a) r3[2];
        if (r6 == null) goto L15;
        r6.e = r9;
        Object r10 = r3[0];
        int r11 = ((Integer) r3[1]).intValue();
        r5 = Arrays.copyOf(r5, r11 * 2);
        r2 = r10;
        r4 = r11;
        goto L17
    L15:
        throw r9.a();
    L17:
        return new RegularImmutableMap(r2, r5, r4);
    }

    @CheckForNull
    private static Object createHashTable(Object[] r16, int r17, int r18, int r19) {
        ImmutableMap.b.a r2 = null;
        if (r17 != 1) goto L6;
        Object r0 = r16[r19];
        Objects.requireNonNull(r0);
        Object r1 = r16[r19 ^ 1];
        Objects.requireNonNull(r1);
        m.a(r0, r1);
        return null;
    L6:
        int r4 = r18 - 1;
        int r7 = -1;
        if (r18 > 128) goto L27;
        byte[] r3 = new byte[r18];
        Arrays.fill(r3, (byte) -1);
        int r5 = 0;
        int r8 = 0;
    L9:
        if (r5 >= r17) goto L22;
        int r10 = (r5 * 2) + r19;
        int r11 = (r8 * 2) + r19;
        Object r12 = r16[r10];
        Objects.requireNonNull(r12);
        Object r13 = r16[r10 ^ 1];
        Objects.requireNonNull(r13);
        m.a(r12, r13);
        int r14 = f0.c(r12.hashCode());
    L11:
        int r15 = r14 & r4;
        int r110 = r3[r15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r110 == 255) goto L13;
        if (r12.equals(r16[r110]) == true) goto L19;
        r14 = r15 + 1;
        goto L11
    L19:
        int r111 = r110 ^ 1;
        Object r112 = r16[r111];
        Objects.requireNonNull(r112);
        r2 = new ImmutableMap.b.a(r12, r13, r112);
        r16[r111] = r13;
    L20:
        r5 = r5 + 1;
        goto L9
    L13:
        r3[r15] = (byte) r11;
        if (r8 >= r5) goto L16;
        r16[r11] = r12;
        r16[r11 ^ 1] = r13;
    L16:
        r8 = r8 + 1;
        goto L20
    L22:
        if (r8 != r17) goto L25;
        return r3;
    L25:
        return new Object[]{r3, Integer.valueOf(r8), r2};
    L27:
        if (r18 > 32768) goto L46;
        short[] r6 = new short[r18];
        Arrays.fill(r6, -1);
        int r9 = 0;
        int r20 = 0;
    L29:
        if (r9 >= r17) goto L42;
        int r113 = (r9 * 2) + r19;
        int r114 = (r20 * 2) + r19;
        Object r115 = r16[r113];
        Objects.requireNonNull(r115);
        Object r116 = r16[r113 ^ 1];
        Objects.requireNonNull(r116);
        m.a(r115, r116);
        int r117 = f0.c(r115.hashCode());
    L31:
        int r118 = r117 & r4;
        int r119 = r6[r118] & 65535;
        if (r119 == 65535) goto L33;
        if (r115.equals(r16[r119]) == true) goto L39;
        r117 = r118 + 1;
        goto L31
    L39:
        int r120 = r119 ^ 1;
        Object r121 = r16[r120];
        Objects.requireNonNull(r121);
        r2 = new ImmutableMap.b.a(r115, r116, r121);
        r16[r120] = r116;
    L40:
        r9 = r9 + 1;
        goto L29
    L33:
        r6[r118] = (short) r114;
        if (r20 >= r9) goto L36;
        r16[r114] = r115;
        r16[r114 ^ 1] = r116;
    L36:
        r20 = r20 + 1;
        goto L40
    L42:
        if (r20 != r17) goto L45;
        return r6;
    L45:
        return new Object[]{r6, Integer.valueOf(r20), r2};
    L46:
        int[] r21 = new int[r18];
        Arrays.fill(r21, -1);
        int r22 = 0;
        int r122 = 0;
    L47:
        if (r22 >= r17) goto L60;
        int r123 = (r22 * 2) + r19;
        int r124 = (r122 * 2) + r19;
        Object r125 = r16[r123];
        Objects.requireNonNull(r125);
        Object r126 = r16[r123 ^ 1];
        Objects.requireNonNull(r126);
        m.a(r125, r126);
        int r127 = f0.c(r125.hashCode());
    L49:
        int r128 = r127 & r4;
        int r129 = r21[r128];
        if (r129 == r7) goto L51;
        if (r125.equals(r16[r129]) == true) goto L57;
        r127 = r128 + 1;
        r7 = -1;
        goto L49
    L57:
        int r23 = r129 ^ 1;
        Object r130 = r16[r23];
        Objects.requireNonNull(r130);
        r2 = new ImmutableMap.b.a(r125, r126, r130);
        r16[r23] = r126;
    L58:
        r22 = r22 + 1;
        r7 = -1;
        goto L47
    L51:
        r21[r128] = r124;
        if (r122 >= r22) goto L54;
        r16[r124] = r125;
        r16[r124 ^ 1] = r126;
    L54:
        r122 = r122 + 1;
        goto L58
    L60:
        if (r122 != r17) goto L63;
        return r21;
    L63:
        return new Object[]{r21, Integer.valueOf(r122), r2};
    }

    @CheckForNull
    static Object createHashTableOrThrow(Object[] r0, int r1, int r2, int r3) {
        Object r4 = createHashTable(r0, r1, r2, r3);
        if ((r4 instanceof Object[]) == true) goto L6;
        return r4;
    L6:
        throw ((ImmutableMap.b.a) ((Object[]) r4)[2]).a();
    }

    @CheckForNull
    static Object get(@CheckForNull Object r4, Object[] r5, int r6, int r7, @CheckForNull Object r8) {
        if (r8 != null) goto L6;
        return null;
    L6:
        if (r6 != 1) goto L11;
        Object r9 = r5[r7];
        Objects.requireNonNull(r9);
        if (r9.equals(r8) == false) goto L50;
        Object r0 = r5[r7 ^ 1];
        Objects.requireNonNull(r0);
        return r0;
    L50:
        return null;
    L11:
        if (r4 != null) goto L14;
        return null;
    L14:
        if ((r4 instanceof byte[]) == false) goto L25;
        byte[] r10 = (byte[]) r4;
        int r11 = r10.length - 1;
        int r12 = f0.c(r8.hashCode());
    L16:
        int r13 = r12 & r11;
        int r2 = r10[r13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r2 == 255) goto L18;
        if (r8.equals(r5[r2]) == true) goto L22;
        r12 = r13 + 1;
        goto L16
    L22:
        return r5[r2 ^ 1];
    L18:
        return null;
    L25:
        if ((r4 instanceof short[]) == false) goto L35;
        short[] r14 = (short[]) r4;
        int r15 = r14.length - 1;
        int r16 = f0.c(r8.hashCode());
    L27:
        int r17 = r16 & r15;
        int r3 = r14[r17] & 65535;
        if (r3 == 65535) goto L29;
        if (r8.equals(r5[r3]) == true) goto L33;
        r16 = r17 + 1;
        goto L27
    L33:
        return r5[r3 ^ 1];
    L29:
        return null;
    L35:
        int[] r18 = (int[]) r4;
        int r19 = r18.length - 1;
        int r20 = f0.c(r8.hashCode());
    L36:
        int r21 = r20 & r19;
        int r22 = r18[r21];
        if (r22 == (-1)) goto L38;
        if (r8.equals(r5[r22]) == true) goto L42;
        r20 = r21 + 1;
        goto L36
    L42:
        return r5[r22 ^ 1];
    L38:
        return null;
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new EntrySet(this, this.alternatingKeysAndValues, 0, this.size);
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet<K> createKeySet() {
        return new KeySet(this, new KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.size));
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableCollection<V> createValues() {
        return new KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.size);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object r5) {
        V r6 = (V) get(this.hashTable, this.alternatingKeysAndValues, this.size, 0, r5);
        if (r6 != null) goto L6;
        return null;
    L6:
        return r6;
    }

    @Override // com.google.common.collect.ImmutableMap
    boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.size;
    }
}
