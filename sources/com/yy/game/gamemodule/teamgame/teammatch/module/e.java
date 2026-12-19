package com.yy.game.gamemodule.teamgame.teammatch.module;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.game.gamemodule.teamgame.teammatch.model.TeamInfo;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.n;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.o;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.p;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.q;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.r;
import com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.s;
import com.yy.game.gamemodule.teamgame.teammatch.provider.TeamRoomDataModel;
import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e extends com.yy.framework.core.k implements com.yy.game.gamemodule.teamgame.teammatch.services.j, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.c {
    private long a;
    private volatile String b;
    private com.yy.game.gamemodule.teamgame.teammatch.services.i c;
    private com.yy.game.gamemodule.teamgame.teammatch.services.e d;
    private p f;
    private o g;
    private long h;
    private int i;
    private com.yy.game.gamemodule.teamgame.teammatch.protocol.b j;
    private Runnable k;
    private Runnable l;

    class a implements com.yy.game.gamemodule.teamgame.teammatch.services.c {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j a;
        final /* synthetic */ String b;
        final /* synthetic */ GameInfo c;
        final /* synthetic */ long d;
        final /* synthetic */ e e;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.module.e$a$a, reason: collision with other inner class name */
        class RunnableC0941a implements Runnable {
            final /* synthetic */ TeamInfo a;
            final /* synthetic */ a b;

            RunnableC0941a(a r1, TeamInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.a(this.a);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ int b;
            final /* synthetic */ a c;

            b(a r1, long r2, int r4) {
                this.c = r1;
                this.a = r2;
                this.b = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.c;
                com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j r1 = r0.a;
                if (r1 == null) goto L6;
                r1.b(r0.b, r0.c.gid, r0.d, this.a, this.b);
                return;
            }
        }

        a(e r1, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j r2, String r3, GameInfo r4, long r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.c
        public void a(long r2, int r4) {
            u.W(new b(this, r2, r4));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.c
        public void b(TeamInfo r3, long r4) {
            if (r3 == null) goto L4;
            e.vO(this.e, r3.getTeamId());
        L4:
            e r0 = this.e;
            e.BO(r0, e.CO(r0, r4));
            e.DO(this.e);
            u.W(new RunnableC0941a(this, r3));
        }
    }

    class b implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f a;
        final /* synthetic */ e b;

        class a implements Runnable {
            final /* synthetic */ TeamInfo a;
            final /* synthetic */ b b;

            a(b r1, TeamInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.a(this.a);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.module.e$b$b, reason: collision with other inner class name */
        class RunnableC0942b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ b b;

            RunnableC0942b(b r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.b(this.a);
                return;
            }
        }

        b(e r1, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g
        public void a(TeamInfo r3, long r4) {
            if (r3 == null) goto L4;
            e.vO(this.b, r3.getTeamId());
        L4:
            e r0 = this.b;
            e.BO(r0, e.CO(r0, r4));
            e.DO(this.b);
            u.W(new a(this, r3));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g
        public void b(long r2) {
            u.W(new RunnableC0942b(this, r2));
        }
    }

    class c implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.a a;
        final /* synthetic */ e b;

        c(e r1, com.yy.game.gamemodule.teamgame.teammatch.protocol.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g
        public void a(TeamInfo r4, long r5) {
            if (r4 != null) goto L5;
            com.yy.base.logger.m.l("TeamRoomController", "refreshTeamInfo获取到的队伍信息是空的", new Object[0]);
            return;
        L5:
            e.GO(this.b, System.currentTimeMillis());
            e.vO(this.b, r4.getTeamId());
            e.BO(this.b, r5);
            e.DO(this.b);
            com.yy.game.gamemodule.teamgame.teammatch.protocol.a r0 = this.a;
            if (r0 == null) goto L9;
            r0.a(r4, r5);
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g
        public void b(long r4) {
            if (r4 != 2001) goto L5;
            e.wO(this.b);
            e.HO(this.b);
        L5:
            com.yy.game.gamemodule.teamgame.teammatch.protocol.a r0 = this.a;
            if (r0 == null) goto L9;
            r0.b(r4);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ e a;

        class a implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g
            public void a(TeamInfo r4, long r5) {
                if (r4 != null) goto L5;
                com.yy.base.logger.m.l("TeamRoomController", "refreshTeamInfo获取到的队伍信息是空的", new Object[0]);
                return;
            L5:
                e.GO(this.a.a, System.currentTimeMillis());
                e.vO(this.a.a, r4.getTeamId());
                e.BO(this.a.a, r5);
                e.DO(this.a.a);
            }

            @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.g
            public void b(long r4) {
                if (r4 != 2001) goto L6;
                e.wO(this.a.a);
                e.HO(this.a.a);
                return;
            }
        }

        d(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = System.currentTimeMillis();
            if (e.FO(this.a) != 0) goto L5;
        L6:
            com.yy.game.gamemodule.teamgame.teammatch.protocol.c.i(new a(this));
            return;
        L5:
            if ((r0 - e.FO(this.a)) >= (e.AO(this.a) * 1000)) goto L6;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.module.e$e, reason: collision with other inner class name */
    class C0943e implements s {
        final /* synthetic */ s a;
        final /* synthetic */ e b;

        C0943e(e r1, s r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.s
        public void a(String r2, long r3) {
            s r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.s
        public void b(String r2) {
            s r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }
    }

    class f implements com.yy.game.gamemodule.teamgame.teammatch.protocol.a {
        final /* synthetic */ e a;

        f(e r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.a
        public void a(TeamInfo r1, long r2) {
            if (r1 == null) goto L5;
            com.yy.base.logger.m.l("TeamRoomController", "refreshTeamInfo:" + r1, new Object[0]);
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.a
        public void b(long r1) {
        }
    }

    class g implements com.yy.game.gamemodule.teamgame.teammatch.services.f {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.services.d a;
        final /* synthetic */ e b;

        class a implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ g b;

            a(g r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.game.gamemodule.teamgame.teammatch.services.d r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.b(this.a);
                return;
            }
        }

        g(e r1, com.yy.game.gamemodule.teamgame.teammatch.services.d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.f
        public void a(long r2) {
            u.W(new a(this, r2));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.f
        public void b(TeamInfo r3, long r4) {
            e.tO(this.b, r3, r4, this.a);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.f
        public void c(TeamInfo r1) {
        }
    }

    class h implements Runnable {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.services.d a;
        final /* synthetic */ e b;

        h(e r1, com.yy.game.gamemodule.teamgame.teammatch.services.d r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.game.gamemodule.teamgame.teammatch.services.d r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(e.uO(this.b));
            return;
        }
    }

    class i implements Runnable {
        final /* synthetic */ e a;

        class a implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.a {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.a
            public void a(long r4) {
                e.yO(this.a.a, 0);
                if (r4 != 2001) goto L6;
                e.wO(this.a.a);
                return;
            }

            @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.a
            public void b() {
                e.zO(this.a.a);
                if (e.xO(this.a.a) != 3) goto L10;
                com.yy.base.logger.m.l("TeamRoomController", "心跳超时，自动退出", new Object[0]);
                TeamRoomDataModel r0 = TeamRoomDataModel.instance;
                TeamInfo r1 = r0.getTeamInfo(e.uO(this.a.a));
                if (r1 != null) goto L7;
                return;
            L7:
                if (r1.getStatus() == 7) goto L12;
                r0.setTeamStatus(e.uO(this.a.a), 8);
                return;
            L12:
                return;
            }
        }

        i(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.LO();
            com.yy.game.gamemodule.teamgame.teammatch.protocol.c.g(e.uO(this.a), new a(this));
        }
    }

    class j implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.d {
        final /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e a;
        final /* synthetic */ e b;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ int c;
            final /* synthetic */ String d;
            final /* synthetic */ List f;
            final /* synthetic */ j g;

            a(j r1, String r2, String r3, int r4, String r5, List r6) {
                this.g = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e r1 = this.g.a;
                if (r1 == null) goto L6;
                r1.b(this.a, this.b, this.c, this.d, this.f);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ j b;

            b(j r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.a(this.a);
                return;
            }
        }

        j(e r1, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.d
        public void a(long r2) {
            u.W(new b(this, r2));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.d
        public void b(String r9, String r10, int r11, String r12, List<TeamUserInfo> r13) {
            u.W(new a(this, r9, r10, r11, r12, r13));
        }
    }

    class k implements q {
        final /* synthetic */ r a;
        final /* synthetic */ e b;

        class a implements Runnable {
            final /* synthetic */ TeamInfo a;
            final /* synthetic */ long b;
            final /* synthetic */ k c;

            a(k r1, TeamInfo r2, long r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                k r0 = this.c;
                if (r0.a == null) goto L8;
                TeamInfo r1 = this.a;
                if (r1 == null) goto L9;
                e.vO(r0.b, r1.getTeamId());
                e r2 = this.c.b;
                e.BO(r2, e.CO(r2, this.b));
                e.DO(this.c.b);
                this.c.a.b(this.a.getGameId(), this.a.getTeamTemplate(), this.a.getRoomId(), this.a.getTeamId());
                return;
            L9:
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ String b;
            final /* synthetic */ long c;
            final /* synthetic */ k d;

            b(k r1, String r2, String r3, long r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                r r0 = this.d.a;
                if (r0 == null) goto L6;
                r0.a(this.a, this.b, this.c);
                return;
            }
        }

        k(e r1, r r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.q
        public void a(String r8, String r9, long r10) {
            u.W(new b(this, r8, r9, r10));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.q
        public void b(TeamInfo r2, long r3) {
            u.W(new a(this, r2, r3));
        }
    }

    class l implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.l {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        class a implements Runnable {
            final /* synthetic */ long a;
            final /* synthetic */ l b;

            a(l r1, long r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (e.EO(this.b.b) == null) goto L6;
                e.EO(this.b.b).b(this.a);
                return;
            }
        }

        l(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.l
        public void a(long r5) {
            TeamRoomDataModel r0 = TeamRoomDataModel.instance;
            TeamInfo r1 = r0.getTeamInfo(this.a);
            if (r1 != null) goto L5;
        L11:
            u.W(new a(this, r5));
            return;
        L5:
            if (r1.getStatus() != 5) goto L9;
            String r2 = this.a;
            int r3 = 4;
        L7:
            r0.setTeamStatus(r2, r3);
            goto L11
        L9:
            if (r1.getStatus() != 2) goto L11;
            r2 = this.a;
            r3 = 1;
            goto L7
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.l
        public void b(String r1, boolean r2) {
        }
    }

    class m implements com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.m {
        final /* synthetic */ n a;
        final /* synthetic */ e b;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ m b;

            a(m r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                n r0 = this.b.a;
                if (r0 == null) goto L6;
                r0.a(this.a);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ long b;
            final /* synthetic */ m c;

            b(m r1, String r2, long r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                n r0 = this.c.a;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        m(e r1, n r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.m
        public void a(String r2) {
            u.W(new a(this, r2));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.m
        public void b(String r2, long r3) {
            u.W(new b(this, r2, r3));
        }
    }

    public e(com.yy.framework.core.m r3) {
        super(r3);
        this.a = 15;
        this.k = new i(this);
        this.l = new d(this);
        com.yy.game.gamemodule.teamgame.teammatch.protocol.b r4 = new com.yy.game.gamemodule.teamgame.teammatch.protocol.b();
        this.j = r4;
        r4.p(this);
        this.j.q();
        z.i().p(com.yy.appbase.notify.a.v, this);
    }

    static /* synthetic */ long AO(e r2) {
        return r2.a;
    }

    static /* synthetic */ long BO(e r0, long r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ long CO(e r0, long r1) {
        return r0.IO(r1);
    }

    static /* synthetic */ void DO(e r0) {
        r0.PO();
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.services.i EO(e r0) {
        return r0.c;
    }

    static /* synthetic */ long FO(e r2) {
        return r2.h;
    }

    static /* synthetic */ long GO(e r0, long r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ void HO(e r0) {
        r0.KO();
    }

    private long IO(long r5) {
        if (r5 >= 15) goto L6;
        com.yy.base.logger.m.l("TeamRoomController", "后台返回的心跳有问题:" + r5, new Object[0]);
        return 15;
    L6:
        return r5;
    }

    private void JO(TeamInfo r3, long r4, com.yy.game.gamemodule.teamgame.teammatch.services.d r6) {
        if (r3 != null) goto L6;
        com.yy.base.logger.m.l("TeamRoomController", "createTeamSuccess:队伍信息为空", new Object[0]);
        return;
    L6:
        this.b = r3.getTeamId();
        this.a = IO(r4);
        com.yy.base.logger.m.l("TeamRoomController", "createTeamSuccess:teamId:" + this.b + ", 心跳时间:" + this.a, new Object[0]);
        PO();
        u.W(new h(this, r6));
    }

    private void KO() {
        if (TextUtils.isEmpty(this.b) == true) goto L10;
        TeamRoomDataModel r0 = TeamRoomDataModel.instance;
        TeamInfo r1 = r0.getTeamInfo(this.b);
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.getStatus() == 7) goto L12;
        r0.setTeamStatus(this.b, 8);
        return;
    L12:
        return;
    }

    private void PO() {
        if (TextUtils.isEmpty(this.b) == true) goto L6;
        LO();
        return;
    }

    private void QO() {
        com.yy.base.logger.m.l("TeamRoomController", "停止心跳", new Object[0]);
        this.a = 15;
        u.Z(this.k);
    }

    static /* synthetic */ void tO(e r0, TeamInfo r1, long r2, com.yy.game.gamemodule.teamgame.teammatch.services.d r4) {
        r0.JO(r1, r2, r4);
    }

    static /* synthetic */ String uO(e r0) {
        return r0.b;
    }

    static /* synthetic */ String vO(e r0, String r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void wO(e r0) {
        r0.QO();
    }

    static /* synthetic */ int xO(e r0) {
        return r0.i;
    }

    static /* synthetic */ int yO(e r0, int r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ int zO(e r2) {
        int r0 = r2.i;
        r2.i = r0 + 1;
        return r0;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void Fi(GameInfo r9, int r10, UserInfoKS r11, String r12, int r13, r r14) {
        if (r11 != null) goto L7;
        com.yy.base.logger.m.l("TeamRoomController", "playAgain:用户信息为空", new Object[0]);
        return;
    L7:
        if (TextUtils.isEmpty(r12) == false) goto L10;
        com.yy.base.logger.m.l("TeamRoomController", "playAgain:roomId为空", new Object[0]);
        return;
    L10:
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.m(r9, r10, TeamUserInfo.createFromUserInfo(r11), r12, r13, new k(this, r14));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public String Js() {
        return this.b;
    }

    public void LO() {
        u.Z(this.k);
        u.r(this.k, this.a * 1000);
    }

    public void MO(String r3) {
        TeamRoomDataModel.instance.setTeamStatus(r3, 4);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void Mw(com.yy.game.gamemodule.teamgame.teammatch.services.i r1) {
        this.c = r1;
    }

    public void NO() {
        QO();
        u.Z(this.l);
        com.yy.game.gamemodule.teamgame.teammatch.protocol.b r0 = this.j;
        if (r0 == null) goto L6;
        r0.r();
        return;
    }

    public void OO(com.yy.game.gamemodule.teamgame.teammatch.protocol.a r10) {
        if (getCurrentWindow() != null) goto L5;
    L7:
        u.Z(this.l);
        u.r(this.l, this.a * 1000);
        long r0 = System.currentTimeMillis();
        long r5 = this.h;
        if (r5 != 0) goto L10;
    L11:
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.i(new c(this, r10));
        return;
    L10:
        if ((r0 - r5) > (this.a * 1000)) goto L11;
        return;
    L5:
        if (getCurrentWindow().getWindowType() == 106) goto L7;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.c
    public void Rt(String r1, String r2, TeamUserInfo r3, int r4) {
        o r5 = this.g;
        if (r5 == null) goto L6;
        r5.a(r1, r2, r3);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void Ss(o r1) {
        this.g = r1;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void Tl(String r4, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.k r5) {
        this.b = "";
        QO();
        TeamRoomDataModel.instance.clearTeamInfo(r4);
        com.yy.base.logger.m.l("TeamRoomController", "LeaveTeam:清除Team信息:" + r4, new Object[0]);
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.f(r4, r5);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void U5(String r2, n r3) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        com.yy.base.logger.m.l("TeamRoomController", "teamMatchCancel:teamId为空", new Object[0]);
        return;
    L6:
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.l(r2, new m(this, r3));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.c
    public void Wr(TeamInfo r7) {
        if (r7 != null) goto L6;
        com.yy.base.logger.m.l("TeamRoomController", "onTeamChangedNotify:teamInfo为空", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("TeamRoomController", "onTeamChangedNotify:" + r7, new Object[0]);
        List<TeamUserInfo> r2 = r7.getTeamUserInfoList();
        if (r2 == null) goto L14;
        Iterator<TeamUserInfo> r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L14;
        TeamUserInfo r4 = r3.next();
        if (r4 == null) goto L10;
        com.yy.base.logger.m.l("TeamRoomController", "队伍成员信息:" + r4, new Object[0]);
    L14:
        com.yy.game.gamemodule.teamgame.teammatch.services.e r0 = this.d;
        if (r0 == null) goto L23;
        r0.bi(r7);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.c
    public void bo(String r2, String r3, int r4) {
        p r0 = this.f;
        if (r0 == null) goto L6;
        r0.a(r2, r3, r4);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void gI(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.f r2) {
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.i(new b(this, r2));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.c
    public void iO(TeamInfo r2) {
        QO();
        com.yy.game.gamemodule.teamgame.teammatch.services.i r0 = this.c;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public void mo709if(String r9, GameInfo r10, int r11, boolean r12, boolean r13) {
        if (TextUtils.isEmpty(r9) == false) goto L6;
        com.yy.base.logger.m.l("TeamRoomController", "teamMatchStart:teamId为空", new Object[0]);
        return;
    L6:
        TeamRoomDataModel r0 = TeamRoomDataModel.instance;
        TeamInfo r1 = r0.getTeamInfo(r9);
        if (r1 != null) goto L9;
    L15:
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.k(r9, r10, r11, r12, r13, new l(this, r9));
        return;
    L9:
        if (r1.getStatus() != 1) goto L13;
        int r2 = 2;
    L11:
        r0.setTeamStatus(r9, r2);
        goto L15
    L13:
        if (r1.getStatus() != 4) goto L15;
        r2 = 5;
        goto L11
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void kE(o r1) {
        this.g = null;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void kq(com.yy.game.gamemodule.teamgame.teammatch.services.i r1) {
        this.c = null;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void lJ(com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.e r2) {
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.h(new j(this, r2));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2.a != com.yy.appbase.notify.a.v) goto L6;
        OO(new f(this));
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void qF(GameInfo r2, int r3, boolean r4, UserInfoKS r5, com.yy.game.gamemodule.teamgame.teammatch.services.d r6) {
        if (r5 != null) goto L5;
        com.yy.base.logger.m.l("TeamRoomController", "createRoom:传进的用户信息为空", new Object[0]);
        return;
    L5:
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.b(r2, r3, r4, TeamUserInfo.createFromUserInfo(r5), new g(this, r6));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void sa(GameInfo r13, @NonNull int r14, @NonNull String r15, @NonNull UserInfoKS r16, @NonNull long r17, com.yy.game.gamemodule.teamgame.teammatch.protocol.callback.j r19) {
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.e(r13, r14, r15, TeamUserInfo.createFromUserInfo(r16), r17, new a(this, r19, r15, r13, r17));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public TeamInfo wp(String r4) {
        com.yy.base.logger.m.l("TeamRoomController", "获取TeamId:" + r4 + "的队伍信息", new Object[0]);
        return TeamRoomDataModel.instance.getTeamInfo(r4);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void xL(com.yy.game.gamemodule.teamgame.teammatch.services.e r1) {
        this.d = r1;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.services.j
    public void xj(String r2, int r3, s r4) {
        com.yy.game.gamemodule.teamgame.teammatch.protocol.c.a(r2, r3, new C0943e(this, r4));
    }
}
