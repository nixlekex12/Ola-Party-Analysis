package com.yy.hiidostatis.provider;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes5.dex */
public final enum GlobalProvider extends Enum<GlobalProvider> {
    private static final /* synthetic */ GlobalProvider[] $VALUES = null;
    public static final GlobalProvider instance = null;
    private ConcurrentMap<Class, d> classProvider;
    private ConcurrentMap<String, d> nameProvider;

    static {
        GlobalProvider r0 = new GlobalProvider("instance", 0);
        instance = r0;
        $VALUES = new GlobalProvider[]{r0};
    }

    private GlobalProvider(String r1, int r2) {
        super(r1, r2);
        this.classProvider = new ConcurrentHashMap();
        this.nameProvider = new ConcurrentHashMap();
    }

    public static GlobalProvider valueOf(String r1) {
        return (GlobalProvider) Enum.valueOf(GlobalProvider.class, r1);
    }

    public static GlobalProvider[] values() {
        return (GlobalProvider[]) $VALUES.clone();
    }

    public <T> T get(Class r2, b r3) {
        d r4 = this.classProvider.get(r2);
        if (r4 != null) goto L5;
        return null;
    L5:
        return (T) r4.a(r3);
    }

    public <T> T get(String r2, b r3) {
        d r4 = this.nameProvider.get(r2);
        if (r4 != null) goto L5;
        return null;
    L5:
        return (T) r4.a(r3);
    }

    public void registerProvider(Class r2, d r3) {
        this.classProvider.put(r2, r3);
    }

    public void registerProvider(String r2, d r3) {
        this.nameProvider.put(r2, r3);
    }
}
