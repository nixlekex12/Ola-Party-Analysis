package com.yy.hiyo.pk.video.data.model;

import net.ihago.money.api.pksys.BcLv;
import net.ihago.show.api.pk.ConnectInfo;
import net.ihago.show.api.pk.MediaStatus;
import net.ihago.show.api.pk.PkPhaseInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface h extends b, a {
    void C(long r1, long r3);

    void K(@NotNull String r1, long r2, long r4, @NotNull PkPhaseInfo r6);

    void P(@NotNull PkPhaseInfo r1, @NotNull ConnectInfo r2);

    void j(@NotNull String r1, @NotNull MediaStatus r2, @Nullable com.yy.appbase.callback.b<Boolean> r3);

    void l(@NotNull String r1, @NotNull String r2);

    void m(@NotNull BcLv r1, @NotNull BcLv r2);

    void p(@NotNull com.yy.hiyo.pk.video.data.entity.g r1);

    void x(@NotNull com.yy.hiyo.pk.video.data.entity.h r1);
}
