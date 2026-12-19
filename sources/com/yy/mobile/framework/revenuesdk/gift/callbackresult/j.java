package com.yy.mobile.framework.revenuesdk.gift.callbackresult;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class j {
    private int a;

    @NotNull
    private String b;
    private long c;

    @Nullable
    private List<com.yy.mobile.framework.revenuesdk.gift.bean.d> d;

    public j() {
        this.b = "";
    }

    public final void a(int r1) {
        this.a = r1;
    }

    public final void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void c(long r1) {
        this.c = r1;
    }

    public final void d(@Nullable List<com.yy.mobile.framework.revenuesdk.gift.bean.d> r1) {
        this.d = r1;
    }
}
