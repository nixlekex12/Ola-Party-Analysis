package com.yy.game;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.framework.core.a0;
import com.yy.game.gamemodule.argame.GameVideoShareController;
import com.yy.game.gamemodule.pkgame.tools.PkGameToolsService;
import com.yy.game.gamemodule.pkgame.tools.PkGameToolsUiService;
import com.yy.game.gamerecom.RecomGameController;
import com.yy.game.gameservice.TeamGameService;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.MsgGameDefProvider;
import com.yy.hiyo.game.service.r;
import com.yy.hiyo.game.service.v;
import com.yy.hiyo.game.service.y;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class MultiGameModuleLoader extends com.yy.hiyo.game.framework.j {
    public MultiGameModuleLoader() {
    }

    private static final com.yy.game.gamemodule.pkgame.tools.c A(com.yy.framework.core.m r0, c0 r1) {
        return new PkGameToolsService();
    }

    private static final com.yy.game.gamemodule.pkgame.tools.b B(com.yy.framework.core.m r0, c0 r1) {
        return new PkGameToolsUiService();
    }

    private static final r C(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.game.module.gameresultshare.a(r0);
    }

    private final void D() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.MSG_SHOW_GAME_MODE_SELECT}, null, com.yy.game.module.gamemodeselect.c.class, new i());
    }

    private static final com.yy.game.module.gamemodeselect.c E(com.yy.framework.core.m r1) {
        return new com.yy.game.module.gamemodeselect.c(r1);
    }

    private final void F() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.game.framework.msg.a.k}, null, GameVideoShareController.class, new k());
    }

    private static final GameVideoShareController G(com.yy.framework.core.m r1) {
        Intrinsics.e(r1);
        return new GameVideoShareController(r1);
    }

    private final void H() {
        int[] r1 = {com.yy.framework.core.e.s, com.yy.framework.core.e.i};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.game.framework.msg.a.s, com.yy.hiyo.game.framework.msg.a.r, com.yy.hiyo.game.framework.msg.a.q}, r1, com.yy.game.gamemodule.newuser.b.class, new h());
    }

    private static final com.yy.game.gamemodule.newuser.b I(com.yy.framework.core.m r1) {
        return new com.yy.game.gamemodule.newuser.b(r1);
    }

    private final void J() {
        int[] r0 = {com.yy.framework.core.e.s, com.yy.framework.core.e.e | 1073741824, com.yy.framework.core.e.i, GameNotificationDef.GAME_MODLE_INIT | 1073741824};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.game.framework.msg.a.p, com.yy.hiyo.game.a.d}, r0, com.yy.game.gamemodule.newuser.d.class, new f());
    }

    private static final com.yy.game.gamemodule.newuser.d K(com.yy.framework.core.m r1) {
        return new com.yy.game.gamemodule.newuser.d(r1);
    }

    private final void L() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{com.yy.framework.core.e.h, com.yy.framework.core.e.s, a0.D}, RecomGameController.class, new t());
    }

    private static final RecomGameController M(com.yy.framework.core.m r1) {
        return new RecomGameController(r1);
    }

    private final void N() {
        int[] r0 = {MsgGameDefProvider.SELECT_SAMESCREEN, MsgGameDefProvider.QUERY_SAMESCREEN_GAMES};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.game.gamemodule.simplegame.samescreen.list.a.class, new g());
    }

    private static final com.yy.game.gamemodule.simplegame.samescreen.list.a O(com.yy.framework.core.m r1) {
        return new com.yy.game.gamemodule.simplegame.samescreen.list.a(r1);
    }

    private final void P() {
        int[] r0 = {com.yy.framework.core.d.MSG_OPEN_SINGLE_GAME_LIST_WINDOW, com.yy.hiyo.game.framework.msg.a.l, com.yy.hiyo.game.framework.msg.a.m, com.yy.framework.core.d.SINGLE_GAME_RELIVE_SHARE, com.yy.hiyo.game.framework.msg.a.n, com.yy.hiyo.game.a.e, com.yy.hiyo.game.a.f};
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(r0, new int[0], com.yy.game.gamemodule.simplegame.single.list.d.class, new d());
    }

    private static final com.yy.game.gamemodule.simplegame.single.list.d Q(com.yy.framework.core.m r1) {
        return new com.yy.game.gamemodule.simplegame.single.list.d(r1);
    }

    private final void R() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(null, new int[]{GameNotificationDef.SINGLE_GAME_SHOW_TOAST_VIEW, GameNotificationDef.GAME_MODLE_INIT}, com.yy.game.gamemodule.simplegame.single.list.b.class, new e());
    }

    private static final com.yy.game.gamemodule.simplegame.single.list.b S(com.yy.framework.core.m r1) {
        return new com.yy.game.gamemodule.simplegame.single.list.b(r1);
    }

    private final void T() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.game.framework.msg.a.j, com.yy.hiyo.game.framework.msg.a.o}, null, com.yy.game.gamemodule.simplegame.single.gameresult.b.class, new j());
    }

    private static final com.yy.game.gamemodule.simplegame.single.gameresult.b U(com.yy.framework.core.m r1) {
        return new com.yy.game.gamemodule.simplegame.single.gameresult.b(r1);
    }

    private final void V() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.framework.core.d.SHOW_WINNING_STREAK_DIALOG}, null, com.yy.game.module.streakwin.c.class, new c());
    }

    private static final com.yy.game.module.streakwin.c W(com.yy.framework.core.m r1) {
        return new com.yy.game.module.streakwin.c(r1);
    }

    public static /* synthetic */ com.yy.game.gamemodule.simplegame.single.gameresult.b f(com.yy.framework.core.m r0) {
        return U(r0);
    }

    public static /* synthetic */ r g(com.yy.framework.core.m r0, c0 r1) {
        return C(r0, r1);
    }

    public static /* synthetic */ com.yy.game.gamemodule.newuser.b h(com.yy.framework.core.m r0) {
        return I(r0);
    }

    public static /* synthetic */ v i(com.yy.framework.core.m r0, c0 r1) {
        return z(r0, r1);
    }

    public static /* synthetic */ com.yy.game.gamemodule.pkgame.tools.c j(com.yy.framework.core.m r0, c0 r1) {
        return A(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.game.service.a0 k(com.yy.framework.core.m r0, c0 r1) {
        return y(r0, r1);
    }

    public static /* synthetic */ com.yy.game.gamemodule.simplegame.single.list.d l(com.yy.framework.core.m r0) {
        return Q(r0);
    }

    public static /* synthetic */ com.yy.game.gamemodule.pkgame.tools.b m(com.yy.framework.core.m r0, c0 r1) {
        return B(r0, r1);
    }

    public static /* synthetic */ com.yy.game.gamemodule.newuser.d n(com.yy.framework.core.m r0) {
        return K(r0);
    }

    public static /* synthetic */ com.yy.game.module.gamemodeselect.c o(com.yy.framework.core.m r0) {
        return E(r0);
    }

    public static /* synthetic */ com.yy.game.module.streakwin.c p(com.yy.framework.core.m r0) {
        return W(r0);
    }

    public static /* synthetic */ com.yy.game.gamemodule.simplegame.single.list.b q(com.yy.framework.core.m r0) {
        return S(r0);
    }

    public static /* synthetic */ RecomGameController r(com.yy.framework.core.m r0) {
        return M(r0);
    }

    public static /* synthetic */ com.yy.hiyo.game.service.t s(com.yy.framework.core.m r0, c0 r1) {
        return w(r0, r1);
    }

    public static /* synthetic */ com.yy.game.gamemodule.simplegame.samescreen.list.a t(com.yy.framework.core.m r0) {
        return O(r0);
    }

    public static /* synthetic */ y u(com.yy.framework.core.m r0, c0 r1) {
        return x(r0, r1);
    }

    public static /* synthetic */ GameVideoShareController v(com.yy.framework.core.m r0) {
        return G(r0);
    }

    private static final com.yy.hiyo.game.service.t w(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.game.gameservice.a();
    }

    private static final y x(com.yy.framework.core.m r0, c0 r1) {
        Intrinsics.e(r0);
        return new TeamGameService(r0);
    }

    private static final com.yy.hiyo.game.service.a0 y(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.game.gameservice.b();
    }

    private static final v z(com.yy.framework.core.m r0, c0 r1) {
        return new com.yy.game.module.matchgame.service.d();
    }

    @Override // com.yy.hiyo.game.framework.j
    public void a() {
        super.a();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(com.yy.hiyo.game.service.t.class, new m());
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        r1.a(y.class, new n());
    L8:
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L11;
        r2.a(com.yy.hiyo.game.service.a0.class, new o());
    L11:
        N();
        P();
        J();
        H();
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L15;
        r3.a(v.class, new p());
        r3.a(com.yy.game.gamemodule.pkgame.tools.c.class, new q());
        r3.a(com.yy.game.gamemodule.pkgame.tools.b.class, new s());
        return;
    }

    @Override // com.yy.hiyo.game.framework.j
    public void b() {
        super.b();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.a(r.class, new l());
    L5:
        R();
        D();
        L();
        T();
    }

    @Override // com.yy.hiyo.game.framework.j
    public void c() {
        super.c();
        F();
        V();
    }

    @Override // com.yy.hiyo.game.framework.j
    public void e() {
        com.yy.hiyo.game.framework.g.d.d(1, MultiGameModuleLoader$initModule$1.INSTANCE);
        com.yy.hiyo.game.framework.g.d.d(7, MultiGameModuleLoader$initModule$2.INSTANCE);
        com.yy.hiyo.game.framework.g.d.d(5, MultiGameModuleLoader$initModule$3.INSTANCE);
        com.yy.hiyo.game.framework.g.d.d(6, MultiGameModuleLoader$initModule$4.INSTANCE);
        com.yy.hiyo.game.framework.g.d.d(9, MultiGameModuleLoader$initModule$5.INSTANCE);
        com.yy.hiyo.game.framework.g.d.d(3, MultiGameModuleLoader$initModule$6.INSTANCE);
        com.yy.hiyo.game.framework.g.d.d(2, MultiGameModuleLoader$initModule$7.INSTANCE);
        com.yy.hiyo.game.framework.g.d.d(11, MultiGameModuleLoader$initModule$8.INSTANCE);
        com.yy.hiyo.game.framework.g.d.d(4, MultiGameModuleLoader$initModule$9.INSTANCE);
    }
}
