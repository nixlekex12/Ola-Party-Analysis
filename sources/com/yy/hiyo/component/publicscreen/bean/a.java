package com.yy.hiyo.component.publicscreen.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    private final CallbackType a;

    @NotNull
    private final List<Object> b;

    public a(@NotNull CallbackType r2, @NotNull List<? extends Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "params");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final List<Object> a() {
        return this.b;
    }

    @NotNull
    public final CallbackType b() {
        return this.a;
    }
}
