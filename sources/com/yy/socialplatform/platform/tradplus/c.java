package com.yy.socialplatform.platform.tradplus;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c {

    @NotNull
    private final Context a;

    public c(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        this.a = r2;
    }

    @NotNull
    protected final Context a() {
        return this.a;
    }
}
