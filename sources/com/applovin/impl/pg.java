package com.applovin.impl;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class pg {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final int f;
    private final int g;
    private final String h;
    private final JSONArray i;
    private final List j;
    private final List k;

    public static class a {
        private boolean a;
        private String b;
        private boolean c;
        private String d;
        private boolean e;
        private String f;
        private boolean g;
        private String h;
        private String i;
        private int j;
        private int k;
        private String l;
        private boolean m;
        private JSONArray n;
        private boolean o;
        private List p;
        private boolean q;
        private List r;

        a() {
        }

        public a a(int r1) {
            this.k = r1;
            return this;
        }

        public a a(String r1) {
            this.f = r1;
            this.e = true;
            return this;
        }

        public a a(List r1) {
            this.r = r1;
            this.q = true;
            return this;
        }

        public a a(JSONArray r1) {
            this.n = r1;
            this.m = true;
            return this;
        }

        public pg a() {
            String r0 = this.b;
            if (this.a == true) goto L5;
            r0 = pg.h();
        L5:
            String r2 = r0;
            String r1 = this.d;
            if (this.c == true) goto L8;
            r1 = pg.i();
        L8:
            String r3 = r1;
            String r4 = this.f;
            if (this.e == true) goto L11;
            r4 = pg.j();
        L11:
            String r5 = r4;
            String r6 = this.h;
            if (this.g == true) goto L14;
            r6 = pg.k();
        L14:
            String r7 = r6;
            JSONArray r8 = this.n;
            if (this.m == true) goto L17;
            r8 = pg.l();
        L17:
            JSONArray r10 = r8;
            List r9 = this.p;
            if (this.o == true) goto L20;
            r9 = pg.m();
        L20:
            List r11 = r9;
            List r12 = this.r;
            if (this.q == true) goto L23;
            r12 = pg.n();
        L23:
            String r13 = this.i;
            int r14 = this.j;
            int r15 = this.k;
            String r16 = this.l;
            return new pg(r2, r3, r5, r7, r13, r14, r15, r16, r10, r11, r12);
        }

        public a b(int r1) {
            this.j = r1;
            return this;
        }

        public a b(String r1) {
            this.h = r1;
            this.g = true;
            return this;
        }

        public a b(List r1) {
            this.p = r1;
            this.o = true;
            return this;
        }

        public a c(String r1) {
            this.l = r1;
            return this;
        }

        public a d(String r1) {
            this.i = r1;
            return this;
        }

        public a e(String r1) {
            this.d = r1;
            this.c = true;
            return this;
        }

        public a f(String r1) {
            this.b = r1;
            this.a = true;
            return this;
        }

        public String toString() {
            return "OpenRtbAdConfiguration.Builder(version$value=" + this.b + ", title$value=" + this.d + ", advertiser$value=" + this.f + ", body$value=" + this.h + ", mainImageUrl=" + this.i + ", mainImageWidth=" + this.j + ", mainImageHeight=" + this.k + ", clickDestinationUrl=" + this.l + ", clickTrackingUrls$value=" + this.n + ", jsTrackers$value=" + this.p + ", impressionUrls$value=" + this.r + ")";
        }
    }

    pg(String r1, String r2, String r3, String r4, String r5, int r6, int r7, String r8, JSONArray r9, List r10, List r11) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = r9;
        this.j = r10;
        this.k = r11;
    }

    private static String a() {
        return "";
    }

    private static String b() {
        return "";
    }

    private static JSONArray c() {
        return new JSONArray();
    }

    private static List d() {
        return new ArrayList();
    }

    private static List e() {
        return new ArrayList();
    }

    private static String f() {
        return "";
    }

    private static String g() {
        return "";
    }

    static /* synthetic */ String h() {
        return g();
    }

    static /* synthetic */ String i() {
        return f();
    }

    static /* synthetic */ String j() {
        return a();
    }

    static /* synthetic */ String k() {
        return b();
    }

    static /* synthetic */ JSONArray l() {
        return c();
    }

    static /* synthetic */ List m() {
        return e();
    }

    static /* synthetic */ List n() {
        return d();
    }

    public static a o() {
        return new a();
    }

    public String p() {
        return this.c;
    }

    public String q() {
        return this.d;
    }

    public String r() {
        return this.h;
    }

    public JSONArray s() {
        return this.i;
    }

    public List t() {
        return this.k;
    }

    public List u() {
        return this.j;
    }

    public int v() {
        return this.g;
    }

    public String w() {
        return this.e;
    }

    public int x() {
        return this.f;
    }

    public String y() {
        return this.b;
    }

    public String z() {
        return this.a;
    }
}
