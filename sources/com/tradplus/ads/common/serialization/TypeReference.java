package com.tradplus.ads.common.serialization;

import com.tradplus.ads.common.serialization.util.ParameterizedTypeImpl;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public class TypeReference<T> {
    public static final Type LIST_STRING = null;
    static ConcurrentMap<Type, Type> classTypeCache;
    protected final Type type;

    static {
        classTypeCache = new ConcurrentHashMap(16, 0.75f, 1);
        LIST_STRING = new AnonymousClass1().getType();
    }

    protected TypeReference() {
        Type r0 = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        Type r1 = classTypeCache.get(r0);
        if (r1 != null) goto L5;
        classTypeCache.putIfAbsent(r0, r0);
        r1 = classTypeCache.get(r0);
    L5:
        this.type = r1;
    }

    protected TypeReference(Type... r8) {
        Class<?> r0 = getClass();
        int r2 = 0;
        ParameterizedType r1 = (ParameterizedType) ((ParameterizedType) r0.getGenericSuperclass()).getActualTypeArguments()[0];
        Type r3 = r1.getRawType();
        Type[] r4 = r1.getActualTypeArguments();
        int r5 = 0;
    L4:
        if (r2 >= r4.length) goto L17;
        if ((r4[r2] instanceof TypeVariable) == true) goto L8;
    L10:
        Type r6 = r4[r2];
        if ((r6 instanceof GenericArrayType) == false) goto L13;
        r4[r2] = TypeUtils.checkPrimitiveArray((GenericArrayType) r6);
    L13:
        Type r7 = r4[r2];
        if ((r7 instanceof ParameterizedType) == false) goto L16;
        r4[r2] = handlerParameterizedType((ParameterizedType) r7, r8, r5);
    L16:
        r2 = r2 + 1;
        goto L4
    L8:
        if (r5 >= r8.length) goto L10;
        int r9 = r5 + 1;
        r4[r2] = r8[r5];
        r5 = r9;
        goto L10
    L17:
        ParameterizedTypeImpl r10 = new ParameterizedTypeImpl(r4, r0, r3);
        Type r11 = classTypeCache.get(r10);
        if (r11 != null) goto L20;
        classTypeCache.putIfAbsent(r10, r10);
        r11 = classTypeCache.get(r10);
    L20:
        this.type = r11;
    }

    private Type handlerParameterizedType(ParameterizedType r6, Type[] r7, int r8) {
        Class<?> r0 = getClass();
        Type r1 = r6.getRawType();
        Type[] r9 = r6.getActualTypeArguments();
        int r2 = 0;
    L4:
        if (r2 >= r9.length) goto L19;
        if ((r9[r2] instanceof TypeVariable) == true) goto L8;
    L10:
        Type r3 = r9[r2];
        if ((r3 instanceof GenericArrayType) == false) goto L13;
        r9[r2] = TypeUtils.checkPrimitiveArray((GenericArrayType) r3);
    L13:
        Type r4 = r9[r2];
        if ((r4 instanceof ParameterizedType) == true) goto L16;
        r2 = r2 + 1;
        goto L4
    L16:
        return handlerParameterizedType((ParameterizedType) r4, r7, r8);
    L8:
        if (r8 >= r7.length) goto L10;
        int r5 = r8 + 1;
        r9[r2] = r7[r8];
        r8 = r5;
        goto L10
    L19:
        return new ParameterizedTypeImpl(r9, r0, r1);
    }

    public static Type intern(ParameterizedTypeImpl r1) {
        Type r0 = classTypeCache.get(r1);
        if (r0 != null) goto L6;
        classTypeCache.putIfAbsent(r1, r1);
        return classTypeCache.get(r1);
    L6:
        return r0;
    }

    public Type getType() {
        return this.type;
    }
}
