package com.google.gson.internal;

import com.google.gson.JsonIOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private final Map<Type, com.google.gson.g<?>> a;
    private final com.google.gson.internal.reflect.b b;

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.gson.internal.b$b, reason: collision with other inner class name */
    class C0382b<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ b a;

        C0382b(b r1) {
            this.a = r1;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) new LinkedTreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class e<T> implements com.google.gson.internal.f<T> {
        private final com.google.gson.internal.j a;
        final /* synthetic */ Class b;
        final /* synthetic */ Type c;
        final /* synthetic */ b d;

        e(b r1, Class r2, Type r3) {
            this.d = r1;
            this.b = r2;
            this.c = r3;
            this.a = com.google.gson.internal.j.b();
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) this.a.c(this.b);
        L4:
            e = move-exception;
            throw new RuntimeException("Unable to invoke no-args constructor for " + this.c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class f<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ com.google.gson.g a;
        final /* synthetic */ Type b;
        final /* synthetic */ b c;

        f(b r1, com.google.gson.g r2, Type r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) this.a.a(this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class g<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ com.google.gson.g a;
        final /* synthetic */ Type b;
        final /* synthetic */ b c;

        g(b r1, com.google.gson.g r2, Type r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) this.a.a(this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class h<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ Constructor a;
        final /* synthetic */ b b;

        h(b r1, Constructor r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) this.a.newInstance(null);
        L5:
            e = move-exception;
            throw new AssertionError(e);
        L11:
            e = move-exception;
            throw new RuntimeException("Failed to invoke " + this.a + " with no args", e);
        L8:
            e = move-exception;
            throw new RuntimeException("Failed to invoke " + this.a + " with no args", e.getTargetException());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class i<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ b a;

        i(b r1) {
            this.a = r1;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class j<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ Type a;
        final /* synthetic */ b b;

        j(b r1, Type r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            Type r0 = this.a;
            if ((r0 instanceof ParameterizedType) == false) goto L11;
            Type r1 = ((ParameterizedType) r0).getActualTypeArguments()[0];
            if ((r1 instanceof Class) == false) goto L9;
            return (T) EnumSet.noneOf((Class) r1);
        L9:
            throw new JsonIOException("Invalid EnumSet type: " + this.a.toString());
        L11:
            throw new JsonIOException("Invalid EnumSet type: " + this.a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class k<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ b a;

        k(b r1) {
            this.a = r1;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class l<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ b a;

        l(b r1) {
            this.a = r1;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class m<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ b a;

        m(b r1) {
            this.a = r1;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class n<T> implements com.google.gson.internal.f<T> {
        final /* synthetic */ b a;

        n(b r1) {
            this.a = r1;
        }

        @Override // com.google.gson.internal.f
        public T construct() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    public b(Map<Type, com.google.gson.g<?>> r2) {
        this.b = com.google.gson.internal.reflect.b.a();
        this.a = r2;
    }

    private <T> com.google.gson.internal.f<T> b(Class<? super T> r2) {
        Constructor<? super T> r3 = r2.getDeclaredConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L8
        if (r3.isAccessible() == true) goto L6;
        this.b.b(r3);     // Catch: NoSuchMethodException -> L8
    L6:
        return new h(this, r3);
    L8:
        return null;
    }

    private <T> com.google.gson.internal.f<T> c(Type r2, Class<? super T> r3) {
        if (Collection.class.isAssignableFrom(r3) == false) goto L23;
        if (SortedSet.class.isAssignableFrom(r3) == false) goto L9;
        return new i(this);
    L9:
        if (EnumSet.class.isAssignableFrom(r3) == false) goto L13;
        return new j(this, r2);
    L13:
        if (Set.class.isAssignableFrom(r3) == false) goto L17;
        return new k(this);
    L17:
        if (Queue.class.isAssignableFrom(r3) == false) goto L21;
        return new l(this);
    L21:
        return new m(this);
    L23:
        if (Map.class.isAssignableFrom(r3) == true) goto L25;
        return null;
    L25:
        if (ConcurrentNavigableMap.class.isAssignableFrom(r3) == false) goto L29;
        return new n(this);
    L29:
        if (ConcurrentMap.class.isAssignableFrom(r3) == false) goto L33;
        return new a(this);
    L33:
        if (SortedMap.class.isAssignableFrom(r3) == false) goto L37;
        return new C0382b(this);
    L37:
        if ((r2 instanceof ParameterizedType) == false) goto L43;
        if (String.class.isAssignableFrom(com.google.gson.reflect.a.get(((ParameterizedType) r2).getActualTypeArguments()[0]).getRawType()) == true) goto L43;
        return new c(this);
    L43:
        return new d(this);
    }

    private <T> com.google.gson.internal.f<T> d(Type r2, Class<? super T> r3) {
        return new e(this, r3, r2);
    }

    public <T> com.google.gson.internal.f<T> a(com.google.gson.reflect.a<T> r3) {
        Type r0 = r3.getType();
        Class<? super T> r4 = r3.getRawType();
        com.google.gson.g<?> r1 = this.a.get(r0);
        if (r1 != null) goto L5;
        com.google.gson.g<?> r2 = this.a.get(r4);
        if (r2 != null) goto L9;
        com.google.gson.internal.f<T> r5 = b(r4);
        if (r5 == null) goto L13;
        return r5;
    L13:
        com.google.gson.internal.f<T> r6 = c(r0, r4);
        if (r6 == null) goto L17;
        return r6;
    L17:
        return d(r0, r4);
    L9:
        return new g(this, r2, r0);
    L5:
        return new f(this, r1, r0);
    }

    public String toString() {
        return this.a.toString();
    }
}
