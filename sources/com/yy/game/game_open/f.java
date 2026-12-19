package com.yy.game.game_open;

import android.os.Message;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.ISupportHandler;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import com.yy.hiyo.game.framework.core.player.d0;
import com.yy.hiyo.game.framework.k;
import com.yy.hiyo.game.framework.module.common.AppCallGamePresent;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.bean.n;
import com.yy.hiyo.game.service.callback.p;
import com.yy.hiyo.game.service.callback.q;
import com.yy.hiyo.game.service.callback.s;
import com.yy.hiyo.game.service.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class f extends d0 implements x, com.yy.game.game_open.b {
    private s U;
    private com.yy.game.game_open.a V;
    private ISupportHandler W;
    private final t<Boolean> X;
    private q Y;
    private boolean Z;

    class a implements q {
        private p a;
        final /* synthetic */ f b;

        /* JADX INFO: renamed from: com.yy.game.game_open.f$a$a, reason: collision with other inner class name */
        class C0865a implements p {
            final /* synthetic */ a a;

            C0865a(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.service.callback.p
            @NonNull
            public String a(@NonNull String r2, @NonNull Message r3) {
                Object r4 = this.a.b.jP().k(r2, r3);
                if (r4 != null) goto L5;
                return "";
            L5:
                return r4.toString();
            }

            @Override // com.yy.hiyo.game.service.callback.p
            public void b(@NonNull String r2, @NonNull Message r3) {
                this.a.b.jP().j(r2, r3);
            }
        }

        class b implements com.yy.hiyo.game.service.callback.c {
            final /* synthetic */ a a;

            b(a r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.service.callback.c
            public void onDetach(j r1) {
                if (this.a.b.iP() == null) goto L6;
                this.a.b.iP().n();
                return;
            }

            @Override // com.yy.hiyo.game.service.callback.c
            public void onHide() {
                if (this.a.b.iP() == null) goto L6;
                this.a.b.iP().i();
                return;
            }

            @Override // com.yy.hiyo.game.service.callback.c
            public void onShow() {
                if (this.a.b.iP() == null) goto L6;
                this.a.b.iP().u();
                return;
            }
        }

        a(f r1) {
            this.b = r1;
            this.a = new C0865a(this);
        }

        @Override // com.yy.hiyo.game.service.callback.q
        public void a(String r2, Map<String, Object> r3, int r4, int r5) {
            if (r5 == (-1)) goto L5;
        L6:
            this.b.jP().c(r2, r3, r4);
            return;
        L5:
            if (this.b.iP().l().c() == true) goto L6;
        }

        @Override // com.yy.hiyo.game.service.callback.b
        public void appCallGameWithCallback(String r3, AppNotifyGameDefine r4, IAppCallGameCallback r5) {
            ((AppCallGamePresent) this.b.TQ().getPresenter(AppCallGamePresent.class)).lf(r3, r4, r5);
        }

        @Override // com.yy.hiyo.game.service.callback.q
        public p b() {
            return this.a;
        }

        @Override // com.yy.hiyo.game.service.callback.q
        public void c(String r2, AppNotifyGameDefine r3) {
            if (this.b.PQ() == null) goto L6;
            this.b.PQ().b(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.game.service.callback.b
        public void d(String r1, AppNotifyGameDefine r2, Object r3) {
            this.b.PQ().a(r3, r2);
        }

        @Override // com.yy.hiyo.game.service.callback.b
        public com.yy.hiyo.game.service.callback.c e() {
            return new b(this);
        }

        @Override // com.yy.hiyo.game.service.callback.q
        public void r() {
            this.b.dP(1004, 2);
        }
    }

    class b implements Function1<Boolean, Unit> {
        final /* synthetic */ f a;

        class a implements IGameDialogCallback {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
            public void onCancel() {
            }

            @Override // com.yy.hiyo.game.base.bean.IGameDialogCallback
            public void onOk() {
                this.a.a.dP(1002, 2);
            }
        }

        b(f r1) {
            this.a = r1;
        }

        public Unit a(Boolean r5) {
            if (r5.booleanValue() == true) goto L5;
            this.a.dP(1002, 2);
            return null;
        L5:
            if (this.a.iP() != null) goto L7;
            m.d("OpenGamePlayer", "game gameViewComponent null ,return !!!", new Object[0]);
            return null;
        L7:
            this.a.iP().E(x0.k(R.string.samescreen_game_exit_confirm), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), new a(this));
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
            return a(r1);
        }
    }

    class c extends com.yy.hiyo.game.framework.container.component.a {
        n h;
        final /* synthetic */ f i;

        c(f r1, String r2, com.yy.hiyo.game.loading.a r3) {
            this.i = r1;
            super(r2, r3);
        }

        @Override // com.yy.hiyo.game.framework.core.gameview.b
        @Nullable
        public ViewGroup getFunContainer() {
            return null;
        }

        @Override // com.yy.hiyo.game.framework.container.component.a
        public void i(RecycleImageView r3, int r4) {
            if ((f.wR(this.i) instanceof n) == false) goto L5;
            this.h = (n) f.xR(this.i);
        L5:
            n r0 = this.h;
            if (r0 != null) goto L8;
            return;
        L8:
            if (r0.c == false) goto L13;
            if (r3 == null) goto L14;
            com.yy.hiyo.game.framework.module.common.f.e().h(r3, f.yR(this.i).getGameInfo().getGid(), r4);
            return;
        L14:
            return;
        }
    }

    private static class d implements u<Boolean> {
        private final WeakReference<f> a;

        public d(f r2) {
            this.a = new WeakReference(r2);
        }

        public void a(Boolean r3) {
            f r0 = this.a.get();
            if (r0 == null) goto L5;
            f.vR(r0).q(r3);
            return;
        L5:
            m.d("OpenGamePlayer", "onChanged player is recycled", new Object[0]);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Boolean r1) {
            a(r1);
        }
    }

    public f(com.yy.framework.core.m r1, com.yy.hiyo.game.service.protocol.c r2) {
        super(r1, r2);
        this.X = new t();
        this.Y = new a(this);
        this.Z = false;
    }

    private IGameCallAppHandler[] AR(IGameCallAppHandler[] r8, IGameCallAppHandler[] r9) {
        IGameCallAppHandler[] r0 = new IGameCallAppHandler[r.v(r8) + r.v(r9)];
        int r1 = 0;
        if (r8 == null) goto L7;
        int r2 = r8.length;
        int r3 = 0;
        int r4 = 0;
    L5:
        if (r3 >= r2) goto L8;
        r0[r4] = r8[r3];
        r3 = r3 + 1;
        r4 = r4 + 1;
    L8:
        if (r9 == null) goto L12;
        int r10 = r9.length;
    L10:
        if (r1 >= r10) goto L12;
        r0[r4] = r9[r1];
        r1 = r1 + 1;
        r4 = r4 + 1;
    L12:
        return r0;
    L7:
        r4 = 0;
        goto L8
    }

    private ISupportHandler BR(final n r2) {
        if (this.W != null) goto L6;
        this.W = new e(this, r2);
    L6:
        return this.W;
    }

    private /* synthetic */ IGameCallAppHandler[] DR(n r4) {
        if (this.U != null) goto L5;
        this.U = r4.b;
    L5:
        s r5 = this.U;
        IGameCallAppHandler[] r0 = null;
        if (r5 != null) goto L8;
    L10:
        IGameCallAppHandler[] r6 = null;
    L11:
        s r1 = this.U;
        if (r1 != null) goto L14;
    L16:
        IGameCallAppHandler[] r7 = AR(r6, r0);
        if (r7 == null) goto L20;
        return r7;
    L20:
        return new IGameCallAppHandler[0];
    L14:
        if (r1.getSupportHandler() == null) goto L16;
        r0 = this.U.getSupportHandler().getSupportHandler();
        goto L16
    L8:
        if (r5.d() == false) goto L10;
        r6 = ((com.yy.hiyo.game.service.d) getServiceManager().U(com.yy.hiyo.game.service.d.class)).J8(getEnvironment(), jP().d(), this).getSupportHandler();
        goto L11
    }

    private /* synthetic */ ViewGroup ER() {
        return this.U.getGameViewContainer();
    }

    public static /* synthetic */ ViewGroup tR(f r0) {
        return r0.ER();
    }

    public static /* synthetic */ IGameCallAppHandler[] uR(f r0, n r1) {
        return r0.DR(r1);
    }

    static /* synthetic */ t vR(f r0) {
        return r0.X;
    }

    static /* synthetic */ j wR(f r0) {
        return r0.a;
    }

    static /* synthetic */ j xR(f r0) {
        return r0.a;
    }

    static /* synthetic */ j yR(f r0) {
        return r0.a;
    }

    public com.yy.hiyo.game.framework.core.gameview.a CR() {
        return new com.yy.hiyo.game.framework.core.gameview.a(new c(this, null, this.U.b()), new com.yy.game.game_open.d(this));
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void QP(com.yy.hiyo.game.service.callback.m r1) {
        super.QP(r1);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public com.yy.hiyo.game.framework.msg.controller.c QQ() {
        j r0 = s();
        if (this.V != null) goto L8;
        if ((r0 instanceof n) == false) goto L8;
        this.V = new com.yy.game.game_open.a(getEnvironment(), jP().d(), BR((n) r0));
    L8:
        return this.V;
    }

    @Override // com.yy.hiyo.game.service.x
    public void RM(int r2, int r3) {
        eP(r2, r3, 2);
    }

    @Override // com.yy.game.game_open.b
    public void V1(boolean r2) {
        if (r2 == false) goto L4;
        d();
        return;
    L4:
        dP(1002, 2);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public List<Class<? extends BaseGamePresenter>> VQ() {
        ArrayList r0 = new ArrayList();
        r0.add(OpenGameCallAppPresent.class);
        return r0;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public synchronized void WP(j r1, int r2) {
        monitor-enter(this);
        super.WP(r1, r2);     // Catch: Throwable -> L8
        if (iP() == null) goto L6;
        iP().m();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    protected void d() {
        j r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        String r1 = "";
    L8:
        com.yy.hiyo.game.framework.module.growth.a.a.b(r1, new b(this), true);
        return;
    L5:
        if (r0.getGameInfo() == null) goto L7;
        r1 = this.a.getGameInfo().getGid();
        goto L8
    }

    @Override // com.yy.hiyo.game.service.x
    @Nullable
    public com.yy.hiyo.game.service.callback.t getRoomGameBridge() {
        s r0 = this.U;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getRoomGameBridge();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void hR() {
        dP(1004, 2);
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void iR(boolean r1) {
        super.iR(r1);
        if (r1 == false) goto L10;
        if (iP().l().c() == false) goto L7;
        return;
    L7:
        if (this.Z == false) goto L16;
        this.Z = false;
        iP().l().e();
        return;
    L16:
        return;
    L10:
        if (iP().l().c() == true) goto L12;
        return;
    L12:
        if (this.Z == true) goto L19;
        this.Z = true;
        iP().l().d();
        return;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public void kR(j r1, int r2) {
        super.kR(r1, r2);
        ((OpenGameCallAppPresent) TQ().getPresenter(OpenGameCallAppPresent.class)).kf(this);
    }

    @Override // com.yy.hiyo.game.service.x
    @NotNull
    public GameInfo l() {
        return qw();
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public int oR(j r4) {
        if (r4.getGameInfo() != null) goto L6;
        k.f("componentGame", "输入参数错误：context:%s, gameUrl:%s, gameinfo:%s", new Object[]{r4, r4.getGameUrl(), r4.getGameInfo()});
        return 1;
    L6:
        zR(r4);
        return 0;
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0
    public t<Boolean> pP() {
        return this.X;
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public CocosProxyType[] qP() {
        return new CocosProxyType[0];
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public void qQ(@Nonnull @NotNull j r3) {
        super.qQ(r3);
        if ((r3 instanceof n) == false) goto L11;
        n r4 = (n) r3;
        s r0 = r4.b;
        this.U = r0;
        if (r0 != null) goto L7;
    L9:
        r4.a.registerGameFunc(this.Y);
        this.a.setPlayerSessionId(kP().IO());
        this.a.setGameUrl(kP().KO(this.a.getGameInfo().getModulerUrl()));
        Xs().e(kP().KO(this.a.getGameInfo().getModulerUrl()));
        iP().f();
        return;
    L7:
        if (r0.c() == null) goto L9;
        jP().d().ft(this.U.c());
        goto L9
    }

    @Override // com.yy.hiyo.game.framework.core.player.d0, com.yy.hiyo.game.framework.core.player.s
    public /* bridge */ /* synthetic */ com.yy.hiyo.game.framework.core.gameview.e vP() {
        return CR();
    }

    @Override // com.yy.hiyo.game.framework.core.player.s
    public void wP() {
        yQ(false);
    }

    void zR(j r3) {
        if ((r3 instanceof n) == false) goto L10;
        s r4 = ((n) r3).b;
        if (r4 == null) goto L10;
        t<Boolean> r5 = r4.a();
        if (r5 == null) goto L10;
        r5.j(nP(), new d(this));
        return;
    L10:
        this.X.q(Boolean.TRUE);
    }
}
