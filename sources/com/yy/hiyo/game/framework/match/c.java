package com.yy.hiyo.game.framework.match;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface c {
    void A8(int r1);

    void Bb(int r1);

    void C9(int r1);

    void J9(boolean r1, int r2);

    void R0(int r1);

    void T3();

    void Ta(UserInfoKS r1);

    void Y1();

    boolean j7();

    void m2(UserInfoKS r1);

    void m8(GameInfo r1, CharSequence r2, long r3);

    void mb();

    void p7(GameInfo r1);

    void q9();

    void qb();

    void setMatchAnimEndListener(com.yy.base.callback.a<Boolean> r1);

    void t8(GameDef.MatchStatus r1, String r2);

    void u7();

    void y0(int r1);
}
