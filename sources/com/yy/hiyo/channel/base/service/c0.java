package com.yy.hiyo.channel.base.service;

import android.net.Uri;
import com.yy.hiyo.channel.base.EntryInfo;
import net.ihago.channel.srv.mgr.ChannelStatus;
import net.ihago.room.api.rrec.DeepLinkParam;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface c0 extends com.hgrouter.service.b {
    @Nullable
    String CM();

    void F8();

    void H3();

    void MM(@NotNull Uri r1);

    void Ny(@NotNull Uri r1);

    void Ti(@Nullable Uri r1);

    void UG(@NotNull androidx.lifecycle.u<String> r1);

    void Uc(@NotNull Uri r1);

    void Y9(@NotNull String r1, boolean r2, @Nullable EntryInfo r3, @Nullable com.yy.appbase.callback.b<String> r4);

    void cK(@Nullable Uri r1, @Nullable Object r2);

    void e6(@Nullable String r1);

    void e8(@NotNull Uri r1, @Nullable com.yy.appbase.callback.b<String> r2);

    void f6();

    void j3(@NotNull Uri r1);

    void mG(@Nullable Uri r1);

    void nv(@Nullable Integer r1, @NotNull com.yy.appbase.callback.b<RecommendChannel> r2);

    void oz(long r1, @NotNull com.yy.appbase.callback.b<ChannelStatus> r3);

    boolean qI();

    void qK(@Nullable Uri r1);

    void v5(@Nullable Uri r1, @NotNull RecommendChannel r2, int r3, int r4);

    @Nullable
    DeepLinkParam vA();
}
