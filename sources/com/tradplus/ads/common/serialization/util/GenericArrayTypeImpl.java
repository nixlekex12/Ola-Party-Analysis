package com.tradplus.ads.common.serialization.util;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class GenericArrayTypeImpl implements GenericArrayType {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Type genericComponentType;

    static {
    }

    public GenericArrayTypeImpl(Type r1) {
        this.genericComponentType = r1;
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof GenericArrayType) == true) goto L5;
        return false;
    L5:
        return this.genericComponentType.equals(((GenericArrayType) r2).getGenericComponentType());
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.genericComponentType;
    }

    public int hashCode() {
        return this.genericComponentType.hashCode();
    }

    public String toString() {
        Type r0 = getGenericComponentType();
        StringBuilder r1 = new StringBuilder();
        if ((r0 instanceof Class) == false) goto L5;
        String r2 = ((Class) r0).getName();
    L6:
        r1.append(r2);
        r1.append("[]");
        return r1.toString();
    L5:
        r2 = r0.toString();
        goto L6
    }
}
