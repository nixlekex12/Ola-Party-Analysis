package com.hiyo.hgimage;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @NotNull
    public static final d a = null;

    @NotNull
    private static final ConcurrentHashMap<HGImageModuleDef, Object> b = null;

    static {
        a = new d();
        b = new ConcurrentHashMap();
    }

    private d() {
    }

    public final boolean a(@NotNull HGImageModuleDef r2) {
        Intrinsics.checkNotNullParameter(r2, "module");
        return b.containsKey(r2);
    }

    public final void b(@NotNull HGImageModuleDef r2) {
        Intrinsics.checkNotNullParameter(r2, "module");
        b.put(r2, this);
    }
}
