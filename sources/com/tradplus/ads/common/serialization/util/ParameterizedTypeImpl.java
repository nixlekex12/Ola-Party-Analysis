package com.tradplus.ads.common.serialization.util;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class ParameterizedTypeImpl implements ParameterizedType {
    private final Type[] actualTypeArguments;
    private final Type ownerType;
    private final Type rawType;

    public ParameterizedTypeImpl(Type[] r1, Type r2, Type r3) {
        this.actualTypeArguments = r1;
        this.ownerType = r2;
        this.rawType = r3;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L28:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L28;
        ParameterizedTypeImpl r6 = (ParameterizedTypeImpl) r5;
        if (Arrays.equals(this.actualTypeArguments, r6.actualTypeArguments) == true) goto L13;
        return false;
    L13:
        Type r2 = this.ownerType;
        if (r2 == null) goto L19;
        if (r2.equals(r6.ownerType) == false) goto L20;
    L21:
        Type r3 = this.rawType;
        Type r7 = r6.rawType;
        if (r3 != null) goto L29;
        if (r7 == null) goto L30;
        return false;
    L30:
        return true;
    L29:
        return r3.equals(r7);
    L20:
        return false;
    L19:
        if (r6.ownerType == null) goto L21;
        goto L20
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.actualTypeArguments;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.ownerType;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.rawType;
    }

    public int hashCode() {
        Type[] r0 = this.actualTypeArguments;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = Arrays.hashCode(r0);
    L6:
        int r3 = r2 * 31;
        Type r4 = this.ownerType;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        Type r7 = this.rawType;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        return r6 + r1;
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }
}
