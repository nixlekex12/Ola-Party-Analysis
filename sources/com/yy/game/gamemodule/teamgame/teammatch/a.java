package com.yy.game.gamemodule.teamgame.teammatch;

import android.content.Context;
import android.os.Message;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.game.gamemodule.teamgame.modecenter.model.ModeCenterAction;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e;
import com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow;
import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.teamgame.TeamModeHelper;
import com.yy.hiyo.game.base.teamgame.utils.GameModeSP;
import com.yy.hiyo.game.framework.k;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.l;
import com.yy.hiyo.game.service.j;
import com.yy.hiyo.game.service.protocol.g;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.game.gamemodule.base.b {
    private com.yy.game.gamemodule.teamgame.teammatch.module.a d;
    private com.yy.game.gamemodule.teamgame.teammatch.module.d f;
    private com.yy.game.gamemodule.teamgame.modecenter.c g;
    private com.yy.game.gamemodule.teamgame.teammatch.interfaces.c h;
    private com.yy.game.gamemodule.teamgame.modecenter.a i;
    private d j;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.a$a, reason: collision with other inner class name */
    class C0935a implements com.yy.game.gamemodule.teamgame.teammatch.interfaces.c {
        final /* synthetic */ a a;

        C0935a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.interfaces.c
        public void b(String r2) {
            a.AO(this.a, r2);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.interfaces.c
        public void c(int r2) {
            if (a.VO(this.a) == null) goto L5;
            return;
        L5:
            if (r2 != 7) goto L7;
            a.XO(this.a, false);
            return;
        L7:
            a.YO(this.a);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.interfaces.c
        public void d(String r9, String r10, String r11, String r12, List<TeamUserInfo> r13) {
            if (a.BO(this.a) == null) goto L20;
            if (a.BO(this.a).tO() == null) goto L20;
            if (a.BO(this.a).tO().a() == null) goto L20;
            int r0 = 0;
            if (TeamModeHelper.isMultiMode(a.MO(this.a).getGameInfo()) == false) goto L13;
            GameModeInfo r1 = a.BO(this.a).tO().a().C2();
            if (r1 == null) goto L16;
            r0 = r1.getId();
        L16:
            int r4 = r0;
        L18:
            a.UO(this.a, r9, r10, r4, r11, r12, r13);
            goto L20
        L13:
            GameInfo r2 = a.TO(this.a).getGameInfo();
            if (r2 == null) goto L17;
            r0 = r2.getTeamTemplate();
            goto L16
        L17:
            r4 = 0;
        L20:
            if (a.VO(this.a) == null) goto L23;
            a.VO(this.a).xO();
            a.WO(this.a, null);
            return;
        }
    }

    class b implements e {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e
        public void a(long r5) {
            a.EO(this.a).a();
            m.l("TeamGameMatchController", "获取游戏房间信息失败，code=%d", new Object[]{Long.valueOf(r5)});
            if (r5 != 10000) goto L5;
            ToastUtils.q(a.FO(this.a), x0.k(R.string.game_info_get_fail), 0);
        L5:
            a.YO(this.a);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e
        public void b(String r9, String r10, int r11, String r12, List<TeamUserInfo> r13) {
            m.l("TeamGameMatchController", "获取游戏房间信息成功，gameid=%s,roomid=%s,url=%s", new Object[]{r9, r10, r12});
            a.ZO(this.a).a();
            if (r.e(r9) == false) goto L5;
        L9:
            a.YO(this.a);
            return;
        L5:
            if (r.e(r10) == true) goto L9;
            if (r.e(r12) == true) goto L9;
            a.aP(this.a).y(r10);
            a.CO(this.a).C(r12);
            a.DO(this.a, "", r9, r11, r10, r12, r13);
            goto L9
        }
    }

    class c implements com.yy.game.gamemodule.teamgame.modecenter.a {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.modecenter.a
        public void a() {
        }

        @Override // com.yy.game.gamemodule.teamgame.modecenter.a
        public void b(ModeCenterAction r6) {
            if (r6 != null) goto L5;
            return;
        L5:
            if ((this.a.getCurrentWindow() instanceof AbsTeamMatchWindow) == false) goto L8;
            m.l("TeamGameMatchController", "重复从模式选择页进入组队页", new Object[0]);
            return;
        L8:
            int r0 = GameModeSP.getGameSelectedMode(a.NO(this.a).getGameInfo().getGid());
            GameModeInfo r2 = a.OO(this.a).getGameInfo().getMultiModeInfo().findAvailModeById(r0);
            if (r2 != null) goto L11;
            return;
        L11:
            a.PO(this.a).A(null);
            a.QO(this.a).x(r2.getId());
            a.RO(this.a).t(r6);
            a.SO(this.a).D(false);
            a.BO(this.a).tO().a().Sd(r0);
            com.yy.game.gamemodule.teamgame.teammatch.services.b r7 = a.BO(this.a).tO().a();
            a.BO(this.a).tO().c().c(r7.D5());
            a.KO(this.a);
        }

        @Override // com.yy.game.gamemodule.teamgame.modecenter.a
        public void c() {
            if (a.VO(this.a) == null) goto L5;
            a.VO(this.a).xO();
            a.WO(this.a, null);
        L5:
            a.YO(this.a);
        }

        @Override // com.yy.game.gamemodule.teamgame.modecenter.a
        public void onModeSelected(GameModeInfo r4) {
            if ((this.a.getCurrentWindow() instanceof AbsTeamMatchWindow) == false) goto L7;
            m.l("TeamGameMatchController", "重复从模式选择页进入组队页", new Object[0]);
            return;
        L7:
            if (a.BO(this.a) != null) goto L9;
            return;
        L9:
            if (a.BO(this.a).tO() != null) goto L11;
            return;
        L11:
            if (a.BO(this.a).tO().a() != null) goto L13;
            return;
        L13:
            if (a.BO(this.a).tO().c() == null) goto L20;
            a.GO(this.a).A(null);
            a.HO(this.a).x(r4.getId());
            a.IO(this.a).D(false);
            ModeCenterAction r0 = new ModeCenterAction(3);
            a.JO(this.a).t(r0);
            com.yy.game.gamemodule.teamgame.teammatch.services.b r1 = a.BO(this.a).tO().a();
            r1.Sd(r4.getId());
            a.BO(this.a).tO().c().c(r1.D5());
            a.KO(this.a);
            GameModeSP.setGameSelectedMode(a.LO(this.a).getGameInfo().getGid(), r4.getId());
            return;
        }
    }

    public class d {
        final /* synthetic */ a a;

        public d(a r1) {
            this.a = r1;
        }

        @NonNull
        com.yy.game.gamemodule.teamgame.teammatch.module.a a(GameInfo r2, com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r3) {
            if (TeamModeHelper.isMultiMode(r2) == false) goto L7;
            return new com.yy.game.gamemodule.teamgame.teammatch.provider.b(this.a.getEnvironment(), r3);
        L7:
            return new com.yy.game.gamemodule.teamgame.teammatch.provider.c(this.a.getEnvironment(), r3);
        }
    }

    public a(com.yy.framework.core.m r1, g r2) {
        super(r1, r2);
        this.h = new C0935a(this);
        this.i = new c(this);
    }

    static /* synthetic */ void AO(a r0, String r1) {
        r0.yO(r1);
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.module.a BO(a r0) {
        return r0.d;
    }

    static /* synthetic */ l CO(a r0) {
        return r0.b;
    }

    static /* synthetic */ void DO(a r0, String r1, String r2, int r3, String r4, String r5, List r6) {
        r0.vO(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ h EO(a r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ Context FO(a r0) {
        return r0.mContext;
    }

    static /* synthetic */ l GO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l HO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l IO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l JO(a r0) {
        return r0.b;
    }

    static /* synthetic */ void KO(a r0) {
        r0.iP();
    }

    static /* synthetic */ l LO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l MO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l NO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l OO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l PO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l QO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l RO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l SO(a r0) {
        return r0.b;
    }

    static /* synthetic */ l TO(a r0) {
        return r0.b;
    }

    static /* synthetic */ void UO(a r0, String r1, String r2, int r3, String r4, String r5, List r6) {
        r0.vO(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.modecenter.c VO(a r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.modecenter.c WO(a r0, com.yy.game.gamemodule.teamgame.modecenter.c r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ void XO(a r0, boolean r1) {
        r0.kP(r1);
    }

    static /* synthetic */ void YO(a r0) {
        r0.jP();
    }

    static /* synthetic */ h ZO(a r0) {
        return r0.mDialogLinkManager;
    }

    static /* synthetic */ l aP(a r0) {
        return r0.b;
    }

    private d bP() {
        if (this.j != null) goto L6;
        this.j = new d(this);
    L6:
        return this.j;
    }

    private void fP() {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_HIDE_NOTIFY_TOAST;
        sendMessage(r0);
    }

    private void gP() {
        GameInfo r0 = this.b.getGameInfo();
        com.yy.game.gamemodule.teamgame.teammatch.module.a r1 = bP().a(r0, this.h);
        this.d = r1;
        r1.uO(this.b);
        this.d.tO().c().l();
    }

    private void hP(l r5) {
        com.yy.game.gamemodule.teamgame.modecenter.b r0 = new com.yy.game.gamemodule.teamgame.modecenter.b(r5.mFrom);
        r0.setGameInfo(r5.getGameInfo());
        com.yy.game.gamemodule.teamgame.modecenter.c r6 = new com.yy.game.gamemodule.teamgame.modecenter.c(getEnvironment(), r0, this.d.tO(), this.i);
        this.g = r6;
        r6.EO();
    }

    private void iP() {
        m.l("TeamGameMatchController", "openTeamMatchWindow", new Object[0]);
        if ((getCurrentWindow() instanceof AbsTeamMatchWindow) == false) goto L7;
        m.l("TeamGameMatchController", "重复进入组队页面", new Object[0]);
        return;
    L7:
        if (this.b.getGameInfo() != null) goto L11;
        m.l("TeamGameMatchController", "onTeamMatchShowEvent game info=null", new Object[0]);
        jP();
        return;
    L11:
        if (TeamModeHelper.isMultiMode(this.b.getGameInfo()) == false) goto L13;
        com.yy.game.gamemodule.teamgame.teammatch.module.d r0 = new com.yy.game.gamemodule.teamgame.teammatch.module.c(getEnvironment(), this.d.tO(), this.h);
    L14:
        this.f = r0;
        if (this.f.qP(this.b) == false) goto L17;
        xO();
        return;
    L17:
        jP();
        return;
    L13:
        r0 = new com.yy.game.gamemodule.teamgame.teammatch.module.d(getEnvironment(), this.d.tO(), this.h);
        goto L14
    }

    private void jP() {
        kP(true);
    }

    private void kP(boolean r3) {
        com.yy.game.gamemodule.teamgame.teammatch.module.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.vO();
        this.d = null;
    L6:
        if (this.f == null) goto L9;
        this.f = null;
    L9:
        if (this.b == null) goto L12;
        if (r3 == false) goto L12;
        ((j) getServiceManager().U(j.class)).Ya().fi(this.b.i());
    L12:
        uO();
    }

    public void cP() {
        k.h("teamGameMatch", "handleBackToGame", new Object[0]);
        m.l("TeamGameMatchController", "获取游戏房间信息", new Object[0]);
        this.mDialogLinkManager.x(new m0());
        gP();
        this.d.tO().b().lJ(new b(this));
    }

    public void dP() {
        k.h("teamGameMatch", "handleMultiModeTeamMatch", new Object[0]);
        GameInfo r0 = this.b.getGameInfo();
        int r1 = this.b.f();
        gP();
        if (r1 != (-1)) goto L6;
        hP(this.b);
        return;
    L6:
        if (this.b.getFrom() != GameContextDef$JoinFrom.FROM_HOME) goto L11;
        GameModeInfo r2 = r0.getMultiModeInfo().findAvailModeById(r1);
        if (r2 != null) goto L10;
        return;
    L10:
        r1 = r2.getId();
        this.b.x(r1);
    L11:
        GameModeSP.setGameSelectedMode(r0.gid, r1);
        iP();
        com.yy.game.gamemodule.teamgame.modecenter.c r3 = this.g;
        if (r3 == null) goto L16;
        r3.xO();
        this.g = null;
        return;
    }

    public void eP() {
        k.h("teamGameMatch", "handleSingleModeTeamMatch", new Object[0]);
        l r0 = this.b;
        r0.x(r0.getGameInfo().getTeamTemplate());
        gP();
        iP();
    }

    @Override // com.yy.game.gamemodule.base.b, com.yy.hiyo.game.framework.c
    protected void wO() {
        super.wO();
        fP();
        GameInfo r0 = this.b.getGameInfo();
        if (this.b.m() == false) goto L6;
        cP();
        return;
    L6:
        if (TeamModeHelper.isMultiMode(r0) == false) goto L8;
        dP();
        return;
    L8:
        eP();
    }
}
