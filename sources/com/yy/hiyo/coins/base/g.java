package com.yy.hiyo.coins.base;

import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface g extends com.hgrouter.service.b {
    long BA();

    void Bt();

    GameCoinStateData CL();

    int D9();

    void Dj(boolean r1, boolean r2);

    @Nullable
    CoinGradeInfo EF(int r1);

    void EN(GameInfo r1, @Nullable CoinGradeInfo r2, com.yy.hiyo.coins.base.callback.a r3);

    void G();

    int Gx();

    void H6(@Nullable com.yy.appbase.callback.b<i> r1, boolean r2);

    void L5(@Nullable com.yy.appbase.callback.b<Boolean> r1);

    void O3(List<CoinGradeInfo> r1);

    void Q4(@Nullable com.yy.appbase.callback.b<b> r1);

    void Rl(@Nullable com.yy.appbase.callback.b<Long> r1);

    boolean WM();

    String aG(long r1);

    void ae(String r1, @Nullable com.yy.appbase.callback.b<List<CoinActivityInfo>> r2);

    @Nullable
    CoinGradeInfo kK();

    Object kn();

    void mn();

    void resetGame();

    d wi();
}
