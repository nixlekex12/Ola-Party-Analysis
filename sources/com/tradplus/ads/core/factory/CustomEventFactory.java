package com.tradplus.ads.core.factory;

import com.tradplus.ads.base.adapter.TPBaseAdapter;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes4.dex */
public class CustomEventFactory {
    private static CustomEventFactory instance;

    static {
        instance = new CustomEventFactory();
    }

    public CustomEventFactory() {
    }

    public static synchronized TPBaseAdapter create(String r2) {
        monitor-enter(CustomEventFactory.class);
        TPBaseAdapter r3 = instance.internalCreate(r2);     // Catch: Throwable -> L7
        monitor-exit(CustomEventFactory.class);
        return r3;
    L7:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public static void setInstance(CustomEventFactory r0) {
        instance = r0;
    }

    protected TPBaseAdapter internalCreate(String r2) {
        Constructor r3 = Class.forName(r2).asSubclass(TPBaseAdapter.class).getDeclaredConstructor(null);
        r3.setAccessible(true);
        return (TPBaseAdapter) r3.newInstance(new Object[0]);
    }
}
