package com.yy.game.component.base;

import android.view.ViewGroup;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.core.gameview.e;
import com.yy.hiyo.game.framework.core.player.d0;
import com.yy.hiyo.game.framework.k;
import com.yy.hiyo.game.framework.module.common.AppCallGamePresent;
import com.yy.hiyo.game.framework.module.common.GameProfileCardPresenter;
import com.yy.hiyo.game.framework.module.common.f;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.callback.t;
import com.yy.hiyo.game.service.x;
import javax.annotation.Nonnull;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class c extends d0 implements x {
    private t U;
    private com.yy.hiyo.game.service.callback.b V;
    public Runnable W;
    private boolean X;

    class a implements com.yy.hiyo.game.service.callback.b {
        final /* synthetic */ c a;

        /* JADX INFO: renamed from: com.yy.game.component.base.c$a$a, reason: collision with other inner class name */
        class C0863a implements com.yy.hiyo.game.service.callback.c {
            final /* synthetic */ a a;

            C0863a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.service.callback.c
            public void onDetach(j r2) {
                if (this.a.a.Xj() == r2) goto L5;
                return;
            L5:
                if (this.a.a.iP() == null) goto L7;
                this.a.a.iP().n();
            L7:
                c.uR(this.a.a, null);
            }

            @Override // com.yy.hiyo.game.service.callback.c
            public void onHide() {
                if (this.a.a.iP() == null) goto L6;
                this.a.a.iP().i();
                return;
            }

            @Override // com.yy.hiyo.game.service.callback.c
            public void onShow() {
                if (this.a.a.iP() == null) goto L6;
                this.a.a.iP().u();
                return;
            }
        }

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.callback.b
        public void appCallGameWithCallback(String r3, AppNotifyGameDefine r4, IAppCallGameCallback r5) {
            ((AppCallGamePresent) this.a.TQ().getPresenter(AppCallGamePresent.class)).lf(r3, r4, r5);
        }

        @Override // com.yy.hiyo.game.service.callback.b
        public void d(String r1, AppNotifyGameDefine r2, Object r3) {
            this.a.PQ().a(r3, r2);
        }

        @Override // com.yy.hiyo.game.service.callback.b
        public com.yy.hiyo.game.service.callback.c e() {
            return new C0863a(this);
        }
    }

    class b extends u.i {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.vR(this.a, false);
            this.a.dP(1004, 2);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.component.base.c$c, reason: collision with other inner class name */
    class C0864c extends com.yy.hiyo.game.framework.container.component.a {
        final /* synthetic */ c h;

        C0864c(c r1, String r2, com.yy.hiyo.game.loading.a r3) {
            this.h = r1;
            super(r2, r3);
        }

        @Override // com.yy.hiyo.game.framework.core.gameview.b
        @Nullable
        public ViewGroup getFunContainer() {
            return null;
        }

        @Override // com.yy.hiyo.game.framework.container.component.a
        public void i(RecycleImageView r3, int r4) {
            if (r3 == null) goto L5;
            f.e().h(r3, c.wR(this.h).getGameInfo().getGid(), r4);
            return;
        }
    }

    class d implements com.yy.hiyo.game.framework.core.gameview.a.InterfaceC1828a {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.framework.core.gameview.a.InterfaceC1828a
        @androidx.annotation.Nullable
        public ViewGroup getParent() {
            if ((c.xR(this.a) instanceof com.yy.hiyo.game.service.bean.f) == false) goto L6;
            YYFrameLayout r0 = ((com.yy.hiyo.game.service.bean.f) c.yR(this.a)).c.getGameViewContainer();
            ((com.yy.hiyo.game.service.bean.f) c.zR(this.a)).c = null;
            return r0;
        L6:
            return null;
        }
    }

    public c(m r1, com.yy.hiyo.game.service.protocol.c r2) {
        super(r1, r2);
        this.V = new a(this);
        this.W = new b(this);
        this.X = false;
    }

    private /* synthetic */ void BR(long r5) {
        t r0 = this.U;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r5 == 0) goto L9;
        r0.k0(r5);
        return;
    }

    public static /* synthetic */ void tR(c r0, long r1) {
        r0.BR(r1);
    }

    static /* synthetic */ t uR(c r0, t r1) {
        r0.U = r1;
        return r1;
    }

    static /* synthetic */ boolean vR(c r0, boolean r1) {
        r0.X = r1;
        return r1;
    }

    static /* synthetic */ j wR(c r0) {
        return r0.a;
    }

    static /* synthetic */ j xR(c r0) {
        return r0.a;
    }

    static /* synthetic */ j yR(c r0) {
        return r0.a;
    }

    static /* synthetic */ j zR(c r0) {
        return r0.a;
    }

    public com.yy.hiyo.game.framework.core.gameview.a AR() {
        j r0 = this.a;
        if ((r0 instanceof com.yy.hiyo.game.service.bean.f) == false) goto L5;
        String r1 = ((com.yy.hiyo.game.service.bean.f) r0).d;
    L7:
        return new com.yy.hiyo.game.framework.core.gameview.a(new C0864c(this, r1, null), new d(this));
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public com.yy.hiyo.game.framework.msg.controller.c QQ() {
        return new com.yy.game.component.componentgame.a(getEnvironment(), jP().d(), this);
    }

    @Override // com.yy.hiyo.game.service.x
    public void RM(int r2, int r3) {
        u.Y(this.W);
        this.X = false;
        eP(r2, r3, 2);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public synchronized void WP(j r2, int r3) {
        monitor-enter(this);
        u.Y(this.W);     // Catch: Throwable -> L8
        this.X = false;     // Catch: Throwable -> L8
        super.WP(r2, r3);     // Catch: Throwable -> L8
        if (iP() == null) goto L6;
        iP().m();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.service.x
    @Nullable
    public t getRoomGameBridge() {
        return this.U;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void hR() {
        if (this.X == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("hqq", "leaveGameExt", new Object[0]);
        u.Y(this.W);
        u.W(this.W);
        this.X = true;
        jP().e().tO().uO(this.a.getPlayerSessionId());
        if (yP() == false) goto L13;
        GameDataModel r1 = GameDataModel.instance;
        String r2 = this.a.getPlayerSessionId();
        if (this.a.getGameInfo() == null) goto L10;
        String r0 = this.a.getGameInfo().getGid();
    L11:
        r1.postGameForceExit(r2, r0, 0, this.a.mFrom.getId());
        return;
    L10:
        r0 = null;
        goto L11
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void kQ(j r1, int r2) {
        super.kQ(r1, r2);
        if (r2 != 2) goto L5;
        int r3 = 13;
    L6:
        cP(r3);
        return;
    L5:
        r3 = 1;
        goto L6
    }

    @Override // com.yy.hiyo.game.service.x
    @NotNull
    public GameInfo l() {
        return qw();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public int oR(j r5) {
        if ((r5 instanceof com.yy.hiyo.game.service.bean.f) == true) goto L5;
    L14:
        Object[] r0 = new Object[3];
        r0[0] = r5;
        Object r1 = "";
        if (r5 == null) goto L17;
        String r2 = r5.getGameUrl();
    L18:
        r0[1] = r2;
        if (r5 == null) goto L21;
        r1 = r5.getGameInfo();
    L21:
        r0[2] = r1;
        k.f("componentGame", "输入参数错误：context:%s, gameUrl:%s, gameinfo:%s", r0);
        return 1;
    L17:
        r2 = "";
        goto L18
    L5:
        if (r5.getGameInfo() == null) goto L14;
        if (((com.yy.hiyo.game.service.bean.f) r5).c == null) goto L14;
        if (r5.getGameInfo().isRoomBocaiGame() == false) goto L11;
    L13:
        return 0;
    L11:
        if (p1.E(r5.getGameUrl()) == false) goto L13;
        goto L13
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public CocosProxyType[] qP() {
        return new CocosProxyType[0];
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void qQ(@Nonnull @NotNull j r4) {
        super.qQ(r4);
        if ((r4 instanceof com.yy.hiyo.game.service.bean.f) == false) goto L5;
        com.yy.hiyo.game.service.bean.f r0 = (com.yy.hiyo.game.service.bean.f) r4;
        r0.a.registerGameFunc(this.V);
        r0.a = null;
        this.U = r0.b;
    L5:
        Xs().e(kP().KO(this.a.getGameInfo().getModulerUrl()));
        if (g.f == false) goto L11;
        if (r4.getGameInfo().isUnityGame() == false) goto L11;
        this.a.setGameUrl(kP().KO(this.a.getGameInfo().getModulerUrl()));
    L11:
        if (iP() == null) goto L13;
        iP().f();
    L13:
        ((GameProfileCardPresenter) TQ().getPresenter(GameProfileCardPresenter.class)).lf(new com.yy.game.component.base.b(this));
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public /* bridge */ /* synthetic */ e vP() {
        return AR();
    }
}
