package com.yy.hiyo.ktvtool.base.service;

import com.yy.hiyo.channel.base.bean.p0;
import com.yy.hiyo.ktvtool.base.bean.KTVPopularityData;
import java.util.List;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface c {
    void Q0(@NotNull String r1);

    @NotNull
    KTVPopularityData W2(@NotNull String r1);

    @Nullable
    com.yy.hiyo.ktvtool.base.bean.d a(@NotNull String r1, long r2);

    @NotNull
    List<p0> b(int r1);

    void c(@NotNull String r1, long r2, @Nullable e r4);

    void d(@NotNull String r1);

    void e(@NotNull String r1);

    @Nullable
    com.yy.hiyo.ktvtool.base.bean.e f(@NotNull String r1, long r2, @NotNull String r4);

    void g(@NotNull String r1);

    @Nullable
    PopLevelAwardConfig h(int r1);

    void m();
}
