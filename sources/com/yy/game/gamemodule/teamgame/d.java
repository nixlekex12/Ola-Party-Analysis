package com.yy.game.gamemodule.teamgame;

import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.game.gamemodule.teamgame.teammatch.model.TeamInfo;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.i;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.s;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.n;
import com.yy.hiyo.im.r;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes5.dex */
public class d extends k implements s, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.b {
    private ConcurrentLinkedQueue<com.yy.hiyo.game.service.callback.k> a;
    private com.yy.game.gamemodule.teamgame.teammatch.protocol.b b;

    class a implements com.yy.game.gamemodule.teamgame.teammatch.services.f {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ long b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;
        final /* synthetic */ com.yy.hiyo.game.service.callback.k e;
        final /* synthetic */ d f;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.d$a$a, reason: collision with other inner class name */
        class RunnableC0928a implements Runnable {
            final /* synthetic */ TeamInfo a;
            final /* synthetic */ a b;

            RunnableC0928a(a r1, TeamInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.b;
                com.yy.hiyo.game.service.callback.k r1 = r0.e;
                if (r1 == null) goto L6;
                r1.f(r0.a.getGid(), this.a.getTeamId(), this.b.c);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ a b;

            b(a r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.b;
                com.yy.hiyo.game.service.callback.k r1 = r0.e;
                if (r1 == null) goto L6;
                r1.c(this.a, r0.a.getGid());
                return;
            }
        }

        a(d r1, GameInfo r2, long r3, int r5, boolean r6, com.yy.hiyo.game.service.callback.k r7) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.e = r7;
        }

        public static /* synthetic */ void d(a r0, GameMessageModel r1, boolean r2) {
            r0.e(r1, r2);
        }

