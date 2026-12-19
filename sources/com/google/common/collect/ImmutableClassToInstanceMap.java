package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class ImmutableClassToInstanceMap<B> extends v<Class<? extends B>, B> implements Serializable {
    private static final ImmutableClassToInstanceMap<Object> EMPTY = null;
    private final ImmutableMap<Class<? extends B>, B> delegate;

    static /* synthetic */ class a {
    }

    public static final class b<B> {
        private final ImmutableMap.b<Class<? extends B>, B> a;

        public b() {
            this.a = ImmutableMap.builder();
        }

        private static <B, T extends B> T b(Class<T> r0, B r1) {
            return (T) com.google.common.primitives.d.d(r0).cast(r1);
        }

        public ImmutableClassToInstanceMap<B> a() {
            ImmutableMap<Class<? extends B>, B> r0 = this.a.d();
            if (r0.isEmpty() == false) goto L7;
            return ImmutableClassToInstanceMap.of();
        L7:
            return new ImmutableClassToInstanceMap(r0, null);
        }

        @CanIgnoreReturnValue
        public <T extends B> b<B> c(Map<? extends Class<? extends T>, ? extends T> r4) {
            Iterator<Map.Entry<? extends Class<? extends T>, ? extends T>> r5 = r4.entrySet().iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            Map.Entry<? extends Class<? extends T>, ? extends T> r0 = r5.next();
            Class r1 = r0.getKey();
            T r2 = r0.getValue();
            ImmutableMap.b<Class<? extends B>, B> r3 = this.a;
            Object r6 = b(r1, r2);
            r3.g((Class<? extends B>) r1, (B) r6);
            goto L4
        L6:
            return this;
        }
    }

    static {
        EMPTY = new ImmutableClassToInstanceMap(ImmutableMap.of());
    }

    private ImmutableClassToInstanceMap(ImmutableMap<Class<? extends B>, B> r1) {
        this.delegate = r1;
    }

    /* synthetic */ ImmutableClassToInstanceMap(ImmutableMap r1, a r2) {
        this(r1);
    }

    public static <B> b<B> builder() {
        return new b();
    }

    public static <B, S extends B> ImmutableClassToInstanceMap<B> copyOf(Map<? extends Class<? extends S>, ? extends S> r1) {
        if ((r1 instanceof ImmutableClassToInstanceMap) == false) goto L7;
        return (ImmutableClassToInstanceMap) r1;
    L7:
        return new b().c(r1).a();
    }

    public static <B> ImmutableClassToInstanceMap<B> of() {
        return (ImmutableClassToInstanceMap<B>) EMPTY;
    }

    public static <B, T extends B> ImmutableClassToInstanceMap<B> of(Class<T> r0, T r1) {
        return new ImmutableClassToInstanceMap(ImmutableMap.of(r0, r1));
    }

    @Override // com.google.common.collect.v, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.v, com.google.common.collect.z
    protected Map<Class<? extends B>, B> delegate() {
        return this.delegate;
    }

    @CheckForNull
    public <T extends B> T getInstance(Class<T> r2) {
        return this.delegate.get(com.google.common.base.o.p(r2));
    }

    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public <T extends B> T putInstance(Class<T> r1, T r2) {
        throw new UnsupportedOperationException();
    }

    Object readResolve() {
        if (isEmpty() == false) goto L6;
        return of();
    L6:
        return this;
    }
}
