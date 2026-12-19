package com.google.common.primitives;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.o;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class d {
    private static final Map<Class<?>, Class<?>> a = null;
    private static final Map<Class<?>, Class<?>> b = null;

    static {
        LinkedHashMap r0 = new LinkedHashMap(16);
        LinkedHashMap r2 = new LinkedHashMap(16);
        a(r0, r2, Boolean.TYPE, Boolean.class);
        a(r0, r2, Byte.TYPE, Byte.class);
        a(r0, r2, Character.TYPE, Character.class);
        a(r0, r2, Double.TYPE, Double.class);
        a(r0, r2, Float.TYPE, Float.class);
        a(r0, r2, Integer.TYPE, Integer.class);
        a(r0, r2, Long.TYPE, Long.class);
        a(r0, r2, Short.TYPE, Short.class);
        a(r0, r2, Void.TYPE, Void.class);
        a = Collections.unmodifiableMap(r0);
        b = Collections.unmodifiableMap(r2);
    }

    private static void a(Map<Class<?>, Class<?>> r0, Map<Class<?>, Class<?>> r1, Class<?> r2, Class<?> r3) {
        r0.put(r2, r3);
        r1.put(r3, r2);
    }

    public static Set<Class<?>> b() {
        return b.keySet();
    }

    public static <T> Class<T> c(Class<T> r1) {
        o.p(r1);
        Class<T> r0 = (Class) b.get(r1);
        if (r0 != null) goto L6;
        return r1;
    L6:
        return r0;
    }

    public static <T> Class<T> d(Class<T> r1) {
        o.p(r1);
        Class<T> r0 = (Class) a.get(r1);
        if (r0 != null) goto L6;
        return r1;
    L6:
        return r0;
    }
}
