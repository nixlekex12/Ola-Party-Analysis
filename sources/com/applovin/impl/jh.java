package com.applovin.impl;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
abstract class jh {
    static Map a() {
        return u3.a();
    }

    static Object[] a(Object[] r0, int r1) {
        return (Object[]) Array.newInstance(r0.getClass().getComponentType(), r1);
    }

    static Object[] a(Object[] r0, int r1, int r2, Object[] r3) {
        return Arrays.copyOfRange(r0, r1, r2, r3.getClass());
    }
}
