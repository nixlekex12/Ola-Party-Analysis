package com.duowan.hiyo.dress.base.bean;

import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    private final DressUpItem a;
    private final long b;

    @NotNull
    private final CommodityItem c;

    public a(@NotNull DressUpItem r2, long r3, @NotNull CommodityItem r5) {
        Intrinsics.checkNotNullParameter(r2, "dressItem");
        Intrinsics.checkNotNullParameter(r5, "commodity");
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    @NotNull
    public final CommodityItem a() {
        return this.c;
    }

    public final long b() {
        return this.b;
    }
}
