package com.yy.game.gamemodule.teamgame.modecenter;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.toast.h;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.game.gamemodule.teamgame.modecenter.model.ModeCenterAction;
import com.yy.game.gamemodule.teamgame.modecenter.ui.AbsModeCenterWindow;
import com.yy.game.gamemodule.teamgame.modecenter.ui.ModeCenterWindow;
import com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController;
import com.yy.game.gamemodule.teamgame.teammatch.module.panel.d;
import com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f;
import com.yy.game.gamemodule.teamgame.teammatch.services.k;
import com.yy.hiyo.channel.base.bean.o0;
import com.yy.hiyo.game.base.config.GameShareConfig;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.gamemode.MultiModeInfo;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import com.yy.hiyo.game.base.teamgame.utils.GameModeSP;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c extends l implements com.yy.game.gamemodule.teamgame.modecenter.ui.a {
    private com.yy.game.gamemodule.teamgame.modecenter.b a;
    private com.yy.game.gamemodule.teamgame.modecenter.a b;
    private AbsModeCenterWindow c;
    private k d;
    private com.yy.game.gamemodule.teamgame.modecenter.datamodel.a f;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ c b;

        a(c r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            WebEnvSettings r0 = new WebEnvSettings();
            r0.url = this.a;
            r0.usePageTitle = true;
            r0.isFullScreen = false;
            r0.disablePullRefresh = true;
            r0.backBtnResId = R.drawable.icon_nav_back;
            r0.webviewFeature = 1;
            h0 r1 = (h0) this.b.getServiceManager().U(h0.class);
            if (r1 == null) goto L6;
            r1.loadUrl(r0);
            return;
        }
    }

    class b implements com.yy.game.gamemodule.teamgame.modecenter.datamodel.a.d {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.modecenter.datamodel.a.d
        public void a(com.yy.game.gamemodule.teamgame.modecenter.model.l r3) {
            if (c.tO(this.a) != null) goto L5;
            return;
        L5:
            c.tO(this.a).xc(r3.b(), r3.a());
        }

        @Override // com.yy.game.gamemodule.teamgame.modecenter.datamodel.a.d
        public void onFail(String r2) {
            if (c.tO(this.a) != null) goto L5;
            return;
        L5:
            c.tO(this.a).xc(0, 0);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.modecenter.c$c, reason: collision with other inner class name */
    class C0933c implements f {
        final /* synthetic */ d a;
        final /* synthetic */ c b;

        C0933c(c r1, d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f
        public void a(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.b r3) {
            this.b.BO(r3.b);
            ((DefaultWindow) this.b.getCurrentWindow()).getPanelLayer().jc(this.a, false);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.module.panel.view.f
        public void b(com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.c r3) {
            this.b.onInviteClick(r3.c);
            ((DefaultWindow) this.b.getCurrentWindow()).getPanelLayer().jc(this.a, false);
        }
    }

    public c(m r1, com.yy.game.gamemodule.teamgame.modecenter.b r2, k r3, com.yy.game.gamemodule.teamgame.modecenter.a r4) {
        super(r1);
        this.a = r2;
        this.b = r4;
        this.d = r3;
        this.f = new com.yy.game.gamemodule.teamgame.modecenter.datamodel.a();
    }

    private List<com.yy.appbase.kvo.a> AO() {
        k r0 = this.d;
        if (r0 != null) goto L5;
    L15:
        return null;
    L5:
        if (r0.c() == null) goto L15;
        TeamInviteServicesController.InviteFriendContainer r1 = this.d.c().d();
        if (r1.friends != null) goto L10;
        return null;
    L10:
        ArrayList r2 = new ArrayList();
        r2.addAll(r1.friends);
        ArrayList r3 = new ArrayList();
        Iterator r4 = r2.iterator();
    L12:
        if (r4.hasNext() == false) goto L14;
        r3.add(((InviteFriendData) r4.next()).mFriends);
        goto L12
    L14:
        return r3;
    }

    private void CO() {
        List<GameModeInfo> r0 = this.a.getGameInfo().getMultiModeInfo().getModeList();
        TeamInviteServicesController.InviteFriendContainer r1 = this.d.c().d();
        GameShareConfig r2 = this.d.c().a();
        com.yy.game.gamemodule.teamgame.modecenter.model.c r3 = new com.yy.game.gamemodule.teamgame.modecenter.model.c();
        r3.c(r1);
        r3.d(r2);
        this.c.wc(r0, r3);
    }

    private void DO() {
        d r0 = this.d.c().b(false, this.mContext, this.a.getGameInfo().getGid(), true);
        r0.setItemClick(new C0933c(this, r0));
        ((DefaultWindow) getCurrentWindow()).getPanelLayer().xc(r0, true);
    }

    private void FO() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        this.c.setUserInfo(r0);
    }

    private void GO() {
        String r0 = this.a.getGameInfo().getGid();
        this.f.e(r0, new b(this));
    }

    static /* synthetic */ AbsModeCenterWindow tO(c r0) {
        return r0.c;
    }

    private void uO() {
        String r0 = this.a.getGameInfo().getGid();
        if (TextUtils.isEmpty(this.d.a().Cd(r0)) == false) goto L5;
        return;
    L5:
        if (d1.g("team_tip_show", true) == false) goto L9;
        this.c.Ac();
        d1.u("team_tip_show", false);
        return;
    }

    private void vO() {
        String r0 = this.a.getGameInfo().getGid();
        if (TextUtils.isEmpty(this.d.a().Cd(r0)) == false) goto L5;
        AbsModeCenterWindow r1 = this.c;
        boolean r2 = false;
    L6:
        r1.setGuideVisiable(r2);
        return;
    L5:
        r1 = this.c;
        r2 = true;
        goto L6
    }

    private boolean wO() {
        com.yy.hiyo.game.kvomodule.b r0 = (com.yy.hiyo.game.kvomodule.b) e.i(com.yy.hiyo.game.kvomodule.b.class);
        if (r0 != null) goto L5;
        return true;
    L5:
        return true ^ r0.B(this.a.getGameInfo().getGid());
    }

    private boolean yO() {
        com.yy.game.gamemodule.teamgame.modecenter.b r0 = this.a;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.getGameInfo() != null) goto L8;
        return false;
    L8:
        return true;
    }

    private AbsModeCenterWindow zO() {
        return new ModeCenterWindow(this.mContext, this, "ModeCenterWindow");
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.a
    public void A0() {
        AbsModeCenterWindow r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.Bc();
        com.yy.game.gamemodule.teamgame.modecenter.b r1 = this.a;
        if (r1 != null) goto L8;
        return;
    L8:
        String r2 = r1.getGameInfo().getGid();
        u.W(new a(this, this.d.a().Cd(r2)));
    }

    public void BO(o0 r3) {
        if (this.b != null) goto L5;
        return;
    L5:
        ModeCenterAction r0 = new ModeCenterAction(4);
        r0.e(r3);
        this.b.b(r0);
        AbsModeCenterWindow r4 = this.c;
        if (r4 == null) goto L9;
        r4.Bc();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.a
    public void CK(com.yy.game.gamemodule.teamgame.modecenter.model.f r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        boolean r0 = wO();
        boolean r3 = true;
        if (GameModeSP.getGameSelectedMode(this.a.getGameInfo().getGid()) != (-1)) goto L7;
        boolean r1 = true;
    L8:
        GameModeInfo r2 = r9.b();
        int r5 = r2.getStatus();
        if (r5 == 0) goto L11;
        if (r5 == 3) goto L11;
    L17:
        r9.e(r5);
        if (r1 == false) goto L25;
        if (r5 == 2) goto L25;
        if (r5 == 1) goto L25;
        if (r0 == false) goto L25;
        if (r2.getGuideType() != 1) goto L25;
    L26:
        r9.f(r3);
        return;
    L25:
        r3 = false;
    L11:
        if (r1 == false) goto L16;
        if (r0 == true) goto L16;
        if (r2.getGuideType() != 2) goto L16;
        r5 = 3;
    L16:
        r5 = 0;
        goto L17
    L7:
        r1 = false;
        goto L8
    }

    public void EO() {
        if (this.c == null) goto L7;
        com.yy.base.logger.m.d("ModeCenterController", "mode center is showing", new Object[0]);
        return;
    L7:
        if (yO() == true) goto L11;
        com.yy.base.logger.m.d("ModeCenterController", "context is not available", new Object[0]);
        return;
    L11:
        if (this.d != null) goto L14;
        com.yy.base.logger.m.d("ModeCenterController", "team service manager is null", new Object[0]);
        return;
    L14:
        AbsModeCenterWindow r0 = zO();
        this.c = r0;
        this.mWindowMgr.r(r0, true);
        MultiModeInfo r1 = this.a.getGameInfo().getMultiModeInfo();
        if (r1 == null) goto L17;
        this.c.uc(r1.getBgColor(), r1.getMatchBgUrl());
    L17:
        CO();
        vO();
        FO();
        GO();
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.a
    public void R2(com.yy.game.gamemodule.teamgame.modecenter.model.a r5) {
        int r0 = r5.a();
        if (r0 != 3) goto L9;
        if (this.b == null) goto L7;
        ModeCenterAction r6 = new ModeCenterAction(0);
        this.b.b(r6);
    L7:
        com.yy.game.gamemodule.teamgame.modecenter.helper.a.b(this.a, AO());
    L26:
        AbsModeCenterWindow r7 = this.c;
        if (r7 == null) goto L30;
        r7.Bc();
        return;
    L30:
        return;
    L9:
        if (r0 == 1) goto L12;
        if (r0 != 2) goto L26;
    L12:
        if ((r5 instanceof com.yy.game.gamemodule.teamgame.modecenter.model.f) == false) goto L26;
        GameModeInfo r8 = ((com.yy.game.gamemodule.teamgame.modecenter.model.f) r5).b();
        if (r8 != null) goto L16;
    L25:
        com.yy.game.gamemodule.teamgame.modecenter.helper.a.c(this.a, r8, AO());
        goto L26
    L16:
        if (r8.getStatus() != 2) goto L20;
        int r1 = R.string.tips_game_full;
    L18:
        h.c(x0.k(r1), 0);
        goto L25
    L20:
        if (r8.getStatus() != 1) goto L22;
        r1 = R.string.game_maintening;
        goto L18
    L22:
        com.yy.game.gamemodule.teamgame.modecenter.a r2 = this.b;
        if (r2 == null) goto L25;
        r2.onModeSelected(r8);
        goto L25
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.a
    public void onHagoClick() {
        DO();
        AbsModeCenterWindow r0 = this.c;
        if (r0 == null) goto L6;
        r0.Bc();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.a
    public void onInviteClick(InviteFriendData r3) {
        if (this.b != null) goto L5;
        return;
    L5:
        ModeCenterAction r0 = new ModeCenterAction(2);
        r0.f(r3);
        this.b.b(r0);
        AbsModeCenterWindow r4 = this.c;
        if (r4 == null) goto L9;
        r4.Bc();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.a
    public void onSharePlatformClick(int r3) {
        if (this.b != null) goto L5;
        return;
    L5:
        ModeCenterAction r0 = new ModeCenterAction(1);
        r0.g(r3);
        this.b.b(r0);
        AbsModeCenterWindow r4 = this.c;
        if (r4 == null) goto L9;
        r4.Bc();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
        super.onWindowAttach(r1);
        uO();
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        com.yy.game.gamemodule.teamgame.modecenter.a r0 = this.b;
        if (r0 == null) goto L7;
        r0.c();
        return true;
    L7:
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        com.yy.game.gamemodule.teamgame.modecenter.a r2 = this.b;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.modecenter.ui.a
    public void v() {
        com.yy.game.gamemodule.teamgame.modecenter.a r0 = this.b;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    public void xO() {
        AbsModeCenterWindow r0 = this.c;
        if (r0 == null) goto L5;
        r0.Bc();
        this.mWindowMgr.p(false, this.c);
    L5:
        this.c = null;
    }
}
