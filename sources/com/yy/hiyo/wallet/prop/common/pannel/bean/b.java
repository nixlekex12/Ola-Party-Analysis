package com.yy.hiyo.wallet.prop.common.pannel.bean;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    private final GiftItemInfo a;
    private final boolean b;

    public b(@NotNull GiftItemInfo r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "giftItemInfo");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final GiftItemInfo a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }
}
