package com.yy.game.gamemodule.teamgame;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.r;
import com.yy.framework.core.m;
import com.yy.game.gamemodule.teamgame.teammatch.model.TeamInfo;
import com.yy.game.gamemodule.teamgame.teammatch.provider.TeamRoomDataModel;
import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.game.framework.core.player.s;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class f extends com.yy.hiyo.game.framework.a {
    public f(m r1, int r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.match.a tO(com.yy.hiyo.game.service.protocol.d r1) {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.a
    public s uO(com.yy.hiyo.game.service.protocol.c r3) {
        s r4 = this.a;
        if (r4 == null) goto L5;
        return r4;
    L5:
        TeamGamePlayer r5 = new TeamGamePlayer(getEnvironment(), this.f);
        this.a = r5;
        return r5;
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.b vO(com.yy.hiyo.game.service.protocol.e r1) {
        return null;
    }

    @Override // com.yy.hiyo.game.framework.a
    public com.yy.hiyo.game.framework.c wO(com.yy.hiyo.game.service.protocol.g r3) {
        return new com.yy.game.gamemodule.teamgame.teammatch.a(getEnvironment(), this.m);
    }

    @Override // com.yy.hiyo.game.framework.a
    public void zO(l r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.getGameInfo() != null) goto L6;
        return;
    L6:
        if (r.e(r7.g()) == false) goto L8;
        return;
    L8:
        if (r.e(r7.k()) == true) goto L26;
        com.yy.hiyo.game.service.bean.teamgame.a r0 = new com.yy.hiyo.game.service.bean.teamgame.a(GameContextDef$JoinFrom.FROM_MATCH);
        r0.setGameInfo(r7.getGameInfo());
        r0.setPlayerSessionId(r7.g());
        r0.setGameUrl(r7.k());
        r0.c(r7.f());
        String r1 = r7.i();
        TeamInfo r2 = TeamRoomDataModel.instance.getTeamInfo(r1);
        if (r2 == null) goto L13;
        r0.addExtendValue("isGoldGame", Boolean.valueOf(r2.isGoldGame()));
    L13:
        r0.d(r1);
        ArrayList r3 = new ArrayList();
        List<TeamUserInfo> r4 = r7.j();
        g0 r5 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r4 == null) goto L20;
        Iterator<TeamUserInfo> r6 = r4.iterator();
    L17:
        if (r6.hasNext() == false) goto L19;
        r3.add(r5.u3(r6.next().getUid()));
        goto L17
    L19:
        r0.e(r3);
    L20:
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).Yx(r7.getGameInfo(), r0);
        return;
    }
}
