package com.duowan.hiyo.dress.innner.service;

import com.duowan.hiyo.dress.base.bean.DressUpItem;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    @NotNull
    private final DressUpItem a;

    @NotNull
    private final CommodityItem b;

    public e(@NotNull DressUpItem r2, @NotNull CommodityItem r3) {
        Intrinsics.checkNotNullParameter(r2, "dressItem");
        Intrinsics.checkNotNullParameter(r3, "commodityItem");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final CommodityItem a() {
        return this.b;
    }

    @NotNull
    public final DressUpItem b() {
        return this.a;
    }
}
