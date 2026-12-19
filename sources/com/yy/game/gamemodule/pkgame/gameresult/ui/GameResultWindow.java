package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.content.Context;
import android.view.View;
import com.google.android.gms.location.LocationRequest;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameCooperationRank;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import java.util.LinkedList;
import java.util.List;
import net.ihago.money.api.mpl.GetUserVitalityRupeeRes;
import net.ihago.room.api.relationchainrrec.GroupInfo;

/* JADX INFO: loaded from: classes5.dex */
public class GameResultWindow extends DefaultWindow {
    private final String a;
    private com.yy.game.gamemodule.pkgame.gameresult.l b;
    private com.yy.game.gamemodule.pkgame.gameresult.n c;
    private boolean d;

    class a implements com.yy.appbase.callback.b<GetUserVitalityRupeeRes> {
        final /* synthetic */ int a;
        final /* synthetic */ GameResultWindow b;

        a(GameResultWindow r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetUserVitalityRupeeRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            com.yy.base.logger.m.l("GameResultWindow", "getMplRewardLimit fail:" + r2, new Object[0]);
        }

        public void a(GetUserVitalityRupeeRes r11, Object... r12) {
            int r13 = ((Integer) GameResultWindow.wc(this.b).K2().getExtendValue("mpl_award_type", -1)).intValue();
            int r1 = ((Integer) GameResultWindow.wc(this.b).K2().getExtendValue("mpl_award_cost", -1)).intValue();
            com.yy.base.logger.m.l("GameResultWindow", "initForMpl , shouldWin: %s, maxWinRupee: %s, maxWinPower: %s", new Object[]{Integer.valueOf(r1), r11.limit_rupee, r11.limit_vitality});
            if (r1 != (-1)) goto L5;
            return;
        L5:
            if (r13 != (-1)) goto L7;
            return;
        L7:
            if (r13 == 2) goto L9;
            if (r13 == 1) goto L14;
        L16:
            com.yy.base.logger.m.l("GameResultWindow", "showCount: %s", new Object[]{Integer.valueOf(r1)});
            GameResultWindow.xc(this.b).u2(this.a, r13, r1);
            return;
        L14:
            if (r11.limit_vitality.longValue() >= r1) goto L16;
            Long r14 = r11.limit_vitality;
        L11:
            r1 = r14.intValue();
            goto L16
        L9:
            if (r11.limit_rupee.longValue() >= r1) goto L16;
            r14 = r11.limit_rupee;
            goto L11
        }
    }

    public GameResultWindow(Context r2, g0 r3, AbstractWindow.WindowLayerType r4, boolean r5) {
        super(r2, r3, r4, "GameResult");
        this.a = "GameResultWindow";
        if ((r3 instanceof com.yy.game.gamemodule.pkgame.gameresult.l) == false) goto L5;
        this.b = (com.yy.game.gamemodule.pkgame.gameresult.l) r3;
    L5:
        this.d = r5;
        initView();
        setWindowType(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        setPushAnimationType(3);
        setNeedFullScreen(true);
        setOnClickListener(new s());
    }

    private static /* synthetic */ void Kc(View r0) {
    }

    public static /* synthetic */ void uc(View r0) {
        Kc(r0);
    }

    static /* synthetic */ com.yy.game.gamemodule.pkgame.gameresult.l wc(GameResultWindow r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.game.gamemodule.pkgame.gameresult.n xc(GameResultWindow r0) {
        return r0.c;
    }

    public void Ac(boolean r2) {
        this.c.G1(r2);
    }

    public CharSequence Bc(GameDef.PKGameInviteStatus r2, String r3) {
        return this.c.s1(r2, r3);
    }

    public void Bd(GameDef.GameResult r2, boolean r3, int r4) {
        this.c.x1(r2, r3, r4);
    }

    public void Cc() {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.M1();
        return;
    }

    public void Cd(int r2) {
        this.c.l1(r2);
    }

    public void Dd(int r2, int r3) {
        this.c.e1(r2, r3);
    }

    public void Ec(int r3) {
        if (this.c == null) goto L6;
        this.b.bu(new a(this, r3));
        return;
    }

    public boolean Fc() {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.y1();
    }

    public void Fd(GameCooperationRank r2) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.v2(r2);
        return;
    }

    public void Gd(UserInfoKS r2, UserInfoKS r3) {
        this.c.Y0(r2, r3);
    }

    public boolean Ic() {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.C2();
    }

    public boolean Jc(String r2) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.h2(r2);
    }

