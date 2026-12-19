package com.google.common.reflect;

import com.google.common.collect.Sets;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
abstract class g {
    private final Set<Type> a;

    g() {
        this.a = Sets.c();
    }

    public final void a(Type... r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L30;
        Type r2 = r5[r1];
        if (r2 == null) goto L29;
        if (this.a.add(r2) == false) goto L29;
    L26:
        th = move-exception;
        this.a.remove(r2);
        throw th;
    L10:
        if ((r2 instanceof TypeVariable) == false) goto L13;
        e((TypeVariable) r2);     // Catch: Throwable -> L26
        goto L29
    L13:
        if ((r2 instanceof WildcardType) == false) goto L16;
        f((WildcardType) r2);     // Catch: Throwable -> L26
        goto L29
    L16:
        if ((r2 instanceof ParameterizedType) == false) goto L19;
        d((ParameterizedType) r2);     // Catch: Throwable -> L26
        goto L29
    L19:
        if ((r2 instanceof Class) == false) goto L22;
        b((Class) r2);     // Catch: Throwable -> L26
        goto L29
    L22:
        if ((r2 instanceof GenericArrayType) == false) goto L24;
        c((GenericArrayType) r2);     // Catch: Throwable -> L26
        goto L29
    L24:
        String r3 = String.valueOf(r2);     // Catch: Throwable -> L26
        StringBuilder r4 = new StringBuilder(r3.length() + 14);     // Catch: Throwable -> L26
        r4.append("Unknown type: ");     // Catch: Throwable -> L26
        r4.append(r3);     // Catch: Throwable -> L26
        throw new AssertionError(r4.toString());     // Catch: Throwable -> L26
    L29:
        r1 = r1 + 1;
        goto L3
    }

    void b(Class<?> r1) {
    }

    void c(GenericArrayType r1) {
    }

    void d(ParameterizedType r1) {
    }

    abstract void e(TypeVariable<?> r1);

    abstract void f(WildcardType r1);
}
