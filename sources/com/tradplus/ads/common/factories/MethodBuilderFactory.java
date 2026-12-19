package com.tradplus.ads.common.factories;

import com.tradplus.ads.common.util.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public class MethodBuilderFactory {
    protected static MethodBuilderFactory instance;

    static {
        instance = new MethodBuilderFactory();
    }

    public MethodBuilderFactory() {
    }

    public static Reflection.MethodBuilder create(Object r1, String r2) {
        return instance.internalCreate(r1, r2);
    }

    @Deprecated
    public static void setInstance(MethodBuilderFactory r0) {
        instance = r0;
    }

    protected Reflection.MethodBuilder internalCreate(Object r2, String r3) {
        return new Reflection.MethodBuilder(r2, r3);
    }
}