        private /* synthetic */ void e(GameMessageModel r2, boolean r3) {
            m r4 = n.a.B(r2, r3);
            if (r4 == null) goto L6;
            ((r) this.f.getServiceManager().U(r.class)).wx().a(r4, null);
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.f
        public void a(long r2) {
            u.W(new b(this, r2));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.f
        public void b(TeamInfo r1, long r2) {
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.f
        public void c(TeamInfo r8) {
            if (this.a != null) goto L5;
            return;
        L5:
            com.yy.base.logger.m.l("GameTeamInviteController", "teamImInviteReq teamId=", new Object[]{r8.getTeamId()});
            final GameMessageModel r0 = new GameMessageModel();
            r0.setGameId(this.a.getGid());
            r0.setGameName(this.a.getGname());
            r0.setType(0);
            r0.setToUserId(this.b);
            r0.setTeamId(r8.getTeamId());
            r0.setGameTemplate(this.c);
            r0.setGameVersion(Integer.valueOf(this.a.getModulerVer()).intValue());
            r0.setInviteType(2);
            UserInfoKS r1 = ((g0) this.f.getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
            if (r1 != null) goto L8;
        L10:
            final boolean r2 = this.d;
            u.q(new com.yy.game.gamemodule.teamgame.c(this, r0, r2));
            com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(ThirdTrackEvent.d));
            u.W(new RunnableC0928a(this, r8));
            return;
        L8:
            if (r1.ver <= 0) goto L10;
            r0.setFromUserName(r1.nick);
            r0.setFromUserAvatar(r1.avatar);
            r0.setFromUserSex(r1.sex);
            goto L10
        }
    }

    class b implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.h {
        final /* synthetic */ com.yy.hiyo.game.service.callback.k a;
        final /* synthetic */ d b;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ long b;
            final /* synthetic */ b c;

            a(b r1, String r2, long r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.game.service.callback.k r0 = this.c.a;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.d$b$b, reason: collision with other inner class name */
        class RunnableC0929b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ b b;

            RunnableC0929b(b r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.game.service.callback.k r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.g(this.a);
                return;
            }
        }

        b(d r1, com.yy.hiyo.game.service.callback.k r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.h
        public void a(long r2) {
            u.W(new RunnableC0929b(this, r2));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.h
        public void b(String r2, long r3) {
            u.W(new a(this, r2, r3));
        }
    }

    class c implements i {
        final /* synthetic */ com.yy.hiyo.game.service.callback.k a;
        final /* synthetic */ String b;
        final /* synthetic */ d c;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ boolean b;
            final /* synthetic */ int c;
            final /* synthetic */ c d;

            a(c r1, String r2, boolean r3, int r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                c r0 = this.d;
                com.yy.hiyo.game.service.callback.k r1 = r0.a;
                if (r1 == null) goto L6;
                r1.a(r0.b, this.a, this.b, this.c);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ boolean b;
            final /* synthetic */ long c;
            final /* synthetic */ c d;

            b(c r1, String r2, boolean r3, long r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.l("GameTeamInviteController", "teamImInviteAccept onImInviteAcceptFailed", new Object[0]);
                c r0 = this.d;
                com.yy.hiyo.game.service.callback.k r1 = r0.a;
                if (r1 == null) goto L6;
                r1.d(r0.b, this.a, this.b, this.c);
                return;
            }
        }

        c(d r1, com.yy.hiyo.game.service.callback.k r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.i
        public void a(String r7, long r8, boolean r10, long r11) {
            u.W(new b(this, r7, r10, r11));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.i
        public void b(String r2, long r3, boolean r5, int r6) {
            com.yy.base.logger.m.l("GameTeamInviteController", "teamImInviteAccept onImInviteAcceptSuccess", new Object[0]);
            u.W(new a(this, r2, r5, r6));
        }
    }

    public d(com.yy.framework.core.m r1) {
        super(r1);
        this.a = new ConcurrentLinkedQueue();
        com.yy.game.gamemodule.teamgame.teammatch.protocol.b r2 = new com.yy.game.gamemodule.teamgame.teammatch.protocol.b();
        this.b = r2;
        r2.o(this);
        this.b.q();
    }

    public static /* synthetic */ void tO(d r0, GameMessageModel r1) {
        r0.wO(r1);
    }

    public static /* synthetic */ void uO(d r0, GameMessageModel r1) {
        r0.vO(r1);
    }

    private /* synthetic */ void vO(GameMessageModel r3) {
        m r4 = n.a.A(r3);
        if (r4 == null) goto L6;
        ((r) getServiceManager().U(r.class)).wx().a(r4, null);
        return;
    }

    private /* synthetic */ void wO(GameMessageModel r3) {
        m r4 = n.a.A(r3);
        if (r4 == null) goto L6;
        ((r) getServiceManager().U(r.class)).wx().a(r4, null);
        return;
    }

    @Override // com.yy.hiyo.game.service.s
    public void Hp(String r8, String r9, long r10, com.yy.hiyo.game.service.callback.k r12) {
        fw(r8, r9, r10, true, r12);
    }

    @Override // com.yy.hiyo.game.service.s
    public void Lz(GameInfo r10, int r11, UserInfoKS r12, long r13, com.yy.hiyo.game.service.callback.k r15, boolean r16) {
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.d(r10, r11, r12, r13, new a(this, r10, r13, r11, r16, r15));
    }

    @Override // com.yy.hiyo.game.service.s
    public void Rr(com.yy.hiyo.game.service.callback.k r2) {
        ConcurrentLinkedQueue<com.yy.hiyo.game.service.callback.k> r0 = this.a;
        if (r0 == null) goto L6;
        r0.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.game.service.s
    public void fw(String r2, String r3, long r4, boolean r6, com.yy.hiyo.game.service.callback.k r7) {
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.c(r3, r4, new b(this, r7));
        if (r6 == false) goto L14;
        GameInfo r8 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r2);
        if (r8 != null) goto L7;
        return;
    L7:
        final GameMessageModel r9 = new GameMessageModel();
        r9.setGameId(r2);
        r9.setGameName(r8.getGname());
        r9.setType(1);
        r9.setToUserId(r4);
        r9.setTeamId(r3);
        r9.setGameTemplate(r8.getTeamTemplate());
        r9.setGameVersion(Integer.valueOf(r8.getModulerVer()).intValue());
        r9.setInviteType(2);
        UserInfoKS r5 = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r5 != null) goto L10;
    L12:
        u.q(new com.yy.game.gamemodule.teamgame.a(this, r9));
        return;
    L10:
        if (r5.ver <= 0) goto L12;
        r9.setFromUserName(r5.nick);
        r9.setFromUserAvatar(r5.avatar);
        r9.setFromUserSex(r5.sex);
        goto L12
    }

    @Override // com.yy.hiyo.game.service.s
    public void nM(com.yy.hiyo.game.service.callback.k r2) {
        if (this.a != null) goto L5;
        this.a = new ConcurrentLinkedQueue();
    L5:
        if (r2 != null) goto L7;
        return;
    L7:
        if (this.a.contains(r2) == true) goto L11;
        this.a.add(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.b
    public void nn(String r3, String r4, int r5, boolean r6) {
        ConcurrentLinkedQueue<com.yy.hiyo.game.service.callback.k> r0 = this.a;
        if (r0 == null) goto L10;
        Iterator<com.yy.hiyo.game.service.callback.k> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        com.yy.hiyo.game.service.callback.k r2 = r1.next();
        if (r2 == null) goto L6;
        r2.e(r3, r4, r5, r6);
        goto L6
    L16:
        return;
    }

    @Override // com.yy.hiyo.game.service.s
    public void pc(String r6, String r7, int r8, long r9) {
        GameInfo r0 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r6);
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("GameTeamInviteController", "teamInviteByIm teamId= %s", new Object[]{r7});
        final GameMessageModel r1 = new GameMessageModel();
        r1.setGameId(r6);
        r1.setGameName(r0.getGname());
        r1.setType(0);
        r1.setToUserId(r9);
        r1.setTeamId(r7);
        r1.setGameTemplate(r8);
        r1.setGameVersion(Integer.valueOf(r0.getModulerVer()).intValue());
        r1.setInviteType(2);
        UserInfoKS r10 = ((g0) getServiceManager().U(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r10 != null) goto L8;
    L10:
        u.q(new com.yy.game.gamemodule.teamgame.b(this, r1));
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(ThirdTrackEvent.d));
        return;
    L8:
        if (r10.ver <= 0) goto L10;
        r1.setFromUserName(r10.nick);
        r1.setFromUserAvatar(r10.avatar);
        r1.setFromUserSex(r10.sex);
        goto L10
    }

    @Override // com.yy.hiyo.game.service.s
    public void y6(String r12, int r13, String r14, boolean r15, long r16, com.yy.hiyo.game.service.callback.k r18) {
        GameInfo r9 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r12);
        if (r9 != null) goto L5;
        return;
    L5:
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.j(r14, r15, r16, r13, p1.P(r9.getModulerVer()), r9, new c(this, r18, r12));
    }
}
