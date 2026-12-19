package com.yy.appbase.callback;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<T> implements b<T> {
    public a() {
    }

    @Override // com.yy.appbase.callback.b
    public void O1(T r1, @NotNull Object... r2) {
        Intrinsics.checkNotNullParameter(r2, "ext");
    }

    @Override // com.yy.appbase.callback.b
    public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
        Intrinsics.checkNotNullParameter(r3, "ext");
    }
}
