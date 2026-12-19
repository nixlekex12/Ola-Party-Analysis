package com.yy.hiyo.game.service;

import com.yy.appbase.data.SubAccountDBBean;
import java.util.List;
import net.ihago.base.api.subaccount.GetMySubAccountInfoResp;
import net.ihago.base.api.subaccount.GetMySubAccountsResp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface p extends com.hgrouter.service.b {
    void It(@NotNull String r1, @NotNull String r2, @Nullable b0 r3);

    void Qx(@Nullable com.yy.hiyo.game.service.callback.f r1);

    void Yv(@NotNull String r1, @Nullable b0 r2, int r3);

    void Zp(@Nullable com.yy.appbase.callback.b<GetMySubAccountsResp> r1);

    void ee(@NotNull String r1, @Nullable b0 r2);

    void th(@NotNull String r1, boolean r2);

    void ti(@NotNull List<String> r1, @Nullable com.yy.appbase.callback.b<List<SubAccountDBBean>> r2);

    void zw(@NotNull String r1, @NotNull com.yy.appbase.callback.b<GetMySubAccountInfoResp> r2);
}
