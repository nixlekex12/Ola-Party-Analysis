package com.yy.game.gamemodule.teamgame.teammatch.provider;

import com.live.party.R;
import com.yy.framework.core.m;
import com.yy.game.gamemodule.teamgame.teammatch.module.TeamGameBarrageController;
import com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController;
import com.yy.game.gamemodule.teamgame.teammatch.module.e;
import com.yy.game.gamemodule.teamgame.teammatch.services.g;
import com.yy.game.gamemodule.teamgame.teammatch.services.h;
import com.yy.game.gamemodule.teamgame.teammatch.services.j;
import com.yy.game.gamemodule.teamgame.teammatch.services.k;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.l;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.yy.game.gamemodule.teamgame.teammatch.module.a {
    g c;
    h d;
    e f;
    d g;
    com.yy.game.gamemodule.teamgame.teammatch.interfaces.b h;

    class a implements com.yy.game.gamemodule.teamgame.teammatch.interfaces.a {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.interfaces.a
        public com.yy.game.gamemodule.teamgame.teammatch.model.invite.b a() {
            return this.a.g.D5();
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.interfaces.a
        public com.yy.hiyo.share.base.c b() {
            return (com.yy.hiyo.share.base.c) this.a.getServiceManager().U(com.yy.hiyo.share.base.c.class);
        }
    }

    class b implements k {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.k
        public com.yy.game.gamemodule.teamgame.teammatch.services.b a() {
            return this.a.g;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.k
        public j b() {
            return this.a.f;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.k
        public h c() {
            return this.a.d;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.k
        public g d() {
            return this.a.c;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.provider.c$c, reason: collision with other inner class name */
    class C0950c implements com.yy.game.gamemodule.teamgame.teammatch.interfaces.b {
        final /* synthetic */ c a;

        C0950c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.interfaces.b
        public void a(long r1, String r3, GameInfo r4) {
            e r2 = this.a.f;
            if (r2 == null) goto L6;
            r2.MO(r3);
            return;
        }
    }

    public c(m r1, com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r2) {
        super(r1, r2);
        this.h = new C0950c(this);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.a
    public void uO(l r4) {
        GameInfo r5 = r4.getGameInfo();
        this.c = new TeamGameBarrageController();
        this.f = new e(this.mEnvironment);
        this.g = new d(getEnvironment(), r5.getGid(), R.drawable.wolf_match_window_bg);
        TeamInviteServicesController r6 = new TeamInviteServicesController(new a(this), getServiceManager());
        this.d = r6;
        r6.e(this.h);
        this.a = new b(this);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.module.a
    public void vO() {
        h r0 = this.d;
        if (r0 == null) goto L5;
        r0.g();
        this.d = null;
    L5:
        e r1 = this.f;
        if (r1 == null) goto L8;
        r1.NO();
        this.f = null;
    L8:
        g r2 = this.c;
        if (r2 == null) goto L12;
        r2.d();
        this.c = null;
        return;
    }
}
