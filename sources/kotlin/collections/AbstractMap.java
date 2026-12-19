package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
@SourceDebugExtension
public abstract class AbstractMap<K, V> implements Map<K, V>, kotlin.jvm.internal.markers.a {

    @NotNull
    public static final a c = null;

    @Nullable
    private volatile Set<? extends K> a;

    @Nullable
    private volatile Collection<? extends V> b;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends g<K> {
        final /* synthetic */ AbstractMap<K, V> b;

        public static final class a implements Iterator<K>, kotlin.jvm.internal.markers.a {
            final /* synthetic */ Iterator<Map.Entry<K, V>> a;

            /* JADX WARN: Multi-variable type inference failed */
            a(Iterator<? extends Map.Entry<? extends K, ? extends V>> r1) {
                this.a = r1;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                return this.a.next().getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(AbstractMap<K, ? extends V> r1) {
            this.b = r1;
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public boolean contains(Object r2) {
            return this.b.containsKey(r2);
        }

        @Override // kotlin.collections.AbstractCollection
        public int getSize() {
            return this.b.size();
        }

        @Override // kotlin.collections.g, kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<K> iterator() {
            return new a(this.b.entrySet().iterator());
        }
    }

    public static final class c extends AbstractCollection<V> {
        final /* synthetic */ AbstractMap<K, V> a;

        public static final class a implements Iterator<V>, kotlin.jvm.internal.markers.a {
            final /* synthetic */ Iterator<Map.Entry<K, V>> a;

            /* JADX WARN: Multi-variable type inference failed */
            a(Iterator<? extends Map.Entry<? extends K, ? extends V>> r1) {
                this.a = r1;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                return this.a.next().getValue();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(AbstractMap<K, ? extends V> r1) {
            this.a = r1;
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public boolean contains(Object r2) {
            return this.a.containsValue(r2);
        }

        @Override // kotlin.collections.AbstractCollection
        public int getSize() {
            return this.a.size();
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable
        @NotNull
        public Iterator<V> iterator() {
            return new a(this.a.entrySet().iterator());
        }
    }

    static {
        c = new a(null);
    }

    protected AbstractMap() {
    }

    public static final /* synthetic */ String a(AbstractMap r0, Map.Entry r1) {
        return r0.l(r1);
    }

    private final Map.Entry<K, V> j(K r4) {
        Iterator<T> r0 = entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((Map.Entry) r1).getKey(), r4) == false) goto L4;
    L10:
        return (Map.Entry) r1;
    L8:
        r1 = null;
        goto L10
    }

    private final String k(Object r1) {
        if (r1 != this) goto L5;
        return "(this Map)";
    L5:
        return String.valueOf(r1);
    }

    private final String l(Map.Entry<? extends K, ? extends V> r3) {
        return k(r3.getKey()) + '=' + k(r3.getValue());
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object r1) {
        if (j(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Map
    public boolean containsValue(Object r4) {
        Set<Map.Entry<K, V>> r0 = entrySet();
        if ((r0 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L18;
        if (Intrinsics.c(((Map.Entry) r1.next()).getValue(), r4) == false) goto L9;
        return true;
    L18:
        return false;
    L5:
        if (r0.isEmpty() == false) goto L7;
        return false;
    }

    public final boolean d(@Nullable Map.Entry<?, ?> r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        Object r1 = r4.getKey();
        Object r5 = r4.getValue();
        Intrinsics.f(this, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        V r2 = get(r1);
        if (Intrinsics.c(r5, r2) == true) goto L8;
        return false;
    L8:
        if (r2 != null) goto L12;
        Intrinsics.f(this, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.containsKey, *>");
        if (containsKey(r1) == true) goto L14;
        return false;
    L14:
        return true;
    L12:
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return f();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Map) == true) goto L8;
        return false;
    L8:
        Map r6 = (Map) r5;
        if (size() == r6.size()) goto L11;
        return false;
    L11:
        Set<Map.Entry<K, V>> r7 = r6.entrySet();
        if ((r7 instanceof Collection) == true) goto L14;
    L16:
        Iterator<T> r8 = r7.iterator();
    L18:
        if (r8.hasNext() == false) goto L27;
        if (d((Map.Entry) r8.next()) == true) goto L18;
        return false;
    L27:
        return true;
    L14:
        if (r7.isEmpty() == false) goto L16;
        return true;
    }

    public abstract Set f();

    @NotNull
    public Set<K> g() {
        if (this.a != null) goto L5;
        this.a = new b(this);
    L5:
        Set<? extends K> r0 = this.a;
        Intrinsics.e(r0);
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    @Nullable
    public V get(Object r1) {
        Map.Entry<K, V> r2 = j(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.getValue();
    }

    public int h() {
        return entrySet().size();
    }

    @Override // java.util.Map
    public int hashCode() {
        return entrySet().hashCode();
    }

    @NotNull
    public Collection<V> i() {
        if (this.b != null) goto L5;
        this.b = new c(this);
    L5:
        Collection<? extends V> r0 = this.b;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        if (size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return g();
    }

    @Override // java.util.Map
    public V put(K r1, V r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public V remove(Object r2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return h();
    }

    @NotNull
    public String toString() {
        return r.r0(entrySet(), ", ", "{", "}", 0, null, new AnonymousClass1(this), 24, null);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return i();
    }
}
