package com.duowan.hiyo.dress.innner.service;

import com.duowan.hiyo.dress.base.bean.DressUpItem;
import commodity.CommodityType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends com.duowan.hiyo.virtualmall.resource.a {
    public c(long r1, int r3) {
        if (r3 != 0) goto L4;
        r3 = CommodityType.CommodityTypePersonalDecorate.getValue();
    L4:
        super(r1, r3);
    }

    public c(long r2, @NotNull CommodityType r4) {
        Intrinsics.checkNotNullParameter(r4, "category");
        this(r2, r4.getValue());
    }

    public final boolean c(@NotNull DressUpItem r6) {
        Intrinsics.checkNotNullParameter(r6, "dressItem");
        if (b() == r6.getId()) goto L5;
    L7:
        return false;
    L5:
        if (a() != r6.getCategory()) goto L7;
        return true;
    }
}
