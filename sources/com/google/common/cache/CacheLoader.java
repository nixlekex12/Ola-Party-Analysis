package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.o;
import com.google.common.base.s;
import com.google.common.util.concurrent.m;
import com.google.common.util.concurrent.n;
import com.google.errorprone.annotations.CheckReturnValue;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public abstract class CacheLoader<K, V> {

    private static final class FunctionToCacheLoader<K, V> extends CacheLoader<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final com.google.common.base.g<K, V> computingFunction;

        public FunctionToCacheLoader(com.google.common.base.g<K, V> r1) {
            this.computingFunction = (com.google.common.base.g) o.p(r1);
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(K r2) {
            return this.computingFunction.apply((K) o.p(r2));
        }
    }

    public static final class InvalidCacheLoadException extends RuntimeException {
        public InvalidCacheLoadException(String r1) {
            super(r1);
        }
    }

    private static final class SupplierToCacheLoader<V> extends CacheLoader<Object, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final s<V> computingSupplier;

        public SupplierToCacheLoader(s<V> r1) {
            this.computingSupplier = (s) o.p(r1);
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(Object r1) {
            o.p(r1);
            return this.computingSupplier.get();
        }
    }

    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
        UnsupportedLoadingOperationException() {
        }
    }

    class a extends CacheLoader<K, V> {
        final /* synthetic */ CacheLoader a;
        final /* synthetic */ Executor b;

        /* JADX INFO: renamed from: com.google.common.cache.CacheLoader$a$a, reason: collision with other inner class name */
        class CallableC0364a implements Callable<V> {
            final /* synthetic */ Object a;
            final /* synthetic */ Object b;
            final /* synthetic */ a c;

            CallableC0364a(a r1, Object r2, Object r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public V call() throws Exception {
                return this.c.a.reload(this.a, this.b).get();
            }
        }

        a(CacheLoader r1, Executor r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.google.common.cache.CacheLoader
        public V load(K r2) throws Exception {
            return (V) this.a.load(r2);
        }

        @Override // com.google.common.cache.CacheLoader
        public Map<K, V> loadAll(Iterable<? extends K> r2) throws Exception {
            return this.a.loadAll(r2);
        }

        @Override // com.google.common.cache.CacheLoader
        public m<V> reload(K r2, V r3) throws Exception {
            n r4 = n.a(new CallableC0364a(this, r2, r3));
            this.b.execute(r4);
            return r4;
        }
    }

    protected CacheLoader() {
    }

    @CheckReturnValue
    @GwtIncompatible
    public static <K, V> CacheLoader<K, V> asyncReloading(CacheLoader<K, V> r1, Executor r2) {
        o.p(r1);
        o.p(r2);
        return new a(r1, r2);
    }

    @CheckReturnValue
    public static <K, V> CacheLoader<K, V> from(com.google.common.base.g<K, V> r1) {
        return new FunctionToCacheLoader(r1);
    }

    @CheckReturnValue
    public static <V> CacheLoader<Object, V> from(s<V> r1) {
        return new SupplierToCacheLoader(r1);
    }

    public abstract V load(K r1) throws Exception;

    public Map<K, V> loadAll(Iterable<? extends K> r1) throws Exception {
        throw new UnsupportedLoadingOperationException();
    }

    @GwtIncompatible
    public m<V> reload(K r1, V r2) throws Exception {
        o.p(r1);
        o.p(r2);
        return com.google.common.util.concurrent.h.c(load(r1));
    }
}
