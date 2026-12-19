package com.yy.hiyo.cp.base.bean;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.couples.CoupleInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    @NotNull
    private final CoupleInfo a;
    private final int b;

    public f(@NotNull CoupleInfo r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final CoupleInfo a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }
}
