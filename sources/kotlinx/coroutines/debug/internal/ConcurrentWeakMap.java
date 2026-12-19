package kotlinx.coroutines.debug.internal;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.l;
import kotlinx.coroutines.channels.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class ConcurrentWeakMap<K, V> extends kotlin.collections.e<K, V> {

    @NotNull
    private static final AtomicIntegerFieldUpdater b = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater c = null;

    @Volatile
    private volatile int _size;

    @Nullable
    private final ReferenceQueue<K> a;

    @Volatile
    @Nullable
    private volatile Object core;

    private final class a {

        @NotNull
        private static final AtomicIntegerFieldUpdater g = null;
        private final int a;
        private final int b;
        private final int c;

        @NotNull
        private final AtomicReferenceArray d;

        @NotNull
        private final AtomicReferenceArray e;
        final /* synthetic */ ConcurrentWeakMap<K, V> f;

        @Volatile
        private volatile int load;

        /* JADX INFO: renamed from: kotlinx.coroutines.debug.internal.ConcurrentWeakMap$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        private final class C2797a<E> implements Iterator<E>, kotlin.jvm.internal.markers.a {

            @NotNull
            private final Function2<K, V, E> a;
            private int b;
            private K c;
            private V d;
            final /* synthetic */ ConcurrentWeakMap<K, V>.a f;

            /* JADX WARN: Multi-variable type inference failed */
            public C2797a(@NotNull a r1, Function2<? super K, ? super V, ? extends E> r2) {
                this.f = r1;
                this.a = r2;
                this.b = -1;
                a();
            }

            private final void a() {
            L2:
                int r0 = this.b + 1;
                this.b = r0;
                if (r0 >= a.a(this.f)) goto L23;
                d r1 = (d) a.b(this.f).get(this.b);
                if (r1 == null) goto L2;
                K r2 = (K) r1.get();
                if (r2 == null) goto L2;
                this.c = r2;
                Object r3 = (V) a.c(this.f).get(this.b);
                if ((r3 instanceof e) == false) goto L12;
                r3 = (V) ((e) r3).a;
            L12:
                if (r3 == null) goto L2;
                this.d = (V) r3;
                return;
            }

            @NotNull
            public Void b() {
                kotlinx.coroutines.debug.internal.a.c();
                throw new KotlinNothingValueException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.b >= a.a(this.f)) goto L5;
                return true;
            L5:
                return false;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.util.Iterator
            public E next() {
                if (this.b >= a.a(this.f)) goto L13;
                Function2<K, V, E> r0 = this.a;
                K r1 = this.c;
                if (r1 == true) goto L7;
                Intrinsics.x("key");
                r1 = (K) Unit.a;
            L7:
                V r2 = this.d;
                if (r2 == true) goto L10;
                Intrinsics.x("value");
                r2 = (V) Unit.a;
            L10:
                E r3 = (E) r0.invoke(r1, r2);
                a();
                return r3;
            L13:
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public /* bridge */ /* synthetic */ void remove() {
                b();
            }
        }

        static {
            g = AtomicIntegerFieldUpdater.newUpdater(a.class, "load");
        }

        public a(ConcurrentWeakMap r1, int r2) {
            this.f = r1;
            this.a = r2;
            this.b = Integer.numberOfLeadingZeros(r2) + 1;
            this.c = (r2 * 2) / 3;
            this.d = new AtomicReferenceArray(r2);
            this.e = new AtomicReferenceArray(r2);
        }

        public static final /* synthetic */ int a(a r0) {
            return r0.a;
        }

        public static final /* synthetic */ AtomicReferenceArray b(a r0) {
            return r0.d;
        }

        public static final /* synthetic */ AtomicReferenceArray c(a r0) {
            return r0.e;
        }

        private final int f(int r2) {
            return (r2 * (-1640531527)) >>> this.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object i(a r0, Object r1, Object r2, d r3, int r4, Object r5) {
            if ((r4 & 4) == 0) goto L6;
            r3 = null;
        L6:
            return r0.h(r1, r2, r3);
        }

        private final void k(int r4) {
        L2:
            Object r0 = this.e.get(r4);
            if (r0 == null) goto L4;
            if ((r0 instanceof e) == true) goto L7;
            if (h.a(this.e, r4, r0, null) == false) goto L2;
            ConcurrentWeakMap.h(this.f);
            return;
        L7:
            return;
        }

        public final void d(@NotNull d<?> r3) {
            int r0 = f(r3.a);
        L3:
            d<?> r1 = (d) this.d.get(r0);
            if (r1 == null) goto L5;
            if (r1 == r3) goto L7;
            if (r0 != 0) goto L11;
            r0 = this.a;
        L11:
            r0 = r0 - 1;
            goto L3
        L7:
            k(r0);
            return;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Nullable
        public final V e(@NotNull K r4) {
            int r0 = f(r4.hashCode());
        L3:
            d r1 = (d) this.d.get(r0);
            if (r1 == null) goto L5;
            T r2 = r1.get();
            if (Intrinsics.c(r4, r2) == true) goto L9;
            if (r2 != 0) goto L15;
            k(r0);
        L15:
            if (r0 != 0) goto L17;
            r0 = this.a;
        L17:
            r0 = r0 - 1;
            goto L3
        L9:
            V r5 = (V) this.e.get(r0);
            if ((r5 instanceof e) == true) goto L12;
            return r5;
        L12:
            return (V) ((e) r5).a;
        L5:
            return null;
        }

        @NotNull
        public final <E> Iterator<E> g(@NotNull Function2<? super K, ? super V, ? extends E> r2) {
            return new C2797a(this, r2);
        }

        @Nullable
        public final Object h(@NotNull K r6, @Nullable V r7, @Nullable d<K> r8) {
            int r0 = f(r6.hashCode());
            boolean r1 = false;
        L3:
            d r2 = (d) this.d.get(r0);
            if (r2 == null) goto L6;
            T r3 = r2.get();
            if (Intrinsics.c(r6, r3) == true) goto L24;
            if (r3 != 0) goto L35;
            k(r0);
        L35:
            if (r0 != 0) goto L37;
            r0 = this.a;
        L37:
            r0 = r0 - 1;
            goto L3
        L24:
            if (r1 == false) goto L26;
            g.decrementAndGet(this);
        L26:
            Object r9 = this.e.get(r0);
            if ((r9 instanceof e) == true) goto L29;
            if (h.a(this.e, r0, r9, r7) == false) goto L26;
            return r9;
        L29:
            return kotlinx.coroutines.debug.internal.a.a();
        L6:
            if (r7 == null) goto L7;
            if (r1 == true) goto L17;
            AtomicIntegerFieldUpdater r4 = g;
        L10:
            int r5 = r4.get(this);
            if (r5 >= this.c) goto L13;
            if (r4.compareAndSet(this, r5, r5 + 1) == false) goto L10;
            r1 = true;
            goto L17
        L13:
            return kotlinx.coroutines.debug.internal.a.a();
        L17:
            if (r8 != null) goto L20;
            r8 = new d(r6, ConcurrentWeakMap.j(this.f));
        L20:
            if (h.a(this.d, r0, null, r8) == true) goto L26;
        L7:
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final ConcurrentWeakMap<K, V>.a j() {
        L2:
            int r0 = Integer.highestOneBit(l.c(this.f.size(), 4)) * 4;
            ConcurrentWeakMap<K, V>.a r1 = (ConcurrentWeakMap<K, V>.a) new a(this.f, r0);
            int r2 = 0;
            int r3 = this.a;
        L3:
            if (r2 >= r3) goto L21;
            d r4 = (d) this.d.get(r2);
            if (r4 == null) goto L7;
            Object r5 = r4.get();
        L8:
            if (r4 == null) goto L11;
            if (r5 != null) goto L11;
            k(r2);
        L11:
            Object r6 = this.e.get(r2);
            if ((r6 instanceof e) == true) goto L13;
            if (h.a(this.e, r2, r6, kotlinx.coroutines.debug.internal.a.b(r6)) == false) goto L11;
        L16:
            if (r5 == null) goto L20;
            if (r6 == null) goto L20;
            if (r1.h(r5, r6, r4) == kotlinx.coroutines.debug.internal.a.a()) goto L2;
        L20:
            r2 = r2 + 1;
            goto L3
        L13:
            r6 = ((e) r6).a;
            goto L16
        L7:
            r5 = null;
            goto L8
        L21:
            return r1;
        }
    }

    private static final class b<K, V> implements Map.Entry<K, V>, kotlin.jvm.internal.markers.a {
        private final K a;
        private final V b;

        public b(K r1, V r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V r1) {
            kotlinx.coroutines.debug.internal.a.c();
            throw new KotlinNothingValueException();
        }
    }

    private final class c<E> extends kotlin.collections.f<E> {

        @NotNull
        private final Function2<K, V, E> a;
        final /* synthetic */ ConcurrentWeakMap<K, V> b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull ConcurrentWeakMap r1, Function2<? super K, ? super V, ? extends E> r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // kotlin.collections.f, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(E r1) {
            kotlinx.coroutines.debug.internal.a.c();
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.collections.f
        public int getSize() {
            return this.b.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @NotNull
        public Iterator<E> iterator() {
            return ((a) ConcurrentWeakMap.i().get(this.b)).g(this.a);
        }
    }

    static {
        b = AtomicIntegerFieldUpdater.newUpdater(ConcurrentWeakMap.class, "_size");
        c = AtomicReferenceFieldUpdater.newUpdater(ConcurrentWeakMap.class, Object.class, "core");
    }

    public ConcurrentWeakMap() {
        this(false, 1, null);
    }

    public ConcurrentWeakMap(boolean r3) {
        this.core = new a(this, 16);
        if (r3 == false) goto L5;
        ReferenceQueue<K> r4 = new ReferenceQueue();
    L6:
        this.a = r4;
        return;
    L5:
        r4 = null;
        goto L6
    }

    public /* synthetic */ ConcurrentWeakMap(boolean r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        this(r1);
    }

    public static final /* synthetic */ void h(ConcurrentWeakMap r0) {
        r0.l();
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater i() {
        return c;
    }

    public static final /* synthetic */ ReferenceQueue j(ConcurrentWeakMap r0) {
        return r0.a;
    }

    private final void k(d<?> r2) {
        ((a) c.get(this)).d(r2);
    }

    private final void l() {
        b.decrementAndGet(this);
    }

    private final synchronized V m(K r8, V r9) {
        monitor-enter(this);
        a r0 = (a) c.get(this);     // Catch: Throwable -> L10
    L4:
        V r1 = (V) a.i(r0, r8, r9, null, 4, null);
        if (r1 != kotlinx.coroutines.debug.internal.a.a()) goto L6;
        r0 = r0.j();     // Catch: Throwable -> L10
        c.set(this, r0);     // Catch: Throwable -> L10
        goto L4
    L6:
        monitor-exit(this);
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // kotlin.collections.e
    @NotNull
    public Set<Map.Entry<K, V>> a() {
        return new c(this, ConcurrentWeakMap$entries$1.INSTANCE);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Iterator<K> r0 = keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        remove(r0.next());
        goto L4
    }

    @Override // kotlin.collections.e
    @NotNull
    public Set<K> d() {
        return new c(this, ConcurrentWeakMap$keys$1.INSTANCE);
    }

    @Override // kotlin.collections.e
    public int f() {
        return b.get(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public V get(@Nullable Object r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return (V) ((a) c.get(this)).e(r2);
    }

    public final void n() {
        if (this.a == null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L12;
    L13:
        Reference<? extends K> r1 = this.a.remove();     // Catch: InterruptedException -> L9
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");     // Catch: InterruptedException -> L9
        k((d) r1);     // Catch: InterruptedException -> L9
    L9:
        Thread.currentThread().interrupt();
        return;
    L12:
        throw new IllegalStateException("Must be created with weakRefQueue = true".toString());
    L5:
        r0 = false;
        goto L6
    }

    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public V put(@NotNull K r8, @NotNull V r9) {
        V r0 = (V) a.i((a) c.get(this), r8, r9, null, 4, null);
        if (r0 != kotlinx.coroutines.debug.internal.a.a()) goto L5;
        r0 = m(r8, r9);
    L5:
        if (r0 != null) goto L7;
        b.incrementAndGet(this);
    L7:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public V remove(@Nullable Object r9) {
        if (r9 != 0) goto L5;
        return null;
    L5:
        V r1 = (V) a.i((a) c.get(this), r9, null, null, 4, null);
        if (r1 != kotlinx.coroutines.debug.internal.a.a()) goto L8;
        r1 = m(r9, null);
    L8:
        if (r1 == null) goto L10;
        b.decrementAndGet(this);
    L10:
        return r1;
    }
}
