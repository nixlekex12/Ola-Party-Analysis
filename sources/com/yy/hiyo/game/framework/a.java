package com.yy.hiyo.game.framework;

import androidx.lifecycle.t;
import com.yy.appbase.im.GameMessageModel;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.core.player.s;
import com.yy.hiyo.game.service.bean.l;
import com.yy.hiyo.game.service.callback.o;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends com.yy.framework.core.k {
    protected s a;
    protected com.yy.hiyo.game.framework.match.a b;
    protected com.yy.hiyo.game.framework.b c;
    protected com.yy.hiyo.game.framework.c d;
    protected com.yy.hiyo.game.service.protocol.c f;
    protected com.yy.hiyo.game.service.protocol.d g;
    protected com.yy.hiyo.game.service.protocol.g h;
    private com.yy.hiyo.game.service.protocol.c i;
    private com.yy.hiyo.game.service.protocol.e j;
    protected int k;
    protected com.yy.hiyo.game.service.protocol.d l;
    protected com.yy.hiyo.game.service.protocol.g m;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.a$a, reason: collision with other inner class name */
    class C1825a implements com.yy.hiyo.game.service.protocol.c {
        final /* synthetic */ a a;

        C1825a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onEngineInitFinish(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L6;
            r0.onEngineInitFinish(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameExited(com.yy.hiyo.game.service.bean.j r2, int r3) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L5;
            r0.onGameExited(r2, r3);
        L5:
            this.a.CO(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameReady(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L6;
            r0.onGameReady(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameViewAttach(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L6;
            r0.onGameViewAttach(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameViewDetach(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L6;
            r0.onGameViewDetach(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameViewHide(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L6;
            r0.onGameViewHide(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameViewInit(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L6;
            r0.onGameViewInit(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onGameViewShow(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L6;
            r0.onGameViewShow(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onJoinGame(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L6;
            r0.onJoinGame(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(com.yy.hiyo.game.service.bean.j r2, int r3, DefaultWindow r4) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L5;
            r0.onLoadGameFinish(r2, r3, r4);
        L5:
            this.a.DO(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onPlayGameFinish(com.yy.hiyo.game.service.bean.j r2, int r3) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L5;
            r0.onPlayGameFinish(r2, r3);
        L5:
            this.a.EO(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onPlayGameStart(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L5;
            r0.onPlayGameStart(r2);
        L5:
            this.a.FO(r2);
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onPreGameExit(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L5;
            r0.onPreGameExit(r2);
        L5:
            this.a.GO(r2);
        }

        @Override // com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(com.yy.hiyo.game.service.bean.j r2) {
            com.yy.hiyo.game.service.protocol.c r0 = this.a.f;
            if (r0 == null) goto L5;
            r0.onPreloadGame(r2);
        L5:
            this.a.HO(r2);
        }
    }

    class b implements com.yy.hiyo.game.service.protocol.e {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }
    }

    class c implements com.yy.hiyo.game.service.protocol.d {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void e(GameInfo r2, com.yy.hiyo.game.service.bean.i r3, int r4) {
            this.a.yO(r2, r3, r4);
            com.yy.hiyo.game.service.protocol.d r0 = this.a.g;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.e(r2, r3, r4);
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void f(GameInfo r2, com.yy.hiyo.game.service.bean.i r3) {
            com.yy.hiyo.game.service.protocol.d r0 = this.a.g;
            if (r0 != null) goto L5;
            return;
        L5:
            r0.f(r2, r3);
        }
    }

    class d implements com.yy.hiyo.game.service.protocol.g {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void b(String r2) {
            com.yy.hiyo.game.service.protocol.g r0 = this.a.h;
            if (r0 == null) goto L6;
            r0.b(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void c(l r2) {
            this.a.zO(r2);
            com.yy.hiyo.game.service.protocol.g r0 = this.a.h;
            if (r0 == null) goto L6;
            r0.c(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void d(l r2) {
            com.yy.hiyo.game.service.protocol.g r0 = this.a.h;
            if (r0 == null) goto L6;
            r0.d(r2);
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void onDestroy() {
            com.yy.hiyo.game.service.protocol.g r0 = this.a.h;
            if (r0 == null) goto L6;
            r0.onDestroy();
            return;
        }
    }

    public a(m r1, int r2) {
        super(r1);
        this.i = new C1825a(this);
        this.j = new b(this);
        this.l = new c(this);
        this.m = new d(this);
        this.k = r2;
    }

    public void AO(com.yy.hiyo.game.service.callback.m r3) {
        s r0 = this.a;
        if (r0 == null) goto L5;
        r0.QP(r3);
        return;
    L5:
        if (r3 == null) goto L7;
        r3.a(null, null);
    L7:
        com.yy.base.logger.m.d("AbsGameController", "error game leave !!!!", new Object[0]);
    }

    public void BO(GameMessageModel r2) {
        s r0 = this.a;
        if (r0 == null) goto L6;
        r0.TP(r2);
        return;
    }

    protected void CO(com.yy.hiyo.game.service.bean.j r1, int r2) {
    }

    protected void DO(com.yy.hiyo.game.service.bean.j r1, int r2) {
    }

    protected void EO(com.yy.hiyo.game.service.bean.j r1, int r2) {
    }

    protected void FO(com.yy.hiyo.game.service.bean.j r1) {
    }

    protected void GO(com.yy.hiyo.game.service.bean.j r1) {
    }

    public boolean HJ() {
        com.yy.hiyo.game.framework.match.a r0 = this.b;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.HJ();
    }

    protected void HO(com.yy.hiyo.game.service.bean.j r1) {
    }

    public void IO(com.yy.hiyo.game.service.protocol.c r1) {
        this.f = r1;
    }

    public void JO(com.yy.hiyo.game.service.protocol.d r1) {
        this.g = r1;
    }

    public void KO(com.yy.hiyo.game.service.protocol.g r1) {
        this.h = r1;
    }

    public void LO(l r2) {
        com.yy.hiyo.game.framework.c r0 = wO(this.m);
        this.d = r0;
        if (r0 == null) goto L6;
        r0.zO(r2);
        return;
    }

    public void MO(com.yy.hiyo.game.service.bean.k r2) {
        com.yy.hiyo.game.framework.b r0 = vO(this.j);
        if (r0 == null) goto L6;
        r0.tO(r2);
        return;
    }

    public void R6(GameInfo r2, com.yy.hiyo.game.service.bean.i r3, o r4) {
        com.yy.hiyo.game.framework.match.a r0 = tO(this.l);
        this.b = r0;
        if (r0 == null) goto L6;
        r0.R6(r2, r3, r4);
        return;
    }

    public CocoViewBean UC(int[] r7, int r8, int r9) {
        if (r7 != null) goto L5;
    L19:
        com.yy.base.logger.m.d("baseGame", "genGameViewDataInApp location参数异常", new Object[0]);
        return null;
    L5:
        if (r7.length != 2) goto L19;
        if (this.a == null) goto L18;
        CocoViewBean r2 = new CocoViewBean();
        CocoViewBean r4 = this.a.BG().f();
        if (r4 != null) goto L12;
        return null;
    L12:
        int[] r5 = r4.getLocation();
        if (r5 == null) goto L18;
        if (r5.length != 2) goto L18;
        com.yy.base.logger.m.o();
        int[] r0 = {r5[0] + r7[0], r5[1] + r7[1]};
        com.yy.base.logger.m.o();
        r2.setLocation(r0);
        r2.setWidth(r8);
        r2.setHeight(r9);
        return r2;
    L18:
        return null;
    }

    public com.yy.hiyo.game.service.bean.j Xj() {
        s r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.Xj();
    }

    public int Yx(GameInfo r2, com.yy.hiyo.game.service.bean.j r3) {
        s r0 = uO(this.i);
        this.a = r0;
        if (r0 == null) goto L6;
        r0.xQ(r3);
        return r0.Yx(r2, r3);
    L6:
        return 1;
    }

    public boolean isPlaying() {
        s r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.isPlaying();
    }

    public int kL(GameInfo r2, com.yy.hiyo.game.service.bean.j r3) {
        s r0 = this.a;
        if (r0 == null) goto L7;
        return r0.kL(r2, r3);
    L7:
        if (com.yy.base.g.f == true) goto L11;
        return 1;
    L11:
        throw new IllegalStateException("mPlayer must exit.");
    }

    public GameInfo qw() {
        s r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.qw();
    }

    public abstract com.yy.hiyo.game.framework.match.a tO(com.yy.hiyo.game.service.protocol.d r1);

    public abstract s uO(com.yy.hiyo.game.service.protocol.c r1);

    public abstract com.yy.hiyo.game.framework.b vO(com.yy.hiyo.game.service.protocol.e r1);

    public boolean vq() {
        com.yy.hiyo.game.framework.c r0 = this.d;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.vq();
    }

    public com.yy.hiyo.game.framework.c wO(com.yy.hiyo.game.service.protocol.g r1) {
        return null;
    }

    public t<CocoViewBean> xO() {
        s r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.BG();
    }

    public void yO(GameInfo r1, com.yy.hiyo.game.service.bean.i r2, int r3) {
    }

    public void zO(l r1) {
    }
}
