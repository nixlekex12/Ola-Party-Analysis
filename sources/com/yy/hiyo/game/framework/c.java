package com.yy.hiyo.game.framework;

import com.yy.framework.core.m;
import com.yy.hiyo.game.base.TeamUserInfo;
import com.yy.hiyo.game.service.bean.l;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c extends com.yy.framework.core.k {
    protected com.yy.hiyo.game.service.protocol.g a;
    protected l b;
    private boolean c;

    public c(m r1, com.yy.hiyo.game.service.protocol.g r2) {
        super(r1);
        this.a = r2;
    }

    private boolean tO() {
        l r0 = this.b;
        if (r0 != null) goto L7;
        com.yy.base.logger.m.d("AbsTeamMatcher", "contextAvailable failed, teamMatchContext = null", new Object[0]);
        return false;
    L7:
        if (r0.getGameInfo() != null) goto L10;
        com.yy.base.logger.m.d("AbsTeamMatcher", "contextAvailable failed, gameInfo = null", new Object[0]);
        return false;
    L10:
        return true;
    }

    protected void uO() {
        com.yy.hiyo.game.service.protocol.g r0 = this.a;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.c = false;
    }

    protected void vO(String r4, String r5, int r6, String r7, String r8, List<TeamUserInfo> r9) {
        Object[] r0 = new Object[6];
        int r1 = 0;
        r0[0] = r4;
        r0[1] = r5;
        r0[2] = Integer.valueOf(r6);
        r0[3] = r7;
        if (r9 == null) goto L6;
        r1 = r9.size();
    L6:
        r0[4] = Integer.valueOf(r1);
        r0[5] = r8;
        k.h("teamGameMatch", "match finish,teamId=%s, gid=%s, modeId=%d, roomId=%s, team user count=%d, url=%s", r0);
        this.b.y(r7);
        this.b.C(r8);
        this.b.A(r4);
        this.b.B(r9);
        this.b.x(r6);
        com.yy.hiyo.game.service.protocol.g r10 = this.a;
        if (r10 == null) goto L10;
        r10.c(this.b);
        return;
    }

    public boolean vq() {
        return this.c;
    }

    protected abstract void wO();

    protected void xO() {
        this.c = true;
    }

    protected void yO(String r2) {
        this.b.A(r2);
        com.yy.hiyo.game.service.protocol.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }

    public void zO(l r2) {
        this.b = r2;
        if (tO() == true) goto L5;
        return;
    L5:
        com.yy.hiyo.game.service.protocol.g r0 = this.a;
        if (r0 == null) goto L8;
        r0.d(r2);
    L8:
        wO();
    }
}
