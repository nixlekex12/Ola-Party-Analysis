package com.yy.hiyo.app.perf;

import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.StatisContent;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b implements t {
    private static volatile boolean d;
    private static volatile String f;
    private volatile com.yy.base.taskexecutor.g a;
    private volatile int b;
    private volatile int c;

    class a implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ boolean b;

        a(boolean r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            if (this.a == false) goto L5;
            String r1 = "1";
        L6:
            r0.h("ifield", r1);
            r0.f("ifieldtwo", l.K() ? 1 : 0);
            r0.f("ifieldthree", this.b ? 1 : 0);
            r0.f("ifieldfour", 1);
            r0.h("perftype", "wsclient");
            com.yy.yylite.commonbase.hiido.i.M(r0);
            return;
        L5:
            r1 = "0";
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.perf.b$b, reason: collision with other inner class name */
    class C1035b extends u.i {
        C1035b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.m(false);
        }
    }

    class c implements Runnable {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.b(this.a);
            b.c(this.a);
        }
    }

    class d implements Runnable {
        final /* synthetic */ b a;

        class a implements com.yy.socialplatformbase.platform.a {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.socialplatformbase.platform.a
            public void a(boolean r3, int r4, String r5, String r6) {
                StatisContent r7 = new StatisContent();
                r7.h("act", "hagoperf");
                if (r3 == false) goto L5;
                String r8 = "1";
            L6:
                r7.h("ifield", r8);
                r7.f("ifieldtwo", r4);
                if (r5 != null) goto L10;
                r5 = "";
            L10:
                r7.h("sfield", r5);
                r7.h("sfieldtwo", com.yy.base.guid.a.a().a());
                r7.h("perftype", "googleservice");
                com.yy.yylite.commonbase.hiido.i.M(r7);
                return;
            L5:
                r8 = "0";
                goto L6
            }
        }

        d(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.socialplatformbase.a r0 = com.yy.socialplatformbase.c.c().d(6);
            if (r0 == null) goto L6;
            r0.i(new a(this));
            return;
        }
    }

    class e implements com.yy.base.utils.network.g.c {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // com.yy.base.utils.network.g.c
        public void a(boolean r3) {
            if (d1.g("collecttemporarydata", false) == true) goto L5;
            return;
        L5:
            b.d(this.a, r3);
        }

        @Override // com.yy.base.utils.network.g.c
        public void b(String r2, String r3) {
            b.f(this.a, r2, r3);
        }

        @Override // com.yy.base.utils.network.g.c
        public void c(String r2, String r3) {
            b.g(this.a, r2, r3);
        }

        @Override // com.yy.base.utils.network.g.c
        public boolean d() {
            return com.yy.appbase.unifyconfig.config.opt.net.prevent.a.f();
        }

        @Override // com.yy.base.utils.network.g.c
        public void e(String r2, String r3) {
            b.h(this.a, r2, r3);
        }

        @Override // com.yy.base.utils.network.g.c
        public void f(boolean r3) {
            if (d1.g("collecttemporarydata", false) == true) goto L5;
            return;
        L5:
            b.e(this.a, r3);
        }
    }

    class f implements Runnable {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r2 = d1.l("RequestCallback", 0);
            int r4 = d1.l("RequestNoCallback", 0);
            if (r2 <= 0) goto L8;
            if (r4 <= 0) goto L9;
            d1.w("RequestCallback", 0);
            d1.w("RequestNoCallback", 0);
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.f("ifield", 2);
            r0.f("ifieldtwo", r2);
            r0.f("ifieldthree", r4);
            r0.h("sfieldthree", String.valueOf(com.yy.appbase.account.b.n()));
            r0.h("perftype", "net_request_no_callback");
            com.yy.yylite.commonbase.hiido.i.M(r0);
            return;
        L9:
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ b a;

        g(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r2 = d1.l("RequestCallback", 0) + b.i(this.a);
            b.j(this.a, 0);
            d1.w("RequestCallback", r2);
        }
    }

    class h implements Runnable {
        final /* synthetic */ b a;

        h(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r2 = d1.l("RequestNoCallback", 0) + b.k(this.a);
            b.l(this.a, 0);
            d1.w("RequestNoCallback", r2);
        }
    }

    class i implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ b b;

        i(b r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.h("sfield", "netnotify");
            r0.g("sfieldtwo", com.yy.appbase.account.b.n());
            if (this.a == false) goto L5;
            String r1 = "1";
        L6:
            r0.h("ifield", r1);
            r0.h("perftype", "netcheck");
            com.yy.yylite.commonbase.hiido.i.M(r0);
            return;
        L5:
            r1 = "0";
            goto L6
        }
    }

    class j implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ b b;

        j(b r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.h("sfield", "neterrorcheck");
            r0.g("sfieldtwo", com.yy.appbase.account.b.n());
            r0.f("ifield", this.a ? 1 : 0);
            r0.h("perftype", "netcheck");
            com.yy.yylite.commonbase.hiido.i.M(r0);
        }
    }

    class k implements Runnable {
        final /* synthetic */ Throwable a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;

        k(Throwable r1, int r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder r0 = new StringBuilder();
            StackTraceElement[] r1 = this.a.getStackTrace();
            int r2 = r1.length;
            int r4 = 0;
        L3:
            if (r4 >= r2) goto L8;
            StackTraceElement r5 = r1[r4];
            r0.append(r5.getClassName());
            r0.append("#");
            r0.append(r5.getMethodName());
            r0.append("(");
            r0.append(r5.getLineNumber());
            r0.append(")");
            r0.append("\t");
            if (this.b < 0) goto L8;
            r4 = r4 + 1;
        L8:
            String r3 = r0.toString();
            if (r3.length() <= 200) goto L11;
            r3 = r3.substring(0, 199);
        L11:
            StatisContent r6 = new StatisContent();
            r6.h("act", "hagoperf");
            r6.f("ifield", 1);
            r6.h("sfield", this.c);
            r6.h("sfieldtwo", r3);
            r6.h("perftype", "singlecatch");
            com.yy.yylite.commonbase.hiido.i.M(r6);
        }
    }

    static {
    }

    public b() {
    }

    public static void A(boolean r5, boolean r6) {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        u.r(new a(r5, r6), 10000);
    }

    public static /* synthetic */ void a(String r0, String r1, String r2, int r3) {
        q(r0, r1, r2, r3);
    }

    static /* synthetic */ void b(b r0) {
        r0.u();
    }

    static /* synthetic */ void c(b r0) {
        r0.n();
    }

    static /* synthetic */ void d(b r0, boolean r1) {
        r0.w(r1);
    }

    static /* synthetic */ void e(b r0, boolean r1) {
        r0.v(r1);
    }

    static /* synthetic */ void f(b r0, String r1, String r2) {
        r0.y(r1, r2);
    }

    static /* synthetic */ void g(b r0, String r1, String r2) {
        r0.p(r1, r2);
    }

    static /* synthetic */ void h(b r0, String r1, String r2) {
        r0.o(r1, r2);
    }

    static /* synthetic */ int i(b r0) {
        return r0.b;
    }

    static /* synthetic */ int j(b r0, int r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ int k(b r0) {
        return r0.c;
    }

    static /* synthetic */ int l(b r0, int r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ boolean m(boolean r0) {
        d = r0;
        return r0;
    }

    private void n() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        com.yy.base.utils.network.g.c0(d1.g("checkwhenneterror", true), new e(this));
        if (com.yy.base.g.t == false) goto L8;
        com.yy.base.utils.network.g.p();
        return;
    L8:
        com.yy.base.utils.network.g.o();
    }

    private void o(String r4, String r5) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        m.l("RequestCallback", "%s %s", new Object[]{r4, r5});
    L6:
        if (com.yy.appbase.unifyconfig.config.opt.net.prevent.a.f() == true) goto L9;
        return;
    L9:
        if (this.a != null) goto L11;
        this.a = u.h(5000, false);
    L11:
        this.b++;
        this.a.execute(new g(this));
    }

    private void p(String r6, String r7) {
        m.l("RequestNoCallback", "%s %s", new Object[]{r6, r7});
        if (com.yy.appbase.unifyconfig.config.opt.net.prevent.a.f() == true) goto L6;
        return;
    L6:
        if (this.a != null) goto L8;
        this.a = u.h(5000, false);
    L8:
        this.c++;
        this.a.execute(new h(this));
        if (r7 != null) goto L11;
        r7 = "";
    L11:
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.f("ifield", 1);
        r0.h("sfield", r6);
        r0.h("sfieldtwo", r7);
        r0.h("sfieldthree", String.valueOf(com.yy.appbase.account.b.n()));
        r0.h("perftype", "net_request_no_callback");
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    private static /* synthetic */ void q(String r7, String r8, String r9, int r10) {
        if (d == false) goto L8;
        if (r7 != null) goto L6;
        return;
    L6:
        if (p1.k(f, r7) == false) goto L8;
        return;
    L8:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L26;
        d = true;
        String r0 = t1.d(r7);
        boolean r1 = UriProvider.L1(r0);
        HashMap r2 = new HashMap(3);
        r2.put("net_lib", r8);
        r2.put("ws_url", r7);
        r2.put("err", r9);
        if (r1 == false) goto L13;
        StringBuilder r5 = new StringBuilder();
        String r6 = "hyWsConnectProxy/";
    L14:
        r5.append(r6);
        r5.append(r0);
        com.yy.yylite.commonbase.hiido.i.J(r5.toString(), 0, String.valueOf(r10), r2);
        f = r7;
        if (r10 != 0) goto L17;
    L23:
        u.r(new C1035b(), 10000);
        return;
    L17:
        if (p1.G(r9) == false) goto L23;
        boolean r11 = com.yy.base.utils.network.g.Z("www.google.com");
        StatisContent r3 = new StatisContent();
        r3.h("act", "hagoperf");
        if (r11 == false) goto L21;
        String r12 = "1";
    L22:
        r3.h("ifield", r12);
        r3.h("sfield", r9);
        r3.h("sfieldtwo", r7);
        r3.f("ifieldtwo", r1 ? 1 : 0);
        r3.f("ifieldfour", 2);
        r3.h("perftype", "wsclient");
        r3.h("sfieldthree", r8);
        com.yy.yylite.commonbase.hiido.i.M(r3);
        goto L23
    L21:
        r12 = "0";
        goto L22
    L13:
        r5 = new StringBuilder();
        r6 = "hyWsConnect/";
        goto L14
    }

    public static void s(Throwable r1, String r2, int r3) {
        if (r1 != null) goto L4;
        return;
    L4:
        u.r(new k(r1, r3, r2), 1000);
    }

    public static void t(Throwable r0, String r1, String r2) {
        com.yy.appbase.constant.a.a(r0, r1, r2);
    }

    private void u() {
        if (d1.g("collecttemporarydata", false) == true) goto L5;
        return;
    L5:
        u.X(new d(this), 10000);
    }

    private void v(boolean r6) {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        if (com.yy.base.g.f == false) goto L10;
        u.q(new j(this, r6));
        return;
    }

    private void w(boolean r6) {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        u.q(new i(this, r6));
    }

    private void x() {
        if (com.yy.appbase.unifyconfig.config.opt.net.prevent.a.f() == true) goto L6;
        return;
    L6:
        if (this.a != null) goto L8;
        this.a = u.h(5000, false);
    L8:
        this.a.execute(new f(this));
    }

    private void y(String r4, String r5) {
        if (com.yy.appbase.unifyconfig.config.opt.net.prevent.a.f() == true) goto L5;
        return;
    L5:
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("sfield", r4);
        r0.h("sfieldtwo", r5);
        r0.h("sfieldthree", String.valueOf(com.yy.appbase.account.b.n()));
        r0.h("perftype", "net_high_frequency");
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    public static void z(final int r5, final String r6, final String r7, final String r8) {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        if (com.yy.base.g.t == false) goto L10;
        u.q(new com.yy.hiyo.app.perf.a(r6, r8, r7, r5));
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(y r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (com.yy.framework.core.e.e == r3.a) goto L7;
        return;
    L7:
        if (((Boolean) r3.b).booleanValue() == false) goto L9;
        com.yy.base.utils.network.g.p();
        return;
    L9:
        com.yy.base.utils.network.g.o();
    }

    public void r() {
        u.q(new c(this));
        z.i().p(com.yy.framework.core.e.e, this);
        x();
    }
}
