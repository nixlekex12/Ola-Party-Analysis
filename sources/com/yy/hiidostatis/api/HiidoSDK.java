package com.yy.hiidostatis.api;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class HiidoSDK {
    public static boolean f = false;
    private static volatile String g = "hlog.hiido.com";
    private static volatile String h = "";
    private static HiidoSDK i;
    private Context a;
    private volatile AppState b;
    private b c;
    private a d;
    private boolean e;

    public static final enum PageActionReportOption extends Enum<PageActionReportOption> {
        private static final /* synthetic */ PageActionReportOption[] $VALUES = null;
        public static final PageActionReportOption DO_NOT_REPORT_ON_FUTURE_RESUME = null;
        public static final PageActionReportOption REPORT_ON_FUTURE_RESUME = null;

        static {
            PageActionReportOption r0 = new PageActionReportOption("REPORT_ON_FUTURE_RESUME", 0);
            REPORT_ON_FUTURE_RESUME = r0;
            PageActionReportOption r1 = new PageActionReportOption("DO_NOT_REPORT_ON_FUTURE_RESUME", 1);
            DO_NOT_REPORT_ON_FUTURE_RESUME = r1;
            $VALUES = new PageActionReportOption[]{r0, r1};
        }

        private PageActionReportOption(String r1, int r2) {
            super(r1, r2);
        }

        public static PageActionReportOption valueOf(String r1) {
            return (PageActionReportOption) Enum.valueOf(PageActionReportOption.class, r1);
        }

        public static PageActionReportOption[] values() {
            return (PageActionReportOption[]) $VALUES.clone();
        }
    }

    public static class a {
        public int a;

        @Deprecated
        public int b;

        @Deprecated
        public long c;

        @Deprecated
        public volatile String d;
        public boolean e;
        public boolean f;

        @Deprecated
        public boolean g;

        @Deprecated
        public boolean h;
        private boolean i;

        @Deprecated
        public int j;
        private Set<String> k;

        @Deprecated
        public boolean l;
        private int m;
        public int n;
        private boolean o;

        @Deprecated
        private int p;
        float q;
        float r;
        float s;
        private boolean t;
        private int u;
        private boolean v;
        private final com.yy.hiidostatis.api.sample.c w;

        public a() {
            this.a = 10;
            this.b = 600000;
            this.c = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
            this.e = true;
            this.f = true;
            this.g = true;
            this.j = 100;
            this.l = true;
            this.m = 1800;
            this.n = 60;
            this.o = true;
            this.p = 5;
            this.q = 0.5f;
            this.r = 0.6f;
            this.s = 15.0f;
            this.u = 30;
            this.v = true;
            this.w = new com.yy.hiidostatis.api.sample.c();
        }

        public int a() {
            return this.m;
        }

        public Set<String> b() {
            return this.k;
        }

        public int c() {
            return this.u;
        }

        public com.yy.hiidostatis.api.sample.c d() {
            return this.w;
        }

        public boolean e() {
            return this.i;
        }

        public boolean f() {
            return this.v;
        }

        public a g(boolean r1) {
            com.yy.hiidostatis.inner.util.log.a.w(r1);
            com.yy.hiidostatis.message.log.a.t(r1);
            return this;
        }

        public a h(@NonNull com.yy.hiidostatis.api.dns.a r1) {
            com.yy.hiidostatis.defs.controller.f.b(r1);
            return this;
        }

        public a i(boolean r1) {
            this.f = r1;
            return this;
        }

        public a j(boolean r1) {
            this.t = r1;
            return this;
        }

        public a k(boolean r1) {
            this.v = r1;
            return this;
        }

        public a l(com.yy.mobile.perf.taskexecutor.c r1) {
            com.yy.hiidostatis.api.a.b(r1);
            return this;
        }
    }

    static {
        i = new HiidoSDK();
    }

    public HiidoSDK() {
        this.b = AppState.UNKNOWN;
        this.c = new e();
        this.d = new a();
        this.e = false;
    }

    public static void C(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        g = r1;
    L6:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        h = r2;
        return;
    }

    public static String j() {
        return h;
    }

    public static String l() {
        return g;
    }

    public static HiidoSDK o() {
        return i;
    }

    public void A(String r2, StatisContent r3) {
        this.c.i(r2, r3);
    }

    public void B(String... r2) {
        com.yy.hiidostatis.config.a.f(this.a, r2);
    }

    public HiidoSDK D(g r1) {
        com.yy.hiidostatis.inner.util.log.c.v(r1);
        return this;
    }

    public void E(a r1) {
        this.d = r1;
    }

    public void a(com.yy.hiidostatis.defs.listener.d r2) {
        this.c.p(r2);
    }

    public synchronized void b(Context r3, h r4, f r5) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.e == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (com.yy.hiidostatis.message.utils.b.a(o().n().d) == true) goto L10;
        boolean r0 = true;
    L11:
        f = r0;     // Catch: Throwable -> L18
        if ((r3 instanceof Application) == false) goto L14;
        Context r1 = r3;
    L15:
        this.a = r1;     // Catch: Throwable -> L18
        com.yy.hiidostatis.config.a.c(r1);     // Catch: Throwable -> L18
        com.yy.hiidostatis.message.utils.a.h(r3);     // Catch: Throwable -> L18
        c r2 = new c();     // Catch: Throwable -> L18
        this.c = r2;     // Catch: Throwable -> L18
        r2.k(r3, r4, r5);     // Catch: Throwable -> L18
        this.e = true;     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L14:
        r1 = r3.getApplicationContext();     // Catch: Throwable -> L18
        goto L15
    L10:
        r0 = false;
        goto L11
    }

    public void c(String r7, String r8, long r9, Map<String, Long> r11) {
        this.c.g(r7, r8, r9, r11);
    }

    public void d(String r2) {
        this.c.b(r2);
    }

    public com.yy.hiidostatis.defs.d e() {
        com.yy.hiidostatis.defs.d r0 = new com.yy.hiidostatis.defs.d();
        r0.o(n().h);
        r0.k(n().d);
        r0.r(n().j);
        return r0;
    }

    public boolean f(String r2, String r3) {
        return this.c.c(r2, r3);
    }

    public boolean g(String r2) {
        return h(r2, null);
    }

    public boolean h(String r2, Set<String> r3) {
        return this.c.d(r2, r3);
    }

    public String i() {
        return this.c.r();
    }

    @Deprecated
    public String k(Context r1) {
        return com.yy.hiidostatis.inner.util.hdid.f.d(r1);
    }

    public f m() {
        return this.c.q();
    }

    public a n() {
        return this.d;
    }

    public void p(Activity r2, PageActionReportOption r3) {
        this.c.h(r2, r3);
    }

    public void q(long r2, Activity r4) {
        this.c.s(r2, r4);
    }

    public void r(long r2, String r4) {
        this.c.n(r2, r4);
    }

    public boolean s(String r7, String r8, List<com.yy.hiidostatis.message.module.sessionreport.e> r9, Map<String, String> r10, Map<String, String> r11) {
        return this.c.f(r7, r8, r9, r10, r11);
    }

    public void t(String r2) {
        this.c.l(r2);
    }

    public void u(int r7, String r8, String r9, long r10) {
        this.c.e(r7, r8, r9, r10);
    }

    public void v(long r2) {
        this.c.j(r2);
    }

    public void w(String r2) {
        this.c.m(r2);
    }

    public void x(int r8, String r9, long r10, String r12) {
        this.c.a(r8, r9, r10, r12, null);
    }

    public void y(int r8, String r9, long r10, String r12, Map<String, String> r13) {
        this.c.a(r8, r9, r10, r12, r13);
    }

    public void z(String r2, StatisContent r3) {
        this.c.o(r2, r3);
    }
}
