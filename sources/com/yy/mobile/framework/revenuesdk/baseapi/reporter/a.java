package com.yy.mobile.framework.revenuesdk.baseapi.reporter;

import java.util.Random;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static volatile a b;
    private Random a;

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.baseapi.reporter.a$a, reason: collision with other inner class name */
    public static final class C2661a {
        public static Float a;
        public static String b;

        static {
            a = Float.valueOf(1.0f);
            b = "";
        }
    }

    public static final class b {
        public static String a = "revenuepay";
        public static int b = 50319;
        public static int c = 50321;

        static {
        }
    }

    public static final class c {
        public static String v = "";
        public static int w = 0;
        public static String x = "";
        public static String y = "";
        public static String z = "";
        public String a;
        public String b;
        public String c;
        public long d;
        public int e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public String m;
        public String n;
        public String o;
        public String p;
        public String q;
        public String r;
        public String s;
        public String t;
        public boolean u;

        static {
        }

        public c() {
            this.a = "";
            this.b = "0";
            this.c = "";
            this.f = "";
            this.g = "";
            this.h = "";
            this.i = "";
            this.j = "";
            this.k = "";
            this.l = "0";
            this.m = "";
            this.n = "";
            this.o = "0";
            this.p = "";
            this.q = "";
            this.r = "";
            this.s = "";
            this.t = "";
        }
    }

    static {
    }

    public a() {
        this.a = new Random();
    }

    public static synchronized a a() {
        monitor-enter(a.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (b != null) goto L7;
        b = new a();     // Catch: Throwable -> L10
    L7:
        a r1 = b;     // Catch: Throwable -> L10
        monitor-exit(a.class);
        return r1;
    }

    public String b(String r2, c r3) {
        return C2661a.b + "/" + r2;
    }

    public String c(String r2, c r3) {
        return C2661a.b + "/" + r2;
    }

    public boolean d() {
        if (C2661a.a.floatValue() > 0.0f) goto L6;
        return false;
    L6:
        if (C2661a.a.floatValue() < 1.0f) goto L8;
        return true;
    L8:
        int r0 = (int) (C2661a.a.floatValue() * 100.0f);
        int r2 = this.a.nextInt(100);
        if (r2 < 0) goto L12;
        if (r2 >= r0) goto L12;
        return true;
    L12:
        return false;
    }
}
