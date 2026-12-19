package com.yy.hiyo.im.base;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class m {
    private final String a;
    private final long b;
    private final long c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;
    private final boolean h;
    private final long i;
    private final long j;
    private final String k;
    private final Map<String, Object> l;
    private final Map<String, String> m;
    private List<Integer> n;

    static /* synthetic */ class a {
    }

    public static final class b {
        private String a;
        private long b;
        private long c;
        private String d;
        private String e;
        private String f;
        private String g;
        private boolean h;
        private long i;
        private long j;
        private String k;
        private Map<String, Object> l;
        private Map<String, String> m;
        private List<Integer> n;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ long b(b r2) {
            return r2.b;
        }

        static /* synthetic */ Map c(b r0) {
            return r0.l;
        }

        static /* synthetic */ String d(b r0) {
            return r0.k;
        }

        static /* synthetic */ Map e(b r0) {
            return r0.m;
        }

        static /* synthetic */ List f(b r0) {
            return r0.n;
        }

        static /* synthetic */ long g(b r2) {
            return r2.c;
        }

        static /* synthetic */ String h(b r0) {
            return r0.d;
        }

        static /* synthetic */ String i(b r0) {
            return r0.e;
        }

        static /* synthetic */ String j(b r0) {
            return r0.f;
        }

        static /* synthetic */ String k(b r0) {
            return r0.g;
        }

        static /* synthetic */ boolean l(b r0) {
            return r0.h;
        }

        static /* synthetic */ long m(b r2) {
            return r2.i;
        }

        static /* synthetic */ long n(b r2) {
            return r2.j;
        }

        public b A(long r1) {
            this.j = r1;
            return this;
        }

        public b B(String r1) {
            this.k = r1;
            return this;
        }

        public m o() {
            return new m(this, null);
        }

        public b p(long r1) {
            this.i = r1;
            return this;
        }

        public b q(long r1) {
            this.c = r1;
            return this;
        }

        public b r(String r1) {
            this.a = r1;
            return this;
        }

        public b s(long r1) {
            this.b = r1;
            return this;
        }

        public b t(boolean r1) {
            this.h = r1;
            return this;
        }

        public b u(String r1) {
            this.e = r1;
            return this;
        }

        public b v(String r1) {
            this.g = r1;
            return this;
        }

        public b w(String r1) {
            this.f = r1;
            return this;
        }

        public synchronized b x(String r2, Object r3) {
            monitor-enter(this);
        L12:
            th = move-exception;
            throw th;
        L4:
            if (this.l != null) goto L7;
            this.l = new HashMap();     // Catch: Throwable -> L12
        L7:
            if (TextUtils.isEmpty(r2) == true) goto L10;
            if (r3 == null) goto L10;
            this.l.put(r2, r3);     // Catch: Throwable -> L12
        L10:
            monitor-exit(this);
            return this;
        }

        public synchronized b y(List<Integer> r2) {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (this.n != null) goto L6;
            this.n = new ArrayList();     // Catch: Throwable -> L10
        L6:
            if (r2 == null) goto L8;
            this.n.addAll(r2);     // Catch: Throwable -> L10
        L8:
            monitor-exit(this);
            return this;
        }

        public b z(String r1) {
            this.d = r1;
            return this;
        }
    }

    private m(b r3) {
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.g(r3);
        this.d = b.h(r3);
        this.e = b.i(r3);
        this.f = b.j(r3);
        this.g = b.k(r3);
        this.h = b.l(r3);
        this.i = b.m(r3);
        this.j = b.n(r3);
        this.l = b.c(r3);
        this.k = b.d(r3);
        this.m = b.e(r3);
        this.n = b.f(r3);
    }

    /* synthetic */ m(b r1, a r2) {
        this(r1);
    }

    public static b o() {
        return new b(null);
    }

    @Nullable
    public Object a(String r2) {
        if (this.l != null) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return null;
    L7:
        return this.l.get(r2);
    }

    public long b() {
        return this.i;
    }

    public long c() {
        return this.c;
    }

    public String d() {
        String r0 = this.a;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public long e() {
        return this.b;
    }

    public String f() {
        String r0 = this.e;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String g() {
        String r0 = this.g;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String h() {
        String r0 = this.f;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Nullable
    public Map<String, String> i() {
        return this.m;
    }

    public String j() {
        return this.d;
    }

    public List<Integer> k() {
        return this.n;
    }

    public long l() {
        return this.j;
    }

    public String m() {
        return this.k;
    }

    public boolean n() {
        return this.h;
    }

    public void p(List<Integer> r2) {
        if (this.n != null) goto L5;
        this.n = new ArrayList();
    L5:
        if (r2 == null) goto L8;
        this.n.addAll(r2);
        return;
    }
}
