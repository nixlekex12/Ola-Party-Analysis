package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class MutableClassToInstanceMap<B> extends v<Class<? extends B>, B> implements Serializable {
    private final Map<Class<? extends B>, B> delegate;

    private static final class SerializedForm<B> implements Serializable {
        private static final long serialVersionUID = 0;
        private final Map<Class<? extends B>, B> backingMap;

        SerializedForm(Map<Class<? extends B>, B> r1) {
            this.backingMap = r1;
        }

        Object readResolve() {
            return MutableClassToInstanceMap.create(this.backingMap);
        }
    }

    class a extends w<Class<? extends B>, B> {
        final /* synthetic */ Map.Entry a;

        a(Map.Entry r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.w
        protected Map.Entry<Class<? extends B>, B> a() {
            return this.a;
        }

        @Override // com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return a();
        }

        @Override // com.google.common.collect.w, java.util.Map.Entry
        public B setValue(B r2) {
            return (B) super.setValue(MutableClassToInstanceMap.access$000(getKey(), r2));
        }
    }

    class b extends b0<Map.Entry<Class<? extends B>, B>> {
        final /* synthetic */ MutableClassToInstanceMap a;

        class a extends e1<Map.Entry<Class<? extends B>, B>, Map.Entry<Class<? extends B>, B>> {
            a(b r1, Iterator r2) {
                super(r2);
            }

            @Override // com.google.common.collect.e1
            /* bridge */ /* synthetic */ Object a(Object r1) {
                return b((Map.Entry) r1);
            }

            Map.Entry<Class<? extends B>, B> b(Map.Entry<Class<? extends B>, B> r1) {
                return MutableClassToInstanceMap.checkedEntry(r1);
            }
        }

        b(MutableClassToInstanceMap r1) {
            this.a = r1;
        }

        @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.collect.b0, com.google.common.collect.s, com.google.common.collect.z
        protected Set<Map.Entry<Class<? extends B>, B>> delegate() {
            return this.a.delegate().entrySet();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<Class<? extends B>, B>> iterator() {
            return new a(this, delegate().iterator());
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.s, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] r1) {
            return (T[]) standardToArray(r1);
        }
    }

    private MutableClassToInstanceMap(Map<Class<? extends B>, B> r1) {
        this.delegate = (Map) com.google.common.base.o.p(r1);
    }

    static /* synthetic */ Object access$000(Class r0, Object r1) {
        return cast(r0, r1);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    private static <B, T extends B> T cast(Class<T> r0, @CheckForNull B r1) {
        return (T) com.google.common.primitives.d.d(r0).cast(r1);
    }

    static <B> Map.Entry<Class<? extends B>, B> checkedEntry(Map.Entry<Class<? extends B>, B> r1) {
        return new a(r1);
    }

    public static <B> MutableClassToInstanceMap<B> create() {
        return new MutableClassToInstanceMap(new HashMap());
    }

    public static <B> MutableClassToInstanceMap<B> create(Map<Class<? extends B>, B> r1) {
        return new MutableClassToInstanceMap(r1);
    }

    private Object writeReplace() {
        return new SerializedForm(delegate());
    }

    @Override // com.google.common.collect.v, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.v, com.google.common.collect.z
    protected Map<Class<? extends B>, B> delegate() {
        return this.delegate;
    }

    @Override // com.google.common.collect.v, java.util.Map
    public Set<Map.Entry<Class<? extends B>, B>> entrySet() {
        return new b(this);
    }

    @CheckForNull
    public <T extends B> T getInstance(Class<T> r2) {
        return (T) cast(r2, get(r2));
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public B put(Class<? extends B> r1, B r2) {
        return (B) super.put(r1, cast(r1, r2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.v, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public /* bridge */ /* synthetic */ Object put(Object r1, Object r2) {
        return put((Class) r1, r2);
    }

    @Override // com.google.common.collect.v, java.util.Map
    public void putAll(Map<? extends Class<? extends B>, ? extends B> r4) {
        LinkedHashMap r0 = new LinkedHashMap(r4);
        Iterator r5 = r0.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry r1 = (Map.Entry) r5.next();
        cast((Class) r1.getKey(), r1.getValue());
        goto L4
    L6:
        super.putAll(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CanIgnoreReturnValue
    @CheckForNull
    public <T extends B> T putInstance(Class<T> r1, T r2) {
        return (T) cast(r1, put(r1, r2));
    }
}
