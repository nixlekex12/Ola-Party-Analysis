package com.duowan.hiyo.virtualscene.gamevirtual;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.ISupportHandler;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.base.wrapper.OpenGameWrapper;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.n;
import com.yy.hiyo.game.service.callback.p;
import com.yy.hiyo.game.service.callback.r;
import com.yy.hiyo.game.service.callback.s;
import com.yy.hiyo.game.service.callback.t;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.game.service.m;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Deprecated;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class VirtualSceneGamePlayer {

    @Nullable
    private b a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @NotNull
    private final String d;

    @Nullable
    private a e;

    @Nullable
    private com.duowan.hiyo.virtualscene.gamevirtual.monitor.a f;
    private long g;

    @NotNull
    private final n h;

    @NotNull
    private final ISupportHandler i;
    private boolean j;

    @NotNull
    private final com.yy.hiyo.game.service.protocol.a k;

    @Nullable
    private YYFrameLayout l;

    @SuppressLint({"ClassComment"})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface SceneGameLife {
    }

    public interface a {
        @Nullable
        String a();

        boolean b();

        boolean c();

        @Nullable
        IGameCallAppHandler[] d();
    }

    public static final class b implements t {
        private final /* synthetic */ t a;

        public b(@NotNull t r2) {
            Intrinsics.checkNotNullParameter(r2, "mProxyRoomBridge");
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void A0(String r2) {
            this.a.A0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void B0(String r2, IComGameCallAppCallBack r3) {
            this.a.B0(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void C0(String r2) {
            this.a.C0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void D0(IComGameCallAppCallBack r2) {
            this.a.D0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void E0(String r2) {
            this.a.E0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void F0(String r2) {
            this.a.F0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void G0(String r2) {
            this.a.G0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void H0(String r2, IComGameCallAppCallBack r3) {
            this.a.H0(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void I0(IComGameCallAppCallBack r2) {
            this.a.I0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void J0(int r2) {
            this.a.J0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void K0(String r2) {
            this.a.K0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void L0(String r2) {
            this.a.L0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void M0(String r2, IComGameCallAppCallBack r3) {
            this.a.M0(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void N0(String r2, IComGameCallAppCallBack r3) {
            this.a.N0(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void O0(String r2) {
            this.a.O0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void P0(String r2) {
            this.a.P0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void Q0(IComGameCallAppCallBack r2) {
            this.a.Q0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        @Deprecated
        public void R0(CocosProxyType r2, String r3, IComGameCallAppCallBack r4, String r5) {
            this.a.R0(r2, r3, r4, r5);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void S0(String r2, IComGameCallAppCallBack r3) {
            this.a.S0(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void T0(String r2) {
            this.a.T0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void U0(String r2, IComGameCallAppCallBack r3) {
            this.a.U0(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void V0() {
            this.a.V0();
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void W0(String r2) {
            this.a.W0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void X0() {
            this.a.X0();
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void Y0(IComGameCallAppCallBack r2) {
            this.a.Y0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void Z0(String r2) {
            this.a.Z0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void a1(String r2) {
            this.a.a1(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void b1(String r2, IComGameCallAppCallBack r3) {
            this.a.b1(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void c1(String r2) {
            this.a.c1(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void d1(String r2, boolean r3) {
            this.a.d1(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void e1(String r2) {
            this.a.e1(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void f1(String r2) {
            this.a.f1(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void g1(String r2) {
            this.a.g1(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        @androidx.annotation.Nullable
        @Nullable
        public com.yy.hiyo.game.service.callback.a h1() {
            return this.a.h1();
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void j0() {
            this.a.j0();
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void k0(long r2) {
            this.a.k0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void l0(String r2, IComGameCallAppCallBack r3) {
            this.a.l0(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void m0(IComGameCallAppCallBack r2) {
            this.a.m0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void n0(String r2) {
            this.a.n0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        @androidx.annotation.Nullable
        @Nullable
        public com.yy.hiyo.game.service.callback.interactiveGame.a o0() {
            return this.a.o0();
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void p0(String r2) {
            this.a.p0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void q0(String r2) {
            this.a.q0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void r0(String r2) {
            this.a.r0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void s0(String r2, IComGameCallAppCallBack r3) {
            this.a.s0(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void t0(String r2, IComGameCallAppCallBack r3) {
            this.a.t0(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void u0(GameInfo r2, String r3) {
            this.a.u0(r2, r3);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void v0(String r2) {
            this.a.v0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void w0(String r2) {
            this.a.w0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void x0(String r2) {
            this.a.x0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void y0(String r2) {
            this.a.y0(r2);
        }

        @Override // com.yy.hiyo.game.service.callback.t
        public void z0(String r2, IComGameCallAppCallBack r3) {
            this.a.z0(r2, r3);
        }
    }

    public static final class c implements s {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ VirtualSceneGamePlayer b;
        final /* synthetic */ GameInfo c;
        final /* synthetic */ String d;

        c(ViewGroup r1, VirtualSceneGamePlayer r2, GameInfo r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.game.service.callback.s
        public /* synthetic */ androidx.lifecycle.t a() {
            return r.a(this);
        }

        @Override // com.yy.hiyo.game.service.callback.s
        @NotNull
        public com.yy.hiyo.game.loading.a b() {
            Context r1 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r1, "gameViewContainer.context");
            a r2 = this.b.f();
            if (r2 == null) goto L5;
            boolean r3 = r2.c();
        L6:
            com.duowan.hiyo.virtualscene.gamevirtual.ui.b r0 = new com.duowan.hiyo.virtualscene.gamevirtual.ui.b(r1, r3);
            GameInfo r4 = this.c;
            String r5 = this.d;
            VirtualSceneGamePlayer r6 = this.b;
            String r7 = null;
            if (r4 == null) goto L9;
            String r8 = r4.gid;
        L10:
            r0.setGid(r8);
            r0.setRoomId(r5);
            a r9 = r6.f();
            if (r9 == null) goto L13;
            r7 = r9.a();
        L13:
            r0.setTips(r7);
            a r10 = r6.f();
            if (r10 == null) goto L16;
            boolean r11 = r10.b();
        L17:
            r0.setMIsShow(r11);
            return r0;
        L16:
            r11 = true;
            goto L17
        L9:
            r8 = null;
            goto L10
        L5:
            r3 = false;
            goto L6
        }

        @Override // com.yy.hiyo.game.service.callback.s
        public /* synthetic */ m c() {
            return r.c(this);
        }

        @Override // com.yy.hiyo.game.service.callback.s
        public boolean d() {
            return true;
        }

        @Override // com.yy.hiyo.game.service.callback.s
        @NotNull
        public ViewGroup getGameViewContainer() {
            return this.a;
        }

        @Override // com.yy.hiyo.game.service.callback.s
        @Nullable
        public t getRoomGameBridge() {
            return this.b.j();
        }

        @Override // com.yy.hiyo.game.service.callback.s
        @NotNull
        public ISupportHandler getSupportHandler() {
            return this.b.k();
        }
    }

    public static final class d extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ VirtualSceneGamePlayer a;

        d(VirtualSceneGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onEngineInitFinish(@Nullable com.yy.hiyo.game.service.bean.j r3) {
            super.onEngineInitFinish(r3);
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onEngineInitFinish", new Object[0]);
            VirtualSceneGamePlayer.a(this.a).setMLife(3);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(@NotNull com.yy.hiyo.game.service.bean.j r7, int r8) {
            Intrinsics.checkNotNullParameter(r7, "context");
            super.onGameExited(r7, r8);
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onGameExited gameExitType:" + r8, new Object[0]);
            VirtualSceneGamePlayerData r0 = VirtualSceneGamePlayer.a(this.a);
            if (r8 != 12) goto L5;
        L9:
            int r1 = -1;
        L10:
            r0.setGameExitType(r1);
            VirtualSceneGamePlayer.a(this.a).setMLife(6);
            this.a.r(null);
            VirtualSceneGamePlayer.b(this.a, false);
            if (r8 != 2) goto L20;
            long r2 = System.currentTimeMillis();
            if (this.a.e() > 0) goto L15;
            return;
        L15:
            if (r2 <= this.a.e()) goto L22;
            com.duowan.hiyo.virtualscene.gamevirtual.monitor.a r9 = this.a.h();
            if (r9 == null) goto L23;
            r9.a(r2 - this.a.e(), r7);
            return;
        L23:
            return;
        L22:
            return;
        L20:
            return;
        L5:
            if (r8 == 16) goto L9;
            if (r8 == 18) goto L9;
            r1 = 0;
            goto L10
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameReady(@Nullable com.yy.hiyo.game.service.bean.j r3) {
            super.onGameReady(r3);
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onGameReady", new Object[0]);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(@NotNull com.yy.hiyo.game.service.bean.j r5, int r6, @Nullable DefaultWindow r7) {
            Intrinsics.checkNotNullParameter(r5, "context");
            super.onLoadGameFinish(r5, r6, r7);
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onLoadGameFinish finishType:" + r6, new Object[0]);
            if (r6 != 0) goto L6;
            VirtualSceneGamePlayer.a(this.a).setMLife(4);
        L6:
            if (this.a.e() > 0) goto L8;
            return;
        L8:
            if (System.currentTimeMillis() <= this.a.e()) goto L14;
            com.duowan.hiyo.virtualscene.gamevirtual.monitor.a r8 = this.a.h();
            if (r8 == null) goto L15;
            r8.b(r6, System.currentTimeMillis() - this.a.e(), r5);
            return;
        L15:
            return;
        }
    }

    public static final class e implements ISupportHandler {
        final /* synthetic */ VirtualSceneGamePlayer a;

        e(VirtualSceneGamePlayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.base.module.ISupportHandler
        @NotNull
        public IGameCallAppHandler[] getSupportHandler() {
            a r0 = this.a.f();
            if (r0 == null) goto L7;
            IGameCallAppHandler[] r1 = r0.d();
            if (r1 == null) goto L7;
            return r1;
        L7:
            return new IGameCallAppHandler[0];
        }
    }

    public static final class f implements com.yy.appbase.callback.b<Integer> {
        final /* synthetic */ VirtualSceneGamePlayer a;
        final /* synthetic */ String b;

        f(VirtualSceneGamePlayer r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "preLoadGame gid=" + this.b + " fail , errcode = " + r3 + ", msg = " + r4, new Object[0]);
        }

        public void a(@Nullable Integer r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            VirtualSceneGamePlayer.a(this.a).setMLife(1);
        }
    }

    public static final class g implements com.yy.appbase.callback.b<Integer> {
        final /* synthetic */ VirtualSceneGamePlayer a;
        final /* synthetic */ com.yy.appbase.callback.b<Integer> b;

        g(VirtualSceneGamePlayer r1, com.yy.appbase.callback.b<Integer> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            this.b.W8(r4, r5, new Object[]{r6});
        }

        public void a(@Nullable Integer r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            VirtualSceneGamePlayer.a(this.a).setMLife(2);
            this.b.O1(0, new Object[0]);
        }
    }

    public VirtualSceneGamePlayer() {
        this.b = k.b(VirtualSceneGamePlayer$mOpenGameWrapper$2.INSTANCE);
        this.c = k.b(VirtualSceneGamePlayer$mData$2.INSTANCE);
        this.d = com.duowan.hiyo.virtualscene.base.bean.a.a() + "VirtualSceneGamePlayer";
        this.h = new n(GameContextDef$JoinFrom.FROM_DEFAULT);
        this.i = new e(this);
        this.k = new d(this);
    }

    public static final /* synthetic */ VirtualSceneGamePlayerData a(VirtualSceneGamePlayer r0) {
        return r0.g();
    }

    public static final /* synthetic */ void b(VirtualSceneGamePlayer r0, boolean r1) {
        r0.j = r1;
    }

    private final VirtualSceneGamePlayerData g() {
        return (VirtualSceneGamePlayerData) this.c.getValue();
    }

    private final OpenGameWrapper i() {
        return (OpenGameWrapper) this.b.getValue();
    }

    private final void n(String r5, ViewGroup r6, String r7, com.yy.appbase.callback.b<Integer> r8) {
        com.yy.base.logger.m.l(this.d, "loadGame gid=" + r5 + ", sessionId= " + r7, new Object[0]);
        GameInfo r9 = ((i) ServiceManagerProxy.getService(i.class)).get3DSceneGameInfoByGid(r5);
        if (r9 != null) goto L7;
        if (r8 == null) goto L28;
        r8.W8(2, "game info is null", new Object[0]);
        return;
    L28:
        return;
    L7:
        c r0 = new c(r6, this, r9, r7);
        n r10 = this.h;
        r10.b = r0;
        r10.setGameInfo(r9);
        boolean r11 = true;
        r10.c = true;
        r10.setPlayerSessionId(r7);
        if (com.yy.base.utils.g.e() == false) goto L10;
    L11:
        Object r12 = v.r().i(com.yy.hiyo.game.a.b);
        Object r13 = null;
        if (r12 == null) goto L22;
        if ((r12 instanceof GameInfo) == true) goto L16;
    L18:
        r11 = false;
    L19:
        if (r11 == false) goto L22;
        r13 = r12;
        goto L22
    L16:
        if (((GameInfo) r12).is3DParty() == false) goto L18;
    L22:
        if ((r13 instanceof GameInfo) == false) goto L24;
        n r14 = this.h;
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.hiyo.game.base.bean.GameInfo");
        r14.setGameInfo((GameInfo) r12);
    L24:
        i().startGame(this.k, this.h);
        g().setMLife(0);
        if (r8 == null) goto L29;
        r8.O1(0, new Object[0]);
        return;
    L29:
        return;
    L10:
        if (com.yy.base.g.f == false) goto L24;
        goto L11
    }

    public final synchronized void c(@NotNull String r2, @Nullable AppNotifyGameDefine r3, @NotNull IAppCallGameCallback r4) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "params");     // Catch: Throwable -> L6
        Intrinsics.checkNotNullParameter(r4, "callback");     // Catch: Throwable -> L6
        i().callGameWithCallback(r2, r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void d() {
        if (this.j == false) goto L5;
        return;
    L5:
        g().setMLife(5);
        this.j = true;
        i().exitGame();
    }

    public final long e() {
        return this.g;
    }

    @Nullable
    public final a f() {
        return this.e;
    }

    @Nullable
    public final com.duowan.hiyo.virtualscene.gamevirtual.monitor.a h() {
        return this.f;
    }

    @Nullable
    public final b j() {
        return this.a;
    }

    @NotNull
    public final ISupportHandler k() {
        return this.i;
    }

    @Nullable
    public final p l() {
        return i().getMetaBoltProxy();
    }

    @NotNull
    public final VirtualSceneGamePlayerData m() {
        return g();
    }

    public final void o(@NotNull String r2, @Nullable AppNotifyGameDefine r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        i().notifyGameWithOutRegister(r2, r3);
    }

    public final void p(@NotNull String r2, @NotNull Context r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        YYFrameLayout r0 = new YYFrameLayout(r3);
        this.l = r0;
        n(r2, r0, r4, new f(this, r2));
    }

    public final void q(long r1) {
        this.g = r1;
    }

    public final void r(@Nullable a r1) {
        this.e = r1;
    }

    public final void s(@NotNull t r2) {
        Intrinsics.checkNotNullParameter(r2, "ProxyRoomBridge");
        this.a = new b(r2);
    }

    public final void t(boolean r2) {
        this.h.setZOrderOnTop(r2);
    }

    public final void u(boolean r2) {
        this.h.setTrans(r2);
    }

    public final void v(boolean r2) {
        this.h.setUseTextureView(r2);
    }

    public final void w(boolean r2) {
        this.h.setZOrderMediaOverlay(r2);
    }

    public final void x(@NotNull String r2, @NotNull ViewGroup r3, @NotNull String r4, @NotNull String r5, @NotNull com.yy.appbase.callback.b<Integer> r6) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "gameViewContainer");
        Intrinsics.checkNotNullParameter(r4, "roomId");
        Intrinsics.checkNotNullParameter(r5, "sceneId");
        Intrinsics.checkNotNullParameter(r6, "callback");
        n r0 = this.h;
        r0.cid = r4;
        r0.d = r5;
        this.f = new com.duowan.hiyo.virtualscene.gamevirtual.monitor.a(r2);
        g r7 = new g(this, r6);
        if (g().getMLife() != 1) goto L18;
        YYFrameLayout r8 = this.l;
        if (r8 != null) goto L7;
    L17:
        r3.addView(this.l, -1, -1);
        r7.a(0, new Object[0]);
        return;
    L7:
        if (r8.getParent() == null) goto L17;
        if ((r8.getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r9 = r8.getParent();     // Catch: Exception -> L12
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L12
        ((ViewGroup) r9).removeView(r8);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L17;
        throw e;
    L18:
        n(r2, r3, r4, r7);
    }
}
