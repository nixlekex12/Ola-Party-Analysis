package com.yy.hiyo.match_game.base.service;

import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends com.hgrouter.service.b {
    void Pl(@NotNull String r1, @NotNull Map<String, String> r2, @NotNull b r3);

    @NotNull
    List<MatchGameItemBean> V();

    void wn();

    void zL(@NotNull String r1, @NotNull com.yy.hiyo.channel.secretcall.c r2);
}
