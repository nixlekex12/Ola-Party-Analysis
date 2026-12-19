package com.duowan.hiyo.dress.innner.business.mall.detail.validtime;

import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallItem;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.dressup.PriceItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class a {

    @NotNull
    private final MallItem a;

    @NotNull
    private final PriceItem b;

    @NotNull
    private final ItemUiState c;

    public a(@NotNull MallItem r2, @NotNull PriceItem r3, @NotNull ItemUiState r4) {
        Intrinsics.checkNotNullParameter(r2, "mallItem");
        Intrinsics.checkNotNullParameter(r3, "price");
        Intrinsics.checkNotNullParameter(r4, "itemUiState");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final ItemUiState a() {
        return this.c;
    }

    @NotNull
    public final MallItem b() {
        return this.a;
    }

    @NotNull
    public final PriceItem c() {
        return this.b;
    }
}
