package com.bykv.vk.openvk.preload.a.b;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private final Map<Type, com.bykv.vk.openvk.preload.a.h<?>> a;
    private final com.bykv.vk.openvk.preload.a.b.b.b b;

    public c(Map<Type, com.bykv.vk.openvk.preload.a.h<?>> r2) {
        this.b = com.bykv.vk.openvk.preload.a.b.b.b.a();
        this.a = r2;
    }

    private <T> i<T> a(Class<? super T> r2) {
        final Constructor<? super T> r3 = r2.getDeclaredConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L8
        if (r3.isAccessible() == true) goto L6;
        this.b.a(r3);     // Catch: NoSuchMethodException -> L8
    L6:
        return new AnonymousClass8(this, r3);
    L8:
        return null;
    }

    public final <T> i<T> a(com.bykv.vk.openvk.preload.a.c.a<T> r5) {
        final Type r0 = r5.c;
        final Class<? super T> r6 = r5.b;
        final com.bykv.vk.openvk.preload.a.h<?> r1 = this.a.get(r0);
        if (r1 != null) goto L5;
        final com.bykv.vk.openvk.preload.a.h<?> r2 = this.a.get(r6);
        if (r2 != null) goto L9;
        i<T> r3 = a(r6);
        if (r3 == null) goto L14;
        return r3;
    L14:
        if (Collection.class.isAssignableFrom(r6) == false) goto L29;
        if (SortedSet.class.isAssignableFrom(r6) == false) goto L19;
        i<T> r4 = new AnonymousClass9(this);
    L46:
        if (r4 == null) goto L49;
        return r4;
    L49:
        return new AnonymousClass6(this, r6, r0);
    L19:
        if (EnumSet.class.isAssignableFrom(r6) == false) goto L22;
        r4 = new AnonymousClass10(this, r0);
        goto L46
    L22:
        if (Set.class.isAssignableFrom(r6) == false) goto L25;
        r4 = new AnonymousClass11(this);
        goto L46
    L25:
        if (Queue.class.isAssignableFrom(r6) == false) goto L27;
        r4 = new AnonymousClass12(this);
        goto L46
    L27:
        r4 = new AnonymousClass13(this);
        goto L46
    L29:
        if (Map.class.isAssignableFrom(r6) == true) goto L31;
        r4 = null;
        goto L46
    L31:
        if (ConcurrentNavigableMap.class.isAssignableFrom(r6) == false) goto L34;
        r4 = new AnonymousClass14(this);
        goto L46
    L34:
        if (ConcurrentMap.class.isAssignableFrom(r6) == false) goto L37;
        r4 = new AnonymousClass2(this);
        goto L46
    L37:
        if (SortedMap.class.isAssignableFrom(r6) == false) goto L40;
        r4 = new AnonymousClass3(this);
        goto L46
    L40:
        if ((r0 instanceof ParameterizedType) == true) goto L42;
    L44:
        r4 = new AnonymousClass5(this);
        goto L46
    L42:
        if (String.class.isAssignableFrom(com.bykv.vk.openvk.preload.a.c.a.a(((ParameterizedType) r0).getActualTypeArguments()[0]).b) == true) goto L44;
        r4 = new AnonymousClass4(this);
        goto L46
    L9:
        return new AnonymousClass7(this, r2, r0);
    L5:
        return new AnonymousClass1(this, r1, r0);
    }

    public final String toString() {
        return this.a.toString();
    }
}
