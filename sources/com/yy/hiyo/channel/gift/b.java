package com.yy.hiyo.channel.gift;

import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.hgrouter.service.b {
    void Cx();

    void TC(@Nullable com.yy.base.callback.a<PackageGiftInfo> r1);

    @NotNull
    a dt();

    boolean dz();

    @NotNull
    GiftMenuData h4();

    void m2(@NotNull String r1);

    void yC(@NotNull String r1, int r2);
}
