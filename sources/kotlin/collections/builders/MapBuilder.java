package kotlin.collections.builders;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.g0;
import kotlin.collections.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MapBuilder<K, V> implements Map<K, V>, Serializable, kotlin.jvm.internal.markers.e {

    @NotNull
    private static final a Companion = null;

    @Nullable
    private kotlin.collections.builders.c<K, V> entriesView;

    @NotNull
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;

    @NotNull
    private K[] keysArray;

    @Nullable
    private kotlin.collections.builders.d<K> keysView;
    private int length;
    private int maxProbeDistance;

    @NotNull
    private int[] presenceArray;
    private int size;

    @Nullable
    private V[] valuesArray;

    @Nullable
    private kotlin.collections.builders.e<V> valuesView;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(a r0, int r1) {
            return r0.c(r1);
        }

        public static final /* synthetic */ int b(a r0, int r1) {
            return r0.d(r1);
        }

        private final int c(int r2) {
            return Integer.highestOneBit(l.c(r2, 1) * 3);
        }

        private final int d(int r1) {
            return Integer.numberOfLeadingZeros(r1) + 1;
        }
    }

    public static final class b<K, V> extends d<K, V> implements Iterator<Map.Entry<K, V>>, kotlin.jvm.internal.markers.a {
        public b(@NotNull MapBuilder<K, V> r2) {
            Intrinsics.checkNotNullParameter(r2, "map");
            super(r2);
        }

        @NotNull
        public c<K, V> h() {
            if (a() >= MapBuilder.access$getLength$p(d())) goto L7;
            int r0 = a();
            f(r0 + 1);
            g(r0);
            c<K, V> r1 = new c(d(), b());
            e();
            return r1;
        L7:
            throw new NoSuchElementException();
        }

        public final void i(@NotNull StringBuilder r4) {
            Intrinsics.checkNotNullParameter(r4, "sb");
            if (a() >= MapBuilder.access$getLength$p(d())) goto L15;
            int r0 = a();
            f(r0 + 1);
            g(r0);
            Object r1 = MapBuilder.access$getKeysArray$p(d())[b()];
            if (Intrinsics.c(r1, d()) == false) goto L7;
            r4.append("(this Map)");
        L8:
            r4.append('=');
            Object[] r2 = MapBuilder.access$getValuesArray$p(d());
            Intrinsics.e(r2);
            Object r3 = r2[b()];
            if (Intrinsics.c(r3, d()) == false) goto L11;
            r4.append("(this Map)");
        L12:
            e();
            return;
        L11:
            r4.append(r3);
            goto L12
        L7:
            r4.append(r1);
            goto L8
        L15:
            throw new NoSuchElementException();
        }

        public final int j() {
            if (a() >= MapBuilder.access$getLength$p(d())) goto L14;
            int r0 = a();
            f(r0 + 1);
            g(r0);
            Object r1 = MapBuilder.access$getKeysArray$p(d())[b()];
            int r2 = 0;
            if (r1 == null) goto L7;
            int r3 = r1.hashCode();
        L8:
            Object[] r4 = MapBuilder.access$getValuesArray$p(d());
            Intrinsics.e(r4);
            Object r5 = r4[b()];
            if (r5 == null) goto L11;
            r2 = r5.hashCode();
        L11:
            int r6 = r3 ^ r2;
            e();
            return r6;
        L7:
            r3 = 0;
            goto L8
        L14:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return h();
        }
    }

    public static final class c<K, V> implements Map.Entry<K, V>, kotlin.jvm.internal.markers.a {

        @NotNull
        private final MapBuilder<K, V> a;
        private final int b;

        public c(@NotNull MapBuilder<K, V> r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "map");
            this.a = r2;
            this.b = r3;
        }

        @Override // java.util.Map.Entry
        public boolean equals(@Nullable Object r3) {
            if ((r3 instanceof Map.Entry) == false) goto L9;
            Map.Entry r4 = (Map.Entry) r3;
            if (Intrinsics.c(r4.getKey(), getKey()) == false) goto L9;
            if (Intrinsics.c(r4.getValue(), getValue()) == false) goto L9;
            return true;
        L9:
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return (K) MapBuilder.access$getKeysArray$p(this.a)[this.b];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            Object[] r0 = MapBuilder.access$getValuesArray$p(this.a);
            Intrinsics.e(r0);
            return (V) r0[this.b];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K r0 = getKey();
            int r1 = 0;
            if (r0 == null) goto L5;
            int r2 = r0.hashCode();
        L6:
            V r3 = getValue();
            if (r3 == null) goto L10;
            r1 = r3.hashCode();
        L10:
            return r2 ^ r1;
        L5:
            r2 = 0;
            goto L6
        }

        @Override // java.util.Map.Entry
        public V setValue(V r4) {
            this.a.checkIsMutable$kotlin_stdlib();
            Object[] r0 = MapBuilder.access$allocateValuesArray(this.a);
            int r1 = this.b;
            V r2 = (V) r0[r1];
            r0[r1] = r4;
            return r2;
        }

        @NotNull
        public String toString() {
            StringBuilder r0 = new StringBuilder();
            r0.append(getKey());
            r0.append('=');
            r0.append(getValue());
            return r0.toString();
        }
    }

    @SourceDebugExtension
    public static class d<K, V> {

        @NotNull
        private final MapBuilder<K, V> a;
        private int b;
        private int c;

        public d(@NotNull MapBuilder<K, V> r2) {
            Intrinsics.checkNotNullParameter(r2, "map");
            this.a = r2;
            this.c = -1;
            e();
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }

        @NotNull
        public final MapBuilder<K, V> d() {
            return this.a;
        }

        public final void e() {
        L3:
            if (this.b >= MapBuilder.access$getLength$p(this.a)) goto L7;
            int[] r0 = MapBuilder.access$getPresenceArray$p(this.a);
            int r1 = this.b;
            if (r0[r1] >= 0) goto L10;
            this.b = r1 + 1;
            goto L3
        L10:
            return;
        }

        public final void f(int r1) {
            this.b = r1;
        }

        public final void g(int r1) {
            this.c = r1;
        }

        public final boolean hasNext() {
            if (this.b >= MapBuilder.access$getLength$p(this.a)) goto L5;
            return true;
        L5:
            return false;
        }

        public final void remove() {
            if (this.c == (-1)) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L10;
            this.a.checkIsMutable$kotlin_stdlib();
            MapBuilder.access$removeKeyAt(this.a, this.c);
            this.c = -1;
            return;
        L10:
            throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
        L5:
            r0 = false;
            goto L6
        }
    }

    public static final class e<K, V> extends d<K, V> implements Iterator<K>, kotlin.jvm.internal.markers.a {
        public e(@NotNull MapBuilder<K, V> r2) {
            Intrinsics.checkNotNullParameter(r2, "map");
            super(r2);
        }

        @Override // java.util.Iterator
        public K next() {
            if (a() >= MapBuilder.access$getLength$p(d())) goto L7;
            int r0 = a();
            f(r0 + 1);
            g(r0);
            K r1 = (K) MapBuilder.access$getKeysArray$p(d())[b()];
            e();
            return r1;
        L7:
            throw new NoSuchElementException();
        }
    }

    public static final class f<K, V> extends d<K, V> implements Iterator<V>, kotlin.jvm.internal.markers.a {
        public f(@NotNull MapBuilder<K, V> r2) {
            Intrinsics.checkNotNullParameter(r2, "map");
            super(r2);
        }

        @Override // java.util.Iterator
        public V next() {
            if (a() >= MapBuilder.access$getLength$p(d())) goto L7;
            int r0 = a();
            f(r0 + 1);
            g(r0);
            Object[] r1 = MapBuilder.access$getValuesArray$p(d());
            Intrinsics.e(r1);
            V r2 = (V) r1[b()];
            e();
            return r2;
        L7:
            throw new NoSuchElementException();
        }
    }

    static {
        Companion = new a(null);
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int r8) {
        this(kotlin.collections.builders.b.d(r8), null, new int[r8], new int[a.a(Companion, r8)], 2, 0);
    }

    private MapBuilder(K[] r1, V[] r2, int[] r3, int[] r4, int r5, int r6) {
        this.keysArray = r1;
        this.valuesArray = r2;
        this.presenceArray = r3;
        this.hashArray = r4;
        this.maxProbeDistance = r5;
        this.length = r6;
        this.hashShift = a.b(Companion, getHashSize());
    }

    public static final /* synthetic */ Object[] access$allocateValuesArray(MapBuilder r0) {
        return r0.allocateValuesArray();
    }

    public static final /* synthetic */ Object[] access$getKeysArray$p(MapBuilder r0) {
        return r0.keysArray;
    }

    public static final /* synthetic */ int access$getLength$p(MapBuilder r0) {
        return r0.length;
    }

    public static final /* synthetic */ int[] access$getPresenceArray$p(MapBuilder r0) {
        return r0.presenceArray;
    }

    public static final /* synthetic */ Object[] access$getValuesArray$p(MapBuilder r0) {
        return r0.valuesArray;
    }

    public static final /* synthetic */ void access$removeKeyAt(MapBuilder r0, int r1) {
        r0.removeKeyAt(r1);
    }

    private final V[] allocateValuesArray() {
        V[] r0 = this.valuesArray;
        if (r0 == null) goto L5;
        return r0;
    L5:
        V[] r1 = (V[]) kotlin.collections.builders.b.d(getCapacity$kotlin_stdlib());
        this.valuesArray = r1;
        return r1;
    }

    private final void compact() {
        V[] r0 = this.valuesArray;
        int r1 = 0;
        int r2 = 0;
    L3:
        int r3 = this.length;
        if (r1 >= r3) goto L12;
        if (this.presenceArray[r1] < 0) goto L11;
        K[] r4 = this.keysArray;
        r4[r2] = r4[r1];
        if (r0 == null) goto L10;
        r0[r2] = r0[r1];
    L10:
        r2 = r2 + 1;
    L11:
        r1 = r1 + 1;
        goto L3
    L12:
        kotlin.collections.builders.b.g(this.keysArray, r2, r3);
        if (r0 == null) goto L15;
        kotlin.collections.builders.b.g(r0, r2, this.length);
    L15:
        this.length = r2;
    }

    private final boolean contentEquals(Map<?, ?> r3) {
        if (size() == r3.size()) goto L5;
    L7:
        return false;
    L5:
        if (containsAllEntries$kotlin_stdlib(r3.entrySet()) == false) goto L7;
        return true;
    }

    private final void ensureCapacity(int r3) {
        if (r3 < 0) goto L18;
        if (r3 <= getCapacity$kotlin_stdlib()) goto L19;
        int r0 = (getCapacity$kotlin_stdlib() * 3) / 2;
        if (r3 > r0) goto L9;
        r3 = r0;
    L9:
        this.keysArray = (K[]) kotlin.collections.builders.b.e(this.keysArray, r3);
        V[] r1 = this.valuesArray;
        if (r1 == null) goto L12;
        V[] r2 = (V[]) kotlin.collections.builders.b.e(r1, r3);
    L13:
        this.valuesArray = r2;
        int[] r4 = Arrays.copyOf(this.presenceArray, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "copyOf(this, newSize)");
        this.presenceArray = r4;
        int r5 = a.a(Companion, r3);
        if (r5 <= getHashSize()) goto L20;
        rehash(r5);
        return;
    L20:
        return;
    L12:
        r2 = null;
        goto L13
    L19:
        return;
    L18:
        throw new OutOfMemoryError();
    }

    private final void ensureExtraCapacity(int r2) {
        if (shouldCompact(r2) == false) goto L5;
        rehash(getHashSize());
        return;
    L5:
        ensureCapacity(this.length + r2);
    }

    private final int findKey(K r6) {
        int r0 = hash(r6);
        int r1 = this.maxProbeDistance;
    L3:
        int r2 = this.hashArray[r0];
        if (r2 == 0) goto L5;
        if (r2 <= 0) goto L10;
        int r3 = r2 - 1;
        if (Intrinsics.c(this.keysArray[r3], r6) == false) goto L10;
        return r3;
    L10:
        r1 = r1 - 1;
        if (r1 < 0) goto L12;
        int r4 = r0 - 1;
        if (r0 == 0) goto L15;
        r0 = r4;
        goto L3
    L15:
        r0 = getHashSize() - 1;
        goto L3
    L12:
        return -1;
    L5:
        return -1;
    }

    private final int findValue(V r3) {
        int r0 = this.length;
    L3:
        r0 = r0 - 1;
        if (r0 < 0) goto L10;
        if (this.presenceArray[r0] < 0) goto L3;
        V[] r1 = this.valuesArray;
        Intrinsics.e(r1);
        if (Intrinsics.c(r1[r0], r3) == false) goto L3;
        return r0;
    L10:
        return -1;
    }

    private final int getHashSize() {
        return this.hashArray.length;
    }

    private final int hash(K r2) {
        if (r2 == null) goto L4;
        int r3 = r2.hashCode();
    L6:
        return (r3 * (-1640531527)) >>> this.hashShift;
    L4:
        r3 = 0;
        goto L6
    }

    private final boolean putAllEntries(Collection<? extends Map.Entry<? extends K, ? extends V>> r3) {
        boolean r1 = false;
        if (r3.isEmpty() == false) goto L5;
        return false;
    L5:
        ensureExtraCapacity(r3.size());
        Iterator<? extends Map.Entry<? extends K, ? extends V>> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        if (putEntry(r4.next()) == false) goto L7;
        r1 = true;
        goto L7
    L11:
        return r1;
    }

    private final boolean putEntry(Map.Entry<? extends K, ? extends V> r6) {
        int r0 = addKey$kotlin_stdlib(r6.getKey());
        V[] r1 = allocateValuesArray();
        if (r0 < 0) goto L6;
        r1[r0] = r6.getValue();
        return true;
    L6:
        int r2 = (-r0) - 1;
        V r3 = r1[r2];
        if (Intrinsics.c(r6.getValue(), r3) == true) goto L10;
        r1[r2] = r6.getValue();
        return true;
    L10:
        return false;
    }

    private final boolean putRehash(int r6) {
        int r0 = hash(this.keysArray[r6]);
        int r1 = this.maxProbeDistance;
    L3:
        int[] r2 = this.hashArray;
        if (r2[r0] == 0) goto L5;
        r1 = r1 - 1;
        if (r1 < 0) goto L9;
        int r3 = r0 - 1;
        if (r0 == 0) goto L13;
        r0 = r3;
        goto L3
    L13:
        r0 = getHashSize() - 1;
        goto L3
    L9:
        return false;
    L5:
        r2[r0] = r6 + 1;
        this.presenceArray[r6] = r0;
        return true;
    }

    private final void rehash(int r3) {
        if (this.length <= size()) goto L5;
        compact();
    L5:
        int r1 = 0;
        if (r3 == getHashSize()) goto L8;
        this.hashArray = new int[r3];
        this.hashShift = a.b(Companion, r3);
    L10:
        if (r1 >= this.length) goto L16;
        int r4 = r1 + 1;
        if (putRehash(r1) == false) goto L15;
        r1 = r4;
        goto L10
    L15:
        throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
    L16:
        return;
    L8:
        j.n(this.hashArray, 0, 0, getHashSize());
        goto L10
    }

    private final void removeHashAt(int r10) {
        int r2 = l.f(this.maxProbeDistance * 2, getHashSize() / 2);
        int r3 = 0;
        int r0 = r10;
    L3:
        int r4 = r10 - 1;
        if (r10 != 0) goto L6;
        r10 = getHashSize() - 1;
    L7:
        r3 = r3 + 1;
        if (r3 > this.maxProbeDistance) goto L9;
        int[] r5 = this.hashArray;
        int r6 = r5[r10];
        if (r6 == 0) goto L13;
        if (r6 >= 0) goto L19;
        r5[r0] = -1;
    L18:
        r0 = r10;
        r3 = 0;
    L22:
        r2 = r2 - 1;
        if (r2 >= 0) goto L3;
        this.hashArray[r0] = -1;
        return;
    L19:
        int r7 = r6 - 1;
        if (((hash(this.keysArray[r7]) - r10) & (getHashSize() - 1)) < r3) goto L22;
        this.hashArray[r0] = r6;
        this.presenceArray[r7] = r0;
        goto L18
    L13:
        r5[r0] = 0;
        return;
    L9:
        this.hashArray[r0] = 0;
        return;
    L6:
        r10 = r4;
        goto L7
    }

    private final void removeKeyAt(int r3) {
        kotlin.collections.builders.b.f(this.keysArray, r3);
        removeHashAt(this.presenceArray[r3]);
        this.presenceArray[r3] = -1;
        this.size = size() - 1;
    }

    private final boolean shouldCompact(int r4) {
        int r0 = getCapacity$kotlin_stdlib();
        int r1 = this.length;
        int r2 = r0 - r1;
        int r3 = r1 - size();
        if (r2 < r4) goto L5;
    L9:
        return false;
    L5:
        if ((r2 + r3) < r4) goto L9;
        if (r3 < (getCapacity$kotlin_stdlib() / 4)) goto L9;
        return true;
    }

    private final Object writeReplace() {
        if (this.isReadOnly == false) goto L7;
        return new SerializedMap(this);
    L7:
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final int addKey$kotlin_stdlib(K r8) {
        checkIsMutable$kotlin_stdlib();
    L3:
        int r0 = hash(r8);
        int r1 = l.f(this.maxProbeDistance * 2, getHashSize() / 2);
        int r2 = 0;
    L4:
        int r3 = this.hashArray[r0];
        if (r3 <= 0) goto L7;
        if (Intrinsics.c(this.keysArray[r3 - 1], r8) == true) goto L16;
        r2 = r2 + 1;
        if (r2 > r1) goto L19;
        int r4 = r0 - 1;
        if (r0 == 0) goto L22;
        r0 = r4;
        goto L4
    L22:
        r0 = getHashSize() - 1;
        goto L4
    L19:
        rehash(getHashSize() * 2);
        goto L3
    L16:
        return -r3;
    L7:
        if (this.length < getCapacity$kotlin_stdlib()) goto L9;
        ensureExtraCapacity(1);
        goto L3
    L9:
        int r5 = this.length;
        int r6 = r5 + 1;
        this.length = r6;
        this.keysArray[r5] = r8;
        this.presenceArray[r5] = r0;
        this.hashArray[r0] = r6;
        this.size = size() + 1;
        if (r2 <= this.maxProbeDistance) goto L12;
        this.maxProbeDistance = r2;
    L12:
        return r5;
    }

    @NotNull
    public final Map<K, V> build() {
        checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        return this;
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly == true) goto L6;
        return;
    L6:
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public void clear() {
        checkIsMutable$kotlin_stdlib();
        g0 r0 = new IntRange(0, this.length - 1).g();
    L4:
        if (r0.hasNext() == false) goto L8;
        int r1 = r0.nextInt();
        int[] r3 = this.presenceArray;
        int r4 = r3[r1];
        if (r4 < 0) goto L4;
        this.hashArray[r4] = 0;
        r3[r1] = -1;
        goto L4
    L8:
        kotlin.collections.builders.b.g(this.keysArray, 0, this.length);
        V[] r2 = this.valuesArray;
        if (r2 == null) goto L11;
        kotlin.collections.builders.b.g(r2, 0, this.length);
    L11:
        this.size = 0;
        this.length = 0;
    }

    public final boolean containsAllEntries$kotlin_stdlib(@NotNull Collection<?> r3) {
        Intrinsics.checkNotNullParameter(r3, "m");
        Iterator<?> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        Object r0 = r4.next();
        if (r0 == null) goto L9;
        if (containsEntry$kotlin_stdlib((Map.Entry) r0) == true) goto L4;
    L9:
        return false;
    L10:
        return true;
    }

    public final boolean containsEntry$kotlin_stdlib(@NotNull Map.Entry<? extends K, ? extends V> r3) {
        Intrinsics.checkNotNullParameter(r3, "entry");
        int r0 = findKey(r3.getKey());
        if (r0 >= 0) goto L6;
        return false;
    L6:
        V[] r1 = this.valuesArray;
        Intrinsics.e(r1);
        return Intrinsics.c(r1[r0], r3.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object r1) {
        if (findKey(r1) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object r1) {
        if (findValue(r1) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final b<K, V> entriesIterator$kotlin_stdlib() {
        return new b(this);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object r2) {
        if (r2 != this) goto L4;
    L9:
        return true;
    L4:
        if ((r2 instanceof Map) == true) goto L6;
    L8:
        return false;
    L6:
        if (contentEquals((Map) r2) == false) goto L8;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @Nullable
    public V get(Object r2) {
        int r3 = findKey(r2);
        if (r3 >= 0) goto L6;
        return null;
    L6:
        V[] r0 = this.valuesArray;
        Intrinsics.e(r0);
        return r0[r3];
    }

    public final int getCapacity$kotlin_stdlib() {
        return this.keysArray.length;
    }

    @NotNull
    public Set<Map.Entry<K, V>> getEntries() {
        kotlin.collections.builders.c<K, V> r0 = this.entriesView;
        if (r0 != null) goto L6;
        kotlin.collections.builders.c<K, V> r1 = new kotlin.collections.builders.c(this);
        this.entriesView = r1;
        return r1;
    L6:
        return r0;
    }

    @NotNull
    public Set<K> getKeys() {
        kotlin.collections.builders.d<K> r0 = this.keysView;
        if (r0 != null) goto L6;
        kotlin.collections.builders.d<K> r1 = new kotlin.collections.builders.d(this);
        this.keysView = r1;
        return r1;
    L6:
        return r0;
    }

    public int getSize() {
        return this.size;
    }

    @NotNull
    public Collection<V> getValues() {
        kotlin.collections.builders.e<V> r0 = this.valuesView;
        if (r0 != null) goto L6;
        kotlin.collections.builders.e<V> r1 = new kotlin.collections.builders.e(this);
        this.valuesView = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.Map
    public int hashCode() {
        b<K, V> r0 = entriesIterator$kotlin_stdlib();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = r1 + r0.j();
        goto L4
    L6:
        return r1;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isReadOnly$kotlin_stdlib() {
        return this.isReadOnly;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return getKeys();
    }

    @NotNull
    public final e<K, V> keysIterator$kotlin_stdlib() {
        return new e(this);
    }

    @Override // java.util.Map
    @Nullable
    public V put(K r3, V r4) {
        checkIsMutable$kotlin_stdlib();
        int r5 = addKey$kotlin_stdlib(r3);
        V[] r0 = allocateValuesArray();
        if (r5 >= 0) goto L6;
        int r6 = (-r5) - 1;
        V r1 = r0[r6];
        r0[r6] = r4;
        return r1;
    L6:
        r0[r5] = r4;
        return null;
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<? extends K, ? extends V> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        checkIsMutable$kotlin_stdlib();
        putAllEntries(r2.entrySet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @Nullable
    public V remove(Object r3) {
        int r4 = removeKey$kotlin_stdlib(r3);
        if (r4 >= 0) goto L6;
        return null;
    L6:
        V[] r0 = this.valuesArray;
        Intrinsics.e(r0);
        V r1 = r0[r4];
        kotlin.collections.builders.b.f(r0, r4);
        return r1;
    }

    public final boolean removeEntry$kotlin_stdlib(@NotNull Map.Entry<? extends K, ? extends V> r4) {
        Intrinsics.checkNotNullParameter(r4, "entry");
        checkIsMutable$kotlin_stdlib();
        int r0 = findKey(r4.getKey());
        if (r0 >= 0) goto L5;
        return false;
    L5:
        V[] r2 = this.valuesArray;
        Intrinsics.e(r2);
        if (Intrinsics.c(r2[r0], r4.getValue()) == true) goto L8;
        return false;
    L8:
        removeKeyAt(r0);
        return true;
    }

    public final int removeKey$kotlin_stdlib(K r1) {
        checkIsMutable$kotlin_stdlib();
        int r2 = findKey(r1);
        if (r2 >= 0) goto L6;
        return -1;
    L6:
        removeKeyAt(r2);
        return r2;
    }

    public final boolean removeValue$kotlin_stdlib(V r1) {
        checkIsMutable$kotlin_stdlib();
        int r2 = findValue(r1);
        if (r2 >= 0) goto L6;
        return false;
    L6:
        removeKeyAt(r2);
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder((size() * 3) + 2);
        r0.append("{");
        b<K, V> r1 = entriesIterator$kotlin_stdlib();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L8;
        if (r2 <= 0) goto L7;
        r0.append(", ");
    L7:
        r1.i(r0);
        r2 = r2 + 1;
        goto L4
    L8:
        r0.append("}");
        String r3 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "sb.toString()");
        return r3;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return getValues();
    }

    @NotNull
    public final f<K, V> valuesIterator$kotlin_stdlib() {
        return new f(this);
    }
}
