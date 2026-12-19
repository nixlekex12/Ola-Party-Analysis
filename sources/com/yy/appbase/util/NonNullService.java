package com.yy.appbase.util;

import com.hgrouter.service.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class NonNullService<T extends com.hgrouter.service.b> {

    @NotNull
    private final kotlin.reflect.c<T> a;

    @NotNull
    private final kotlin.j b;

    public NonNullService(@NotNull kotlin.reflect.c<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        this.a = r2;
        this.b = kotlin.k.b(new NonNullService$service$2(this));
    }

    public static final /* synthetic */ kotlin.reflect.c a(NonNullService r0) {
        return r0.a;
    }

    private final T b() {
        Object r0 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-service>(...)");
        return (T) r0;
    }

    @NotNull
    public final T c(@NotNull Object r2, @NotNull kotlin.reflect.l<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "thisRef");
        Intrinsics.checkNotNullParameter(r3, "property");
        return (T) b();
    }
}
