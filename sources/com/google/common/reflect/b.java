package com.google.common.reflect;

import com.google.common.base.o;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
public final class b {
    public static <T> T a(Class<T> r3, InvocationHandler r4) {
        o.p(r4);
        o.k(r3.isInterface(), "%s is not an interface", r3);
        return r3.cast(Proxy.newProxyInstance(r3.getClassLoader(), new Class[]{r3}, r4));
    }
}
