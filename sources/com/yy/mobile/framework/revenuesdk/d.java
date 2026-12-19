package com.yy.mobile.framework.revenuesdk;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    private long a;
    private int b;
    private int c;
    private com.yy.mobile.framework.revenuesdk.baseapi.data.c d;
    private String e;
    private String f;
    private Context g;
    private String h;
    private String i;
    private String j;
    private String k;
    private boolean l;
    private com.yy.mobile.framework.revenuesdk.baseapi.reporter.c m;

    @Nullable
    private com.yy.mobile.framework.revenuesdk.baseapi.config.a n;
    private Executor o;
    private com.yy.mobile.framework.revenuesdk.payapi.g p;
    private boolean q;
    private boolean r;
    private boolean s;

    static /* synthetic */ class a {
    }

    public static final class b {
        private long a;
        private int b;
        private int c;
        private com.yy.mobile.framework.revenuesdk.baseapi.data.c d;
        private String e;
        private String f;
        private Context g;
        private String h;
        private String i;
        private String j;
        private String k;
        private boolean l;
        private com.yy.mobile.framework.revenuesdk.baseapi.reporter.c m;
        private Executor n;
        private com.yy.mobile.framework.revenuesdk.payapi.g o;
        private com.yy.mobile.framework.revenuesdk.baseapi.config.a p;
        private boolean q;
        private boolean r;
        private boolean s;

        private b() {
            this.e = Locale.getDefault().getCountry();
            this.f = Locale.getDefault().getLanguage();
            this.h = "";
            this.i = "";
            this.j = "";
            this.k = "";
            this.l = false;
            this.q = false;
            this.r = false;
            this.s = false;
        }

        public static b a() {
            return new b();
        }

        public d b() {
            if (this.o == null) goto L19;
            if (this.g == null) goto L17;
            if (this.d == null) goto L15;
            if (TextUtils.isEmpty(this.f) == true) goto L13;
            d r0 = new d(null);
            d.b(r0, this.c);
            d.l(r0, this.d);
            d.m(r0, this.b);
            d.n(r0, this.e);
            d.o(r0, this.f);
            d.p(r0, this.a);
            d.q(r0, this.g);
            d.r(r0, this.h);
            d.s(r0, this.i);
            d.a(r0, this.j);
            d.c(r0, this.k);
            d.d(r0, this.l);
            d.e(r0, this.m);
            d.f(r0, this.n);
            d.g(r0, this.o);
            d.h(r0, this.p);
            d.i(r0, this.q);
            d.j(r0, this.r);
            d.k(r0, this.s);
            return r0;
        L13:
            throw new NullPointerException("language cannot be null or empty");
        L15:
            throw new NullPointerException("dataSender cannot be null!");
        L17:
            throw new NullPointerException("context cannot be null!");
        L19:
            throw new NullPointerException("riskProvider cannot be null!");
        }

        public b c(@NonNull String r1) {
            this.i = r1;
            return this;
        }

        public b d(@NonNull Context r1) {
            this.g = r1;
            return this;
        }

        public b e(@NonNull String r1) {
            this.e = r1;
            return this;
        }

        public b f(int r1) {
            this.c = r1;
            return this;
        }

        public b g(@NonNull com.yy.mobile.framework.revenuesdk.baseapi.data.c r1) {
            this.d = r1;
            return this;
        }

        public b h(boolean r1) {
            this.r = r1;
            return this;
        }

        public b i(boolean r1) {
            this.q = r1;
            return this;
        }

        public b j(@Nullable com.yy.mobile.framework.revenuesdk.baseapi.config.a r1) {
            this.p = r1;
            return this;
        }

        public b k(@NonNull String r1) {
            this.h = r1;
            return this;
        }

        public b l(boolean r1) {
            this.s = r1;
            return this;
        }

        public b m(@NonNull String r1) {
            this.f = r1;
            return this;
        }

        public b n(@NonNull Executor r1) {
            this.n = r1;
            return this;
        }

        public b o(@NonNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.c r1) {
            this.m = r1;
            return this;
        }

        public b p(@NonNull com.yy.mobile.framework.revenuesdk.payapi.g r1) {
            this.o = r1;
            return this;
        }

        public b q(long r1) {
            this.a = r1;
            return this;
        }

        public b r(int r1) {
            this.b = r1;
            return this;
        }
    }

    private d() {
    }

    /* synthetic */ d(a r1) {
        this();
    }

    static /* synthetic */ String a(d r0, String r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ int b(d r0, int r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ String c(d r0, String r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ boolean d(d r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.reporter.c e(d r0, com.yy.mobile.framework.revenuesdk.baseapi.reporter.c r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ Executor f(d r0, Executor r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.g g(d r0, com.yy.mobile.framework.revenuesdk.payapi.g r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.config.a h(d r0, com.yy.mobile.framework.revenuesdk.baseapi.config.a r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ boolean i(d r0, boolean r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ boolean j(d r0, boolean r1) {
        r0.r = r1;
        return r1;
    }

    static /* synthetic */ boolean k(d r0, boolean r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.data.c l(d r0, com.yy.mobile.framework.revenuesdk.baseapi.data.c r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ int m(d r0, int r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ String n(d r0, String r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ String o(d r0, String r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ long p(d r0, long r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ Context q(d r0, Context r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ String r(d r0, String r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ String s(d r0, String r1) {
        r0.i = r1;
        return r1;
    }

    public boolean A() {
        return this.l;
    }

    @NonNull
    public String B() {
        return this.f;
    }

    public Executor C() {
        return this.o;
    }

    public com.yy.mobile.framework.revenuesdk.baseapi.reporter.c D() {
        return this.m;
    }

    public com.yy.mobile.framework.revenuesdk.payapi.g E() {
        return this.p;
    }

    public String F() {
        return this.j;
    }

    public int G() {
        return this.b;
    }

    public boolean H() {
        return this.r;
    }

    public boolean I() {
        return this.q;
    }

    public boolean J() {
        return this.s;
    }

    public String t() {
        return this.i;
    }

    public Context u() {
        return this.g;
    }

    public String v() {
        return this.e;
    }

    public int w() {
        return this.c;
    }

    public com.yy.mobile.framework.revenuesdk.baseapi.data.c x() {
        return this.d;
    }

    public String y() {
        return this.k;
    }

    @Nullable
    public com.yy.mobile.framework.revenuesdk.baseapi.config.a z() {
        return this.n;
    }
}
