package com.yy.hiyo.wallet.base.revenue.gift.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends d {
    private long p;

    @NotNull
    private List<Long> q;

    public c(@NotNull d.b r2) {
        Intrinsics.checkNotNullParameter(r2, "builder");
        super(r2);
        this.q = new ArrayList();
    }

    @NotNull
    public final List<Long> E() {
        return this.q;
    }

    public final void F(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.q = r2;
    }

    public final void G(long r1) {
        this.p = r1;
    }
}
