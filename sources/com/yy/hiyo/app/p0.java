package com.yy.hiyo.app;

import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.wallet.base.privilege.service.CheckHadService;

/* JADX INFO: loaded from: classes5.dex */
final class p0 implements com.yy.framework.core.t {
    private com.yy.appbase.service.c0 a;

    class a implements Runnable {
        final /* synthetic */ p0 a;

        a(p0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.appbase.service.s) p0.a(this.a).U(com.yy.appbase.service.s.class)).xo();
        }
    }

    class b implements Runnable {
        final /* synthetic */ p0 a;

        b(p0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.appbase.service.s) p0.a(this.a).U(com.yy.appbase.service.s.class)).xo();
        }
    }

    class c implements Runnable {
        final /* synthetic */ p0 a;

        c(p0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.game.service.e) p0.a(this.a).U(com.yy.hiyo.game.service.e.class)).Ix();
            ((com.yy.hiyo.coins.base.g) p0.a(this.a).U(com.yy.hiyo.coins.base.g.class)).G();
        }
    }

    class d implements Runnable {
        final /* synthetic */ p0 a;

        d(p0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((IGameService) p0.a(this.a).U(IGameService.class)).init();
            ((com.yy.hiyo.game.service.f) p0.a(this.a).U(com.yy.hiyo.game.service.f.class)).SC();
            ((com.yy.appbase.abtest.m) p0.a(this.a).U(com.yy.appbase.abtest.m.class)).EH();
        }
    }

    class e implements Runnable {
        final /* synthetic */ p0 a;

        e(p0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((IGameService) p0.a(this.a).U(IGameService.class)).lO();
            ((com.yy.appbase.service.t) p0.a(this.a).U(com.yy.appbase.service.t.class)).m();
        }
    }

    class f implements Runnable {
        final /* synthetic */ p0 a;

        f(p0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.game.service.e) p0.a(this.a).U(com.yy.hiyo.game.service.e.class)).Ix();
            p0.b(this.a);
        }
    }

    class g implements Runnable {
        final /* synthetic */ p0 a;

        g(p0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((com.yy.hiyo.coins.base.g) p0.a(this.a).U(com.yy.hiyo.coins.base.g.class)).mn();
            ((com.yy.hiyo.im.r) p0.a(this.a).U(com.yy.hiyo.im.r.class)).Qv();
            ((IGameService) p0.a(this.a).U(IGameService.class)).bK();
            DyResLoader.a.e();
            if (com.yy.base.env.l.K() == false) goto L5;
        L6:
            ((com.yy.hiyo.game.service.e) p0.a(this.a).U(com.yy.hiyo.game.service.e.class)).Ix();
            p0.b(this.a);
            return;
        L5:
            if (com.yy.base.env.l.J() == true) goto L6;
        }
    }

    public p0(com.yy.appbase.service.c0 r1) {
        this.a = r1;
        o();
    }

    static /* synthetic */ com.yy.appbase.service.c0 a(p0 r0) {
        return r0.a;
    }

    static /* synthetic */ void b(p0 r0) {
        r0.p();
    }

    private void c() {
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onAccountChange", new Object[0]);
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        if (this.a.b(com.yy.hiyo.im.r.class) == false) goto L8;
        ((com.yy.hiyo.im.r) this.a.U(com.yy.hiyo.im.r.class)).w();
    L8:
        if (this.a.b(IGameService.class) == false) goto L11;
        ((IGameService) this.a.U(IGameService.class)).w();
    L11:
        if (this.a.b(com.yy.appbase.abtest.m.class) == false) goto L14;
        ((com.yy.appbase.abtest.m) this.a.U(com.yy.appbase.abtest.m.class)).w();
    L14:
        if (this.a.b(com.yy.hiyo.game.service.i.class) == false) goto L18;
        ((com.yy.hiyo.game.service.i) this.a.U(com.yy.hiyo.game.service.i.class)).onAccountChanged();
        return;
    }

    private void d(com.yy.framework.core.y r5) {
        boolean r6 = ((Boolean) r5.b).booleanValue();
        if (this.a.b(com.yy.hiyo.im.r.class) == false) goto L6;
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onForegroundChange: isForeground=%s", new Object[]{Boolean.valueOf(r6)});
        ((com.yy.hiyo.im.r) this.a.U(com.yy.hiyo.im.r.class)).Wi(r6);
        return;
    }

    private void e() {
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onLoginProcessCompleted", new Object[0]);
        com.yy.base.taskexecutor.u.X(new a(this), 1000);
    }

    private void f() {
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onLoginSuccess", new Object[0]);
        com.yy.base.taskexecutor.u.X(new c(this), 2000);
    }

    private void g() {
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onLogout", new Object[0]);
        ((com.yy.hiyo.game.service.i) this.a.U(com.yy.hiyo.game.service.i.class)).resetGame();
        ((IGameService) this.a.U(IGameService.class)).onLogout();
    }

    private void h() {
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onNetWorkStateChange", new Object[0]);
        if (com.yy.base.g.o == false) goto L6;
        ((IGameService) this.a.U(IGameService.class)).w7();
        return;
    }

    private void i() {
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onShowHomePage", new Object[0]);
        com.yy.base.taskexecutor.u.X(new b(this), 1000);
    }

    private void j() {
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onStartUpFinish", new Object[0]);
        com.yy.base.taskexecutor.u.W(new d(this));
    }

    private void k() {
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onStartUpFinishAfterFive", new Object[0]);
        com.yy.base.taskexecutor.u.W(new g(this));
    }

    private void l() {
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onStartUpFinishAfterOne", new Object[0]);
        com.yy.base.taskexecutor.u.W(new e(this));
    }

    private void m() {
        ((IGameService) this.a.U(IGameService.class)).dE();
    }

    private void n() {
        com.yy.base.logger.m.l("ServiceNotifyCenter", "onStartUpFinishAfterThree", new Object[0]);
        if (com.yy.base.env.l.K() == false) goto L5;
        return;
    L5:
        if (com.yy.base.env.l.J() == true) goto L9;
        com.yy.base.taskexecutor.u.W(new f(this));
        return;
    }

    private void o() {
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.h, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.i, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.j, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.l, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.k, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.w, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.z, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.H, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.p, this);
    }

    private void p() {
        long r0 = com.yy.appbase.account.b.n();
        if (r0 <= 0) goto L8;
        CheckHadService r2 = (CheckHadService) ((com.yy.hiyo.wallet.base.p) this.a.U(com.yy.hiyo.wallet.base.p.class)).U(CheckHadService.class);
        if (r2 == null) goto L9;
        r2.d(r0, false, new com.yy.hiyo.wallet.base.revenue.privilege.b());
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r5) {
        if (this.a != null) goto L7;
        com.yy.base.logger.m.d("ServiceNotifyCenter", "notify error: serviceManager is null", new Object[0]);
        return;
    L7:
        if (com.yy.base.env.l.P == true) goto L50;
        com.yy.base.logger.m.d("ServiceNotifyCenter", "notify error: services not init yet", new Object[0]);
        return;
    L50:
    L47:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.c("ServiceNotifyCenter", "notify error:", e, new Object[0]);
        return;
    L11:
        if (r5.a != com.yy.framework.core.e.h) goto L14;
        j();     // Catch: Exception -> L47
    L14:
        if (r5.a != com.yy.framework.core.e.i) goto L17;
        l();     // Catch: Exception -> L47
    L17:
        if (r5.a != com.yy.framework.core.e.j) goto L20;
        n();     // Catch: Exception -> L47
    L20:
        if (r5.a != com.yy.framework.core.e.k) goto L23;
        k();     // Catch: Exception -> L47
    L23:
        if (r5.a != com.yy.framework.core.e.l) goto L26;
        m();     // Catch: Exception -> L47
    L26:
        if (r5.a != com.yy.framework.core.e.r) goto L29;
        g();     // Catch: Exception -> L47
    L29:
        if (r5.a != com.yy.framework.core.e.s) goto L32;
        c();     // Catch: Exception -> L47
    L32:
        if (r5.a != com.yy.framework.core.e.q) goto L35;
        f();     // Catch: Exception -> L47
    L35:
        if (r5.a != com.yy.framework.core.a0.w) goto L38;
        i();     // Catch: Exception -> L47
    L38:
        if (r5.a != com.yy.framework.core.a0.z) goto L41;
        e();     // Catch: Exception -> L47
    L41:
        if (r5.a != com.yy.framework.core.e.e) goto L44;
        d(r5);     // Catch: Exception -> L47
    L44:
        if (r5.a != com.yy.framework.core.e.p) goto L52;
        h();     // Catch: Exception -> L47
        return;
    }
}