    public void Mc(LinkedList<GameResultMsgBean> r2) {
        this.c.p1(r2);
    }

    public void Nc(LinkedList<GameResultMsgBean> r2) {
        this.c.z2(r2);
    }

    public void Oc(boolean r2) {
        this.c.r1(r2);
        this.c.setPlayAgainEnable(false);
    }

    public void R0(int r2) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.R0(r2);
        return;
    }

    public void Sc() {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.o1();
        return;
    }

    public void Tc(long r2) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.R2(r2);
        return;
    }

    public void Uc() {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.Z0();
        return;
    }

    public void Vc() {
        this.c.R1();
    }

    public void Yc(BarrageInfo r2) {
        this.c.v1(r2);
    }

    public void ad(String r2, com.yy.hiyo.game.coins.a r3) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.L1(r2, r3);
        return;
    }

    public void bd(EmojiBean r2, int r3) {
        this.c.M2(r2, r3);
    }

    public void cd() {
        this.c.S0();
    }

    public void dd() {
        this.c.W0();
    }

    public void ed(int r2) {
        this.c.D1(r2);
    }

    public void gd(String r2) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.B1(r2);
        return;
    }

    public com.yy.game.gamemodule.pkgame.gameresult.l getGameResultCallbacks() {
        return this.b;
    }

    public void hd() {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.K1();
        return;
    }

    public void id() {
        this.c.E1();
    }

    public void initView() {
        if (this.c != null) goto L12;
        com.yy.game.gamemodule.pkgame.gameresult.l r0 = this.b;
        if (r0 == null) goto L12;
        if (r0.xa() == null) goto L12;
        if (this.b.xa().getGameInfo() == null) goto L11;
        this.b.xa().getGameInfo().setGoldGame(this.d);
    L11:
        this.c = com.yy.game.gamemodule.pkgame.gameresult.d.b().a(getContext(), this.b.xa().getGameInfo(), this.b);
    L12:
        this.c.c1(getBaseLayer());
    }

    public void kd() {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.d1();
        return;
    }

    public void od(UserInfoKS r2, UserInfoKS r3, UserInfoKS r4, UserInfoKS r5) {
        this.c.F1(r2, r3, r4, r5);
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.onHidden();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.onShow();
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(ThirdTrackEvent.e));
        return;
    }

    public void pd() {
        this.c.U2();
    }

    public void qd(boolean r2) {
        this.c.k1(r2);
    }

    public void rd(int r2) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.w1(r2);
        return;
    }

    public void sd(GameDef.PKGameInviteStatus r3) {
        this.c.m2(r3);
        if (p1.G(this.b.K2().getExtendValue("mpl_id", "").toString()) == false) goto L6;
        this.c.m2(GameDef.PKGameInviteStatus.PLAY_AGAIN);
        return;
    }

    public void setGameResultCallbacks(com.yy.game.gamemodule.pkgame.gameresult.l r1) {
        this.b = r1;
    }

    public void vd(boolean r2) {
        this.c.J1(r2);
    }

    public void wd(int r2) {
        this.c.c3(r2);
    }

    public void xd(UserInfoKS r2) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.a3(r2);
        return;
    }

    public void y0(int r2) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.y0(r2);
        return;
    }

    public void yd(boolean r2, String r3, List<GroupInfo> r4) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.n3(r2, r3, r4);
        return;
    }

    public void zd(GameInfo r2, List<com.yy.game.gamemodule.pkgame.gameresult.ui.rec.a> r3) {
        com.yy.game.gamemodule.pkgame.gameresult.n r0 = this.c;
        if (r0 == null) goto L6;
        r0.X0(r2, r3);
        return;
    }
}
