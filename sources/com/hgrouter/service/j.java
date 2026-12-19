package com.hgrouter.service;

import com.hgrouter.annotation.NewInstance;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    @NotNull
    private final ConcurrentHashMap<Class<?>, Object> a;

    public j() {
        this.a = new ConcurrentHashMap();
    }

    @Nullable
    public final <T> T a(@NotNull Class<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        return (T) this.a.get(r2);
    }

    @Nullable
    public final <T> T b(@NotNull Class<T> r4, T r5) {
        Intrinsics.checkNotNullParameter(r4, "clazz");
        if (r4.isAnnotationPresent(NewInstance.class) == false) goto L6;
        return r5;
    L6:
        if (this.a.containsKey(r4) == true) goto L8;
        if (r5 == null) goto L15;
        this.a.put(r4, r5);
        return r5;
    L15:
        return r5;
    L8:
        if (Intrinsics.c(this.a.get(r4), r5) == true) goto L14;
        com.yy.base.a.h("SingletonPool", new IllegalStateException("service already exists: " + r4 + "， old " + this.a.get(r4) + ", new " + r5));
    L14:
        return (T) this.a.get(r4);
    }
}
