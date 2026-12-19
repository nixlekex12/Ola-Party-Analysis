package com.yy.game.gamemodule.base;

import com.yy.base.taskexecutor.u;
import com.yy.framework.core.e;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.k;
import com.yy.hiyo.game.framework.match.MatchGameWindow;
import com.yy.hiyo.game.service.callback.o;
import com.yy.hiyo.game.service.protocol.d;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.hiyo.game.framework.match.a {

    /* JADX INFO: renamed from: com.yy.game.gamemodule.base.a$a, reason: collision with other inner class name */
    class RunnableC0873a implements Runnable {
        final /* synthetic */ a a;

        RunnableC0873a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023775").p("function_id", "show").p("gid", this.a.h.getGid());
            k.h("NormalGameMatcher", com.yy.base.utils.json.a.o(r0), new Object[0]);
            i.O(r0);
        }
    }

    public a(m r1, d r2) {
        super(r1, r2);
    }

    public void BO(GameInfo r1, com.yy.hiyo.game.service.bean.i r2) {
        yO(true);
    }

    public void CO(GameInfo r1, com.yy.hiyo.game.service.bean.i r2) {
    }

    public boolean DO(GameInfo r6, com.yy.hiyo.game.service.bean.i r7) {
        if (r6 != null) goto L6;
        k.f("matchGame", "%s 进入匹配页，传入的gameInfo为空", new Object[]{"[游戏匹配]"});
        vO(r6, r7, 1);
        return false;
    L6:
        return true;
    }

    @Override // com.yy.hiyo.game.framework.match.a
    public void R6(GameInfo r3, com.yy.hiyo.game.service.bean.i r4, o r5) {
        k.f("matchGame", "%s 进入匹配页，gameInfo = %s,context=%s", new Object[]{"[游戏匹配]", r3, r4});
        this.g = r4;
        this.h = r3;
        GameDataModel.instance.setMatchGameId(r3.getGid());
        if (DO(r3, r4) == false) goto L6;
        CO(r3, r4);
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.a, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        MatchGameWindow r2 = this.b;
        if (r2 == null) goto L6;
        r2.mb();
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r1) {
        super.onWindowHidden(r1);
        GameDataModel.instance.stopGameMatchBeat();
        MatchGameWindow r2 = this.b;
        if (r2 == null) goto L6;
        r2.q9();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r1) {
        super.onWindowShown(r1);
        u.q(new RunnableC0873a(this));
    }

    @Override // com.yy.hiyo.game.framework.match.a
    public void tO(boolean r1) {
    }

    @Override // com.yy.hiyo.game.framework.match.a
    public void uO(GameInfo r3, com.yy.hiyo.game.service.bean.i r4) {
        z.i().p(e.e, this);
        z.i().p(e.p, this);
        super.uO(r3, r4);
    }

    @Override // com.yy.hiyo.game.framework.match.a
    public void vO(GameInfo r3, com.yy.hiyo.game.service.bean.i r4, int r5) {
        z.i().t(e.e, this);
        z.i().t(e.p, this);
        zO();
        super.vO(r3, r4, r5);
    }

    @Override // com.yy.hiyo.game.framework.match.a
    public void wO() {
    }

    @Override // com.yy.hiyo.game.framework.match.a
    public void zO() {
        super.zO();
        this.d = false;
        this.f = 0;
        GameDataModel.instance.setMatchGameId("");
    }
}
