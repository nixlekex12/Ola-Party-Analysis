package com.yy.game.main;

import android.media.AudioManager;
import com.hiyo.sepservice.service.GameServiceCrashHandler;
import com.live.party.R;
import com.yy.appbase.growth.l;
import com.yy.appbase.ui.toast.h;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.r4;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.q1;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInviteData;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.i;

/* JADX INFO: loaded from: classes5.dex */
public class f extends k {
    private int a;
    com.yy.hiyo.game.service.f b;
    private com.yy.game.main.model.gameext.b c;
    private com.yy.hiyo.game.service.protocol.c d;

    class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ f a;

        /* JADX INFO: renamed from: com.yy.game.main.f$a$a, reason: collision with other inner class name */
        class RunnableC0966a implements Runnable {
            final /* synthetic */ a a;

            RunnableC0966a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                AudioManager r0 = q1.e(g.b);
                if (r0 == null) goto L12;
                m.l("GameControllerNew", "restore audio mode to " + f.vO(this.a.a), new Object[0]);
                r0.setMode(f.vO(this.a.a));     // Catch: SecurityException -> L7
                return;
            L7:
                e = move-exception;
                m.e("GameControllerNew", e);
                if (g.f == false) goto L16;
                throw e;
            L16:
                return;
            }
        }

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(j r3, int r4) {
        L6:
            e = move-exception;
            e.printStackTrace();
        L8:
            u.q(new RunnableC0966a(this));
            f.xO(this.a).e(r3.getGameInfo(), r4);
            return;
        L3:
            if (r3.getGameInfo() == null) goto L8;
            ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).G(r3.getGameInfo());     // Catch: Exception -> L6
            goto L8
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(j r2, int r3, DefaultWindow r4) {
            super.onLoadGameFinish(r2, r3, r4);
            if (r3 == 1) goto L5;
            AudioManager r5 = q1.e(g.b);
            if (r5 == null) goto L15;
            f.wO(this.a, r5.getMode());
        L15:
            if (r3 != 0) goto L18;
            ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).X(r2);
            com.yy.appbase.abtest.serverab.c.d.f();
            v.r().e(l.g0, r2);
            return;
        L18:
            return;
        L5:
            if (r2 != null) goto L9;
            m.l("cocosLua", "GameControllerNewonLoadGameFinish GamePlayContext为空", new Object[0]);
            return;
        L9:
            if (g.f == false) goto L11;
            h.c(x0.k(R.string.game_info_error), 0);
        L11:
            com.yy.hiyo.game.framework.utils.d.b(r2);
            goto L15
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPlayGameStart(j r2) {
            super.onPlayGameStart(r2);
            com.yy.game.main.model.d.a();
            com.yy.game.main.model.c.a.e(r2);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(j r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (r2.getGameInfo() == null) goto L8;
            ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).T(r2.getGameInfo());
            return;
        }
    }

    class b implements com.yy.hiyo.game.service.callback.d {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.d
        public void YE(GameInviteData r2) {
            if (r2 == null) goto L7;
            GameInfo r3 = r2.mGameInfo;
            if (r3 == null) goto L8;
            f.xO(this.a).g(r3);
            return;
        L8:
            return;
        }
    }

    public f(com.yy.framework.core.m r1, com.yy.hiyo.game.service.f r2) {
        super(r1);
        this.a = -1;
        this.c = new com.yy.game.main.model.gameext.b();
        this.d = new a(this);
        this.b = r2;
        com.yy.game.main.model.c.a.c();
        r2.registerGameLifecycle(this.d);
        z.i().p(GameNotificationDef.GAME_REJECT_INVITE, this);
        z.i().p(com.yy.framework.core.e.k, this);
        yO();
    }

    private /* synthetic */ void AO() {
        com.yy.hiyo.game.framework.engine.d.a.a(getActivity());
    }

    public static /* synthetic */ void tO(f r0) {
        r0.AO();
    }

    public static /* synthetic */ String uO() {
        return zO();
    }

    static /* synthetic */ int vO(f r0) {
        return r0.a;
    }

    static /* synthetic */ int wO(f r0, int r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ com.yy.game.main.model.gameext.b xO(f r0) {
        return r0.c;
    }

    private void yO() {
        GameServiceCrashHandler.INSTANCE.setCrashProtectConfigProvider(new e());
    }

    private static /* synthetic */ String zO() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_PROCESS_CRASH_PROTECT);
        if (r0 != null) goto L5;
        return null;
    L5:
        return ((r4) r0).a();
    }

    public void SC() {
        ((com.yy.hiyo.game.service.j) getServiceManager().U(com.yy.hiyo.game.service.j.class)).KN(new b(this));
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        super.notify(r3);
        int r0 = r3.a;
        if (r0 != GameNotificationDef.GAME_REJECT_INVITE) goto L11;
        Object r4 = r3.b;
        if ((r4 instanceof IMPKAcceptResBean) == false) goto L17;
        GameInfo r5 = ((i) getServiceManager().U(i.class)).getGameInfoByGid(((IMPKAcceptResBean) r4).getGameId());
        if (r5 != null) goto L9;
        m.d("GameControllerNew", "GAME_REJECT_INVITE gameinfo == null", new Object[0]);
        return;
    L9:
        this.c.f(r5);
        return;
    L17:
        return;
    L11:
        if (r0 == com.yy.framework.core.e.k) goto L13;
        return;
    L13:
        if (g.a() != 3) goto L15;
        com.yy.hiyo.game.framework.engine.d.a.a(getActivity());
        return;
    L15:
        u.W(new d(this));
    }
}
