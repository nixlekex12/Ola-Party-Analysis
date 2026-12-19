package com.facebook.ads.redexgen.X;

import java.lang.reflect.Proxy;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C5M {
    public static <T> T A00(T impl, Class<T> clazz) {
        ClassLoader r3 = impl.getClass().getClassLoader();
        return clazz.cast(Proxy.newProxyInstance(r3, new Class[]{clazz}, new C5L(impl, r3)));
    }
}
