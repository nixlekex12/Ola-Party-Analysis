package com.yy.hiyo.amongus.base;

import biz.CInfo;
import net.ihago.channel.srv.amongus.SeatReportType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface d extends com.hgrouter.service.b {
    void A4(@NotNull String r1, @NotNull f r2);

    void Ce(@Nullable com.yy.appbase.callback.b<CInfo> r1);

    void Jg(@Nullable e r1);

    void Yj(@NotNull String r1, @NotNull SeatReportType r2, long r3, int r5, @Nullable com.yy.appbase.callback.b<Boolean> r6);
}
