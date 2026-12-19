package com.yy.hiyo.wallet.base.revenue.consume;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final long e;
    private final int f;
    private final String g;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.revenue.consume.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2461a {
    }

    public static final class b {
        private String a;
        private String b;
        private String c;
        private String d;
        private String e;
        private long f;
        private int g;

        private b() {
            this.e = "";
        }

        /* synthetic */ b(C2461a r1) {
            this();
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ String b(b r0) {
            return r0.c;
        }

        static /* synthetic */ String c(b r0) {
            return r0.d;
        }

        static /* synthetic */ String d(b r0) {
            return r0.e;
        }

        static /* synthetic */ long e(b r2) {
            return r2.f;
        }

        static /* synthetic */ int f(b r0) {
            return r0.g;
        }

        static /* synthetic */ String g(b r0) {
            return r0.b;
        }

        public a h() {
            return new a(this, null);
        }

        public b i(String r1) {
            this.c = r1;
            return this;
        }

        public b j(String r1) {
            this.d = r1;
            return this;
        }

        public b k(String r1) {
            this.e = r1;
            return this;
        }

        public b l(int r1) {
            this.g = r1;
            return this;
        }

        public b m(String r1) {
            this.a = r1;
            return this;
        }

        public b n(String r1) {
            this.b = r1;
            return this;
        }
    }

    private a(b r3) {
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.c(r3);
        this.d = b.d(r3);
        this.e = b.e(r3);
        this.f = b.f(r3);
        this.g = b.g(r3);
    }

    /* synthetic */ a(b r1, C2461a r2) {
        this(r1);
    }

    public static b h() {
        return new b(null);
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public long c() {
        return this.e;
    }

    public String d() {
        return this.d;
    }

    public int e() {
        return this.f;
    }

    public String f() {
        return this.a;
    }

    public String g() {
        return this.g;
    }

    public Map<String, Object> i() {
        HashMap r0 = new HashMap();
        r0.put("openId", f());
        r0.put("companyId", a());
        r0.put("companyOrderId", b());
        r0.put("gameId", d());
        r0.put("itemId", Integer.valueOf(e()));
        return r0;
    }
}
