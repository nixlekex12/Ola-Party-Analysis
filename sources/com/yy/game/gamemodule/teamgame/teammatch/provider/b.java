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
public class b extends c {
    com.yy.game.gamemodule.teamgame.teammatch.provider.a i;

    class a implements com.yy.game.gamemodule.teamgame.teammatch.interfaces.a {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.interfaces.a
        public com.yy.game.gamemodule.teamgame.teammatch.model.invite.b a() {
            return this.a.i.D5();
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.interfaces.a
        public com.yy.hiyo.share.base.c b() {
            return (com.yy.hiyo.share.base.c) this.a.getServiceManager().U(com.yy.hiyo.share.base.c.class);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.provider.b$b, reason: collision with other inner class name */
    class C0949b implements k {
        final /* synthetic */ b a;

        C0949b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.services.k
        public com.yy.game.gamemodule.teamgame.teammatch.services.b a() {
            return this.a.i;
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

    public b(m r1, com.yy.game.gamemodule.teamgame.teammatch.interfaces.c r2) {
        super(r1, r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.provider.c, com.yy.game.gamemodule.teamgame.teammatch.module.a
    public void uO(l r5) {
        GameInfo r0 = r5.getGameInfo();
        int r6 = r5.f();
        this.c = new TeamGameBarrageController();
        this.f = new e(this.mEnvironment);
        this.i = new com.yy.game.gamemodule.teamgame.teammatch.provider.a(getEnvironment(), r0.getGid(), R.drawable.wolf_match_window_bg, r6);
        TeamInviteServicesController r7 = new TeamInviteServicesController(new a(this), getServiceManager());
        this.d = r7;
        r7.e(this.h);
        this.a = new C0949b(this);
    }
}
