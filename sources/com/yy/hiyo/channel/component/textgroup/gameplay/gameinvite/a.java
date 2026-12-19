package com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite;

import androidx.annotation.NonNull;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.BaseGameReqBean;
import com.yy.hiyo.game.base.GameProDef;
import com.yy.hiyo.game.base.IMGameCancelReqBean;
import com.yy.hiyo.game.base.IMGamePkAcceptNotifyBean;
import com.yy.hiyo.game.base.IMGamePkCancelNotifyBean;
import com.yy.hiyo.game.base.IMGamePkNotifyBean;
import com.yy.hiyo.game.base.IMGameReqBean;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.IMPKAcceptReqBean;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInviteData;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.callback.j;
import com.yy.hiyo.game.service.w;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class a extends k implements com.yy.hiyo.game.service.callback.d {
    private String a;
    private String b;
    private volatile int c;
    Set<d> d;
    private j f;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.a$a, reason: collision with other inner class name */
    class C1364a implements j {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        C1364a(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void a(IMGamePkCancelNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.b(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void b(IMPKAcceptResBean r1) {
            com.yy.hiyo.game.service.callback.i.d(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void c(IMGamePkAcceptNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.a(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void d(IMGamePkNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.c(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void e(IMGameResBean r1, boolean r2, Map r3) {
            com.yy.hiyo.game.service.callback.i.h(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void f() {
            com.yy.hiyo.game.service.callback.i.e(this);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void g(BaseGameReqBean r1) {
            com.yy.hiyo.game.service.callback.i.f(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void h(IMGameResBean r11) {
            long r0 = r11.getCode();
            c0 r1 = this.b.getServiceManager();
            if (r0 == 0) goto L5;
            ((IGameService) r1.U(IGameService.class)).Pr(r11.getCode());
        L6:
            a.wO(this.b).h(r11);
            return;
        L5:
            ((com.yy.hiyo.game.service.j) r1.U(com.yy.hiyo.game.service.j.class)).qb(a.uO(this.b, r11.getGameId()), com.yy.appbase.account.b.n(), this.a, r11.getPkId(), 1, System.currentTimeMillis());
            a.vO(this.b, r11.getPkId(), r11.getGameId());
            goto L6
        }
    }

    class b implements j {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        b(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void a(IMGamePkCancelNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.b(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void b(IMPKAcceptResBean r3) {
            a.wO(this.b).b(r3);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.l3(this.a, "1");
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void c(IMGamePkAcceptNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.a(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void d(IMGamePkNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.c(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void e(IMGameResBean r1, boolean r2, Map r3) {
            com.yy.hiyo.game.service.callback.i.h(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void f() {
            com.yy.hiyo.game.service.callback.i.e(this);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void g(BaseGameReqBean r3) {
            com.yy.hiyo.channel.cbase.channelhiido.a.a.l3(this.a, "0");
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void h(IMGameResBean r1) {
            com.yy.hiyo.game.service.callback.i.g(this, r1);
        }
    }

    class c implements j {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void a(IMGamePkCancelNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.b(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void b(IMPKAcceptResBean r4) {
            a.yO(this.a, r4.getCode(), r4);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void c(IMGamePkAcceptNotifyBean r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.getPkId().equals(a.zO(this.a)) == false) goto L8;
            a.AO(this.a, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void d(IMGamePkNotifyBean r1) {
            com.yy.hiyo.game.service.callback.i.c(this, r1);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public /* synthetic */ void e(IMGameResBean r1, boolean r2, Map r3) {
            com.yy.hiyo.game.service.callback.i.h(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void f() {
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void g(BaseGameReqBean r4) {
            a.xO(this.a, 3, null);
        }

        @Override // com.yy.hiyo.game.service.callback.j
        public void h(IMGameResBean r4) {
            a.xO(this.a, r4.getCode(), r4);
        }
    }

    public interface d {
        void a(IMPKAcceptResBean r1);

        void b(long r1, String r3);

        void c(IMGamePkAcceptNotifyBean r1);

        void d(long r1);

        void e(String r1);

        void f(IMGameResBean r1);
    }

    public a(m r1) {
        super(r1);
        this.a = "";
        this.d = new HashSet();
        this.f = new c(this);
        init();
    }

    static /* synthetic */ void AO(a r0, IMGamePkAcceptNotifyBean r1) {
        r0.GO(r1);
    }

    private GameInfo CO(String r3) {
        return ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r3);
    }

    private w DO() {
        return ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yn();
    }

    private boolean EO() {
        if (this.c != 0) goto L5;
    L7:
        return false;
    L5:
        if (p1.G(this.a) == false) goto L7;
        return true;
    }

    private void FO(long r4, IMPKAcceptResBean r6) {
        Object[] r0 = new Object[2];
        r0[0] = Long.valueOf(r4);
        if (r6 == null) goto L5;
        String r1 = r6.toString();
    L6:
        r0[1] = r1;
        com.yy.base.logger.m.l("FTRoomGroupFTRoomGroupTextGroupGameInvite", "接受pk游戏邀请Response code : %s，imGameResBean：%s", r0);
        if (r4 != 0) goto L12;
        Iterator<d> r5 = this.d.iterator();
    L10:
        if (r5.hasNext() == false) goto L20;
        r5.next().a(r6);
        goto L10
    L20:
        return;
    L12:
        Iterator<d> r2 = this.d.iterator();
    L14:
        if (r2.hasNext() == false) goto L25;
        d r3 = r2.next();
        if (r6 != null) goto L18;
        String r7 = "";
    L19:
        r3.b(r4, r7);
        goto L14
    L18:
        r7 = r6.getPkId();
        goto L19
    L25:
        return;
    L5:
        r1 = "null";
        goto L6
    }

    private void GO(IMGamePkAcceptNotifyBean r3) {
        Iterator<d> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().c(r3);
        goto L4
    }

    private void HO(long r4, IMGameResBean r6) {
        Object[] r0 = new Object[2];
        r0[0] = Long.valueOf(r4);
        if (r6 == null) goto L5;
        String r1 = r6.toString();
    L6:
        r0[1] = r1;
        com.yy.base.logger.m.l("FTRoomGroupFTRoomGroupTextGroupGameInvite", "发送pk游戏邀请Reponse code : %s，imGameResBean：%s", r0);
        if (r4 != 0) goto L12;
        Iterator<d> r5 = this.d.iterator();
    L10:
        if (r5.hasNext() == false) goto L16;
        r5.next().f(r6);
        goto L10
    L16:
        return;
    L12:
        Iterator<d> r7 = this.d.iterator();
    L14:
        if (r7.hasNext() == false) goto L19;
        r7.next().d(r4);
        goto L14
    L19:
        return;
    L5:
        r1 = "null";
        goto L6
    }

    private void KO(String r1, String r2) {
        this.a = r1;
        this.b = r2;
        this.c = 2;
    }

    private void LO() {
        this.b = "";
        this.a = "";
        this.c = 0;
    }

    static /* synthetic */ GameInfo uO(a r0, String r1) {
        return r0.CO(r1);
    }

    static /* synthetic */ void vO(a r0, String r1, String r2) {
        r0.KO(r1, r2);
    }

    static /* synthetic */ j wO(a r0) {
        return r0.f;
    }

    static /* synthetic */ void xO(a r0, long r1, IMGameResBean r3) {
        r0.HO(r1, r3);
    }

    static /* synthetic */ void yO(a r0, long r1, IMPKAcceptResBean r3) {
        r0.FO(r1, r3);
    }

    static /* synthetic */ String zO(a r0) {
        return r0.a;
    }

    public synchronized void BO() {
        monitor-enter(this);
        com.yy.base.logger.m.l("FTRoomGroupFTRoomGroupTextGroupGameInvite", "取消pk游戏邀请pkId : %s,是否有邀请=%s", new Object[]{this.a, Boolean.valueOf(EO())});     // Catch: Throwable -> L9
        if (EO() == false) goto L6;
        IMGameCancelReqBean r0 = IMGameCancelReqBean.newBuilder().fromType(GameProDef.GROUP_PK_REQ).pkId(this.a).build();     // Catch: Throwable -> L9
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).KD(this.a);     // Catch: Throwable -> L9
        DO().Ic(r0, this.b, this.f);     // Catch: Throwable -> L9
        LO();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L6:
        com.yy.base.logger.m.d("FTRoomGroupFTRoomGroupTextGroupGameInvite", "当前已没有邀请", new Object[0]);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public void IO(@NonNull d r2) {
        if (r2 == null) goto L5;
        this.d.add(r2);
        return;
    }

    public synchronized void JO(String r8, String r9) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (EO() == false) goto L8;
        com.yy.base.logger.m.d("FTRoomGroupFTRoomGroupTextGroupGameInvite", "onPkGameImPkRes 当前已有邀请，pkid = %s", new Object[]{this.a});     // Catch: Throwable -> L20
        HO(1, null);     // Catch: Throwable -> L20
        boolean r10 = com.yy.base.g.a;     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L8:
        GameInfo r0 = CO(r8);     // Catch: Throwable -> L20
        if (r0 != null) goto L12;
        monitor-exit(this);
        return;
    L12:
        UserInfoKS r4 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: Throwable -> L20
        if (r4 == null) goto L17;
        com.yy.base.logger.m.l("FTRoomGroupFTRoomGroupTextGroupGameInvite", "发送pk游戏邀请 gameId = %s，groupId：%s", new Object[]{r8, r9});     // Catch: Throwable -> L20
        DO().rj(IMGameReqBean.newBuilder().fromType(GameProDef.GROUP_PK_REQ).gameId(r8).gameVerion(r0.getModulerVer()).isGoldGame(r0.isGoldGame()).myNick(r4.nick).myPicUrl(r4.avatar).mySex(r4.sex).build(), new C1364a(this, r9));     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L17:
        com.yy.base.logger.m.d("FTRoomGroupFTRoomGroupTextGroupGameInvite", "sendPkInvite,自己的信息为空 or game info null %s, %s", new Object[]{r4, r0});     // Catch: Throwable -> L20
        HO(2, null);     // Catch: Throwable -> L20
        monitor-exit(this);
    }

    public void MO(@NonNull d r2) {
        if (r2 == null) goto L5;
        this.d.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.callback.d
    public void YE(GameInviteData r4) {
        if (r4.mPkId.equals(this.a) == false) goto L5;
        LO();
    L5:
        Iterator<d> r0 = this.d.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        r0.next().e(r4.mPkId);
        goto L7
    }

    void init() {
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).KN(this);
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).yn().XA(this.f);
    }

    public synchronized void tO(String r5, String r6) {
        monitor-enter(this);
        com.yy.base.logger.m.l("FTRoomGroupFTRoomGroupTextGroupGameInvite", "接受pk游戏邀请pkId : %s，gameId：%s", new Object[]{r5, r6});     // Catch: Throwable -> L6
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());     // Catch: Throwable -> L6
        DO().mO(IMPKAcceptReqBean.newBuilder().accept(true).isGoldGame(CO(r6).isGoldGame()).my_nick(r0.nick).my_pic_url(r0.avatar).my_sex(r0.sex).gameVersion(CO(r6).getModulerVer()).pk_id(r5).build(), new b(this, r6));     // Catch: Throwable -> L6
        com.yy.hiyo.channel.cbase.channelhiido.a.a.k3(r6);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
