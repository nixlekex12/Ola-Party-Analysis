package com.yy.hiyo.app.wrapper;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.pagechange.PageStateReportService;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.login.account.AccountInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class t extends c {
    private final DefaultWindow.a b;

    class a implements DefaultWindow.a {
        final /* synthetic */ t a;

        /* JADX INFO: renamed from: com.yy.hiyo.app.wrapper.t$a$a, reason: collision with other inner class name */
        class RunnableC1068a implements Runnable {
            final /* synthetic */ DefaultWindow a;
            final /* synthetic */ a b;

            RunnableC1068a(a r1, DefaultWindow r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractWindow r0 = this.b.a.b().f();
                DefaultWindow r1 = this.a;
                if (r0 == r1) goto L5;
                return;
            L5:
                if (com.yy.framework.core.ui.r.isHisWindowRealVisble(r1) == false) goto L7;
                return;
            L7:
                this.a.onWindowRealVisible();
            }
        }

        a(t r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            com.yy.framework.core.ui.q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            com.yy.framework.core.ui.q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            com.yy.framework.core.ui.q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(DefaultWindow r3) {
            if (r3 == null) goto L15;
            String r0 = r3.getName();
            if (com.yy.appbase.constant.b.c(r0) == true) goto L7;
            com.yy.yylite.commonbase.hiido.i.C(r0);
            PageStateReportService.a.j(r0);
        L9:
            t.t(this.a, r3);
            if (com.yy.appbase.constant.b.c(r3.getName()) == false) goto L12;
            return;
        L12:
            if (p1.k("Splash", r3.getName()) == true) goto L17;
            com.yy.appbase.useractionstat.b.u(r3.getName());
            return;
        L17:
            return;
        L7:
            if ("Setting".equals(r0) == false) goto L9;
            t.s(this.a);
            goto L9
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            com.yy.framework.core.ui.q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            com.yy.framework.core.ui.q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            com.yy.framework.core.ui.q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void l(DefaultWindow r2) {
            if (r2 == null) goto L7;
            String r3 = r2.getName();
            if (com.yy.appbase.constant.b.c(r3) == true) goto L8;
            com.yy.yylite.commonbase.hiido.i.C(r3);
            PageStateReportService.a.j(r3);
            return;
        L8:
            return;
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            com.yy.framework.core.ui.q.d(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void p(DefaultWindow r2) {
            u.W(new RunnableC1068a(this, r2));
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            com.yy.framework.core.ui.q.j(this, r1);
        }
    }

    class b implements com.yy.hiyo.login.account.a.h {
        final /* synthetic */ t a;

        class a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ b b;

            a(b r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.hiyo.login.account.m.q().a0(this.a);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.app.wrapper.t$b$b, reason: collision with other inner class name */
        class C1069b implements com.yy.appbase.service.callback.t {
            final /* synthetic */ b a;

            C1069b(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(String r1, long r2) {
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(List<UserInfoKS> r2) {
                com.yy.hiyo.login.account.m.q().a0(r2);
            }
        }

        b(t r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.account.a.h
        public void a(List<AccountInfo> r11) {
            if (r11 != null) goto L5;
            return;
        L5:
            if (r11.size() < 1) goto L31;
            ArrayList r1 = new ArrayList(r11.size());
            g0 r2 = (g0) this.a.a().U(g0.class);
            ArrayList r3 = new ArrayList();
            Iterator<AccountInfo> r12 = r11.iterator();
        L8:
            if (r12.hasNext() == false) goto L17;
            AccountInfo r4 = r12.next();
            if (r4.uuid <= 0) goto L8;
            if (r4.loginType <= 0) goto L8;
            r1.add(Long.valueOf(r4.uuid));
            UserInfoKS r5 = r2.u3(r4.uuid);
            if (r5.ver <= 0) goto L8;
            r3.add(r5);
            goto L8
        L17:
            if (r3.size() != r1.size()) goto L19;
            u.W(new a(this, r3));
            return;
        L19:
            ((g0) this.a.a().U(g0.class)).O6(r1, new C1069b(this));
            return;
        }
    }

    t() {
        this.b = new a(this);
    }

    static /* synthetic */ void s(t r0) {
        r0.w();
    }

    static /* synthetic */ void t(t r0, DefaultWindow r1) {
        r0.v(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.yy.framework.core.ui.f] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.yy.base.memoryrecycle.views.g, com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.ui.DefaultWindow, com.yy.framework.core.ui.r] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.yy.framework.core.ui.AbstractWindow] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.yy.framework.core.ui.AbstractWindow, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    private void v(DefaultWindow r4) {
        if (com.yy.framework.core.ui.r.isHisWindowRealVisble(r4) == true) goto L6;
        r4.onWindowRealVisible();
    L6:
        if (r4.isTransparent() == false) goto L21;
        ArrayList r0 = new ArrayList(3);
    L8:
        r4 = b().h(r4);
        if (r4 == 0) goto L13;
        r0.add(r4);
        if (r4.isTransparent() == false) goto L13;
    L14:
        if (r4 != 0) goto L8;
        if (r0.size() <= 0) goto L31;
        Iterator r5 = r0.iterator();
    L19:
        if (r5.hasNext() == false) goto L41;
        ((AbstractWindow) r5.next()).onWindowRealVisible();
        goto L19
    L41:
        return;
    L31:
        return;
    L13:
        r4 = 0;
        goto L14
    L21:
        ArrayList r1 = new ArrayList();
        AbstractWindow r6 = b().h(r4);
        if (r6 == null) goto L26;
    L23:
        r1.add(r6);
        r6 = b().h(r6);
        if (r6 != null) goto L23;
    L26:
        if (r1.size() <= 0) goto L40;
        Iterator r7 = r1.iterator();
    L29:
        if (r7.hasNext() == false) goto L42;
        ((AbstractWindow) r7.next()).onWindowInvisible();
        goto L29
    L42:
        return;
    }

    private void w() {
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        com.yy.hiyo.login.account.m.q().o(new b(this));
        return;
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void e(com.yy.framework.core.m r1) {
        super.e(r1);
        u();
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void n() {
        w();
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void q() {
        w();
    }

    public void u() {
        DefaultWindow.addGlobalMonitor(this.b);
        AbstractWindow r0 = this.a.k2().f();
        if ((r0 instanceof DefaultWindow) == false) goto L6;
        this.b.e((DefaultWindow) r0);
        return;
    }
}
