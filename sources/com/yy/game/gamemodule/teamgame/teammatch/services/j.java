package com.yy.game.gamemodule.teamgame.teammatch.services;

import androidx.annotation.NonNull;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.game.gamemodule.teamgame.teammatch.model.TeamInfo;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.n;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.o;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.r;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.s;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface j {
    void Fi(GameInfo r1, int r2, UserInfoKS r3, String r4, int r5, r r6);

    String Js();

    void Mw(i r1);

    void Ss(o r1);

    void Tl(String r1, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.k r2);

    void U5(String r1, n r2);

    void gI(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f r1);

    /* JADX INFO: renamed from: if */
    void mo709if(String r1, GameInfo r2, int r3, boolean r4, boolean r5);

    void kE(o r1);

    void kq(i r1);

    void lJ(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e r1);

    void qF(GameInfo r1, int r2, boolean r3, UserInfoKS r4, d r5);

    void sa(@NonNull GameInfo r1, @NonNull int r2, @NonNull String r3, @NonNull UserInfoKS r4, @NonNull long r5, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j r7);

    TeamInfo wp(String r1);

    void xL(e r1);

    void xj(String r1, int r2, s r3);
}
