package com.hago.android.discover.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements m {

    @NotNull
    private final com.yy.hiyo.cactivity.base.bean.a a;
    private int b;

    public a(@NotNull com.yy.hiyo.cactivity.base.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, "actItem");
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.cactivity.base.bean.a a() {
        return this.a;
    }

    public final void b(int r1) {
        this.b = r1;
    }
}
