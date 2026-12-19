package com.yy.yylite.commonbase.hiido;

import android.text.TextUtils;
import android.util.Pair;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static final Object i = null;
    private static a j;
    private static int k;
    private long a;
    private String b;
    private String c;
    private double d;
    private volatile Map<String, String> e;
    private long f;
    private boolean g;
    private a h;

    static {
        i = new Object();
    }

    private a() {
        this.b = "";
        this.c = "";
        this.d = -1.0d;
    }

    private static void a(a r4) {
        if (r4 == null) goto L5;
        r4.a = 0;
        r4.b = "";
        r4.c = "";
        r4.d = -1.0d;
        r4.e = null;
        r4.f = 0;
        r4.g = false;
        return;
    }

    @SafeVarargs
    public static Map<String, String> n(Pair<String, String>... r5) {
        HashMap r0 = new HashMap();
        if (r5 == null) goto L12;
        int r1 = r5.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L12;
        Pair<String, String> r3 = r5[r2];
        if (TextUtils.isEmpty((CharSequence) r3.first) == true) goto L11;
        Object r4 = r3.second;
        if (r4 == null) goto L11;
        r0.put((String) r3.first, (String) r4);
    L11:
        r2 = r2 + 1;
    L12:
        return r0;
    }

    public static a o() {
        Object r0 = i;
        monitor-enter(r0);
        a r1 = j;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        j = r1.h;     // Catch: Throwable -> L12
        r1.h = null;     // Catch: Throwable -> L12
        k--;     // Catch: Throwable -> L12
        a(r1);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return new a();
    L12:
        th = move-exception;
        throw th;
    }

    public a b(long r1) {
        this.f = r1;
        return this;
    }

    public a c(double r1) {
        this.d = r1;
        return this;
    }

    public a d(String r1) {
        this.b = r1;
        return this;
    }

    public a e(String r2) {
        p("function_id", r2);
        return this;
    }

    public long f() {
        return this.f;
    }

    public double g() {
        return this.d;
    }

    public String h() {
        return this.b;
    }

    public Map<String, String> i() {
        return this.e;
    }

    public String j() {
        return this.c;
    }

    public long k() {
        return this.a;
    }

    public boolean l() {
        return this.g;
    }

    public a m(String r1) {
        this.c = r1;
        return this;
    }

    public a p(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == true) goto L10;
        if (r3 == null) goto L10;
        if (this.e != null) goto L9;
        this.e = new ConcurrentHashMap();
    L9:
        this.e.put(r2, r3);
    L10:
        return this;
    }

    public a q(Map<String, String> r2) {
        if (r2 != null) goto L4;
    L10:
        return this;
    L4:
        if (r2.isEmpty() == true) goto L10;
        if (this.e != null) goto L9;
        this.e = new ConcurrentHashMap();
    L9:
        this.e.putAll(r2);
        goto L10
    }

    void r() {
        a(this);
        Object r0 = i;
        monitor-enter(r0);
        int r1 = k;     // Catch: Throwable -> L9
        if (r1 >= 50) goto L7;
        this.h = j;     // Catch: Throwable -> L9
        j = this;     // Catch: Throwable -> L9
        k = r1 + 1;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public a s(long r1) {
        this.a = r1;
        return this;
    }

    public String toString() {
        return "HiidoEvent{uid=" + this.a + ", eventId='" + this.b + "', label='" + this.c + "', evalue=" + this.d + ", eventProperty=" + this.e + ", delay=" + this.f + '}';
    }
}
