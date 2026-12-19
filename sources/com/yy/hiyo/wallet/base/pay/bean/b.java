package com.yy.hiyo.wallet.base.pay.bean;

import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import java.util.Locale;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private boolean a;
    private String b;
    private String c;
    private String d;
    private boolean e;
    private double f;
    private String g;
    private boolean h;
    private int i;
    private int j;
    private int k;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.pay.bean.b$b, reason: collision with other inner class name */
    public static class C2457b {
        private boolean a;
        private String b;
        private String c;
        private String d;
        private boolean e;
        private double f;
        private String g;
        private boolean h;
        private int i;
        private int j;
        private int k;

        private C2457b() {
            this.e = true;
        }

        /* synthetic */ C2457b(a r1) {
            this();
        }

        static /* synthetic */ boolean a(C2457b r0) {
            return r0.a;
        }

        static /* synthetic */ String b(C2457b r0) {
            return r0.b;
        }

        static /* synthetic */ int c(C2457b r0) {
            return r0.k;
        }

        static /* synthetic */ String d(C2457b r0) {
            return r0.c;
        }

        static /* synthetic */ String e(C2457b r0) {
            return r0.d;
        }

        static /* synthetic */ boolean f(C2457b r0) {
            return r0.e;
        }

        static /* synthetic */ double g(C2457b r2) {
            return r2.f;
        }

        static /* synthetic */ String h(C2457b r0) {
            return r0.g;
        }

        static /* synthetic */ boolean i(C2457b r0) {
            return r0.h;
        }

        static /* synthetic */ int j(C2457b r0) {
            return r0.i;
        }

        static /* synthetic */ int k(C2457b r0) {
            return r0.j;
        }

        private double u(String r3) {
            int r0 = r3.indexOf("-");
            if (r0 > 0) goto L5;
            return 0.0d;
        L5:
            return p1.L(r3.substring(0, r0));
        }

        private String v(String r3) {
            int r0 = r3.indexOf("-");
            if (r0 <= 0) goto L8;
            int r1 = r0 + 1;
            if (r3.length() > r1) goto L7;
            return "";
        L7:
            return r3.substring(r1);
        L8:
            return "";
        }

        public b l() {
            return new b(this);
        }

        public C2457b m(boolean r1) {
            this.a = r1;
            return this;
        }

        public C2457b n(boolean r1) {
            this.e = r1;
            return this;
        }

        public C2457b o(int r1) {
            this.i = r1;
            return this;
        }

        public C2457b p(int r1) {
            this.j = r1;
            return this;
        }

        public C2457b q(String r1) {
            this.c = r1;
            return this;
        }

        public C2457b r(String r1) {
            this.d = r1;
            return this;
        }

        public C2457b s(boolean r1) {
            this.h = r1;
            return this;
        }

        public C2457b t(String r4) {
            String r5 = com.yy.base.utils.json.a.f(r4).optString(com.yy.appbase.account.b.v().toUpperCase(Locale.US), "");     // Catch: JSONException -> L5
            this.f = u(r5);     // Catch: JSONException -> L5
            this.g = v(r5);     // Catch: JSONException -> L5
        L7:
            return this;
        L5:
            e = move-exception;
            m.d("ProductItemExpand", "e: " + e, new Object[0]);
            this.f = 0.0d;
            this.g = "";
            goto L7
        }

        public C2457b w(int r1) {
            this.k = r1;
            return this;
        }

        public C2457b x(String r1) {
            this.b = r1;
            return this;
        }
    }

    public b(C2457b r3) {
        this.e = true;
        this.a = C2457b.a(r3);
        this.b = C2457b.b(r3);
        this.c = C2457b.d(r3);
        this.d = C2457b.e(r3);
        this.e = C2457b.f(r3);
        this.f = C2457b.g(r3);
        this.g = C2457b.h(r3);
        this.h = C2457b.i(r3);
        this.i = C2457b.j(r3);
        this.j = C2457b.k(r3);
        this.k = C2457b.c(r3);
    }

    public static C2457b j() {
        return new C2457b(null);
    }

    public int a() {
        return this.j;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public boolean d() {
        return this.h;
    }

    public int e() {
        return this.k;
    }

    public double f() {
        return this.f;
    }

    public String g() {
        int r0 = this.g.indexOf("*");     // Catch: Exception -> L8
        if (r0 <= 0) goto L11;
        if (this.g.length() <= (r0 + 1)) goto L11;
        return this.g.split("\\*")[this.i];
    L11:
        return this.g;
    L8:
        e = move-exception;
        m.d("getSrcCurrencySymbol", "e: " + e, new Object[0]);
        goto L11
    }

    public boolean h() {
        return this.a;
    }

    public boolean i() {
        return this.e;
    }
}
