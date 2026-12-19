package com.yy.hiyo.loginrequest;

import android.os.SystemClock;
import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.r1;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.z0;
import com.yy.hiyo.login.account.n;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class d {
    protected j a;

    class a implements Runnable {
        final /* synthetic */ i a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ boolean f;
        final /* synthetic */ boolean g;
        final /* synthetic */ d h;

        a(d r1, i r2, long r3, String r5, String r6, boolean r7, boolean r8) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.f = r7;
            this.g = r8;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("BaseLoginRequestManager", "refresh account token", new Object[0]);
            h r0 = new h();
            r0.c = UriProvider.w;
            r0.a(this.a);
            r0.e = this.b;
            r0.f = this.c;
            r0.g = this.d;
            r0.h = this.f;
            r0.i = this.g;
            d.f(this.h, r0);
        }
    }

    class b implements com.hiyo.grace.h<String> {
        final /* synthetic */ h a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ f d;
        final /* synthetic */ d e;

        b(d r1, h r2, long r3, String r5, f r6) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
        }

        public static /* synthetic */ void c(b r0, h r1, r1 r2, long r3, String r5, f r6) {
            r0.f(r1, r2, r3, r5, r6);
        }

        public static /* synthetic */ void d(Throwable r0, h r1, com.hiyo.grace.g r2, String r3) {
            e(r0, r1, r2, r3);
        }

        private static /* synthetic */ void e(Throwable r9, h r10, com.hiyo.grace.g r11, String r12) {
            com.yy.base.logger.m.c("LoginRequestManager", "refresh token error =", r9, new Object[0]);
            i r13 = r10.d;
            if (r13 == null) goto L9;
            StringBuilder r0 = new StringBuilder();
            String r1 = "";
            r0.append("");
            r0.append(r9);
            r13.b("111", "", r0.toString());
            int r4 = r11.getFinalRequestInfo().a();
            if (r9 == null) goto L7;
            r1 = r9.toString();
        L7:
            com.yy.appbase.constant.a.b(3, false, r4, r1, -1, r12, String.valueOf(com.yy.base.utils.network.g.s(r9)));
            return;
        }

        private /* synthetic */ void f(h r9, r1 r10, long r11, String r13, f r14) {
            String r12 = this.e.o(r9.h, (String) r10.c(), r9.g, false, r11, r9.d);
            boolean r15 = "0000".equals(r12);
            int r2 = r9.b;
            if (r15 == false) goto L5;
            String r16 = "";
        L6:
            com.yy.appbase.constant.a.b(3, r15, r2, r16, -1, r13, String.valueOf(r12));
            if (r15 == true) goto L11;
            if (r14 == null) goto L12;
            com.yy.base.logger.m.d("BaseLoginRequestManager", "refresh params uuid:%s, time:%s, clientJson:%s, sessionkey:%s", new Object[]{String.valueOf(r14.c), String.valueOf(r14.d), r14.f, r14.e});
            return;
        L12:
            return;
        L11:
            return;
        L5:
            r16 = "parse data error:" + r12;
            goto L6
        }

        @Override // com.hiyo.grace.h
        public void onFailure(final com.hiyo.grace.g<String> r4, final Throwable r5) {
            final h r0 = this.a;
            final String r1 = this.c;
            u.q(new com.yy.hiyo.loginrequest.e(r5, r0, r4, r1));
        }

        @Override // com.hiyo.grace.h
        public void onResponse(com.hiyo.grace.g<String> r11, final r1<String> r12) {
            if (com.yy.base.g.f == false) goto L5;
            com.yy.base.logger.m.l("BaseLoginRequestManager", "refreshAccountToken response =" + r12, new Object[0]);
        L5:
            com.yy.base.logger.m.l("BaseLoginRequestManager", "refreshAccountToken onResponse url: %s ", new Object[]{this.a.c});
            final h r4 = this.a;
            final long r6 = this.b;
            final String r8 = this.c;
            final f r9 = this.d;
            u.q(new com.yy.hiyo.loginrequest.f(this, r4, r12, r6, r8, r9));
        }
    }

    class c implements com.hiyo.grace.h<String> {
        final /* synthetic */ String a;
        final /* synthetic */ g b;
        final /* synthetic */ String c;
        final /* synthetic */ d d;

        c(d r1, String r2, g r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public static /* synthetic */ void c(c r0, g r1, Throwable r2, com.hiyo.grace.g r3) {
            r0.e(r1, r2, r3);
        }

        public static /* synthetic */ void d(c r0, r1 r1, String r2, g r3, com.hiyo.grace.g r4, String r5) {
            r0.f(r1, r2, r3, r4, r5);
        }

        private /* synthetic */ void e(g r9, Throwable r10, com.hiyo.grace.g r11) {
            if (r9.d == null) goto L6;
            com.yy.base.logger.m.c("LoginRequestManager ", "login thirdparty error =", r10, new Object[0]);
            r9.d.b("111", "", "" + r10);
            com.yy.appbase.constant.a.b(1, false, r11.getFinalRequestInfo().a(), r9.k, (int) (SystemClock.elapsedRealtime() - r9.l), this.d.l(r9.e), String.valueOf(com.yy.base.utils.network.g.s(r10)));
            return;
        }

        private /* synthetic */ void f(r1 r10, String r11, g r12, com.hiyo.grace.g r13, String r14) {
            String r0 = (String) r10.c();
            String r15 = this.d.m(r0, r11, r12.d);
            boolean r3 = "0000".equals(r15);
            int r6 = (int) (SystemClock.elapsedRealtime() - r12.l);
            if (r3 == false) goto L5;
            String r16 = "";
        L6:
            if (r3 == false) goto L8;
        L10:
            String r5 = r16;
        L11:
            com.yy.appbase.constant.a.b(1, r3, r13.getFinalRequestInfo().a(), r5, r6, r14, String.valueOf(r15));
            return;
        L8:
            if (p1.G(r0) == false) goto L10;
            r5 = r16 + r10;
            goto L11
        L5:
            r16 = "has response but parse error!";
            goto L6
        }

        @Override // com.hiyo.grace.h
        public void onFailure(final com.hiyo.grace.g<String> r3, final Throwable r4) {
            final g r0 = this.b;
            u.q(new com.yy.hiyo.loginrequest.g(this, r0, r4, r3));
        }

        @Override // com.hiyo.grace.h
        public void onResponse(final com.hiyo.grace.g<String> r11, final r1<String> r12) {
            if (com.yy.base.g.f == false) goto L5;
            com.yy.base.logger.m.l("LoginRequestManager", "login thirdpartyresponse =" + r12, new Object[0]);
        L5:
            final String r6 = this.a;
            final g r7 = this.b;
            final String r9 = this.c;
            u.q(new com.yy.hiyo.loginrequest.h(this, r12, r6, r7, r11, r9));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.loginrequest.d$d, reason: collision with other inner class name */
    public static class C2073d {
        public volatile int a;
        public volatile int b;
        public volatile String c;

        public C2073d() {
        }
    }

    protected static class e extends C2073d {
        public i d;

        class a implements i {
            final /* synthetic */ i a;
            final /* synthetic */ e b;

            /* JADX INFO: renamed from: com.yy.hiyo.loginrequest.d$e$a$a, reason: collision with other inner class name */
            class RunnableC2074a implements Runnable {
                final /* synthetic */ n a;
                final /* synthetic */ a b;

                RunnableC2074a(a r1, n r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a r0 = this.b;
                    r0.a.a(r0.b.b(this.a));
                }
            }

            class b implements Runnable {
                final /* synthetic */ String a;
                final /* synthetic */ String b;
                final /* synthetic */ String c;
                final /* synthetic */ a d;

                b(a r1, String r2, String r3, String r4) {
                    this.d = r1;
                    this.a = r2;
                    this.b = r3;
                    this.c = r4;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.d.a.b(this.a, this.b, this.c);
                }
            }

            a(e r1, i r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.loginrequest.i
            public void a(n r2) {
                u.W(new RunnableC2074a(this, r2));
            }

            @Override // com.yy.hiyo.loginrequest.i
            public void b(String r2, String r3, String r4) {
                u.W(new b(this, r2, r3, r4));
            }
        }

        protected e() {
        }

        public void a(i r2) {
            if (r2 != null) goto L4;
            this.d = null;
            return;
        L4:
            this.d = new a(this, r2);
        }

        protected n b(n r1) {
            return r1;
        }
    }

    public static class f {
        public String a;
        public String b;
        public long c;
        public long d;
        public String e;
        public String f;

        public f() {
        }
    }

    private static class g extends e {
        public int e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public long l;

        g() {
            this.k = "";
            this.a = 2;
        }
    }

    protected static class h extends e {
        public long e;
        public String f;
        public String g;
        public boolean h;
        public boolean i;

        h() {
            this.h = true;
            this.a = 1;
        }
    }

    public d() {
        this.a = k.a();
    }

    public static /* synthetic */ void c(i r0, String r1, String r2, String r3) {
        p(r0, r1, r2, r3);
    }

    public static /* synthetic */ void d(i r0, n r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void e(i r0, String r1, String r2, String r3) {
        q(r0, r1, r2, r3);
    }

    static /* synthetic */ void f(d r0, h r1) {
        r0.u(r1);
    }

    private static /* synthetic */ void p(i r0, String r1, String r2, String r3) {
        r0.b(r1, r2, r3);
    }

    private static /* synthetic */ void q(i r0, String r1, String r2, String r3) {
        r0.b(r1, r2, r3);
    }

    private static /* synthetic */ void r(i r0, n r1) {
        r0.a(r1);
    }

    private void u(h r10) {
        String r5 = r10.c;
        long r3 = r10.e;
        if (p1.G(r10.f) == false) goto L5;
        f r6 = j(r3, r10.f, r10.g);
    L6:
        Map<String, String> r0 = h(r10.f, r6, r3);
        r0.put("manual", "" + r10.i);
        Request.a<String> r1 = com.yy.base.okhttp.g.P(r5, r0, null);
        g(r1, r10.a);
        com.yy.base.okhttp.g.r().S(r1.build()).enqueue(new b(this, r10, r3, r5, r6));
        return;
    L5:
        r6 = null;
        goto L6
    }

    public static void w(String r12, String r13, String r14, int r15, String r16, String r17) {
        String r8 = r14.replaceFirst("i-", "i-proxy-");     // Catch: Exception -> L8
        com.yy.base.logger.m.l("BaseLoginRequestManager", "updateUrl from %s, to %s", new Object[]{r14, r8});     // Catch: Exception -> L6
    L12:
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Test) goto L17;
        if ("i-test-sg.ihago.net".equals(r14) == false) goto L17;
        r8 = r14;
    L17:
        if (com.yy.base.g.f == true) goto L19;
    L31:
        String r0 = r12;
        String r9 = r14;
        boolean r10 = false;
        String r1 = r13;
    L32:
        if (r10 == false) goto L34;
    L41:
        String r11 = r9;
        String r18 = r1;
        String r2 = r0;
    L43:
        if (com.yy.base.g.f == false) goto L55;
        com.yy.base.logger.m.d("BaseLoginRequestManager", "registerHostBackUp = " + r8, new Object[0]);
    L55:
        String r19 = r17.replaceFirst("-turnover", "-proxy-turnover");     // Catch: Exception -> L50
        com.yy.base.logger.m.l("BaseLoginRequestManager", "updateUrl from %s, to %s", new Object[]{r17, r19});     // Catch: Exception -> L48
    L53:
        UriProvider.a2(r2, r18, r11, r8, r15, r16, r17, r19);
        return;
    L48:
        e = e;
    L52:
        com.yy.base.logger.m.e("BaseLoginRequestManager", e);
    L50:
        e = e;
        r19 = r17;
        goto L52
    L34:
        if (com.yy.base.g.f == false) goto L41;
        r11 = d1.p("setserverhost", null);
        if (p1.G(r11) == false) goto L41;
        if (p1.k(r1, r9) == false) goto L40;
        r1 = r11;
    L40:
        com.yy.base.logger.m.l("BaseLoginRequestManager", "updateUrl testProxy false, registerHost %s", new Object[]{r11});
        r18 = r1;
        r2 = r11;
        goto L43
    L19:
        if (com.yy.appbase.envsetting.a.j().h() == EnvSettingType.Dev) goto L31;
        if (p1.E(r13) == true) goto L25;
        if (p1.k(r13, r14) == false) goto L31;
    L25:
        if (d1.l("testserverproxy", 0) != 1) goto L31;
        if (p1.k(r13, r14) == false) goto L29;
        String r3 = r8;
    L30:
        com.yy.base.logger.m.l("BaseLoginRequestManager", "updateUrl testProxy true, registerHost %s", new Object[]{r8});
        r1 = r3;
        r0 = r8;
        r9 = r0;
        r10 = true;
        goto L32
    L29:
        r3 = r13;
    L6:
        e = e;
    L10:
        com.yy.base.logger.m.e("BaseLoginRequestManager", e);
    L8:
        e = e;
        r8 = r14;
        goto L10
    }

    protected void g(Request.a<?> r2, int r3) {
        if (r3 == (-1)) goto L5;
        r2.retryStrategy(new com.yy.base.okhttp.i(r3));
    L5:
        r2.group(BizScenc.NORMAL_LOGIN);
    }

    protected Map<String, String> h(String r3, f r4, long r5) {
        HashMap r0 = new HashMap(6);
        if (p1.E(r3) == true) goto L10;
        if (r4 == null) goto L10;
        r0.put("s_t", r4.b);
        r0.put("c_auth", r4.a);
        r0.put("appId", "ikxd");
        if (com.yy.base.env.a.c() == true) goto L9;
        r0.put("app", "olaparty");
    L9:
        r0.put("uid", String.valueOf(r5));
    L10:
        return r0;
    }

    protected native Map<String, String> i(int r1, String r2, String r3, String r4, String r5, String r6, String r7);

    protected native f j(long r1, String r3, String r4);

    protected String k() {
        return com.yy.yylite.commonbase.hiido.l.a();
    }

    protected String l(int r1) {
        return UriProvider.x;
    }

    protected String m(String r2, String r3, i r4) {
        return n(r2, r3, false, r4);
    }

    protected String n(String r9, String r10, boolean r11, i r12) {
        return o(true, r9, r10, r11, -1, r12);
    }

    protected native String o(boolean r1, String r2, String r3, boolean r4, long r5, i r7);

    public void s(int r9, String r10, String r11, String r12, String r13, i r14) {
        t(r9, r10, r11, null, r12, r13, r14);
    }

    public void t(int r17, String r18, String r19, String r20, String r21, String r22, i r23) {
        com.yy.appbase.constant.a.c(10, false);
        g r10 = new g();
        r10.e = r17;
        r10.f = r18;
        r10.g = r19;
        r10.h = r20;
        r10.i = r21;
        r10.j = r22;
        r10.k = "";
        r10.l = SystemClock.elapsedRealtime();
        r10.a(r23);
        com.yy.base.logger.m.o();
        String r11 = l(r10.e);
        com.yy.base.logger.m.l("BaseLoginRequestManager", "loginWithThirdPartyInner platformId %d, url %s", new Object[]{Integer.valueOf(r10.e), r11});
        String r15 = z0.g(r10.i);
        Map<String, String> r0 = i(r10.e, r10.f, r10.g, r10.h, r10.i, r10.j, r15);
        if (com.yy.base.utils.g.e() == false) goto L5;
        com.yy.base.logger.m.l("BaseLoginRequestManager", "loginWithThirdPartyInner url %s, params %s", new Object[]{r11, new JSONObject(r0)});
    L5:
        Request.a<String> r1 = com.yy.base.okhttp.g.P(r11, r0, null);
        g(r1, r10.a);
        com.yy.base.okhttp.g.r().S(r1.build()).enqueue(new c(this, r15, r10, r11));
    }

    public void v(boolean r11, long r12, String r14, String r15, boolean r16, i r17) {
        u.q(new a(this, r17, r12, r14, r15, r11, r16));
    }
}
