package com.yy.hiyo.login.stat;

import android.os.Build;
import android.os.SystemClock;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.u;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.socialplatformbase.data.LoginErrorResult;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private static long b = -1;
    private static int c = -1;
    private static long d = -1;
    private static long e = -1;
    private static volatile boolean f = false;
    private static volatile boolean g = false;
    private static volatile boolean h = false;
    private static volatile boolean i = false;
    private static volatile String j = "";
    private static volatile int k = -1;
    private static volatile String l = "";
    private static volatile int m = -1;
    private com.yy.hiyo.login.stat.c a;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ long b;
        final /* synthetic */ b c;

        a(b r1, int r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.f("ifield", this.a);
            r0.g("ifieldtwo", this.b - com.yy.base.g.g);
            r0.f("ifieldthree", l.w());
            r0.g("ifieldfour", b.a() - com.yy.base.g.g);
            r0.g("ifieldfive", b.b() - com.yy.base.g.g);
            r0.h("sfield", com.yy.yylite.commonbase.hiido.l.a());
            r0.h("sfieldtwo", "loginselects");
            long r1 = this.b;
            if ((r1 - com.yy.base.g.k) <= 12000) goto L8;
            long r3 = com.yy.base.g.g;
            if ((r1 - r3) >= 9000) goto L8;
            r0.h("sfieldthree", String.valueOf(r1 - r3));
        L8:
            if (u.v() == false) goto L10;
            r0.h("sfieldfive", Build.MODEL);
        L10:
            r0.h("perftype", "login");
            i.M(r0);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.login.stat.b$b, reason: collision with other inner class name */
    class C2067b implements com.yy.socialplatformbase.platform.a {
        final /* synthetic */ b a;

        C2067b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.platform.a
        public void a(boolean r1, int r2, String r3, String r4) {
            if (r1 == false) goto L5;
            b.d(r2);
            b.f(r3);
            return;
        }
    }

    class c implements com.yy.socialplatformbase.platform.a {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.socialplatformbase.platform.a
        public void a(boolean r1, int r2, String r3, String r4) {
            if (r1 == false) goto L5;
            b.h(r2);
            b.j(r3);
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ com.yy.hiyo.login.stat.a a;
        final /* synthetic */ b b;

        d(b r1, com.yy.hiyo.login.stat.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = !p1.n(SystemUtils.e(), "CN");
            if (this.a.a != 1) goto L5;
            b.l(com.yy.base.utils.network.g.Z("m.facebook.com"));
        L5:
            if (r0 == true) goto L7;
            b.n(com.yy.base.utils.network.g.Z("www.baidu.com"));
        L8:
            b.q(false);
            return;
        L7:
            b.p(com.yy.base.utils.network.g.Z("www.google.com"));
            goto L8
        }
    }

    class e implements Runnable {
        final /* synthetic */ StatisContent a;
        final /* synthetic */ com.yy.hiyo.login.stat.a b;
        final /* synthetic */ b c;

        e(b r1, StatisContent r2, com.yy.hiyo.login.stat.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            this.a.f("hypingf", b.k() ? 1 : 0);
            StatisContent r0 = this.a;
            if (b.o() == false) goto L5;
        L8:
            int r1 = 1;
        L9:
            r0.f("hypingg", r1);
            int r2 = this.b.a;
            if (r2 != 1) goto L14;
            this.a.f("hyptver", b.g());
            StatisContent r3 = this.a;
            String r4 = b.i();
        L12:
            r3.h("hyptvern", r4);
        L16:
            m.m("loginStat", this.a.toString() + "  !sPinging && !item.mLoginRes", new Object[0]);
            i.M(this.a);
            return;
        L14:
            if (r2 != 3) goto L16;
            this.a.f("hyptver", b.c());
            r3 = this.a;
            r4 = b.e();
            goto L12
        L5:
            if (b.m() == true) goto L8;
            r1 = 0;
            goto L9
        }
    }

    class f implements Runnable {
        final /* synthetic */ com.yy.hiyo.login.stat.a a;
        final /* synthetic */ StatisContent b;
        final /* synthetic */ b c;

        f(b r1, com.yy.hiyo.login.stat.a r2, StatisContent r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.login.stat.a r0 = this.a;
            if (r0.b == true) goto L11;
            int r1 = r0.a;
            if (r1 != 1) goto L9;
            this.b.f("hyptver", b.g());
            StatisContent r2 = this.b;
            String r3 = b.i();
        L7:
            r2.h("hyptvern", r3);
            goto L11
        L9:
            if (r1 != 3) goto L11;
            this.b.f("hyptver", b.c());
            r2 = this.b;
            r3 = b.e();
        L11:
            m.m("loginStat", this.b.toString(), new Object[0]);
            i.M(this.b);
        }
    }

    class g implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        g(long r1, int r3, int r4) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.g("sfield", this.a);
            r0.h("sfieldtwo", com.yy.yylite.commonbase.hiido.l.a());
            r0.f("ifield", this.b);
            r0.f("ifieldtwo", this.c);
            r0.f("ifieldthree", com.yy.base.g.t ? 1 : 0);
            r0.h("perftype", "loginout");
            i.M(r0);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "set_logout_click").p("logout_source", String.valueOf(this.b)));
        }
    }

    static {
    }

    public b() {
    }

    public static void H() {
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        return;
    L5:
        d = SystemClock.uptimeMillis();
    }

    public static void I(int r3, boolean r4) {
        StatisContent r0 = new StatisContent();     // Catch: Exception -> L8
        r0.h("act", "hagoperf");     // Catch: Exception -> L8
        r0.f("ifield", com.yy.hiyo.login.account.m.w());     // Catch: Exception -> L8
        r0.f("ifieldtwo", r3);     // Catch: Exception -> L8
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        r0.h("ifieldthree", r5);     // Catch: Exception -> L8
        r0.h("sfield", com.yy.base.guid.a.a().a());     // Catch: Exception -> L8
        r0.h("sfieldtwo", "loginerrortips");     // Catch: Exception -> L8
        r0.h("perftype", "login");     // Catch: Exception -> L8
        i.M(r0);     // Catch: Exception -> L8
        return;
    L5:
        r5 = "0";
    L8:
        e = move-exception;
        m.e("LoginStatics", e);
    }

    public static void J(int r2) {
        K(com.yy.appbase.account.b.n(), r2);
    }

    public static void K(long r2, int r4) {
        com.yy.base.taskexecutor.u.q(new g(r2, r4, com.yy.appbase.account.b.o()));
    }

    private void L(com.yy.hiyo.login.stat.c r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.login.stat.a r0 = r6.g;
        if (r0 == null) goto L7;
        StatisContent r1 = s(r0);
    L8:
        r1.h("loginshow", String.valueOf(1));
        r1.h("finish", String.valueOf(r6.d));
        r1.f("loginselectclick", r6.f);
        int r2 = r6.e;
        if (r2 <= 0) goto L11;
        r1.h("comsume", String.valueOf(r2));
    L11:
        r1.h("smsgetc", String.valueOf(r6.h));
        int r3 = r6.i;
        if (r3 <= (-1)) goto L18;
        r1.f("smsres", r3);
        if (r6.i == 1) goto L18;
        if (p1.G(r6.j) == false) goto L18;
        r1.h("smserrortype", r6.j);
    L18:
        r1.h("smscheckc", String.valueOf(r6.k));
        int r4 = r6.m;
        if (r4 <= 0) goto L22;
        r1.f("smsinputc", r4);
    L22:
        if (p1.G(r6.n) == true) goto L24;
    L29:
        r1.f("countryc", r6.l);
        String r5 = "1";
        if (r6.o == false) goto L32;
        String r7 = "1";
    L33:
        r1.h("profileshow", r7);
        if (r6.p == true) goto L37;
        r5 = "0";
    L37:
        r1.h("profileskip", r5);
        r1.f("profilesave", r6.q);
        int r8 = r6.r;
        if (r8 <= 0) goto L40;
        r1.f("profilesaveres", r8);
    L40:
        i.M(r1);
        return;
    L32:
        r7 = "0";
        goto L33
    L24:
        if (p1.G(r6.n) == true) goto L26;
    L28:
        r1.h("smsinput", String.valueOf(r6.n));
        goto L29
    L26:
        if (r6.n.length() <= 150) goto L28;
        r6.n = r6.n.substring(0, 150);
        goto L28
    L7:
        r1 = r(r6);
        goto L8
    }

    private void M(com.yy.hiyo.login.stat.a r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        StatisContent r0 = s(r5);
        r0.h("loginshow", String.valueOf(2));
        if (r5.b == true) goto L17;
        if (r5.a != 3) goto L12;
        com.yy.socialplatformbase.a r1 = com.yy.socialplatformbase.c.c().d(6);
        if (r1 == null) goto L12;
        r1.i(new C2067b(this));
    L12:
        if (r5.a != 1) goto L17;
        com.yy.socialplatformbase.a r2 = com.yy.socialplatformbase.c.c().d(5);
        if (r2 == null) goto L17;
        r2.i(new c(this));
    L17:
        if (i == false) goto L19;
    L21:
        Runnable r3 = new f(this, r5, r0);
        long r4 = 5000;
    L22:
        com.yy.base.taskexecutor.u.r(r3, r4);
        return;
    L19:
        if (r5.b == true) goto L21;
        i = true;
        com.yy.base.taskexecutor.u.q(new d(this, r5));
        r3 = new e(this, r0, r5);
        r4 = 10000;
        goto L22
    }

    private void N(int r4, boolean r5) {
        com.yy.hiyo.login.stat.c r0 = this.a;
        int r1 = -1;
        if (r0 == null) goto L8;
        com.yy.hiyo.login.stat.a r2 = r0.g;
        if (r2 == null) goto L8;
        r1 = r2.f;
    L8:
        if (r4 != 1) goto L11;
        String r3 = "hylogin/facebook";
    L33:
        if (r4 != 13) goto L35;
        r3 = "hylogin/tiktok";
    L35:
        long r6 = r1;
        if (r5 == false) goto L38;
        String r7 = "0";
    L39:
        i.I(r3, r6, r7);
        return;
    L38:
        r7 = "1";
        goto L39
    L11:
        if (r4 != 3) goto L14;
        r3 = "hylogin/google";
        goto L33
    L14:
        if (r4 != 4) goto L17;
        r3 = "hylogin/line";
        goto L33
    L17:
        if (r4 != 2) goto L20;
        r3 = "hylogin/phone";
        goto L33
    L20:
        if (r4 != 10) goto L23;
        r3 = "hylogin/guest";
        goto L33
    L23:
        if (r4 != 7) goto L26;
        r3 = "hylogin/zalo";
        goto L33
    L26:
        if (r4 != 9) goto L29;
        r3 = "hylogin/snapchat";
        goto L33
    L29:
        if (r4 != 12) goto L31;
        r3 = "hylogin/huawei";
        goto L33
    L31:
        r3 = "";
        goto L33
    }

    static /* synthetic */ long a() {
        return d;
    }

    static /* synthetic */ long b() {
        return e;
    }

    static /* synthetic */ int c() {
        return k;
    }

    static /* synthetic */ int d(int r0) {
        k = r0;
        return r0;
    }

    static /* synthetic */ String e() {
        return j;
    }

    static /* synthetic */ String f(String r0) {
        j = r0;
        return r0;
    }

    static /* synthetic */ int g() {
        return m;
    }

    static /* synthetic */ int h(int r0) {
        m = r0;
        return r0;
    }

    static /* synthetic */ String i() {
        return l;
    }

    static /* synthetic */ String j(String r0) {
        l = r0;
        return r0;
    }

    static /* synthetic */ boolean k() {
        return f;
    }

    static /* synthetic */ boolean l(boolean r0) {
        f = r0;
        return r0;
    }

    static /* synthetic */ boolean m() {
        return h;
    }

    static /* synthetic */ boolean n(boolean r0) {
        h = r0;
        return r0;
    }

    static /* synthetic */ boolean o() {
        return g;
    }

    static /* synthetic */ boolean p(boolean r0) {
        g = r0;
        return r0;
    }

    static /* synthetic */ boolean q(boolean r0) {
        i = r0;
        return r0;
    }

    private StatisContent r(com.yy.hiyo.login.stat.c r6) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagologin");
        if (r6 == null) goto L16;
        String r2 = "1";
        if (r6.b == false) goto L7;
        String r1 = "1";
    L8:
        r0.h("logined", r1);
        if (r6.b == false) goto L12;
        r0.h("logintype", String.valueOf(r6.c));
    L12:
        if (r6.a == true) goto L15;
        r2 = "0";
    L15:
        r0.h("firstopen", r2);
        goto L16
    L7:
        r1 = "0";
    L16:
        r0.h("hyguid", com.yy.yylite.commonbase.hiido.l.a());
        r0.f("hynet", com.yy.base.utils.network.g.G(com.yy.base.g.b));
        return r0;
    }

    private StatisContent s(com.yy.hiyo.login.stat.a r9) {
        if (r9 == null) goto L4;
        StatisContent r0 = r(this.a);
        r0.h("typeselect", String.valueOf(r9.a));
        if (r9.b == false) goto L8;
    L18:
        String r4 = "1";
        if (r9.b == false) goto L21;
        String r1 = "1";
    L22:
        r0.h("res", r1);
        if (p1.G(r9.g) == false) goto L25;
        r0.h("acc", r9.g);
    L25:
        int r2 = r9.h;
        if (r2 <= 0) goto L28;
        r0.f("accinput", r2);
    L28:
        int r3 = r9.f;
        if (r3 <= 0) goto L31;
        r0.h("loginc", String.valueOf(r3));
    L31:
        com.yy.hiyo.login.stat.c r5 = this.a;
        if (r5 != null) goto L34;
    L54:
        r0.f("loginerrortimes", r9.c);
        if (r9.j == false) goto L57;
        String r6 = "1";
    L58:
        r0.h("client_auth", r6);
        r0.f("retry_times", r9.k);
        if (r9.l == true) goto L62;
        r4 = "0";
    L62:
        r0.h("client_auth_status", r4);
        return r0;
    L57:
        r6 = "0";
        goto L58
    L34:
        if (r9.a != 2) goto L54;
        r0.h("smsgetc", String.valueOf(r5.h));
        int r7 = r5.i;
        if (r7 <= (-1)) goto L42;
        r0.f("smsres", r7);
        if (r5.i == 1) goto L42;
        if (p1.G(r5.j) == false) goto L42;
        r0.h("smserrortype", r5.j);
    L42:
        r0.h("smscheckc", String.valueOf(r5.k));
        int r8 = r5.m;
        if (r8 <= 0) goto L46;
        r0.f("smsinputc", r8);
    L46:
        if (p1.G(r5.n) == true) goto L48;
    L53:
        r0.f("countryc", r5.l);
        goto L54
    L48:
        if (p1.G(r5.n) == true) goto L50;
    L52:
        r0.h("smsinput", String.valueOf(r5.n));
        goto L53
    L50:
        if (r5.n.length() <= 150) goto L52;
        r5.n = r5.n.substring(0, 150);
        goto L52
    L21:
        r1 = "0";
        goto L22
    L8:
        if (p1.G(r9.d) == false) goto L10;
        r0.h("errort", String.valueOf(r9.d));
    L10:
        String r10 = r9.e;
        if (p1.G(r10) == false) goto L18;
        if (p1.G(r10) == true) goto L15;
    L17:
        r0.h("errord", String.valueOf(r10));
        goto L18
    L15:
        if (r10.length() <= 150) goto L17;
        r10 = r10.substring(0, 150);
        goto L17
    L4:
        return new StatisContent();
    }

    public static void v() {
        if (b > 0) goto L5;
        return;
    L5:
        if (c > 0) goto L13;
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.f("ifield", c);
        r0.g("ifieldtwo", System.currentTimeMillis() - b);
        r0.f("ifieldthree", l.w());
        r0.f("ifieldfour", com.yy.appbase.account.b.o());
        r0.h("sfield", com.yy.yylite.commonbase.hiido.l.a());
        r0.h("sfieldtwo", "homeShowAfterLogin");
        if (com.yy.appbase.account.b.n() <= 0) goto L9;
        String r1 = String.valueOf(com.yy.appbase.account.b.n());
    L10:
        r0.h("sfieldthree", r1);
        r0.h("perftype", "login");
        i.M(r0);
        return;
    L9:
        r1 = "";
        goto L10
    }

    public void A(int r9, String r10, com.yy.socialplatformbase.data.c r11) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        com.yy.hiyo.login.stat.c r1 = this.a;
        if (r1 == null) goto L19;
        com.yy.hiyo.login.stat.a r2 = r1.g;
        if (r2.a != r9) goto L19;
        r2.b = true;
        r2.g = r10;
        int r3 = 0;
        if (r2.f >= 0) goto L9;
        r2.f = 0;
    L9:
        long r4 = System.currentTimeMillis();
        com.yy.hiyo.login.stat.a r12 = this.a.g;
        r2.f = (int) (r4 - r12.i);
        r12.l = true;
        if (r11 != null) goto L12;
    L14:
        boolean r5 = false;
    L15:
        r12.j = r5;
        if (r11 == null) goto L18;
        r3 = r11.a.h;
    L18:
        r12.k = r3;
        M(r12);
        r0.f("ifield", this.a.c);
        r0.f("ifieldtwo", this.a.g.f);
        goto L19
    L12:
        if (r11.a.g == false) goto L14;
        r5 = true;
    L19:
        r0.f("ifieldthree", l.w());
        r0.f("ifieldfour", r9);
        r0.h("sfield", com.yy.yylite.commonbase.hiido.l.a());
        r0.h("sfieldtwo", "loginsuccess");
        r0.h("perftype", "login");
        i.M(r0);
        N(r9, true);
    }

    public void B() {
        com.yy.hiyo.login.stat.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.q++;
        return;
    }

    public void C(boolean r2) {
        com.yy.hiyo.login.stat.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.r = r2 ? 1 : 0;
        return;
    }

    public void D() {
        com.yy.hiyo.login.stat.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.o = true;
        return;
    }

    public void E(String r3) {
        com.yy.hiyo.login.stat.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.k++;
        r0.n = r3;
        return;
    }

    public void F() {
        com.yy.hiyo.login.stat.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.k++;
        return;
    }

    public void G(boolean r2, String r3) {
        com.yy.hiyo.login.stat.c r0 = this.a;
        if (r0 == null) goto L9;
        r0.i = r2 ? 1 : 0;
        if (r2 == true) goto L7;
        r0.j = r3;
        return;
    L7:
        r0.j = "";
        return;
    }

    public void t() {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        StatisContent r1 = new StatisContent();
        r1.h("act", "hagoperf");
        com.yy.hiyo.login.stat.c r2 = this.a;
        int r3 = -1;
        if (r2 == null) goto L5;
        int r4 = r2.c;
    L6:
        r1.f("ifield", r4);
        r1.f("ifieldthree", l.w());
        if (r0 == null) goto L9;
        r3 = r0.loginType;
    L9:
        r1.f("ifieldfour", r3);
        r1.h("sfield", com.yy.yylite.commonbase.hiido.l.a());
        r1.h("sfieldtwo", "profileshow");
        if (com.yy.appbase.account.b.n() <= 0) goto L12;
        String r5 = String.valueOf(com.yy.appbase.account.b.n());
    L13:
        r1.h("sfieldthree", r5);
        r1.h("perftype", "login");
        i.M(r1);
        return;
    L12:
        r5 = "";
        goto L13
    L5:
        r4 = -1;
        goto L6
    }

    public void u(boolean r1) {
    }

    public void w() {
        com.yy.hiyo.login.stat.c r0 = this.a;
        if (r0 == null) goto L13;
        r0.d = 1;
        if (r0.e >= 0) goto L7;
        r0.e = 0;
    L7:
        int r1 = r0.e;
        long r2 = System.currentTimeMillis();
        com.yy.hiyo.login.stat.c r4 = this.a;
        r0.e = r1 + ((int) (r2 - r4.s));
        L(r4);
        StatisContent r3 = new StatisContent();
        r3.h("act", "hagoperf");
        r3.f("ifield", this.a.c);
        r3.f("ifieldtwo", this.a.e);
        r3.f("ifieldthree", l.w());
        r3.f("ifieldfour", this.a.g.a);
        r3.h("sfield", com.yy.yylite.commonbase.hiido.l.a());
        r3.h("sfieldtwo", "loginfinish");
        if (com.yy.appbase.account.b.n() <= 0) goto L10;
        String r5 = String.valueOf(com.yy.appbase.account.b.n());
    L11:
        r3.h("sfieldthree", r5);
        r3.h("perftype", "login");
        i.M(r3);
        this.a = null;
        return;
    L10:
        r5 = "";
        goto L11
    }

    public void x(int r7, String r8, String r9, String r10, com.yy.socialplatformbase.data.c r11, LoginErrorResult r12) {
        com.yy.hiyo.login.stat.c r0 = this.a;
        if (r0 == null) goto L28;
        com.yy.hiyo.login.stat.a r1 = r0.g;
        if (r1.a != r7) goto L28;
        r1.b = false;
        r1.d = r9;
        r1.e = r10;
        r1.g = r8;
        boolean r13 = true;
        r1.c++;
        if (r1.f >= 0) goto L9;
        r1.f = 0;
    L9:
        long r2 = System.currentTimeMillis();
        com.yy.hiyo.login.stat.a r14 = this.a.g;
        r1.f = (int) (r2 - r14.i);
        if (r11 == null) goto L12;
        boolean r15 = true;
    L13:
        r14.l = r15;
        if (r11 == null) goto L16;
        r13 = r11.a.g;
    L21:
        r14.j = r13;
        if (r11 == null) goto L24;
        int r16 = r11.a.h;
    L27:
        r14.k = r16;
        M(r14);
        goto L28
    L24:
        if (r12 == null) goto L26;
        r16 = r12.f;
        goto L27
    L26:
        r16 = 0;
        goto L27
    L16:
        if (r12 != null) goto L18;
    L20:
        r13 = false;
        goto L21
    L18:
        if (r12.e == false) goto L20;
    L12:
        r15 = false;
    L28:
        N(r7, false);
    }

    public void y(long r4) {
        com.yy.hiyo.login.stat.c r0 = new com.yy.hiyo.login.stat.c();
        this.a = r0;
        r0.c = com.yy.hiyo.login.account.m.w();
        com.yy.hiyo.login.stat.c r1 = this.a;
        if (r1.c <= 0) goto L5;
        r1.b = true;
    L5:
        r1.a = l.K();
        com.yy.hiyo.login.stat.c r2 = this.a;
        r2.s = System.currentTimeMillis();
        com.yy.hiyo.login.stat.c r3 = this.a;
        r3.e = 0;
        b = r3.s;
        int r5 = r3.c;
        c = r5;
        com.yy.base.taskexecutor.u.q(new a(this, r5, r4));
    }

    public void z(int r7) {
        com.yy.hiyo.login.stat.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.f++;
        com.yy.hiyo.login.stat.a r1 = r0.g;
        r1.a = r7;
        r1.i = System.currentTimeMillis();
        this.a.g.f = 0;
        StatisContent r2 = new StatisContent();
        r2.h("act", "hagoperf");
        r2.f("ifield", this.a.c);
        com.yy.hiyo.login.stat.c r3 = this.a;
        r2.g("ifieldtwo", r3.g.i - r3.s);
        r2.f("ifieldthree", l.w());
        r2.f("ifieldfour", r7);
        r2.h("sfield", com.yy.yylite.commonbase.hiido.l.a());
        r2.h("sfieldtwo", "LoginSelect");
        r2.h("perftype", "login");
        i.M(r2);
        return;
    }
}
