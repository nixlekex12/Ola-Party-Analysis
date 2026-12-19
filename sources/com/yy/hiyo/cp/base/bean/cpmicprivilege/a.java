package com.yy.hiyo.cp.base.bean.cpmicprivilege;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final List<c> c;

    public a(long r2, @NotNull String r4, @NotNull List<c> r5) {
        Intrinsics.checkNotNullParameter(r4, "tabId");
        Intrinsics.checkNotNullParameter(r5, "giftResList");
        this.a = r2;
        this.b = r4;
        this.c = r5;
    }

    @NotNull
    public final List<c> a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }
}
