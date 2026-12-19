package com.yy.appbase.util;

import com.hgrouter.service.b;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w<T extends com.hgrouter.service.b> {

    @NotNull
    private final Class<T> a;

    @Nullable
    private T b;

    public w(@NotNull Class<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        this.a = r2;
    }

    @Nullable
    public final T a(@NotNull Object r2, @NotNull kotlin.reflect.l<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "thisRef");
        Intrinsics.checkNotNullParameter(r3, "property");
        if (this.b != null) goto L15;
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L6:
        if (this.b != null) goto L8;
        this.b = (T) ServiceManagerProxy.getService(this.a);     // Catch: Throwable -> L11
    L8:
        Unit r4 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
    L15:
        return this.b;
    }
}
