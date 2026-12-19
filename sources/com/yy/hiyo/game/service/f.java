package com.yy.hiyo.game.service;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.IGameFliterInterface;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public interface f extends com.hgrouter.service.b {
    androidx.lifecycle.t<CocoViewBean> BG();

    void Bn(GameInfo r1, GameContextDef$JoinFrom r2);

    boolean HJ();

    void Hv(GameInfo r1, GameContextDef$JoinFrom r2, String r3, @Nullable Map<String, Object> r4);

    void Ki(int r1, IGameFliterInterface r2);

    void LD(GameInfo r1, com.yy.hiyo.game.service.bean.l r2, com.yy.hiyo.game.service.protocol.g r3);

    boolean Nl(BasicGameInfo r1);

    void Qp(com.yy.hiyo.game.service.protocol.g r1);

    void Qs(GameInfo r1, GameContextDef$JoinFrom r2, Map<String, Object> r3);

    @MainThread
    void R6(GameInfo r1, com.yy.hiyo.game.service.bean.i r2, com.yy.hiyo.game.service.callback.o r3);

    void SC();

    CocoViewBean UC(int[] r1, int r2, int r3);

    com.yy.hiyo.game.service.bean.j Xj();

    @MainThread
    int Yx(GameInfo r1, com.yy.hiyo.game.service.bean.j r2);

    boolean ab(String r1);

    @MainThread
    void eM(com.yy.hiyo.game.service.callback.m r1);

    boolean isPlaying();

    void jf(GameInfo r1, com.yy.hiyo.game.service.bean.l r2);

    int kL(GameInfo r1, com.yy.hiyo.game.service.bean.j r2);

    @MainThread
    void l6(com.yy.hiyo.game.service.bean.k r1, int r2);

    void p9(int r1, IGameFliterInterface r2);

    void pA(Object r1);

    GameInfo qw();

    void registerGameLifecycle(com.yy.hiyo.game.service.protocol.c r1);

    void rm(com.yy.hiyo.game.service.protocol.d r1);

    void rq(GameInfo r1, GameContextDef$JoinFrom r2);

    void sx(com.yy.hiyo.game.service.protocol.d r1);

    void unRegisterGameLifecycle(com.yy.hiyo.game.service.protocol.c r1);

    boolean vq();
}
