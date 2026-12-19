package com.google.common.reflect;

import com.google.common.base.o;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
abstract class c<T> {
    c() {
    }

    final Type capture() {
        Type r0 = getClass().getGenericSuperclass();
        o.k(r0 instanceof ParameterizedType, "%s isn't parameterized", r0);
        return ((ParameterizedType) r0).getActualTypeArguments()[0];
    }
}
