package com.yy.game.gamemodule.pkgame.gameresult;

import android.view.ViewGroup;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameCooperationRank;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import java.util.LinkedList;
import java.util.List;
import net.ihago.room.api.relationchainrrec.GroupInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface n {
    void B1(String r1);

    boolean C2();

    void D1(int r1);

    void E1();

    void F1(UserInfoKS r1, UserInfoKS r2, UserInfoKS r3, UserInfoKS r4);

    void G1(boolean r1);

    void J1(boolean r1);

    void K1();

    void L1(String r1, com.yy.hiyo.game.coins.a r2);

    void M1();

    void M2(EmojiBean r1, int r2);

    void R0(int r1);

    void R1();

    void R2(long r1);

    void S0();

    void U2();

    void W0();

    void X0(GameInfo r1, List<com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a> r2);

    void Y0(UserInfoKS r1, UserInfoKS r2);

    void Z0();

    void a3(UserInfoKS r1);

    void c1(ViewGroup r1);

    void c3(int r1);

    void d1();

    void e1(int r1, int r2);

    boolean h2(String r1);

    void k1(boolean r1);

    void l1(int r1);

    void m2(GameDef.PKGameInviteStatus r1);

    void n3(boolean r1, String r2, List<GroupInfo> r3);

    void o1();

    void onHidden();

    void onShow();

    void p1(LinkedList<GameResultMsgBean> r1);

    void r1(boolean r1);

    CharSequence s1(GameDef.PKGameInviteStatus r1, String r2);

    void setPlayAgainEnable(boolean r1);

    void u2(int r1, int r2, int r3);

    void v1(BarrageInfo r1);

    void v2(GameCooperationRank r1);

    void w1(int r1);

    void x1(GameDef.GameResult r1, boolean r2, int r3);

    void y0(int r1);

    boolean y1();

    void z2(LinkedList<GameResultMsgBean> r1);
}
