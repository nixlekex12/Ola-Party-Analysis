package com.yy.yylite.hiido;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yy.hiidostatis.api.f;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private Context a;
    private String b;
    private String c;
    private String d;
    private String e;
    private f f;
    private com.yy.hiidostatis.defs.listener.a g;
    private String h;
    private boolean i;
    private boolean j;
    private boolean k;
    private long l;
    private String m;
    private boolean n;
    private String o;
    private String p;

    public static class a {
        private final Context a;
        private String b;
        private String c;
        private String d;
        private String e;
        private f f;
        private com.yy.hiidostatis.defs.listener.a g;
        private String h;
        private boolean i;
        private boolean j;
        private boolean k;
        private long l;
        private String m;
        private boolean n;
        private String o;
        private String p;

        public a(@NonNull Context r2) {
            this.n = true;
            this.o = "";
            this.p = "";
            this.a = r2.getApplicationContext();
        }

        public a a(com.yy.hiidostatis.defs.listener.a r1) {
            this.g = r1;
            return this;
        }

        public a b(String r1) {
            this.c = r1;
            return this;
        }

        public a c(String r1) {
            this.b = r1;
            return this;
        }

        public a d(String r1) {
            this.p = r1;
            return this;
        }

        public b e() {
            b r0 = new b(null);
            b.e(r0, this.a);
            b.c(r0, this.b);
            b.b(r0, this.c);
            b.f(r0, this.d);
            b.p(r0, this.e);
            b.m(r0, this.f);
            b.a(r0, this.g);
            b.n(r0, this.h);
            b.g(r0, this.i);
            b.i(r0, this.j);
            b.o(r0, this.l);
            b.h(r0, this.k);
            b.j(r0, this.m);
            b.l(r0, this.n);
            b.k(r0, this.o);
            b.d(r0, this.p);
            return r0;
        }

        public a f(boolean r1) {
            this.i = r1;
            return this;
        }

        public a g(boolean r1) {
            this.k = r1;
            return this;
        }

        public a h(boolean r1) {
            this.j = r1;
            return this;
        }

        public a i(String r1) {
            this.o = r1;
            return this;
        }

        public a j(boolean r1) {
            this.n = r1;
            return this;
        }

        public a k(f r1) {
            this.f = r1;
            return this;
        }

        public a l(String r1) {
            this.h = r1;
            return this;
        }

        public a m(long r1) {
            this.l = r1;
            return this;
        }
    }

    private b() {
        this.i = true;
        this.j = true;
        this.o = "";
        this.p = "";
    }

    /* synthetic */ b(c r1) {
        this();
    }

    static /* bridge */ /* synthetic */ void a(b r0, com.yy.hiidostatis.defs.listener.a r1) {
        r0.g = r1;
    }

    static /* bridge */ /* synthetic */ void b(b r0, String r1) {
        r0.c = r1;
    }

    static /* bridge */ /* synthetic */ void c(b r0, String r1) {
        r0.b = r1;
    }

    static /* bridge */ /* synthetic */ void d(b r0, String r1) {
        r0.p = r1;
    }

    static /* bridge */ /* synthetic */ void e(b r0, Context r1) {
        r0.a = r1;
    }

    static /* bridge */ /* synthetic */ void f(b r0, String r1) {
        r0.d = r1;
    }

    static /* bridge */ /* synthetic */ void g(b r0, boolean r1) {
        r0.i = r1;
    }

    static /* bridge */ /* synthetic */ void h(b r0, boolean r1) {
        r0.k = r1;
    }

    static /* bridge */ /* synthetic */ void i(b r0, boolean r1) {
        r0.j = r1;
    }

    static /* bridge */ /* synthetic */ void j(b r0, String r1) {
        r0.m = r1;
    }

    static /* bridge */ /* synthetic */ void k(b r0, String r1) {
        r0.o = r1;
    }

    static /* bridge */ /* synthetic */ void l(b r0, boolean r1) {
        r0.n = r1;
    }

    static /* bridge */ /* synthetic */ void m(b r0, f r1) {
        r0.f = r1;
    }

    static /* bridge */ /* synthetic */ void n(b r0, String r1) {
        r0.h = r1;
    }

    static /* bridge */ /* synthetic */ void o(b r0, long r1) {
        r0.l = r1;
    }

    static /* bridge */ /* synthetic */ void p(b r0, String r1) {
        r0.e = r1;
    }

    public static a u(@NonNull Context r1) {
        return new a(r1);
    }

    public long A() {
        return this.l;
    }

    public boolean B() {
        return this.i;
    }

    public boolean C() {
        return this.k;
    }

    public boolean D() {
        return this.j;
    }

    public boolean E() {
        return this.n;
    }

    public void F(String r1) {
        this.m = r1;
    }

    public void G(long r1) {
        this.l = r1;
    }

    public com.yy.hiidostatis.defs.listener.a q() {
        return this.g;
    }

    public String r() {
        return this.c;
    }

    public String s() {
        return this.b;
    }

    public String t() {
        return this.p;
    }

    public String toString() {
        return "HiidoInitParam{context=" + this.a + ", appkey='" + this.b + "', appId='" + this.c + "', fromChannel='" + this.d + "', version='" + this.e + "', statisListener=" + this.f + ", actAdditionListener=" + this.g + ", testServer='" + this.h + "', isOpenCrashMonitor=" + this.i + ", isOpenSensorMonitor=" + this.j + ", uid=" + this.l + ", pushToken=" + this.m + ", requestTrustAllCerts=" + this.n + ", reportHost=" + this.o + ", backupReportHost=" + this.p + "}";
    }

    public Context v() {
        return this.a;
    }

    public String w() {
        return this.m;
    }

    public String x() {
        return this.o;
    }

    public f y() {
        return this.f;
    }

    public String z() {
        return this.h;
    }
}
