package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Equivalence;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
    static final Logger x = null;
    static final s<Object, Object> y = null;
    static final Queue<?> z = null;
    final int a;
    final int b;
    final Segment<K, V>[] c;
    final int d;
    final Equivalence<Object> f;
    final Equivalence<Object> g;
    final Strength h;
    final Strength i;
    final long j;
    final com.google.common.cache.j<K, V> k;
    final long l;
    final long m;
    final long n;
    final Queue<RemovalNotification<K, V>> o;
    final com.google.common.cache.i<K, V> p;
    final com.google.common.base.u q;
    final EntryFactory r;
    final com.google.common.cache.b s;

    @CheckForNull
    final CacheLoader<? super K, V> t;

    @RetainedWith
    @CheckForNull
    Set<K> u;

    @RetainedWith
    @CheckForNull
    Collection<V> v;

    @RetainedWith
    @CheckForNull
    Set<Map.Entry<K, V>> w;

    static abstract enum EntryFactory extends Enum<EntryFactory> {
        private static final /* synthetic */ EntryFactory[] $VALUES = null;
        public static final EntryFactory STRONG = null;
        public static final EntryFactory STRONG_ACCESS = null;
        public static final EntryFactory STRONG_ACCESS_WRITE = null;
        public static final EntryFactory STRONG_WRITE = null;
        public static final EntryFactory WEAK = null;
        public static final EntryFactory WEAK_ACCESS = null;
        public static final EntryFactory WEAK_ACCESS_WRITE = null;
        public static final EntryFactory WEAK_WRITE = null;
        static final EntryFactory[] factories = null;

        private static /* synthetic */ EntryFactory[] $values() {
            return new EntryFactory[]{STRONG, STRONG_ACCESS, STRONG_WRITE, STRONG_ACCESS_WRITE, WEAK, WEAK_ACCESS, WEAK_WRITE, WEAK_ACCESS_WRITE};
        }

        static {
            final String r1 = "STRONG";
            final int r2 = 0;
            EntryFactory r0 = new AnonymousClass1(r1, r2);
            STRONG = r0;
            final String r3 = "STRONG_ACCESS";
            final int r4 = 1;
            EntryFactory r5 = new AnonymousClass2(r3, r4);
            STRONG_ACCESS = r5;
            final String r6 = "STRONG_WRITE";
            final int r7 = 2;
            EntryFactory r8 = new AnonymousClass3(r6, r7);
            STRONG_WRITE = r8;
            final String r9 = "STRONG_ACCESS_WRITE";
            final int r10 = 3;
            EntryFactory r11 = new AnonymousClass4(r9, r10);
            STRONG_ACCESS_WRITE = r11;
            final String r12 = "WEAK";
            final int r13 = 4;
            EntryFactory r14 = new AnonymousClass5(r12, r13);
            WEAK = r14;
            final String r15 = "WEAK_ACCESS";
            final int r16 = 5;
            EntryFactory r17 = new AnonymousClass6(r15, r16);
            WEAK_ACCESS = r17;
            final String r18 = "WEAK_WRITE";
            final int r19 = 6;
            EntryFactory r110 = new AnonymousClass7(r18, r19);
            WEAK_WRITE = r110;
            final String r111 = "WEAK_ACCESS_WRITE";
            final int r112 = 7;
            EntryFactory r113 = new AnonymousClass8(r111, r112);
            WEAK_ACCESS_WRITE = r113;
            $VALUES = $values();
            factories = new EntryFactory[]{r0, r5, r8, r11, r14, r17, r110, r113};
        }

        private EntryFactory(String r1, int r2) {
            super(r1, r2);
        }

        /* synthetic */ EntryFactory(String r1, int r2, a r3) {
            this(r1, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        static EntryFactory getFactory(Strength r2, boolean r3, boolean r4) {
            int r1 = 0;
            if (r2 != Strength.WEAK) goto L5;
            char r5 = 4;
        L6:
            boolean r6 = r5 | (r3 ? 1 : 0);
            if (r4 == false) goto L9;
            r1 = 2;
        L9:
            int r7 = (r6 ? 1 : 0) | r1;
            return factories[r7];
        L5:
            r5 = 0;
            goto L6
        }

        public static EntryFactory valueOf(String r1) {
            return (EntryFactory) Enum.valueOf(EntryFactory.class, r1);
        }

        public static EntryFactory[] values() {
            return (EntryFactory[]) $VALUES.clone();
        }

        <K, V> void copyAccessEntry(com.google.common.cache.h<K, V> r3, com.google.common.cache.h<K, V> r4) {
            r4.setAccessTime(r3.getAccessTime());
            LocalCache.f(r3.getPreviousInAccessQueue(), r4);
            LocalCache.f(r4, r3.getNextInAccessQueue());
            LocalCache.A(r3);
        }

        <K, V> com.google.common.cache.h<K, V> copyEntry(Segment<K, V> r2, com.google.common.cache.h<K, V> r3, com.google.common.cache.h<K, V> r4) {
            return newEntry(r2, r3.getKey(), r3.getHash(), r4);
        }

        <K, V> void copyWriteEntry(com.google.common.cache.h<K, V> r3, com.google.common.cache.h<K, V> r4) {
            r4.setWriteTime(r3.getWriteTime());
            LocalCache.g(r3.getPreviousInWriteQueue(), r4);
            LocalCache.g(r4, r3.getNextInWriteQueue());
            LocalCache.B(r3);
        }

        abstract <K, V> com.google.common.cache.h<K, V> newEntry(Segment<K, V> r1, K r2, int r3, @CheckForNull com.google.common.cache.h<K, V> r4);
    }

    static final class LoadingSerializationProxy<K, V> extends ManualSerializationProxy<K, V> implements com.google.common.cache.f<K, V> {
        private static final long serialVersionUID = 1;

        @CheckForNull
        transient com.google.common.cache.f<K, V> autoDelegate;

        LoadingSerializationProxy(LocalCache<K, V> r1) {
            super(r1);
        }

        private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
            r2.defaultReadObject();
            this.autoDelegate = (com.google.common.cache.f<K, V>) recreateCacheBuilder().b(this.loader);
        }

        private Object readResolve() {
            return this.autoDelegate;
        }

        @Override // com.google.common.cache.f, com.google.common.base.g
        public final V apply(K r2) {
            return this.autoDelegate.apply(r2);
        }

        @Override // com.google.common.cache.f
        public V get(K r2) throws ExecutionException {
            return this.autoDelegate.get(r2);
        }

        @Override // com.google.common.cache.f
        public ImmutableMap<K, V> getAll(Iterable<? extends K> r2) throws ExecutionException {
            return this.autoDelegate.getAll(r2);
        }

        @Override // com.google.common.cache.f
        public V getUnchecked(K r2) {
            return this.autoDelegate.getUnchecked(r2);
        }

        @Override // com.google.common.cache.f
        public void refresh(K r2) {
            this.autoDelegate.refresh(r2);
        }
    }

    static class LocalLoadingCache<K, V> extends LocalManualCache<K, V> implements com.google.common.cache.f<K, V> {
        private static final long serialVersionUID = 1;

        LocalLoadingCache(CacheBuilder<? super K, ? super V> r2, CacheLoader<? super K, V> r3) {
            super(new LocalCache(r2, (CacheLoader) com.google.common.base.o.p(r3)), null);
        }

        @Override // com.google.common.cache.f, com.google.common.base.g
        public final V apply(K r1) {
            return getUnchecked(r1);
        }

        @Override // com.google.common.cache.f
        public V get(K r2) throws ExecutionException {
            return this.localCache.s(r2);
        }

        @Override // com.google.common.cache.f
        public ImmutableMap<K, V> getAll(Iterable<? extends K> r2) throws ExecutionException {
            return this.localCache.o(r2);
        }

        @Override // com.google.common.cache.f
        public V getUnchecked(K r2) {
            return get(r2);
        L4:
            e = move-exception;
            throw new UncheckedExecutionException(e.getCause());
        }

        @Override // com.google.common.cache.f
        public void refresh(K r2) {
            this.localCache.I(r2);
        }

        @Override // com.google.common.cache.LocalCache.LocalManualCache
        Object writeReplace() {
            return new LoadingSerializationProxy(this.localCache);
        }
    }

    static class LocalManualCache<K, V> implements com.google.common.cache.c<K, V>, Serializable {
        private static final long serialVersionUID = 1;
        final LocalCache<K, V> localCache;

        class a extends CacheLoader<Object, V> {
            final /* synthetic */ Callable a;

            a(LocalManualCache r1, Callable r2) {
                this.a = r2;
            }

            @Override // com.google.common.cache.CacheLoader
            public V load(Object r1) throws Exception {
                return (V) this.a.call();
            }
        }

        LocalManualCache(CacheBuilder<? super K, ? super V> r3) {
            this(new LocalCache(r3, null));
        }

        private LocalManualCache(LocalCache<K, V> r1) {
            this.localCache = r1;
        }

        /* synthetic */ LocalManualCache(LocalCache r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.cache.c
        public ConcurrentMap<K, V> asMap() {
            return this.localCache;
        }

        @Override // com.google.common.cache.c
        public void cleanUp() {
            this.localCache.d();
        }

        @Override // com.google.common.cache.c
        public V get(K r3, Callable<? extends V> r4) throws ExecutionException {
            com.google.common.base.o.p(r4);
            return this.localCache.n(r3, new a(this, r4));
        }

        @Override // com.google.common.cache.c
        public ImmutableMap<K, V> getAllPresent(Iterable<?> r2) {
            return this.localCache.p(r2);
        }

        @Override // com.google.common.cache.c
        @CheckForNull
        public V getIfPresent(Object r2) {
            return this.localCache.q(r2);
        }

        @Override // com.google.common.cache.c
        public void invalidate(Object r2) {
            com.google.common.base.o.p(r2);
            this.localCache.remove(r2);
        }

        @Override // com.google.common.cache.c
        public void invalidateAll() {
            this.localCache.clear();
        }

        @Override // com.google.common.cache.c
        public void invalidateAll(Iterable<?> r2) {
            this.localCache.u(r2);
        }

        @Override // com.google.common.cache.c
        public void put(K r2, V r3) {
            this.localCache.put(r2, r3);
        }

        @Override // com.google.common.cache.c
        public void putAll(Map<? extends K, ? extends V> r2) {
            this.localCache.putAll(r2);
        }

        @Override // com.google.common.cache.c
        public long size() {
            return this.localCache.x();
        }

        @Override // com.google.common.cache.c
        public com.google.common.cache.d stats() {
            com.google.common.cache.a r0 = new com.google.common.cache.a();
            r0.g(this.localCache.s);
            Segment<K, V>[] r1 = this.localCache.c;
            int r2 = r1.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L6;
            r0.g(r1[r3].statsCounter);
            r3 = r3 + 1;
            goto L3
        L6:
            return r0.f();
        }

        Object writeReplace() {
            return new ManualSerializationProxy(this.localCache);
        }
    }

    static class ManualSerializationProxy<K, V> extends com.google.common.cache.e<K, V> implements Serializable {
        private static final long serialVersionUID = 1;
        final int concurrencyLevel;

        @CheckForNull
        transient com.google.common.cache.c<K, V> delegate;
        final long expireAfterAccessNanos;
        final long expireAfterWriteNanos;
        final Equivalence<Object> keyEquivalence;
        final Strength keyStrength;
        final CacheLoader<? super K, V> loader;
        final long maxWeight;
        final com.google.common.cache.i<? super K, ? super V> removalListener;

        @CheckForNull
        final com.google.common.base.u ticker;
        final Equivalence<Object> valueEquivalence;
        final Strength valueStrength;
        final com.google.common.cache.j<K, V> weigher;

        private ManualSerializationProxy(Strength r1, Strength r2, Equivalence<Object> r3, Equivalence<Object> r4, long r5, long r7, long r9, com.google.common.cache.j<K, V> r11, int r12, com.google.common.cache.i<? super K, ? super V> r13, com.google.common.base.u r14, CacheLoader<? super K, V> r15) {
            this.keyStrength = r1;
            this.valueStrength = r2;
            this.keyEquivalence = r3;
            this.valueEquivalence = r4;
            this.expireAfterWriteNanos = r5;
            this.expireAfterAccessNanos = r7;
            this.maxWeight = r9;
            this.weigher = r11;
            this.concurrencyLevel = r12;
            this.removalListener = r13;
            if (r14 != com.google.common.base.u.b()) goto L5;
        L6:
            r14 = null;
        L7:
            this.ticker = r14;
            this.loader = r15;
            return;
        L5:
            if (r14 != CacheBuilder.t) goto L7;
            goto L6
        }

        ManualSerializationProxy(LocalCache<K, V> r17) {
            this(r17.h, r17.i, r17.f, r17.g, r17.m, r17.l, r17.j, r17.k, r17.d, r17.p, r17.q, r17.t);
        }

        private void readObject(ObjectInputStream r1) throws IOException, ClassNotFoundException {
            r1.defaultReadObject();
            this.delegate = (com.google.common.cache.c<K, V>) recreateCacheBuilder().a();
        }

        private Object readResolve() {
            return this.delegate;
        }

        @Override // com.google.common.cache.e, com.google.common.collect.z
        protected com.google.common.cache.c<K, V> delegate() {
            return this.delegate;
        }

        @Override // com.google.common.cache.e, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        CacheBuilder<K, V> recreateCacheBuilder() {
            CacheBuilder<K, V> r0 = (CacheBuilder<K, V>) CacheBuilder.y().A(this.keyStrength).B(this.valueStrength).v(this.keyEquivalence).D(this.valueEquivalence).e(this.concurrencyLevel).z(this.removalListener);
            r0.a = false;
            long r1 = this.expireAfterWriteNanos;
            if (r1 <= 0) goto L5;
            r0.g(r1, TimeUnit.NANOSECONDS);
        L5:
            long r2 = this.expireAfterAccessNanos;
            if (r2 <= 0) goto L8;
            r0.f(r2, TimeUnit.NANOSECONDS);
        L8:
            com.google.common.cache.j r3 = this.weigher;
            if (r3 == CacheBuilder.OneWeigher.INSTANCE) goto L13;
            r0.E(r3);
            long r4 = this.maxWeight;
            if (r4 == (-1)) goto L16;
            r0.x(r4);
        L16:
            com.google.common.base.u r5 = this.ticker;
            if (r5 == null) goto L19;
            r0.C(r5);
        L19:
            return r0;
        L13:
            long r6 = this.maxWeight;
            if (r6 == (-1)) goto L16;
            r0.w(r6);
            goto L16
        }
    }

    private static final enum NullEntry extends Enum<NullEntry> implements com.google.common.cache.h<Object, Object> {
        private static final /* synthetic */ NullEntry[] $VALUES = null;
        public static final NullEntry INSTANCE = null;

        private static /* synthetic */ NullEntry[] $values() {
            return new NullEntry[]{INSTANCE};
        }

        static {
            INSTANCE = new NullEntry("INSTANCE", 0);
            $VALUES = $values();
        }

        private NullEntry(String r1, int r2) {
            super(r1, r2);
        }

        public static NullEntry valueOf(String r1) {
            return (NullEntry) Enum.valueOf(NullEntry.class, r1);
        }

        public static NullEntry[] values() {
            return (NullEntry[]) $VALUES.clone();
        }

        @Override // com.google.common.cache.h
        public long getAccessTime() {
            return 0;
        }

        @Override // com.google.common.cache.h
        public int getHash() {
            return 0;
        }

        @Override // com.google.common.cache.h
        public Object getKey() {
            return null;
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<Object, Object> getNext() {
            return null;
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<Object, Object> getNextInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<Object, Object> getNextInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<Object, Object> getPreviousInAccessQueue() {
            return this;
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<Object, Object> getPreviousInWriteQueue() {
            return this;
        }

        @Override // com.google.common.cache.h
        public s<Object, Object> getValueReference() {
            return null;
        }

        @Override // com.google.common.cache.h
        public long getWriteTime() {
            return 0;
        }

        @Override // com.google.common.cache.h
        public void setAccessTime(long r1) {
        }

        @Override // com.google.common.cache.h
        public void setNextInAccessQueue(com.google.common.cache.h<Object, Object> r1) {
        }

        @Override // com.google.common.cache.h
        public void setNextInWriteQueue(com.google.common.cache.h<Object, Object> r1) {
        }

        @Override // com.google.common.cache.h
        public void setPreviousInAccessQueue(com.google.common.cache.h<Object, Object> r1) {
        }

        @Override // com.google.common.cache.h
        public void setPreviousInWriteQueue(com.google.common.cache.h<Object, Object> r1) {
        }

        @Override // com.google.common.cache.h
        public void setValueReference(s<Object, Object> r1) {
        }

        @Override // com.google.common.cache.h
        public void setWriteTime(long r1) {
        }
    }

    static class Segment<K, V> extends ReentrantLock {

        @GuardedBy
        final Queue<com.google.common.cache.h<K, V>> accessQueue;
        volatile int count;

        @CheckForNull
        final ReferenceQueue<K> keyReferenceQueue;

        @Weak
        final LocalCache<K, V> map;
        final long maxSegmentWeight;
        int modCount;
        final AtomicInteger readCount;
        final Queue<com.google.common.cache.h<K, V>> recencyQueue;
        final com.google.common.cache.b statsCounter;

        @CheckForNull
        volatile AtomicReferenceArray<com.google.common.cache.h<K, V>> table;
        int threshold;

        @GuardedBy
        long totalWeight;

        @CheckForNull
        final ReferenceQueue<V> valueReferenceQueue;

        @GuardedBy
        final Queue<com.google.common.cache.h<K, V>> writeQueue;

        class a implements Runnable {
            final /* synthetic */ Object a;
            final /* synthetic */ int b;
            final /* synthetic */ k c;
            final /* synthetic */ com.google.common.util.concurrent.m d;
            final /* synthetic */ Segment f;

            a(Segment r1, Object r2, int r3, k r4, com.google.common.util.concurrent.m r5) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                this.f.getAndRecordStats(this.a, this.b, this.c, this.d);     // Catch: Throwable -> L4
                return;
            L4:
                th = move-exception;
                LocalCache.x.log(Level.WARNING, "Exception thrown during refresh", th);
                this.c.g(th);
            }
        }

        Segment(LocalCache<K, V> r2, int r3, long r4, com.google.common.cache.b r6) {
            this.readCount = new AtomicInteger();
            this.map = r2;
            this.maxSegmentWeight = r4;
            this.statsCounter = (com.google.common.cache.b) com.google.common.base.o.p(r6);
            initTable(newEntryArray(r3));
            ReferenceQueue<V> r5 = null;
            if (r2.Q() == false) goto L5;
            ReferenceQueue<K> r7 = new ReferenceQueue();
        L6:
            this.keyReferenceQueue = r7;
            if (r2.R() == false) goto L9;
            r5 = new ReferenceQueue();
        L9:
            this.valueReferenceQueue = r5;
            if (r2.P() == false) goto L12;
            Queue<com.google.common.cache.h<K, V>> r8 = new ConcurrentLinkedQueue();
        L13:
            this.recencyQueue = r8;
            if (r2.T() == false) goto L16;
            Queue<com.google.common.cache.h<K, V>> r9 = new c0();
        L17:
            this.writeQueue = r9;
            if (r2.P() == false) goto L20;
            Queue<com.google.common.cache.h<K, V>> r10 = new e();
        L21:
            this.accessQueue = r10;
            return;
        L20:
            r10 = LocalCache.j();
            goto L21
        L16:
            r9 = LocalCache.j();
            goto L17
        L12:
            r8 = LocalCache.j();
            goto L13
        L5:
            r7 = null;
            goto L6
        }

        void cleanUp() {
            runLockedCleanup(this.map.q.a());
            runUnlockedCleanup();
        }

        void clear() {
            if (this.count == 0) goto L30;
            lock();
            preWriteCleanup(this.map.q.a());     // Catch: Throwable -> L27
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r0 = this.table;     // Catch: Throwable -> L27
            int r2 = 0;
        L7:
            if (r2 >= r0.length()) goto L21;
            com.google.common.cache.h<K, V> r3 = r0.get(r2);     // Catch: Throwable -> L27
        L9:
            if (r3 == null) goto L20;
            if (r3.getValueReference().a() == false) goto L19;
            K r6 = r3.getKey();     // Catch: Throwable -> L27
            V r8 = r3.getValueReference().get();     // Catch: Throwable -> L27
            if (r6 == null) goto L17;
            if (r8 == null) goto L17;
            RemovalCause r4 = RemovalCause.EXPLICIT;     // Catch: Throwable -> L27
        L18:
            enqueueNotification(r6, r3.getHash(), r8, r3.getValueReference().Z0(), r4);     // Catch: Throwable -> L27
        L17:
            r4 = RemovalCause.COLLECTED;     // Catch: Throwable -> L27
        L19:
            r3 = r3.getNext();     // Catch: Throwable -> L27
            goto L9
        L20:
            r2 = r2 + 1;     // Catch: Throwable -> L27
            goto L7
        L21:
            int r5 = 0;
        L23:
            if (r5 >= r0.length()) goto L25;
            r0.set(r5, null);     // Catch: Throwable -> L27
            r5 = r5 + 1;     // Catch: Throwable -> L27
            goto L23
        L25:
            clearReferenceQueues();     // Catch: Throwable -> L27
            this.writeQueue.clear();     // Catch: Throwable -> L27
            this.accessQueue.clear();     // Catch: Throwable -> L27
            this.readCount.set(0);     // Catch: Throwable -> L27
            this.modCount++;     // Catch: Throwable -> L27
            this.count = 0;     // Catch: Throwable -> L27
            unlock();
            postWriteCleanup();
            return;
        L27:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        void clearKeyReferenceQueue() {
        L3:
            if (this.keyReferenceQueue.poll() != null) goto L3;
        }

        void clearReferenceQueues() {
            if (this.map.Q() == false) goto L6;
            clearKeyReferenceQueue();
        L6:
            if (this.map.R() == false) goto L9;
            clearValueReferenceQueue();
            return;
        }

        void clearValueReferenceQueue() {
        L3:
            if (this.valueReferenceQueue.poll() != null) goto L3;
        }

        boolean containsKey(Object r5, int r6) {
            boolean r1 = false;
            if (this.count == 0) goto L13;
            com.google.common.cache.h<K, V> r7 = getLiveEntry(r5, r6, this.map.q.a());     // Catch: Throwable -> L15
            if (r7 != null) goto L8;
            postReadCleanup();
            return false;
        L8:
            if (r7.getValueReference().get() == null) goto L11;
            r1 = true;
        L11:
            postReadCleanup();
            return r1;
        L13:
            postReadCleanup();
            return false;
        L15:
            th = move-exception;
            postReadCleanup();
            throw th;
        }

        @VisibleForTesting
        boolean containsValue(Object r10) {
        L20:
            th = move-exception;
            postReadCleanup();
            throw th;
        L3:
            if (this.count == 0) goto L18;
            long r2 = this.map.q.a();     // Catch: Throwable -> L20
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r0 = this.table;     // Catch: Throwable -> L20
            int r4 = r0.length();     // Catch: Throwable -> L20
            int r5 = 0;
        L5:
            if (r5 >= r4) goto L18;
            com.google.common.cache.h<K, V> r6 = r0.get(r5);     // Catch: Throwable -> L20
        L7:
            if (r6 == null) goto L17;
            V r7 = getLiveValue(r6, r2);     // Catch: Throwable -> L20
            if (r7 != null) goto L12;
        L15:
            r6 = r6.getNext();     // Catch: Throwable -> L20
            goto L7
        L12:
            if (this.map.g.equivalent(r10, r7) == false) goto L15;
            postReadCleanup();
            return true;
        L17:
            r5 = r5 + 1;
        L18:
            postReadCleanup();
            return false;
        }

        @GuardedBy
        com.google.common.cache.h<K, V> copyEntry(com.google.common.cache.h<K, V> r5, com.google.common.cache.h<K, V> r6) {
            if (r5.getKey() != null) goto L5;
            return null;
        L5:
            s<K, V> r0 = r5.getValueReference();
            V r2 = r0.get();
            if (r2 == null) goto L8;
        L10:
            com.google.common.cache.h<K, V> r7 = this.map.r.copyEntry(this, r5, r6);
            r7.setValueReference(r0.b1(this.valueReferenceQueue, r2, r7));
            return r7;
        L8:
            if (r0.a() == false) goto L10;
            return null;
        }

        @GuardedBy
        void drainKeyReferenceQueue() {
            int r0 = 0;
        L3:
            Reference<? extends K> r1 = this.keyReferenceQueue.poll();
            if (r1 == null) goto L7;
            LocalCache<K, V> r2 = this.map;
            r2.D((com.google.common.cache.h) r1);
            r0 = r0 + 1;
            if (r0 != 16) goto L3;
            return;
        }

        @GuardedBy
        void drainRecencyQueue() {
        L2:
            com.google.common.cache.h<K, V> r0 = this.recencyQueue.poll();
            if (r0 == null) goto L7;
            if (this.accessQueue.contains(r0) == false) goto L2;
            this.accessQueue.add(r0);
            goto L2
        }

        @GuardedBy
        void drainReferenceQueues() {
            if (this.map.Q() == false) goto L6;
            drainKeyReferenceQueue();
        L6:
            if (this.map.R() == false) goto L9;
            drainValueReferenceQueue();
            return;
        }

        @GuardedBy
        void drainValueReferenceQueue() {
            int r0 = 0;
        L3:
            Reference<? extends V> r1 = this.valueReferenceQueue.poll();
            if (r1 == null) goto L7;
            LocalCache<K, V> r2 = this.map;
            r2.E((s) r1);
            r0 = r0 + 1;
            if (r0 != 16) goto L3;
            return;
        }

        @GuardedBy
        void enqueueNotification(@CheckForNull K r5, int r6, @CheckForNull V r7, int r8, RemovalCause r9) {
            this.totalWeight -= (long) r8;
            if (r9.wasEvicted() == false) goto L6;
            this.statsCounter.b();
        L6:
            if (this.map.o == LocalCache.z) goto L9;
            this.map.o.offer(RemovalNotification.create(r5, r7, r9));
            return;
        }

        @GuardedBy
        void evictEntries(com.google.common.cache.h<K, V> r6) {
            if (this.map.k() == true) goto L5;
            return;
        L5:
            drainRecencyQueue();
            if (r6.getValueReference().Z0() <= this.maxSegmentWeight) goto L13;
            if (removeEntry(r6, r6.getHash(), RemovalCause.SIZE) == true) goto L13;
            throw new AssertionError();
        L13:
            if (this.totalWeight <= this.maxSegmentWeight) goto L19;
            com.google.common.cache.h<K, V> r7 = getNextEvictable();
            if (removeEntry(r7, r7.getHash(), RemovalCause.SIZE) == true) goto L13;
            throw new AssertionError();
        }

        @GuardedBy
        void expand() {
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r0 = this.table;
            int r1 = r0.length();
            if (r1 < 1073741824) goto L5;
            return;
        L5:
            int r2 = this.count;
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r3 = newEntryArray(r1 << 1);
            this.threshold = (r3.length() * 3) / 4;
            int r4 = r3.length() - 1;
            int r5 = 0;
        L6:
            if (r5 >= r1) goto L26;
            com.google.common.cache.h<K, V> r6 = r0.get(r5);
            if (r6 == null) goto L25;
            com.google.common.cache.h<K, V> r7 = r6.getNext();
            int r8 = r6.getHash() & r4;
            if (r7 != null) goto L12;
            r3.set(r8, r6);
            goto L25
        L12:
            com.google.common.cache.h<K, V> r9 = r6;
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
            com.google.common.cache.h<K, V> r12 = copyEntry(r6, r3.get(r11));
            if (r12 == null) goto L23;
            r3.set(r11, r12);
        L24:
            r6 = r6.getNext();
            goto L19
        L23:
            removeCollectedEntry(r6);
            r2 = r2 - 1;
        L25:
            r5 = r5 + 1;
            goto L6
        L26:
            this.table = r3;
            this.count = r2;
        }

        @GuardedBy
        void expireEntries(long r4) {
            drainRecencyQueue();
        L3:
            com.google.common.cache.h<K, V> r0 = this.writeQueue.peek();
            if (r0 == null) goto L12;
            if (this.map.v(r0, r4) == false) goto L12;
            if (removeEntry(r0, r0.getHash(), RemovalCause.EXPIRED) == true) goto L3;
            throw new AssertionError();
        L12:
            com.google.common.cache.h<K, V> r1 = this.accessQueue.peek();
            if (r1 == null) goto L21;
            if (this.map.v(r1, r4) == false) goto L31;
            if (removeEntry(r1, r1.getHash(), RemovalCause.EXPIRED) == true) goto L12;
            throw new AssertionError();
        L31:
            return;
        }

        @CheckForNull
        V get(Object r11, int r12) {
        L16:
            th = move-exception;
            postReadCleanup();
            throw th;
        L3:
            if (this.count == 0) goto L14;
            long r7 = this.map.q.a();     // Catch: Throwable -> L16
            com.google.common.cache.h<K, V> r3 = getLiveEntry(r11, r12, r7);     // Catch: Throwable -> L16
            if (r3 != null) goto L8;
            postReadCleanup();
            return null;
        L8:
            V r6 = r3.getValueReference().get();     // Catch: Throwable -> L16
            if (r6 == null) goto L13;
            recordRead(r3, r7);     // Catch: Throwable -> L16
            V r13 = scheduleRefresh(r3, r3.getKey(), r12, r6, r7, this.map.t);     // Catch: Throwable -> L16
            postReadCleanup();
            return r13;
        L13:
            tryDrainReferenceQueues();     // Catch: Throwable -> L16
        L14:
            postReadCleanup();
            return null;
        }

        V get(K r10, int r11, CacheLoader<? super K, V> r12) throws ExecutionException {
            com.google.common.base.o.p(r10);
            com.google.common.base.o.p(r12);
        L22:
            e = move-exception;
            Throwable r13 = e.getCause();     // Catch: Throwable -> L20
            if ((r13 instanceof Error) == true) goto L31;
            if ((r13 instanceof RuntimeException) == true) goto L28;
            throw e;     // Catch: Throwable -> L20
        L28:
            throw new UncheckedExecutionException(r13);     // Catch: Throwable -> L20
        L31:
            throw new ExecutionError((Error) r13);     // Catch: Throwable -> L20
        L4:
            if (this.count == 0) goto L17;
            com.google.common.cache.h<K, V> r2 = getEntry(r10, r11);     // Catch: Throwable -> L20 ExecutionException -> L22
            if (r2 == null) goto L17;
            long r6 = this.map.q.a();     // Catch: Throwable -> L20 ExecutionException -> L22
            V r5 = getLiveValue(r2, r6);     // Catch: Throwable -> L20 ExecutionException -> L22
            if (r5 == null) goto L12;
            recordRead(r2, r6);     // Catch: Throwable -> L20 ExecutionException -> L22
            this.statsCounter.a(1);     // Catch: Throwable -> L20 ExecutionException -> L22
            V r14 = scheduleRefresh(r2, r10, r11, r5, r6, r12);     // Catch: Throwable -> L20 ExecutionException -> L22
            postReadCleanup();
            return r14;
        L12:
            s<K, V> r0 = r2.getValueReference();     // Catch: Throwable -> L20 ExecutionException -> L22
            if (r0.W0() == false) goto L17;
            V r15 = waitForLoadingValue(r2, r10, r0);     // Catch: Throwable -> L20 ExecutionException -> L22
            postReadCleanup();
            return r15;
        L17:
            V r16 = lockedGetOrLoad(r10, r11, r12);     // Catch: Throwable -> L20 ExecutionException -> L22
            postReadCleanup();
            return r16;
        L20:
            th = move-exception;
            postReadCleanup();
            throw th;
        }

        V getAndRecordStats(K r5, int r6, k<K, V> r7, com.google.common.util.concurrent.m<V> r8) throws ExecutionException {
            V r9 = (V) com.google.common.util.concurrent.u.a(r8);
            if (r9 == null) goto L8;
            this.statsCounter.c(r7.b());     // Catch: Throwable -> L6
            storeLoadedValue(r5, r6, r7, r9);     // Catch: Throwable -> L6
            return r9;
        L8:
            String r1 = String.valueOf(r5);     // Catch: Throwable -> L6
            StringBuilder r3 = new StringBuilder(r1.length() + 35);     // Catch: Throwable -> L6
            r3.append("CacheLoader returned null for key ");     // Catch: Throwable -> L6
            r3.append(r1);     // Catch: Throwable -> L6
            r3.append(".");     // Catch: Throwable -> L6
            throw new CacheLoader.InvalidCacheLoadException(r3.toString());     // Catch: Throwable -> L6
        L6:
            th = th;
        L12:
            if (r9 != null) goto L14;
            this.statsCounter.e(r7.b());
            removeLoadingValue(r5, r6, r7);
        L14:
            throw th;
        L10:
            th = th;
            r9 = null;
            goto L12
        }

        @CheckForNull
        com.google.common.cache.h<K, V> getEntry(Object r4, int r5) {
            com.google.common.cache.h<K, V> r0 = getFirst(r5);
        L3:
            if (r0 == null) goto L14;
            if (r0.getHash() != r5) goto L13;
            K r1 = r0.getKey();
            if (r1 != null) goto L11;
            tryDrainReferenceQueues();
            goto L13
        L11:
            if (this.map.f.equivalent(r4, r1) == false) goto L13;
            return r0;
        L13:
            r0 = r0.getNext();
            goto L3
        L14:
            return null;
        }

        com.google.common.cache.h<K, V> getFirst(int r3) {
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r0 = this.table;
            return r0.get(r3 & (r0.length() - 1));
        }

        @CheckForNull
        com.google.common.cache.h<K, V> getLiveEntry(Object r2, int r3, long r4) {
            com.google.common.cache.h<K, V> r5 = getEntry(r2, r3);
            if (r5 != null) goto L6;
            return null;
        L6:
            if (this.map.v(r5, r4) == false) goto L9;
            tryExpireEntries(r4);
            return null;
        L9:
            return r5;
        }

        V getLiveValue(com.google.common.cache.h<K, V> r4, long r5) {
            if (r4.getKey() != null) goto L6;
            tryDrainReferenceQueues();
            return null;
        L6:
            V r0 = r4.getValueReference().get();
            if (r0 != null) goto L11;
            tryDrainReferenceQueues();
            return null;
        L11:
            if (this.map.v(r4, r5) == false) goto L14;
            tryExpireEntries(r5);
            return null;
        L14:
            return r0;
        }

        @GuardedBy
        com.google.common.cache.h<K, V> getNextEvictable() {
            Iterator<com.google.common.cache.h<K, V>> r0 = this.accessQueue.iterator();
        L4:
            if (r0.hasNext() == false) goto L9;
            com.google.common.cache.h<K, V> r1 = r0.next();
            if (r1.getValueReference().Z0() <= 0) goto L4;
            return r1;
        L9:
            throw new AssertionError();
        }

        void initTable(AtomicReferenceArray<com.google.common.cache.h<K, V>> r7) {
            this.threshold = (r7.length() * 3) / 4;
            if (this.map.i() == true) goto L7;
            int r0 = this.threshold;
            if (r0 != this.maxSegmentWeight) goto L7;
            this.threshold = r0 + 1;
        L7:
            this.table = r7;
        }

        @CheckForNull
        k<K, V> insertLoadingValueReference(K r9, int r10, boolean r11) {
            lock();
            long r0 = this.map.q.a();     // Catch: Throwable -> L25
            preWriteCleanup(r0);     // Catch: Throwable -> L25
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r2 = this.table;     // Catch: Throwable -> L25
            int r3 = (r2.length() - 1) & r10;     // Catch: Throwable -> L25
            com.google.common.cache.h<K, V> r4 = (com.google.common.cache.h) r2.get(r3);     // Catch: Throwable -> L25
            com.google.common.cache.h r5 = r4;
        L4:
            if (r5 == null) goto L22;
            Object r6 = r5.getKey();     // Catch: Throwable -> L25
            if (r5.getHash() != r10) goto L21;
            if (r6 == null) goto L21;
            if (this.map.f.equivalent(r9, r6) == false) goto L21;
            s<K, V> r12 = r5.getValueReference();     // Catch: Throwable -> L25
            if (r12.W0() == true) goto L19;
            if (r11 == true) goto L14;
        L16:
            this.modCount++;     // Catch: Throwable -> L25
            k<K, V> r13 = new k(r12);     // Catch: Throwable -> L25
            r5.setValueReference(r13);     // Catch: Throwable -> L25
            unlock();
            postWriteCleanup();
            return r13;
        L14:
            if ((r0 - r5.getWriteTime()) >= this.map.n) goto L16;
        L19:
            unlock();
            postWriteCleanup();
            return null;
        L21:
            r5 = r5.getNext();     // Catch: Throwable -> L25
            goto L4
        L22:
            this.modCount++;     // Catch: Throwable -> L25
            k<K, V> r14 = new k();     // Catch: Throwable -> L25
            com.google.common.cache.h<K, V> r15 = newEntry(r9, r10, r4);     // Catch: Throwable -> L25
            r15.setValueReference(r14);     // Catch: Throwable -> L25
            r2.set(r3, r15);     // Catch: Throwable -> L25
            unlock();
            postWriteCleanup();
            return r14;
        L25:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        com.google.common.util.concurrent.m<V> loadAsync(K r8, int r9, k<K, V> r10, CacheLoader<? super K, V> r11) {
            com.google.common.util.concurrent.m<V> r12 = r10.e(r8, r11);
            r12.addListener(new a(this, r8, r9, r10, r12), com.google.common.util.concurrent.o.a());
            return r12;
        }

        V loadSync(K r1, int r2, k<K, V> r3, CacheLoader<? super K, V> r4) throws ExecutionException {
            return getAndRecordStats(r1, r2, r3, r3.e(r1, r4));
        }

        V lockedGetOrLoad(K r18, int r19, CacheLoader<? super K, V> r20) throws ExecutionException {
            lock();
            long r1 = this.map.q.a();     // Catch: Throwable -> L49
            preWriteCleanup(r1);     // Catch: Throwable -> L49
            int r10 = this.count - 1;     // Catch: Throwable -> L49
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r11 = this.table;     // Catch: Throwable -> L49
            int r12 = r19 & (r11.length() - 1);     // Catch: Throwable -> L49
            com.google.common.cache.h<K, V> r13 = r11.get(r12);     // Catch: Throwable -> L49
            com.google.common.cache.h<K, V> r14 = r13;
        L4:
            k<K, V> r15 = null;
            if (r14 == null) goto L26;
            K r3 = r14.getKey();     // Catch: Throwable -> L49
            if (r14.getHash() != r19) goto L25;
            if (r3 == null) goto L25;
            if (this.map.f.equivalent(r18, r3) == false) goto L25;
            s<K, V> r16 = r14.getValueReference();     // Catch: Throwable -> L49
            if (r16.W0() == false) goto L14;
            boolean r2 = false;
            s<K, V> r4 = r16;
        L28:
            if (r2 == false) goto L33;
            r15 = new k();     // Catch: Throwable -> L49
            if (r14 != null) goto L32;
            r14 = newEntry(r18, r19, r13);     // Catch: Throwable -> L49
            r14.setValueReference(r15);     // Catch: Throwable -> L49
            r11.set(r12, r14);     // Catch: Throwable -> L49
            goto L33
        L32:
            r14.setValueReference(r15);     // Catch: Throwable -> L49
        L33:
            unlock();
            postWriteCleanup();
            if (r2 == false) goto L48;
            monitor-enter(r14);     // Catch: Throwable -> L44
            V r0 = loadSync(r18, r19, r15, r20);     // Catch: Throwable -> L41
            monitor-exit(r14);     // Catch: Throwable -> L41
            this.statsCounter.d(1);
            return r0;
        L41:
            th = move-exception;
            throw th;     // Catch: Throwable -> L44
        L44:
            th = move-exception;
            this.statsCounter.d(1);
            throw th;
        L48:
            return waitForLoadingValue(r14, r18, r4);
        L14:
            V r5 = r16.get();     // Catch: Throwable -> L49
            if (r5 != null) goto L19;
            int r6 = r16.Z0();     // Catch: Throwable -> L49
            RemovalCause r7 = RemovalCause.COLLECTED;     // Catch: Throwable -> L49
        L17:
            enqueueNotification(r3, r19, r5, r6, r7);     // Catch: Throwable -> L49
            this.writeQueue.remove(r14);     // Catch: Throwable -> L49
            this.accessQueue.remove(r14);     // Catch: Throwable -> L49
            this.count = r10;     // Catch: Throwable -> L49
            r4 = r16;
        L27:
            r2 = true;
            goto L28
        L19:
            if (this.map.v(r14, r1) == false) goto L22;
            r6 = r16.Z0();     // Catch: Throwable -> L49
            r7 = RemovalCause.EXPIRED;     // Catch: Throwable -> L49
            goto L17
        L22:
            recordLockedRead(r14, r1);     // Catch: Throwable -> L49
            this.statsCounter.a(1);     // Catch: Throwable -> L49
            unlock();
            postWriteCleanup();
            return r5;
        L25:
            r14 = r14.getNext();     // Catch: Throwable -> L49
            goto L4
        L26:
            r4 = null;
        L49:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @GuardedBy
        com.google.common.cache.h<K, V> newEntry(K r2, int r3, @CheckForNull com.google.common.cache.h<K, V> r4) {
            return this.map.r.newEntry(this, com.google.common.base.o.p(r2), r3, r4);
        }

        AtomicReferenceArray<com.google.common.cache.h<K, V>> newEntryArray(int r2) {
            return new AtomicReferenceArray(r2);
        }

        void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) != 0) goto L6;
            cleanUp();
            return;
        }

        void postWriteCleanup() {
            runUnlockedCleanup();
        }

        @GuardedBy
        void preWriteCleanup(long r1) {
            runLockedCleanup(r1);
        }

        @CheckForNull
        V put(K r15, int r16, V r17, boolean r18) {
            lock();
            long r8 = this.map.q.a();     // Catch: Throwable -> L32
            preWriteCleanup(r8);     // Catch: Throwable -> L32
            if ((this.count + 1) <= this.threshold) goto L6;
            expand();     // Catch: Throwable -> L32
        L6:
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r10 = this.table;     // Catch: Throwable -> L32
            int r11 = r16 & (r10.length() - 1);     // Catch: Throwable -> L32
            com.google.common.cache.h<K, V> r1 = r10.get(r11);     // Catch: Throwable -> L32
            com.google.common.cache.h<K, V> r12 = r1;
        L8:
            if (r12 == null) goto L30;
            K r2 = r12.getKey();     // Catch: Throwable -> L32
            if (r12.getHash() != r16) goto L29;
            if (r2 == null) goto L29;
            if (this.map.f.equivalent(r15, r2) == false) goto L29;
            s<K, V> r3 = r12.getValueReference();     // Catch: Throwable -> L32
            V r13 = r3.get();     // Catch: Throwable -> L32
            if (r13 != null) goto L24;
            this.modCount++;     // Catch: Throwable -> L32
            if (r3.a() == false) goto L19;
            enqueueNotification(r15, r16, r13, r3.Z0(), RemovalCause.COLLECTED);     // Catch: Throwable -> L32
            setValue(r12, r15, r17, r8);     // Catch: Throwable -> L32
            int r0 = this.count;     // Catch: Throwable -> L32
        L20:
            this.count = r0;     // Catch: Throwable -> L32
        L21:
            evictEntries(r12);     // Catch: Throwable -> L32
            unlock();
            postWriteCleanup();
            return null;
        L19:
            setValue(r12, r15, r17, r8);     // Catch: Throwable -> L32
            r0 = this.count + 1;     // Catch: Throwable -> L32
            goto L20
        L24:
            if (r18 == false) goto L28;
            recordLockedRead(r12, r8);     // Catch: Throwable -> L32
        L26:
            unlock();
            postWriteCleanup();
            return r13;
        L28:
            this.modCount++;     // Catch: Throwable -> L32
            enqueueNotification(r15, r16, r13, r3.Z0(), RemovalCause.REPLACED);     // Catch: Throwable -> L32
            setValue(r12, r15, r17, r8);     // Catch: Throwable -> L32
            evictEntries(r12);     // Catch: Throwable -> L32
        L29:
            r12 = r12.getNext();     // Catch: Throwable -> L32
            goto L8
        L30:
            this.modCount++;     // Catch: Throwable -> L32
            r12 = newEntry(r15, r16, r1);     // Catch: Throwable -> L32
            setValue(r12, r15, r17, r8);     // Catch: Throwable -> L32
            r10.set(r11, r12);     // Catch: Throwable -> L32
            this.count++;     // Catch: Throwable -> L32
        L32:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        boolean reclaimKey(com.google.common.cache.h<K, V> r13, int r14) {
            lock();
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r0 = this.table;     // Catch: Throwable -> L13
            int r1 = (r0.length() - 1) & r14;     // Catch: Throwable -> L13
            com.google.common.cache.h<K, V> r5 = r0.get(r1);     // Catch: Throwable -> L13
            com.google.common.cache.h<K, V> r6 = r5;
        L4:
            if (r6 == null) goto L11;
            if (r6 == r13) goto L6;
            r6 = r6.getNext();     // Catch: Throwable -> L13
            goto L4
        L6:
            this.modCount++;     // Catch: Throwable -> L13
            com.google.common.cache.h<K, V> r15 = removeValueFromChain(r5, r6, r6.getKey(), r14, r6.getValueReference().get(), r6.getValueReference(), RemovalCause.COLLECTED);     // Catch: Throwable -> L13
            int r16 = this.count - 1;     // Catch: Throwable -> L13
            r0.set(r1, r15);     // Catch: Throwable -> L13
            this.count = r16;     // Catch: Throwable -> L13
            unlock();
            postWriteCleanup();
            return true;
        L11:
            unlock();
            postWriteCleanup();
            return false;
        L13:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        boolean reclaimValue(K r13, int r14, s<K, V> r15) {
            lock();
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r0 = this.table;     // Catch: Throwable -> L28
            int r1 = (r0.length() - 1) & r14;     // Catch: Throwable -> L28
            com.google.common.cache.h<K, V> r5 = r0.get(r1);     // Catch: Throwable -> L28
            com.google.common.cache.h<K, V> r6 = r5;
        L5:
            if (r6 == null) goto L24;
            K r7 = r6.getKey();     // Catch: Throwable -> L28
            if (r6.getHash() != r14) goto L22;
            if (r7 == null) goto L22;
            if (this.map.f.equivalent(r13, r7) == false) goto L22;
            if (r6.getValueReference() != r15) goto L18;
            this.modCount++;     // Catch: Throwable -> L28
            com.google.common.cache.h<K, V> r16 = removeValueFromChain(r5, r6, r7, r14, r15.get(), r15, RemovalCause.COLLECTED);     // Catch: Throwable -> L28
            int r17 = this.count - 1;     // Catch: Throwable -> L28
            r0.set(r1, r16);     // Catch: Throwable -> L28
            this.count = r17;     // Catch: Throwable -> L28
            unlock();
            if (isHeldByCurrentThread() == true) goto L17;
            postWriteCleanup();
        L17:
            return true;
        L18:
            unlock();
            if (isHeldByCurrentThread() == true) goto L21;
            postWriteCleanup();
        L21:
            return false;
        L22:
            r6 = r6.getNext();     // Catch: Throwable -> L28
            goto L5
        L24:
            unlock();
            if (isHeldByCurrentThread() == true) goto L27;
            postWriteCleanup();
        L27:
            return false;
        L28:
            th = move-exception;
            unlock();
            if (isHeldByCurrentThread() == true) goto L32;
            postWriteCleanup();
        L32:
            throw th;
        }

        @GuardedBy
        void recordLockedRead(com.google.common.cache.h<K, V> r2, long r3) {
            if (this.map.F() == false) goto L5;
            r2.setAccessTime(r3);
        L5:
            this.accessQueue.add(r2);
        }

        void recordRead(com.google.common.cache.h<K, V> r2, long r3) {
            if (this.map.F() == false) goto L5;
            r2.setAccessTime(r3);
        L5:
            this.recencyQueue.add(r2);
        }

        @GuardedBy
        void recordWrite(com.google.common.cache.h<K, V> r5, int r6, long r7) {
            drainRecencyQueue();
            this.totalWeight += (long) r6;
            if (this.map.F() == false) goto L6;
            r5.setAccessTime(r7);
        L6:
            if (this.map.H() == false) goto L8;
            r5.setWriteTime(r7);
        L8:
            this.accessQueue.add(r5);
            this.writeQueue.add(r5);
        }

        @CheckForNull
        V refresh(K r2, int r3, CacheLoader<? super K, V> r4, boolean r5) {
            k<K, V> r6 = insertLoadingValueReference(r2, r3, r5);
            if (r6 != null) goto L5;
            return null;
        L5:
            com.google.common.util.concurrent.m<V> r7 = loadAsync(r2, r3, r6, r4);
            if (r7.isDone() == true) goto L11;
        L9:
            return null;
        L11:
            return (V) com.google.common.util.concurrent.u.a(r7);
        }

        @CheckForNull
        V remove(Object r12, int r13) {
            lock();
            preWriteCleanup(this.map.q.a());     // Catch: Throwable -> L25
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r0 = this.table;     // Catch: Throwable -> L25
            int r1 = (r0.length() - 1) & r13;     // Catch: Throwable -> L25
            com.google.common.cache.h<K, V> r4 = r0.get(r1);     // Catch: Throwable -> L25
            com.google.common.cache.h<K, V> r5 = r4;
        L5:
            if (r5 == null) goto L21;
            K r6 = r5.getKey();     // Catch: Throwable -> L25
            if (r5.getHash() != r13) goto L23;
            if (r6 == null) goto L23;
            if (this.map.f.equivalent(r12, r6) == false) goto L23;
            s<K, V> r9 = r5.getValueReference();     // Catch: Throwable -> L25
            V r14 = r9.get();     // Catch: Throwable -> L25
            if (r14 == null) goto L16;
            RemovalCause r2 = RemovalCause.EXPLICIT;     // Catch: Throwable -> L25
        L14:
            RemovalCause r10 = r2;
            this.modCount++;     // Catch: Throwable -> L25
            com.google.common.cache.h<K, V> r15 = removeValueFromChain(r4, r5, r6, r13, r14, r9, r10);     // Catch: Throwable -> L25
            int r3 = this.count - 1;     // Catch: Throwable -> L25
            r0.set(r1, r15);     // Catch: Throwable -> L25
            this.count = r3;     // Catch: Throwable -> L25
            unlock();
            postWriteCleanup();
            return r14;
        L16:
            if (r9.a() == false) goto L21;
            r2 = RemovalCause.COLLECTED;     // Catch: Throwable -> L25
        L23:
            r5 = r5.getNext();     // Catch: Throwable -> L25
        L21:
            unlock();
            postWriteCleanup();
            return null;
        L25:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        boolean remove(Object r13, int r14, Object r15) {
            lock();
            preWriteCleanup(this.map.q.a());     // Catch: Throwable -> L28
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r0 = this.table;     // Catch: Throwable -> L28
            boolean r2 = true;
            int r1 = (r0.length() - 1) & r14;     // Catch: Throwable -> L28
            com.google.common.cache.h<K, V> r5 = r0.get(r1);     // Catch: Throwable -> L28
            com.google.common.cache.h<K, V> r6 = r5;
        L5:
            if (r6 == null) goto L24;
            K r7 = r6.getKey();     // Catch: Throwable -> L28
            if (r6.getHash() != r14) goto L26;
            if (r7 == null) goto L26;
            if (this.map.f.equivalent(r13, r7) == false) goto L26;
            s<K, V> r10 = r6.getValueReference();     // Catch: Throwable -> L28
            V r9 = r10.get();     // Catch: Throwable -> L28
            if (this.map.g.equivalent(r15, r9) == false) goto L14;
            RemovalCause r16 = RemovalCause.EXPLICIT;     // Catch: Throwable -> L28
        L18:
            this.modCount++;     // Catch: Throwable -> L28
            com.google.common.cache.h<K, V> r17 = removeValueFromChain(r5, r6, r7, r14, r9, r10, r16);     // Catch: Throwable -> L28
            int r18 = this.count - 1;     // Catch: Throwable -> L28
            r0.set(r1, r17);     // Catch: Throwable -> L28
            this.count = r18;     // Catch: Throwable -> L28
            if (r16 == RemovalCause.EXPLICIT) goto L22;
            r2 = false;
        L22:
            unlock();
            postWriteCleanup();
            return r2;
        L14:
            if (r9 != null) goto L24;
            if (r10.a() == false) goto L24;
            r16 = RemovalCause.COLLECTED;     // Catch: Throwable -> L28
        L26:
            r6 = r6.getNext();     // Catch: Throwable -> L28
        L24:
            unlock();
            postWriteCleanup();
            return false;
        L28:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        @GuardedBy
        void removeCollectedEntry(com.google.common.cache.h<K, V> r7) {
            enqueueNotification(r7.getKey(), r7.getHash(), r7.getValueReference().get(), r7.getValueReference().Z0(), RemovalCause.COLLECTED);
            this.writeQueue.remove(r7);
            this.accessQueue.remove(r7);
        }

        @VisibleForTesting
        @GuardedBy
        boolean removeEntry(com.google.common.cache.h<K, V> r13, int r14, RemovalCause r15) {
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r0 = this.table;
            int r1 = (r0.length() - 1) & r14;
            com.google.common.cache.h<K, V> r5 = r0.get(r1);
            com.google.common.cache.h<K, V> r6 = r5;
        L3:
            if (r6 == null) goto L8;
            if (r6 == r13) goto L5;
            r6 = r6.getNext();
            goto L3
        L5:
            this.modCount++;
            com.google.common.cache.h<K, V> r16 = removeValueFromChain(r5, r6, r6.getKey(), r14, r6.getValueReference().get(), r6.getValueReference(), r15);
            int r17 = this.count - 1;
            r0.set(r1, r16);
            this.count = r17;
            return true;
        L8:
            return false;
        }

        @CheckForNull
        @GuardedBy
        com.google.common.cache.h<K, V> removeEntryFromChain(com.google.common.cache.h<K, V> r4, com.google.common.cache.h<K, V> r5) {
            int r0 = this.count;
            com.google.common.cache.h<K, V> r1 = r5.getNext();
        L3:
            if (r4 == r5) goto L9;
            com.google.common.cache.h<K, V> r2 = copyEntry(r4, r1);
            if (r2 == null) goto L7;
            r1 = r2;
        L8:
            r4 = r4.getNext();
            goto L3
        L7:
            removeCollectedEntry(r4);
            r0 = r0 - 1;
            goto L8
        L9:
            this.count = r0;
            return r1;
        }

        boolean removeLoadingValue(K r9, int r10, k<K, V> r11) {
            lock();
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r0 = this.table;     // Catch: Throwable -> L23
            int r1 = (r0.length() - 1) & r10;     // Catch: Throwable -> L23
            com.google.common.cache.h<K, V> r3 = r0.get(r1);     // Catch: Throwable -> L23
            com.google.common.cache.h<K, V> r4 = r3;
        L5:
            if (r4 == null) goto L19;
            K r6 = r4.getKey();     // Catch: Throwable -> L23
            if (r4.getHash() != r10) goto L21;
            if (r6 == null) goto L21;
            if (this.map.f.equivalent(r9, r6) == false) goto L21;
            if (r4.getValueReference() != r11) goto L19;
            if (r11.a() == false) goto L16;
            r4.setValueReference(r11.d());     // Catch: Throwable -> L23
        L17:
            unlock();
            postWriteCleanup();
            return true;
        L16:
            r0.set(r1, removeEntryFromChain(r3, r4));     // Catch: Throwable -> L23
        L21:
            r4 = r4.getNext();     // Catch: Throwable -> L23
        L19:
            unlock();
            postWriteCleanup();
            return false;
        L23:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        @CheckForNull
        @GuardedBy
        com.google.common.cache.h<K, V> removeValueFromChain(com.google.common.cache.h<K, V> r7, com.google.common.cache.h<K, V> r8, @CheckForNull K r9, int r10, V r11, s<K, V> r12, RemovalCause r13) {
            enqueueNotification(r9, r10, r11, r12.Z0(), r13);
            this.writeQueue.remove(r8);
            this.accessQueue.remove(r8);
            if (r12.W0() == false) goto L7;
            r12.Y0(null);
            return r7;
        L7:
            return removeEntryFromChain(r7, r8);
        }

        @CheckForNull
        V replace(K r18, int r19, V r20) {
            lock();
            long r7 = this.map.q.a();     // Catch: Throwable -> L24
            preWriteCleanup(r7);     // Catch: Throwable -> L24
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r10 = this.table;     // Catch: Throwable -> L24
            int r11 = r19 & (r10.length() - 1);     // Catch: Throwable -> L24
            com.google.common.cache.h<K, V> r2 = r10.get(r11);     // Catch: Throwable -> L24
            com.google.common.cache.h<K, V> r12 = r2;
        L5:
            if (r12 == null) goto L16;
            K r4 = r12.getKey();     // Catch: Throwable -> L24
            if (r12.getHash() != r19) goto L22;
            if (r4 == null) goto L22;
            if (this.map.f.equivalent(r18, r4) == false) goto L22;
            s<K, V> r15 = r12.getValueReference();     // Catch: Throwable -> L24
            V r16 = r15.get();     // Catch: Throwable -> L24
            if (r16 == null) goto L14;
            this.modCount++;     // Catch: Throwable -> L24
            enqueueNotification(r18, r19, r16, r15.Z0(), RemovalCause.REPLACED);     // Catch: Throwable -> L24
            setValue(r12, r18, r20, r7);     // Catch: Throwable -> L24
            evictEntries(r12);     // Catch: Throwable -> L24
            unlock();
            postWriteCleanup();
            return r16;
        L14:
            if (r15.a() == false) goto L16;
            this.modCount++;     // Catch: Throwable -> L24
            com.google.common.cache.h<K, V> r0 = removeValueFromChain(r2, r12, r4, r19, r16, r15, RemovalCause.COLLECTED);     // Catch: Throwable -> L24
            int r1 = this.count - 1;     // Catch: Throwable -> L24
            r10.set(r11, r0);     // Catch: Throwable -> L24
            this.count = r1;     // Catch: Throwable -> L24
        L22:
            r12 = r12.getNext();     // Catch: Throwable -> L24
        L16:
            unlock();
            postWriteCleanup();
            return null;
        L24:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        boolean replace(K r18, int r19, V r20, V r21) {
            lock();
            long r7 = this.map.q.a();     // Catch: Throwable -> L27
            preWriteCleanup(r7);     // Catch: Throwable -> L27
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r10 = this.table;     // Catch: Throwable -> L27
            int r12 = r19 & (r10.length() - 1);     // Catch: Throwable -> L27
            com.google.common.cache.h<K, V> r2 = r10.get(r12);     // Catch: Throwable -> L27
            com.google.common.cache.h<K, V> r13 = r2;
        L5:
            if (r13 == null) goto L16;
            K r4 = r13.getKey();     // Catch: Throwable -> L27
            if (r13.getHash() != r19) goto L25;
            if (r4 == null) goto L25;
            if (this.map.f.equivalent(r18, r4) == false) goto L25;
            s<K, V> r16 = r13.getValueReference();     // Catch: Throwable -> L27
            V r6 = r16.get();     // Catch: Throwable -> L27
            if (r6 != null) goto L19;
            if (r16.a() == false) goto L16;
            this.modCount++;     // Catch: Throwable -> L27
            com.google.common.cache.h<K, V> r0 = removeValueFromChain(r2, r13, r4, r19, r6, r16, RemovalCause.COLLECTED);     // Catch: Throwable -> L27
            int r1 = this.count - 1;     // Catch: Throwable -> L27
            r10.set(r12, r0);     // Catch: Throwable -> L27
            this.count = r1;     // Catch: Throwable -> L27
            goto L16
        L19:
            if (this.map.g.equivalent(r20, r6) == false) goto L23;
            this.modCount++;     // Catch: Throwable -> L27
            enqueueNotification(r18, r19, r6, r16.Z0(), RemovalCause.REPLACED);     // Catch: Throwable -> L27
            setValue(r13, r18, r21, r7);     // Catch: Throwable -> L27
            evictEntries(r13);     // Catch: Throwable -> L27
            unlock();
            postWriteCleanup();
            return true;
        L23:
            recordLockedRead(r13, r7);     // Catch: Throwable -> L27
        L25:
            r13 = r13.getNext();     // Catch: Throwable -> L27
        L16:
            unlock();
            postWriteCleanup();
            return false;
        L27:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        void runLockedCleanup(long r2) {
            if (tryLock() == true) goto L10;
            return;
        L10:
            drainReferenceQueues();     // Catch: Throwable -> L6
            expireEntries(r2);     // Catch: Throwable -> L6
            this.readCount.set(0);     // Catch: Throwable -> L6
            unlock();
            return;
        L6:
            th = move-exception;
            unlock();
            throw th;
        }

        void runUnlockedCleanup() {
            if (isHeldByCurrentThread() == true) goto L6;
            this.map.C();
            return;
        }

        V scheduleRefresh(com.google.common.cache.h<K, V> r4, K r5, int r6, V r7, long r8, CacheLoader<? super K, V> r10) {
            if (this.map.J() == true) goto L5;
        L11:
            return r7;
        L5:
            if ((r8 - r4.getWriteTime()) <= this.map.n) goto L11;
            if (r4.getValueReference().W0() == true) goto L11;
            V r9 = refresh(r5, r6, r10, true);
            if (r9 == null) goto L11;
            return r9;
        }

        @GuardedBy
        void setValue(com.google.common.cache.h<K, V> r4, K r5, V r6, long r7) {
            s<K, V> r0 = r4.getValueReference();
            int r8 = this.map.k.weigh(r5, r6);
            if (r8 < 0) goto L5;
            boolean r1 = true;
        L6:
            com.google.common.base.o.w(r1, "Weights must be non-negative");
            r4.setValueReference(this.map.i.referenceValue(this, r4, r6, r8));
            recordWrite(r4, r8, r7);
            r0.Y0(r6);
            return;
        L5:
            r1 = false;
            goto L6
        }

        boolean storeLoadedValue(K r16, int r17, k<K, V> r18, V r19) {
            lock();
            long r8 = this.map.q.a();     // Catch: Throwable -> L36
            preWriteCleanup(r8);     // Catch: Throwable -> L36
            int r1 = this.count + 1;     // Catch: Throwable -> L36
            if (r1 <= this.threshold) goto L6;
            expand();     // Catch: Throwable -> L36
            r1 = this.count + 1;     // Catch: Throwable -> L36
        L6:
            int r11 = r1;
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r12 = this.table;     // Catch: Throwable -> L36
            int r13 = r17 & (r12.length() - 1);     // Catch: Throwable -> L36
            com.google.common.cache.h<K, V> r2 = r12.get(r13);     // Catch: Throwable -> L36
            com.google.common.cache.h<K, V> r14 = r2;
        L7:
            if (r14 == null) goto L34;
            K r3 = r14.getKey();     // Catch: Throwable -> L36
            if (r14.getHash() != r17) goto L33;
            if (r3 == null) goto L33;
            if (this.map.f.equivalent(r16, r3) == false) goto L33;
            s<K, V> r4 = r14.getValueReference();     // Catch: Throwable -> L36
            V r5 = r4.get();     // Catch: Throwable -> L36
            if (r18 == r4) goto L22;
            if (r5 == null) goto L17;
        L19:
            enqueueNotification(r16, r17, r19, 0, RemovalCause.REPLACED);     // Catch: Throwable -> L36
            unlock();
            postWriteCleanup();
            return false;
        L17:
            if (r4 == LocalCache.y) goto L19;
        L22:
            this.modCount++;     // Catch: Throwable -> L36
            if (r18.a() == false) goto L28;
            if (r5 != null) goto L26;
            RemovalCause r6 = RemovalCause.COLLECTED;     // Catch: Throwable -> L36
        L27:
            enqueueNotification(r16, r17, r5, r18.Z0(), r6);     // Catch: Throwable -> L36
            r11 = r11 - 1;     // Catch: Throwable -> L36
            goto L28
        L26:
            r6 = RemovalCause.REPLACED;     // Catch: Throwable -> L36
        L28:
            setValue(r14, r16, r19, r8);     // Catch: Throwable -> L36
            this.count = r11;     // Catch: Throwable -> L36
        L29:
            evictEntries(r14);     // Catch: Throwable -> L36
            unlock();
            postWriteCleanup();
            return true;
        L33:
            r14 = r14.getNext();     // Catch: Throwable -> L36
            goto L7
        L34:
            this.modCount++;     // Catch: Throwable -> L36
            r14 = newEntry(r16, r17, r2);     // Catch: Throwable -> L36
            setValue(r14, r16, r19, r8);     // Catch: Throwable -> L36
            r12.set(r13, r14);     // Catch: Throwable -> L36
            this.count = r11;     // Catch: Throwable -> L36
        L36:
            th = move-exception;
            unlock();
            postWriteCleanup();
            throw th;
        }

        void tryDrainReferenceQueues() {
            if (tryLock() == true) goto L10;
            return;
        L10:
            drainReferenceQueues();     // Catch: Throwable -> L6
            unlock();
            return;
        L6:
            th = move-exception;
            unlock();
            throw th;
        }

        void tryExpireEntries(long r2) {
            if (tryLock() == true) goto L10;
            return;
        L10:
            expireEntries(r2);     // Catch: Throwable -> L6
            unlock();
            return;
        L6:
            th = move-exception;
            unlock();
            throw th;
        }

        V waitForLoadingValue(com.google.common.cache.h<K, V> r5, K r6, s<K, V> r7) throws ExecutionException {
            if (r7.W0() == false) goto L16;
            com.google.common.base.o.z(!Thread.holdsLock(r5), "Recursive load of: %s", r6);
            V r8 = r7.a1();     // Catch: Throwable -> L12
            if (r8 == null) goto L10;
            recordRead(r5, this.map.q.a());     // Catch: Throwable -> L12
            this.statsCounter.d(1);
            return r8;
        L10:
            String r9 = String.valueOf(r6);     // Catch: Throwable -> L12
            StringBuilder r0 = new StringBuilder(r9.length() + 35);     // Catch: Throwable -> L12
            r0.append("CacheLoader returned null for key ");     // Catch: Throwable -> L12
            r0.append(r9);     // Catch: Throwable -> L12
            r0.append(".");     // Catch: Throwable -> L12
            throw new CacheLoader.InvalidCacheLoadException(r0.toString());     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            this.statsCounter.d(1);
            throw th;
        L16:
            throw new AssertionError();
        }
    }

    static abstract enum Strength extends Enum<Strength> {
        private static final /* synthetic */ Strength[] $VALUES = null;
        public static final Strength SOFT = null;
        public static final Strength STRONG = null;
        public static final Strength WEAK = null;

        private static /* synthetic */ Strength[] $values() {
            return new Strength[]{STRONG, SOFT, WEAK};
        }

        static {
            final String r1 = "STRONG";
            final int r2 = 0;
            STRONG = new AnonymousClass1(r1, r2);
            final String r3 = "SOFT";
            final int r4 = 1;
            SOFT = new AnonymousClass2(r3, r4);
            final String r5 = "WEAK";
            final int r6 = 2;
            WEAK = new AnonymousClass3(r5, r6);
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

        abstract <K, V> s<K, V> referenceValue(Segment<K, V> r1, com.google.common.cache.h<K, V> r2, V r3, int r4);
    }

    class a implements s<Object, Object> {
        a() {
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean W0() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.h<Object, Object> X0() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void Y0(Object r1) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public int Z0() {
            return 0;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean a() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object a1() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<Object, Object> b1(ReferenceQueue<Object> r1, @CheckForNull Object r2, com.google.common.cache.h<Object, Object> r3) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.s
        public Object get() {
            return null;
        }
    }

    static final class a0<K, V> extends p<K, V> {
        final int b;

        a0(V r1, int r2) {
            super(r1);
            this.b = r2;
        }

        @Override // com.google.common.cache.LocalCache.p, com.google.common.cache.LocalCache.s
        public int Z0() {
            return this.b;
        }
    }

    class b extends AbstractQueue<Object> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return ImmutableSet.of().iterator();
        }

        @Override // java.util.Queue
        public boolean offer(Object r1) {
            return true;
        }

        @Override // java.util.Queue
        public Object peek() {
            return null;
        }

        @Override // java.util.Queue
        public Object poll() {
            return null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return 0;
        }
    }

    static final class b0<K, V> extends x<K, V> {
        final int b;

        b0(ReferenceQueue<V> r1, V r2, com.google.common.cache.h<K, V> r3, int r4) {
            super(r1, r2, r3);
            this.b = r4;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.LocalCache.s
        public int Z0() {
            return this.b;
        }

        @Override // com.google.common.cache.LocalCache.x, com.google.common.cache.LocalCache.s
        public s<K, V> b1(ReferenceQueue<V> r3, V r4, com.google.common.cache.h<K, V> r5) {
            return new b0(r3, r4, r5, this.b);
        }
    }

    abstract class c<T> extends AbstractSet<T> {
        final /* synthetic */ LocalCache a;

        c(LocalCache r1) {
            this.a = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return LocalCache.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <E> E[] toArray(E[] r2) {
            return (E[]) LocalCache.a(this).toArray(r2);
        }
    }

    static final class c0<K, V> extends AbstractQueue<com.google.common.cache.h<K, V>> {
        final com.google.common.cache.h<K, V> a;

        class a extends d<K, V> {

            @Weak
            com.google.common.cache.h<K, V> a;

            @Weak
            com.google.common.cache.h<K, V> b;

            a(c0 r1) {
                this.a = this;
                this.b = this;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public com.google.common.cache.h<K, V> getNextInWriteQueue() {
                return this.a;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public com.google.common.cache.h<K, V> getPreviousInWriteQueue() {
                return this.b;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public long getWriteTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public void setNextInWriteQueue(com.google.common.cache.h<K, V> r1) {
                this.a = r1;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public void setPreviousInWriteQueue(com.google.common.cache.h<K, V> r1) {
                this.b = r1;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public void setWriteTime(long r1) {
            }
        }

        class b extends com.google.common.collect.g<com.google.common.cache.h<K, V>> {
            final /* synthetic */ c0 b;

            b(c0 r1, com.google.common.cache.h r2) {
                this.b = r1;
                super(r2);
            }

            @Override // com.google.common.collect.g
            protected /* bridge */ /* synthetic */ Object a(Object r1) {
                return b((com.google.common.cache.h) r1);
            }

            protected com.google.common.cache.h<K, V> b(com.google.common.cache.h<K, V> r2) {
                com.google.common.cache.h<K, V> r3 = r2.getNextInWriteQueue();
                if (r3 != this.b.a) goto L6;
                return null;
            L6:
                return r3;
            }
        }

        c0() {
            this.a = new a(this);
        }

        public boolean a(com.google.common.cache.h<K, V> r3) {
            LocalCache.g(r3.getPreviousInWriteQueue(), r3.getNextInWriteQueue());
            LocalCache.g(this.a.getPreviousInWriteQueue(), r3);
            LocalCache.g(r3, this.a);
            return true;
        }

        public com.google.common.cache.h<K, V> b() {
            com.google.common.cache.h<K, V> r0 = this.a.getNextInWriteQueue();
            if (r0 != this.a) goto L6;
            return null;
        L6:
            return r0;
        }

        public com.google.common.cache.h<K, V> c() {
            com.google.common.cache.h<K, V> r0 = this.a.getNextInWriteQueue();
            if (r0 != this.a) goto L6;
            return null;
        L6:
            remove(r0);
            return r0;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.h<K, V> r0 = this.a.getNextInWriteQueue();
        L3:
            com.google.common.cache.h<K, V> r1 = this.a;
            if (r0 == r1) goto L6;
            com.google.common.cache.h<K, V> r2 = r0.getNextInWriteQueue();
            LocalCache.B(r0);
            r0 = r2;
            goto L3
        L6:
            r1.setNextInWriteQueue(r1);
            com.google.common.cache.h<K, V> r3 = this.a;
            r3.setPreviousInWriteQueue(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object r2) {
            if (((com.google.common.cache.h) r2).getNextInWriteQueue() == NullEntry.INSTANCE) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            if (this.a.getNextInWriteQueue() != this.a) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.h<K, V>> iterator() {
            return new b(this, b());
        }

        @Override // java.util.Queue
        public /* bridge */ /* synthetic */ boolean offer(Object r1) {
            return a((com.google.common.cache.h) r1);
        }

        @Override // java.util.Queue
        public /* bridge */ /* synthetic */ Object peek() {
            return b();
        }

        @Override // java.util.Queue
        public /* bridge */ /* synthetic */ Object poll() {
            return c();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object r3) {
            com.google.common.cache.h r4 = (com.google.common.cache.h) r3;
            com.google.common.cache.h<K, V> r0 = r4.getPreviousInWriteQueue();
            com.google.common.cache.h<K, V> r1 = r4.getNextInWriteQueue();
            LocalCache.g(r0, r1);
            LocalCache.B(r4);
            if (r1 == NullEntry.INSTANCE) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            com.google.common.cache.h<K, V> r0 = this.a.getNextInWriteQueue();
            int r1 = 0;
        L4:
            if (r0 == this.a) goto L6;
            r1 = r1 + 1;
            r0 = r0.getNextInWriteQueue();
            goto L4
        L6:
            return r1;
        }
    }

    static abstract class d<K, V> implements com.google.common.cache.h<K, V> {
        d() {
        }

        @Override // com.google.common.cache.h
        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public int getHash() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public K getKey() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNext() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public s<K, V> getValueReference() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public void setAccessTime(long r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public void setNextInAccessQueue(com.google.common.cache.h<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public void setNextInWriteQueue(com.google.common.cache.h<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public void setPreviousInAccessQueue(com.google.common.cache.h<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public void setPreviousInWriteQueue(com.google.common.cache.h<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public void setValueReference(s<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public void setWriteTime(long r1) {
            throw new UnsupportedOperationException();
        }
    }

    final class d0 implements Map.Entry<K, V> {
        final K a;
        V b;
        final /* synthetic */ LocalCache c;

        d0(LocalCache r1, K r2, V r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.util.Map.Entry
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

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.a.hashCode() ^ this.b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V r3) {
            V r0 = (V) this.c.put(this.a, r3);
            this.b = r3;
            return r0;
        }

        public String toString() {
            String r0 = String.valueOf(getKey());
            String r1 = String.valueOf(getValue());
            StringBuilder r3 = new StringBuilder((r0.length() + 1) + r1.length());
            r3.append(r0);
            r3.append(ContainerUtils.KEY_VALUE_DELIMITER);
            r3.append(r1);
            return r3.toString();
        }
    }

    static final class e<K, V> extends AbstractQueue<com.google.common.cache.h<K, V>> {
        final com.google.common.cache.h<K, V> a;

        class a extends d<K, V> {

            @Weak
            com.google.common.cache.h<K, V> a;

            @Weak
            com.google.common.cache.h<K, V> b;

            a(e r1) {
                this.a = this;
                this.b = this;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public long getAccessTime() {
                return Long.MAX_VALUE;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public com.google.common.cache.h<K, V> getNextInAccessQueue() {
                return this.a;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public com.google.common.cache.h<K, V> getPreviousInAccessQueue() {
                return this.b;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public void setAccessTime(long r1) {
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public void setNextInAccessQueue(com.google.common.cache.h<K, V> r1) {
                this.a = r1;
            }

            @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
            public void setPreviousInAccessQueue(com.google.common.cache.h<K, V> r1) {
                this.b = r1;
            }
        }

        class b extends com.google.common.collect.g<com.google.common.cache.h<K, V>> {
            final /* synthetic */ e b;

            b(e r1, com.google.common.cache.h r2) {
                this.b = r1;
                super(r2);
            }

            @Override // com.google.common.collect.g
            protected /* bridge */ /* synthetic */ Object a(Object r1) {
                return b((com.google.common.cache.h) r1);
            }

            protected com.google.common.cache.h<K, V> b(com.google.common.cache.h<K, V> r2) {
                com.google.common.cache.h<K, V> r3 = r2.getNextInAccessQueue();
                if (r3 != this.b.a) goto L6;
                return null;
            L6:
                return r3;
            }
        }

        e() {
            this.a = new a(this);
        }

        public boolean a(com.google.common.cache.h<K, V> r3) {
            LocalCache.f(r3.getPreviousInAccessQueue(), r3.getNextInAccessQueue());
            LocalCache.f(this.a.getPreviousInAccessQueue(), r3);
            LocalCache.f(r3, this.a);
            return true;
        }

        public com.google.common.cache.h<K, V> b() {
            com.google.common.cache.h<K, V> r0 = this.a.getNextInAccessQueue();
            if (r0 != this.a) goto L6;
            return null;
        L6:
            return r0;
        }

        public com.google.common.cache.h<K, V> c() {
            com.google.common.cache.h<K, V> r0 = this.a.getNextInAccessQueue();
            if (r0 != this.a) goto L6;
            return null;
        L6:
            remove(r0);
            return r0;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            com.google.common.cache.h<K, V> r0 = this.a.getNextInAccessQueue();
        L3:
            com.google.common.cache.h<K, V> r1 = this.a;
            if (r0 == r1) goto L6;
            com.google.common.cache.h<K, V> r2 = r0.getNextInAccessQueue();
            LocalCache.A(r0);
            r0 = r2;
            goto L3
        L6:
            r1.setNextInAccessQueue(r1);
            com.google.common.cache.h<K, V> r3 = this.a;
            r3.setPreviousInAccessQueue(r3);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object r2) {
            if (((com.google.common.cache.h) r2).getNextInAccessQueue() == NullEntry.INSTANCE) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            if (this.a.getNextInAccessQueue() != this.a) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<com.google.common.cache.h<K, V>> iterator() {
            return new b(this, b());
        }

        @Override // java.util.Queue
        public /* bridge */ /* synthetic */ boolean offer(Object r1) {
            return a((com.google.common.cache.h) r1);
        }

        @Override // java.util.Queue
        public /* bridge */ /* synthetic */ Object peek() {
            return b();
        }

        @Override // java.util.Queue
        public /* bridge */ /* synthetic */ Object poll() {
            return c();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object r3) {
            com.google.common.cache.h r4 = (com.google.common.cache.h) r3;
            com.google.common.cache.h<K, V> r0 = r4.getPreviousInAccessQueue();
            com.google.common.cache.h<K, V> r1 = r4.getNextInAccessQueue();
            LocalCache.f(r0, r1);
            LocalCache.A(r4);
            if (r1 == NullEntry.INSTANCE) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            com.google.common.cache.h<K, V> r0 = this.a.getNextInAccessQueue();
            int r1 = 0;
        L4:
            if (r0 == this.a) goto L6;
            r1 = r1 + 1;
            r0 = r0.getNextInAccessQueue();
            goto L4
        L6:
            return r1;
        }
    }

    final class f extends LocalCache<K, V>.h<Map.Entry<K, V>> {
        f(LocalCache r1) {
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

    final class g extends LocalCache<K, V>.c<Map.Entry<K, V>> {
        final /* synthetic */ LocalCache b;

        g(LocalCache r1) {
            this.b = r1;
            super(r1);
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
            Object r1 = this.b.get(r0);
            if (r1 != null) goto L11;
            return false;
        L11:
            if (this.b.g.equivalent(r5.getValue(), r1) == false) goto L15;
            return true;
        L15:
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(this.b);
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
            if (this.b.remove(r0, r5.getValue()) == false) goto L12;
            return true;
        L12:
            return false;
        }
    }

    abstract class h<T> implements Iterator<T> {
        int a;
        int b;

        @CheckForNull
        Segment<K, V> c;

        @CheckForNull
        AtomicReferenceArray<com.google.common.cache.h<K, V>> d;

        @CheckForNull
        com.google.common.cache.h<K, V> f;

        @CheckForNull
        LocalCache<K, V>.d0 g;

        @CheckForNull
        LocalCache<K, V>.d0 h;
        final /* synthetic */ LocalCache i;

        h(LocalCache r1) {
            this.i = r1;
            this.a = r1.c.length - 1;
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
            Segment<K, V>[] r1 = this.i.c;
            this.a = r0 - 1;
            Segment<K, V> r2 = r1[r0];
            this.c = r2;
            if (r2.count == 0) goto L8;
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r3 = this.c.table;
            this.d = r3;
            this.b = r3.length() - 1;
            if (e() == false) goto L8;
            return;
        }

        boolean b(com.google.common.cache.h<K, V> r5) {
            long r0 = this.i.q.a();     // Catch: Throwable -> L9
            K r2 = r5.getKey();     // Catch: Throwable -> L9
            Object r6 = this.i.r(r5, r0);     // Catch: Throwable -> L9
            if (r6 == null) goto L8;
            this.g = new d0(this.i, r2, r6);     // Catch: Throwable -> L9
            boolean r7 = true;
        L6:
            this.c.postReadCleanup();
            return r7;
        L8:
            r7 = false;
        L9:
            th = move-exception;
            this.c.postReadCleanup();
            throw th;
        }

        LocalCache<K, V>.d0 c() {
            LocalCache<K, V>.d0 r0 = this.g;
            if (r0 == null) goto L7;
            this.h = r0;
            a();
            return this.h;
        L7:
            throw new NoSuchElementException();
        }

        boolean d() {
            com.google.common.cache.h<K, V> r0 = this.f;
            if (r0 == null) goto L11;
        L4:
            this.f = r0.getNext();
            com.google.common.cache.h<K, V> r1 = this.f;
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
            AtomicReferenceArray<com.google.common.cache.h<K, V>> r1 = this.d;
            this.b = r0 - 1;
            com.google.common.cache.h<K, V> r2 = r1.get(r0);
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
            com.google.common.base.o.v(r0);
            this.i.remove(this.h.getKey());
            this.h = null;
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    final class i extends LocalCache<K, V>.h<K> {
        i(LocalCache r1) {
            super(r1);
        }

        @Override // java.util.Iterator
        public K next() {
            return c().getKey();
        }
    }

    final class j extends LocalCache<K, V>.c<K> {
        final /* synthetic */ LocalCache b;

        j(LocalCache r1) {
            this.b = r1;
            super(r1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object r2) {
            return this.b.containsKey(r2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new i(this.b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object r2) {
            if (this.b.remove(r2) == null) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static class k<K, V> implements s<K, V> {
        volatile s<K, V> a;
        final com.google.common.util.concurrent.s<V> b;
        final com.google.common.base.q c;

        class a implements com.google.common.base.g<V, V> {
            final /* synthetic */ k a;

            a(k r1) {
                this.a = r1;
            }

            @Override // com.google.common.base.g
            public V apply(V r2) {
                this.a.f(r2);
                return r2;
            }
        }

        public k() {
            this(LocalCache.N());
        }

        public k(s<K, V> r2) {
            this.b = com.google.common.util.concurrent.s.F();
            this.c = com.google.common.base.q.d();
            this.a = r2;
        }

        private com.google.common.util.concurrent.m<V> c(Throwable r1) {
            return com.google.common.util.concurrent.h.b(r1);
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean W0() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.h<K, V> X0() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void Y0(@CheckForNull V r1) {
            if (r1 == null) goto L4;
            f(r1);
            return;
        L4:
            this.a = LocalCache.N();
        }

        @Override // com.google.common.cache.LocalCache.s
        public int Z0() {
            return this.a.Z0();
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean a() {
            return this.a.a();
        }

        @Override // com.google.common.cache.LocalCache.s
        public V a1() throws ExecutionException {
            return (V) com.google.common.util.concurrent.u.a(this.b);
        }

        public long b() {
            return this.c.e(TimeUnit.NANOSECONDS);
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> b1(ReferenceQueue<V> r1, @CheckForNull V r2, com.google.common.cache.h<K, V> r3) {
            return this;
        }

        public s<K, V> d() {
            return this.a;
        }

        public com.google.common.util.concurrent.m<V> e(K r2, CacheLoader<? super K, V> r3) {
            this.c.g();     // Catch: Throwable -> L15
            V r0 = this.a.get();     // Catch: Throwable -> L15
            if (r0 != null) goto L9;
            V r4 = r3.load(r2);     // Catch: Throwable -> L15
            if (f(r4) == false) goto L8;
            return this.b;
        L8:
            return com.google.common.util.concurrent.h.c(r4);
        L9:
            com.google.common.util.concurrent.m<V> r5 = r3.reload(r2, r0);     // Catch: Throwable -> L15
            if (r5 != null) goto L14;
            return com.google.common.util.concurrent.h.c(null);
        L14:
            return com.google.common.util.concurrent.h.d(r5, new a(this), com.google.common.util.concurrent.o.a());
        L15:
            th = move-exception;
            if (g(th) == false) goto L19;
            com.google.common.util.concurrent.m<V> r6 = this.b;
        L21:
            if ((th instanceof InterruptedException) == false) goto L23;
            Thread.currentThread().interrupt();
        L23:
            return r6;
        L19:
            r6 = c(th);
            goto L21
        }

        public boolean f(@CheckForNull V r2) {
            return this.b.B(r2);
        }

        public boolean g(Throwable r2) {
            return this.b.C(r2);
        }

        @Override // com.google.common.cache.LocalCache.s
        public V get() {
            return this.a.get();
        }
    }

    static class l<K, V> extends SoftReference<V> implements s<K, V> {
        final com.google.common.cache.h<K, V> a;

        l(ReferenceQueue<V> r1, V r2, com.google.common.cache.h<K, V> r3) {
            super(r2, r1);
            this.a = r3;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean W0() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.h<K, V> X0() {
            return this.a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void Y0(V r1) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public int Z0() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean a() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V a1() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> b1(ReferenceQueue<V> r2, V r3, com.google.common.cache.h<K, V> r4) {
            return new l(r2, r3, r4);
        }
    }

    static final class m<K, V> extends o<K, V> {
        volatile long f;

        @Weak
        com.google.common.cache.h<K, V> g;

        @Weak
        com.google.common.cache.h<K, V> h;

        m(K r1, int r2, @CheckForNull com.google.common.cache.h<K, V> r3) {
            super(r1, r2, r3);
            this.f = Long.MAX_VALUE;
            this.g = LocalCache.z();
            this.h = LocalCache.z();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public long getAccessTime() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNextInAccessQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getPreviousInAccessQueue() {
            return this.h;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setAccessTime(long r1) {
            this.f = r1;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setNextInAccessQueue(com.google.common.cache.h<K, V> r1) {
            this.g = r1;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setPreviousInAccessQueue(com.google.common.cache.h<K, V> r1) {
            this.h = r1;
        }
    }

    static final class n<K, V> extends o<K, V> {
        volatile long f;

        @Weak
        com.google.common.cache.h<K, V> g;

        @Weak
        com.google.common.cache.h<K, V> h;
        volatile long i;

        @Weak
        com.google.common.cache.h<K, V> j;

        @Weak
        com.google.common.cache.h<K, V> k;

        n(K r1, int r2, @CheckForNull com.google.common.cache.h<K, V> r3) {
            super(r1, r2, r3);
            this.f = Long.MAX_VALUE;
            this.g = LocalCache.z();
            this.h = LocalCache.z();
            this.i = Long.MAX_VALUE;
            this.j = LocalCache.z();
            this.k = LocalCache.z();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public long getAccessTime() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNextInAccessQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNextInWriteQueue() {
            return this.j;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getPreviousInAccessQueue() {
            return this.h;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getPreviousInWriteQueue() {
            return this.k;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public long getWriteTime() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setAccessTime(long r1) {
            this.f = r1;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setNextInAccessQueue(com.google.common.cache.h<K, V> r1) {
            this.g = r1;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setNextInWriteQueue(com.google.common.cache.h<K, V> r1) {
            this.j = r1;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setPreviousInAccessQueue(com.google.common.cache.h<K, V> r1) {
            this.h = r1;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setPreviousInWriteQueue(com.google.common.cache.h<K, V> r1) {
            this.k = r1;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setWriteTime(long r1) {
            this.i = r1;
        }
    }

    static class o<K, V> extends d<K, V> {
        final K a;
        final int b;

        @CheckForNull
        final com.google.common.cache.h<K, V> c;
        volatile s<K, V> d;

        o(K r2, int r3, @CheckForNull com.google.common.cache.h<K, V> r4) {
            this.d = LocalCache.N();
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public int getHash() {
            return this.b;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNext() {
            return this.c;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public s<K, V> getValueReference() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setValueReference(s<K, V> r1) {
            this.d = r1;
        }
    }

    static class p<K, V> implements s<K, V> {
        final V a;

        p(V r1) {
            this.a = r1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean W0() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.h<K, V> X0() {
            return null;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void Y0(V r1) {
        }

        @Override // com.google.common.cache.LocalCache.s
        public int Z0() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean a() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V a1() {
            return get();
        }

        @Override // com.google.common.cache.LocalCache.s
        public s<K, V> b1(ReferenceQueue<V> r1, V r2, com.google.common.cache.h<K, V> r3) {
            return this;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V get() {
            return this.a;
        }
    }

    static final class q<K, V> extends o<K, V> {
        volatile long f;

        @Weak
        com.google.common.cache.h<K, V> g;

        @Weak
        com.google.common.cache.h<K, V> h;

        q(K r1, int r2, @CheckForNull com.google.common.cache.h<K, V> r3) {
            super(r1, r2, r3);
            this.f = Long.MAX_VALUE;
            this.g = LocalCache.z();
            this.h = LocalCache.z();
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNextInWriteQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getPreviousInWriteQueue() {
            return this.h;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public long getWriteTime() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setNextInWriteQueue(com.google.common.cache.h<K, V> r1) {
            this.g = r1;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setPreviousInWriteQueue(com.google.common.cache.h<K, V> r1) {
            this.h = r1;
        }

        @Override // com.google.common.cache.LocalCache.d, com.google.common.cache.h
        public void setWriteTime(long r1) {
            this.f = r1;
        }
    }

    final class r extends LocalCache<K, V>.h<V> {
        r(LocalCache r1) {
            super(r1);
        }

        @Override // java.util.Iterator
        public V next() {
            return c().getValue();
        }
    }

    interface s<K, V> {
        boolean W0();

        @CheckForNull
        com.google.common.cache.h<K, V> X0();

        void Y0(@CheckForNull V r1);

        int Z0();

        boolean a();

        V a1() throws ExecutionException;

        s<K, V> b1(ReferenceQueue<V> r1, @CheckForNull V r2, com.google.common.cache.h<K, V> r3);

        @CheckForNull
        V get();
    }

    final class t extends AbstractCollection<V> {
        final /* synthetic */ LocalCache a;

        t(LocalCache r1) {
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
            return new r(this.a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LocalCache.a(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <E> E[] toArray(E[] r2) {
            return (E[]) LocalCache.a(this).toArray(r2);
        }
    }

    static final class u<K, V> extends w<K, V> {
        volatile long d;

        @Weak
        com.google.common.cache.h<K, V> f;

        @Weak
        com.google.common.cache.h<K, V> g;

        u(ReferenceQueue<K> r1, K r2, int r3, @CheckForNull com.google.common.cache.h<K, V> r4) {
            super(r1, r2, r3, r4);
            this.d = Long.MAX_VALUE;
            this.f = LocalCache.z();
            this.g = LocalCache.z();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public long getAccessTime() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNextInAccessQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getPreviousInAccessQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setAccessTime(long r1) {
            this.d = r1;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setNextInAccessQueue(com.google.common.cache.h<K, V> r1) {
            this.f = r1;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setPreviousInAccessQueue(com.google.common.cache.h<K, V> r1) {
            this.g = r1;
        }
    }

    static final class v<K, V> extends w<K, V> {
        volatile long d;

        @Weak
        com.google.common.cache.h<K, V> f;

        @Weak
        com.google.common.cache.h<K, V> g;
        volatile long h;

        @Weak
        com.google.common.cache.h<K, V> i;

        @Weak
        com.google.common.cache.h<K, V> j;

        v(ReferenceQueue<K> r1, K r2, int r3, @CheckForNull com.google.common.cache.h<K, V> r4) {
            super(r1, r2, r3, r4);
            this.d = Long.MAX_VALUE;
            this.f = LocalCache.z();
            this.g = LocalCache.z();
            this.h = Long.MAX_VALUE;
            this.i = LocalCache.z();
            this.j = LocalCache.z();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public long getAccessTime() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNextInAccessQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNextInWriteQueue() {
            return this.i;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getPreviousInAccessQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getPreviousInWriteQueue() {
            return this.j;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public long getWriteTime() {
            return this.h;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setAccessTime(long r1) {
            this.d = r1;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setNextInAccessQueue(com.google.common.cache.h<K, V> r1) {
            this.f = r1;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setNextInWriteQueue(com.google.common.cache.h<K, V> r1) {
            this.i = r1;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setPreviousInAccessQueue(com.google.common.cache.h<K, V> r1) {
            this.g = r1;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setPreviousInWriteQueue(com.google.common.cache.h<K, V> r1) {
            this.j = r1;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setWriteTime(long r1) {
            this.h = r1;
        }
    }

    static class w<K, V> extends WeakReference<K> implements com.google.common.cache.h<K, V> {
        final int a;

        @CheckForNull
        final com.google.common.cache.h<K, V> b;
        volatile s<K, V> c;

        w(ReferenceQueue<K> r1, K r2, int r3, @CheckForNull com.google.common.cache.h<K, V> r4) {
            super(r2, r1);
            this.c = LocalCache.N();
            this.a = r3;
            this.b = r4;
        }

        public long getAccessTime() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public int getHash() {
            return this.a;
        }

        @Override // com.google.common.cache.h
        public K getKey() {
            return get();
        }

        @Override // com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNext() {
            return this.b;
        }

        public com.google.common.cache.h<K, V> getNextInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.h<K, V> getNextInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.h<K, V> getPreviousInAccessQueue() {
            throw new UnsupportedOperationException();
        }

        public com.google.common.cache.h<K, V> getPreviousInWriteQueue() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public s<K, V> getValueReference() {
            return this.c;
        }

        public long getWriteTime() {
            throw new UnsupportedOperationException();
        }

        public void setAccessTime(long r1) {
            throw new UnsupportedOperationException();
        }

        public void setNextInAccessQueue(com.google.common.cache.h<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        public void setNextInWriteQueue(com.google.common.cache.h<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInAccessQueue(com.google.common.cache.h<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        public void setPreviousInWriteQueue(com.google.common.cache.h<K, V> r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.cache.h
        public void setValueReference(s<K, V> r1) {
            this.c = r1;
        }

        public void setWriteTime(long r1) {
            throw new UnsupportedOperationException();
        }
    }

    static class x<K, V> extends WeakReference<V> implements s<K, V> {
        final com.google.common.cache.h<K, V> a;

        x(ReferenceQueue<V> r1, V r2, com.google.common.cache.h<K, V> r3) {
            super(r2, r1);
            this.a = r3;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean W0() {
            return false;
        }

        @Override // com.google.common.cache.LocalCache.s
        public com.google.common.cache.h<K, V> X0() {
            return this.a;
        }

        @Override // com.google.common.cache.LocalCache.s
        public void Y0(V r1) {
        }

        public int Z0() {
            return 1;
        }

        @Override // com.google.common.cache.LocalCache.s
        public boolean a() {
            return true;
        }

        @Override // com.google.common.cache.LocalCache.s
        public V a1() {
            return get();
        }

        public s<K, V> b1(ReferenceQueue<V> r2, V r3, com.google.common.cache.h<K, V> r4) {
            return new x(r2, r3, r4);
        }
    }

    static final class y<K, V> extends w<K, V> {
        volatile long d;

        @Weak
        com.google.common.cache.h<K, V> f;

        @Weak
        com.google.common.cache.h<K, V> g;

        y(ReferenceQueue<K> r1, K r2, int r3, @CheckForNull com.google.common.cache.h<K, V> r4) {
            super(r1, r2, r3, r4);
            this.d = Long.MAX_VALUE;
            this.f = LocalCache.z();
            this.g = LocalCache.z();
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getNextInWriteQueue() {
            return this.f;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public com.google.common.cache.h<K, V> getPreviousInWriteQueue() {
            return this.g;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public long getWriteTime() {
            return this.d;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setNextInWriteQueue(com.google.common.cache.h<K, V> r1) {
            this.f = r1;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setPreviousInWriteQueue(com.google.common.cache.h<K, V> r1) {
            this.g = r1;
        }

        @Override // com.google.common.cache.LocalCache.w, com.google.common.cache.h
        public void setWriteTime(long r1) {
            this.d = r1;
        }
    }

    static final class z<K, V> extends l<K, V> {
        final int b;

        z(ReferenceQueue<V> r1, V r2, com.google.common.cache.h<K, V> r3, int r4) {
            super(r1, r2, r3);
            this.b = r4;
        }

        @Override // com.google.common.cache.LocalCache.l, com.google.common.cache.LocalCache.s
        public int Z0() {
            return this.b;
        }

        @Override // com.google.common.cache.LocalCache.l, com.google.common.cache.LocalCache.s
        public s<K, V> b1(ReferenceQueue<V> r3, V r4, com.google.common.cache.h<K, V> r5) {
            return new z(r3, r4, r5, this.b);
        }
    }

    static {
        x = Logger.getLogger(LocalCache.class.getName());
        y = new a();
        z = new b();
    }

    LocalCache(CacheBuilder<? super K, ? super V> r12, @CheckForNull CacheLoader<? super K, V> r13) {
        this.d = Math.min(r12.h(), 65536);
        Strength r0 = r12.m();
        this.h = r0;
        this.i = r12.t();
        this.f = r12.l();
        this.g = r12.s();
        long r1 = r12.n();
        this.j = r1;
        this.k = (com.google.common.cache.j<K, V>) r12.u();
        this.l = r12.i();
        this.m = r12.j();
        this.n = r12.o();
        CacheBuilder.NullListener r3 = (com.google.common.cache.i<K, V>) r12.p();
        this.p = r3;
        if (r3 != CacheBuilder.NullListener.INSTANCE) goto L5;
        Queue<RemovalNotification<K, V>> r4 = j();
    L6:
        this.o = r4;
        this.q = r12.r(G());
        this.r = EntryFactory.getFactory(r0, O(), S());
        this.s = r12.q().get();
        this.t = r13;
        int r14 = Math.min(r12.k(), 1073741824);
        if (k() == true) goto L9;
    L11:
        int r2 = 0;
        int r5 = 1;
        int r6 = 1;
        int r7 = 0;
    L13:
        if (r6 >= this.d) goto L19;
        if (k() == false) goto L18;
        if ((r6 * 20) > this.j) goto L19;
    L18:
        r7 = r7 + 1;
        r6 = r6 << 1;
    L19:
        this.b = 32 - r7;
        this.a = r6 - 1;
        this.c = y(r6);
        int r8 = r14 / r6;
        if ((r8 * r6) >= r14) goto L22;
        r8 = r8 + 1;
    L22:
        if (r5 >= r8) goto L25;
        r5 = r5 << 1;
        goto L22
    L25:
        if (k() == false) goto L33;
        long r9 = this.j;
        long r10 = r6;
        long r11 = (r9 / r10) + 1;
        long r15 = r9 % r10;
    L27:
        Segment<K, V>[] r16 = this.c;
        if (r2 >= r16.length) goto L36;
        if (r2 != r15) goto L32;
        r11 = r11 - 1;
    L32:
        r16[r2] = h(r5, r11, r12.q().get());
        r2 = r2 + 1;
        goto L27
    L36:
        return;
    L33:
        Segment<K, V>[] r17 = this.c;
        if (r2 >= r17.length) goto L47;
        r17[r2] = h(r5, -1, r12.q().get());
        r2 = r2 + 1;
        goto L33
    L47:
        return;
    L9:
        if (i() == true) goto L11;
        r14 = (int) Math.min(r14, r1);
        goto L11
    L5:
        r4 = new ConcurrentLinkedQueue();
        goto L6
    }

    static <K, V> void A(com.google.common.cache.h<K, V> r1) {
        com.google.common.cache.h<K, V> r0 = z();
        r1.setNextInAccessQueue(r0);
        r1.setPreviousInAccessQueue(r0);
    }

    static <K, V> void B(com.google.common.cache.h<K, V> r1) {
        com.google.common.cache.h<K, V> r0 = z();
        r1.setNextInWriteQueue(r0);
        r1.setPreviousInWriteQueue(r0);
    }

    static int K(int r2) {
        int r3 = r2 + ((r2 << 15) ^ (-12931));
        int r4 = r3 ^ (r3 >>> 10);
        int r5 = r4 + (r4 << 3);
        int r6 = r5 ^ (r5 >>> 6);
        int r7 = r6 + ((r6 << 2) + (r6 << 14));
        return r7 ^ (r7 >>> 16);
    }

    private static <E> ArrayList<E> M(Collection<E> r2) {
        ArrayList<E> r0 = new ArrayList(r2.size());
        Iterators.a(r0, r2.iterator());
        return r0;
    }

    static <K, V> s<K, V> N() {
        return (s<K, V>) y;
    }

    static /* synthetic */ ArrayList a(Collection r0) {
        return M(r0);
    }

    static <K, V> void f(com.google.common.cache.h<K, V> r0, com.google.common.cache.h<K, V> r1) {
        r0.setNextInAccessQueue(r1);
        r1.setPreviousInAccessQueue(r0);
    }

    static <K, V> void g(com.google.common.cache.h<K, V> r0, com.google.common.cache.h<K, V> r1) {
        r0.setNextInWriteQueue(r1);
        r1.setPreviousInWriteQueue(r0);
    }

    static <E> Queue<E> j() {
        return (Queue<E>) z;
    }

    static <K, V> com.google.common.cache.h<K, V> z() {
        return NullEntry.INSTANCE;
    }

    void C() {
    L2:
        RemovalNotification<K, V> r0 = this.o.poll();
        if (r0 == null) goto L8;
        this.p.onRemoval(r0);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        x.log(Level.WARNING, "Exception thrown by removal listener", th);
        goto L2
    }

    void D(com.google.common.cache.h<K, V> r3) {
        int r0 = r3.getHash();
        L(r0).reclaimKey(r3, r0);
    }

    void E(s<K, V> r4) {
        com.google.common.cache.h<K, V> r0 = r4.X0();
        int r1 = r0.getHash();
        L(r1).reclaimValue(r0.getKey(), r1, r4);
    }

    boolean F() {
        return l();
    }

    boolean G() {
        if (H() == false) goto L5;
    L8:
        return true;
    L5:
        if (F() == true) goto L8;
        return false;
    }

    boolean H() {
        if (m() == false) goto L5;
    L8:
        return true;
    L5:
        if (J() == true) goto L8;
        return false;
    }

    void I(K r5) {
        int r0 = t(com.google.common.base.o.p(r5));
        L(r0).refresh(r5, r0, this.t, false);
    }

    boolean J() {
        if (this.n <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    Segment<K, V> L(int r3) {
        return this.c[(r3 >>> this.b) & this.a];
    }

    boolean O() {
        if (P() == false) goto L5;
    L8:
        return true;
    L5:
        if (F() == true) goto L8;
        return false;
    }

    boolean P() {
        if (l() == false) goto L5;
    L8:
        return true;
    L5:
        if (k() == true) goto L8;
        return false;
    }

    boolean Q() {
        if (this.h == Strength.STRONG) goto L5;
        return true;
    L5:
        return false;
    }

    boolean R() {
        if (this.i == Strength.STRONG) goto L5;
        return true;
    L5:
        return false;
    }

    boolean S() {
        if (T() == false) goto L5;
    L8:
        return true;
    L5:
        if (H() == true) goto L8;
        return false;
    }

    boolean T() {
        return m();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Segment<K, V>[] r0 = this.c;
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
        int r0 = t(r3);
        return L(r0).containsKey(r3, r0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object r20) {
        if (r20 != null) goto L5;
        return false;
    L5:
        long r3 = this.q.a();
        Segment<K, V>[] r5 = this.c;
        long r6 = -1;
        int r8 = 0;
    L7:
        if (r8 >= 3) goto L28;
        long r9 = 0;
        int r11 = r5.length;
        int r12 = 0;
    L9:
        if (r12 >= r11) goto L24;
        Segment<K, V> r13 = r5[r12];
        int r14 = r13.count;
        AtomicReferenceArray<com.google.common.cache.h<K, V>> r15 = r13.table;
        int r16 = 0;
    L12:
        if (r16 >= r15.length()) goto L23;
        com.google.common.cache.h<K, V> r2 = r15.get(r16);
    L14:
        if (r2 == null) goto L22;
        Segment<K, V>[] r17 = r5;
        V r7 = r13.getLiveValue(r2, r3);
        long r18 = r3;
        if (r7 == null) goto L21;
        if (this.g.equivalent(r20, r7) == false) goto L21;
        return true;
    L21:
        r2 = r2.getNext();
        r5 = r17;
        r3 = r18;
        goto L14
    L22:
        r16 = r16 + 1;
        goto L12
    L23:
        r9 = r9 + ((long) r13.modCount);
        r12 = r12 + 1;
        r3 = r3;
        goto L9
    L24:
        long r19 = r3;
        Segment<K, V>[] r110 = r5;
        if (r9 == r6) goto L38;
        r8 = r8 + 1;
        r6 = r9;
        r5 = r110;
        r3 = r19;
        goto L7
    L38:
        return false;
    L28:
        return false;
    }

    public void d() {
        Segment<K, V>[] r0 = this.c;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0[r2].cleanUp();
        r2 = r2 + 1;
        goto L3
    }

    @Override // java.util.AbstractMap, java.util.Map
    @GwtIncompatible
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> r0 = this.w;
        if (r0 != null) goto L7;
        g r1 = new g(this);
        this.w = r1;
        return r1;
    L7:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r0 = t(r3);
        return L(r0).get(r3, r0);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CheckForNull
    public V getOrDefault(@CheckForNull Object r1, @CheckForNull V r2) {
        V r3 = get(r1);
        if (r3 != null) goto L5;
        return r2;
    L5:
        return r3;
    }

    Segment<K, V> h(int r8, long r9, com.google.common.cache.b r11) {
        return new Segment(this, r8, r9, r11);
    }

    boolean i() {
        if (this.k == CacheBuilder.OneWeigher.INSTANCE) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V>[] r0 = this.c;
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

    boolean k() {
        if (this.j < 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> r0 = this.u;
        if (r0 != null) goto L7;
        j r1 = new j(this);
        this.u = r1;
        return r1;
    L7:
        return r0;
    }

    boolean l() {
        if (this.l <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    boolean m() {
        if (this.m <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    V n(K r3, CacheLoader<? super K, V> r4) throws ExecutionException {
        int r0 = t(com.google.common.base.o.p(r3));
        return L(r0).get(r3, r0, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    ImmutableMap<K, V> o(Iterable<? extends K> r8) throws ExecutionException {
        LinkedHashMap r0 = Maps.s();
        LinkedHashSet r1 = Sets.f();
        Iterator<? extends K> r9 = r8.iterator();
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r9.hasNext() == false) goto L33;
        K r4 = r9.next();
        Object r5 = get(r4);
        if (r0.containsKey(r4) == true) goto L4;
        r0.put(r4, r5);
        if (r5 == null) goto L9;
        r2 = r2 + 1;
        goto L4
    L9:
        r3 = r3 + 1;
        r1.add(r4);
        goto L4
    L33:
    L28:
        th = move-exception;
        this.s.a(r2);
        this.s.d(r3);
        throw th;
    L12:
        if (r1.isEmpty() == false) goto L31;
    L25:
        ImmutableMap<K, V> r10 = ImmutableMap.copyOf(r0);     // Catch: Throwable -> L28
        this.s.a(r2);
        this.s.d(r3);
        return r10;
    L31:
        Map r11 = w(Collections.unmodifiableSet(r1), this.t);     // Catch: CacheLoader.UnsupportedLoadingOperationException -> L21 Throwable -> L28
        Iterator r6 = r1.iterator();     // Catch: CacheLoader.UnsupportedLoadingOperationException -> L21 Throwable -> L28
    L15:
        if (r6.hasNext() == false) goto L25;
        Object r7 = r6.next();     // Catch: CacheLoader.UnsupportedLoadingOperationException -> L21 Throwable -> L28
        Object r12 = r11.get(r7);     // Catch: CacheLoader.UnsupportedLoadingOperationException -> L21 Throwable -> L28
        if (r12 == null) goto L19;
        r0.put(r7, r12);     // Catch: CacheLoader.UnsupportedLoadingOperationException -> L21 Throwable -> L28
        goto L15
    L19:
        String r13 = String.valueOf(r7);     // Catch: CacheLoader.UnsupportedLoadingOperationException -> L21 Throwable -> L28
        StringBuilder r14 = new StringBuilder(r13.length() + 37);     // Catch: CacheLoader.UnsupportedLoadingOperationException -> L21 Throwable -> L28
        r14.append("loadAll failed to return a value for ");     // Catch: CacheLoader.UnsupportedLoadingOperationException -> L21 Throwable -> L28
        r14.append(r13);     // Catch: CacheLoader.UnsupportedLoadingOperationException -> L21 Throwable -> L28
        throw new CacheLoader.InvalidCacheLoadException(r14.toString());     // Catch: CacheLoader.UnsupportedLoadingOperationException -> L21 Throwable -> L28
    L21:
        Iterator r15 = r1.iterator();     // Catch: Throwable -> L28
    L23:
        if (r15.hasNext() == false) goto L25;
        Object r16 = r15.next();     // Catch: Throwable -> L28
        r3 = r3 - 1;     // Catch: Throwable -> L28
        r0.put(r16, n(r16, this.t));     // Catch: Throwable -> L28
        goto L23
    }

    /* JADX WARN: Multi-variable type inference failed */
    ImmutableMap<K, V> p(Iterable<?> r6) {
        ImmutableMap.b r0 = ImmutableMap.builder();
        Iterator<?> r7 = r6.iterator();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r7.hasNext() == false) goto L9;
        Object r3 = r7.next();
        V r4 = get(r3);
        if (r4 == null) goto L7;
        r0.g(r3, r4);
        r1 = r1 + 1;
        goto L4
    L7:
        r2 = r2 + 1;
        goto L4
    L9:
        this.s.a(r1);
        this.s.d(r2);
        return r0.c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K r4, V r5) {
        com.google.common.base.o.p(r4);
        com.google.common.base.o.p(r5);
        int r0 = t(r4);
        return L(r0).put(r4, r0, r5, false);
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
    public V putIfAbsent(K r4, V r5) {
        com.google.common.base.o.p(r4);
        com.google.common.base.o.p(r5);
        int r0 = t(r4);
        return L(r0).put(r4, r0, r5, true);
    }

    @CheckForNull
    public V q(Object r3) {
        int r0 = t(com.google.common.base.o.p(r3));
        V r4 = L(r0).get(r3, r0);
        com.google.common.cache.b r1 = this.s;
        if (r4 != null) goto L5;
        r1.d(1);
    L6:
        return r4;
    L5:
        r1.a(1);
        goto L6
    }

    @CheckForNull
    V r(com.google.common.cache.h<K, V> r3, long r4) {
        if (r3.getKey() != null) goto L5;
        return null;
    L5:
        V r0 = r3.getValueReference().get();
        if (r0 != null) goto L9;
        return null;
    L9:
        if (v(r3, r4) == false) goto L11;
        return null;
    L11:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(@CheckForNull Object r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r0 = t(r3);
        return L(r0).remove(r3, r0);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(@CheckForNull Object r3, @CheckForNull Object r4) {
        if (r3 == null) goto L7;
        if (r4 == null) goto L9;
        int r0 = t(r3);
        return L(r0).remove(r3, r0, r4);
    L9:
        return false;
    L7:
        return false;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K r3, V r4) {
        com.google.common.base.o.p(r3);
        com.google.common.base.o.p(r4);
        int r0 = t(r3);
        return L(r0).replace(r3, r0, r4);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K r3, @CheckForNull V r4, V r5) {
        com.google.common.base.o.p(r3);
        com.google.common.base.o.p(r5);
        if (r4 != null) goto L6;
        return false;
    L6:
        int r0 = t(r3);
        return L(r0).replace(r3, r0, r4, r5);
    }

    V s(K r2) throws ExecutionException {
        return n(r2, this.t);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return Ints.k(x());
    }

    int t(@CheckForNull Object r2) {
        return K(this.f.hash(r2));
    }

    void u(Iterable<?> r2) {
        Iterator<?> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        remove(r3.next());
        goto L4
    }

    boolean v(com.google.common.cache.h<K, V> r7, long r8) {
        com.google.common.base.o.p(r7);
        if (l() == false) goto L8;
        if ((r8 - r7.getAccessTime()) < this.l) goto L8;
        return true;
    L8:
        if (m() == true) goto L10;
        return false;
    L10:
        if ((r8 - r7.getWriteTime()) < this.m) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> r0 = this.v;
        if (r0 != null) goto L7;
        t r1 = new t(this);
        this.v = r1;
        return r1;
    L7:
        return r0;
    }

    @CheckForNull
    Map<K, V> w(Set<? extends K> r7, CacheLoader<? super K, V> r8) throws ExecutionException {
        com.google.common.base.o.p(r8);
        com.google.common.base.o.p(r7);
        com.google.common.base.q r0 = com.google.common.base.q.c();
        boolean r1 = true;
        boolean r2 = false;
        Map<? super K, V> r9 = r8.loadAll(r7);     // Catch: Throwable -> L21 Error -> L23 Exception -> L26 RuntimeException -> L29 InterruptedException -> L32 CacheLoader.UnsupportedLoadingOperationException -> L35
        if (r9 == null) goto L19;
        r0.h();
        Iterator<Map.Entry<K, V>> r3 = r9.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L14;
        Map.Entry<K, V> r4 = r3.next();
        K r5 = r4.getKey();
        V r6 = r4.getValue();
        if (r5 == null) goto L13;
        if (r6 == null) goto L13;
        put(r5, r6);
    L13:
        r2 = true;
        goto L7
    L14:
        if (r2 == true) goto L17;
        this.s.c(r0.e(TimeUnit.NANOSECONDS));
        return r9;
    L17:
        this.s.e(r0.e(TimeUnit.NANOSECONDS));
        String r10 = String.valueOf(r8);
        StringBuilder r11 = new StringBuilder(r10.length() + 42);
        r11.append(r10);
        r11.append(" returned null keys or values from loadAll");
        throw new CacheLoader.InvalidCacheLoadException(r11.toString());
    L19:
        this.s.e(r0.e(TimeUnit.NANOSECONDS));
        String r12 = String.valueOf(r8);
        StringBuilder r13 = new StringBuilder(r12.length() + 31);
        r13.append(r12);
        r13.append(" returned null map from loadAll");
        throw new CacheLoader.InvalidCacheLoadException(r13.toString());
    L21:
        th = th;
        r1 = false;
    L38:
        if (r1 == true) goto L40;
        this.s.e(r0.e(TimeUnit.NANOSECONDS));
    L40:
        throw th;
    L29:
        e = move-exception;
        throw new UncheckedExecutionException(e);     // Catch: Throwable -> L21
    L32:
        e = move-exception;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L21
        throw new ExecutionException(e);     // Catch: Throwable -> L21
    L23:
        e = move-exception;
        throw new ExecutionError(e);     // Catch: Throwable -> L21
    L35:
        e = move-exception;
        throw e;     // Catch: Throwable -> L37
    L37:
        th = th;
    L26:
        e = move-exception;
        throw new ExecutionException(e);     // Catch: Throwable -> L21
    }

    long x() {
        Segment<K, V>[] r0 = this.c;
        long r2 = 0;
        int r4 = 0;
    L4:
        if (r4 >= r0.length) goto L6;
        r2 = r2 + ((long) Math.max(0, r0[r4].count));
        r4 = r4 + 1;
        goto L4
    L6:
        return r2;
    }

    final Segment<K, V>[] y(int r1) {
        return new Segment[r1];
    }
}
