package com.yy.hiyo.ktvtool.service;

import net.ihago.ktv.srv.popularity.LevelDownMsg;
import net.ihago.ktv.srv.popularity.LevelUpMsg;
import net.ihago.ktv.srv.popularity.SingBeginMsg;
import net.ihago.ktv.srv.popularity.SingEndMsg;
import net.ihago.ktv.srv.popularity.StageChangeMsg;
import net.ihago.ktv.srv.popularity.StageUpMsg;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface d {
    void a(@NotNull String r1, @NotNull LevelUpMsg r2);

    void b(@NotNull String r1, @NotNull SingEndMsg r2);

    void c(@NotNull String r1, @NotNull LevelDownMsg r2);

    void d(@NotNull String r1, @NotNull SingBeginMsg r2);

    void e(@NotNull String r1, @NotNull StageChangeMsg r2);

    void f(@NotNull String r1, @NotNull StageUpMsg r2);
}
