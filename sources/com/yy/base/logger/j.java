package com.yy.base.logger;

import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class j implements Runnable {
    private static final Object l = null;
    private static int m;
    private static j n;
    public j a;
    private int b;
    String c;
    String d;
    Object[] f;
    Throwable g;
    String h;
    long i;
    public long j;
    public boolean k;

    static {
        l = new Object();
    }

    public j() {
    }

    private void b() {
        com.yy.hago.xlog.g.d(this.c, this.d, this.f);
    }

    private void c() {
        if (this.g == null) goto L9;
        if (TextUtils.isEmpty(this.d) == false) goto L7;
        this.d = "";
    L7:
        com.yy.hago.xlog.g.e(this.c, this.d, this.g, this.f);
        return;
    L9:
        if (TextUtils.isEmpty(this.h) == true) goto L11;
        com.yy.hago.xlog.g.f(this.c, this.h, new Object[0]);
        return;
    L11:
        com.yy.hago.xlog.g.f(this.c, this.d, this.f);
    }

    private void d() {
        com.yy.hago.xlog.g.r(this.c, this.d, this.f);
    }

    private boolean e(Object r3) {
        if ((r3 instanceof String) == false) goto L6;
        return true;
    L6:
        if ((r3 instanceof Integer) == false) goto L9;
        return true;
    L9:
        if ((r3 instanceof Float) == false) goto L12;
        return true;
    L12:
        if ((r3 instanceof Double) == false) goto L15;
        return true;
    L15:
        if ((r3 instanceof Boolean) == false) goto L18;
        return true;
    L18:
        if ((r3 instanceof Long) == false) goto L21;
        return true;
    L21:
        if ((r3 instanceof Byte) == false) goto L24;
        return true;
    L24:
        if ((r3 instanceof Short) == false) goto L26;
        return true;
    L26:
        return false;
    }

    public static j f() {
        Object r0 = l;
        monitor-enter(r0);
        j r1 = n;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        n = r1.a;     // Catch: Throwable -> L12
        r1.a = null;     // Catch: Throwable -> L12
        m--;     // Catch: Throwable -> L12
        r1.h();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return new j();
    L12:
        th = move-exception;
        throw th;
    }

    private void h() {
        this.b = com.yy.hago.xlog.i.a;
        this.c = "";
        this.d = "";
        this.f = null;
        this.g = null;
        this.h = "";
        this.i = 0;
    }

    private static long q(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return 0;
    L7:
        return r2.length();
    }

    private void r() {
        com.yy.hago.xlog.g.z(this.c, this.d, this.f);
    }

    private void s() {
        com.yy.hago.xlog.g.A(this.c, this.d, this.f);
    }

    public void a() {
        String r1 = this.c;     // Catch: Exception -> L27
        if (TextUtils.isEmpty(r1) == false) goto L6;
        r1 = "and_default";
    L6:
        String r2 = this.d;     // Catch: Exception -> L27
        Object[] r3 = this.f;     // Catch: Exception -> L27
        if (r3 != null) goto L9;
    L11:
        int r4 = this.b;     // Catch: Exception -> L27
        if (r4 != com.yy.hago.xlog.i.a) goto L15;
        return;
    L15:
        if (r4 != com.yy.hago.xlog.i.b) goto L18;
        return;
    L18:
        if (r4 != com.yy.hago.xlog.i.c) goto L21;
        Log.i(r1, r2);     // Catch: Exception -> L27
        return;
    L21:
        if (r4 != com.yy.hago.xlog.i.d) goto L24;
        Log.w(r1, r2);     // Catch: Exception -> L27
        return;
    L24:
        if (r4 != com.yy.hago.xlog.i.e) goto L34;
        Log.e(r1, r2, this.g);     // Catch: Exception -> L27
        return;
    L34:
        return;
    L9:
        if (r3.length <= 0) goto L11;
        r2 = String.format(r2, r3);     // Catch: Exception -> L27
    L27:
        Log.e("and_default", "androidLog error tag: " + this.c + ", format: " + this.d + ", args:" + Arrays.toString(this.f) + ", message: " + this.h);
    }

    public void g() {
        h();
        Object r0 = l;
        monitor-enter(r0);
        int r1 = m;     // Catch: Throwable -> L9
        if (r1 >= 100) goto L7;
        this.a = n;     // Catch: Throwable -> L9
        n = this;     // Catch: Throwable -> L9
        m = r1 + 1;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public j i(Object[] r6) {
        if (this.k == false) goto L21;
        if (r6 == null) goto L21;
        if (r6.length <= 0) goto L21;
        Object[] r0 = new Object[r6.length];
        int r1 = 0;
    L9:
        if (r1 >= r6.length) goto L21;
        Object r2 = r6[r1];
        String r3 = "";
        if (r2 != null) goto L14;
        r0[r1] = "";
    L20:
        r1 = r1 + 1;
        goto L9
    L14:
        if (e(r2) == false) goto L16;
        r0[r1] = r2;
        goto L20
    L16:
        String r4 = r2.toString();
        if (r4.trim().length() <= 0) goto L19;
        r3 = r4;
    L19:
        r0[r1] = r3;
    L21:
        this.f = r6;
        return this;
    }

    public j j(String r5) {
        this.d = r5;
        if (this.k == false) goto L5;
        this.j += q(r5);
    L5:
        return this;
    }

    public j k(int r1) {
        this.b = r1;
        return this;
    }

    public j l(String r5) {
        this.h = r5;
        if (this.k == false) goto L5;
        this.j += q(r5);
    L5:
        return this;
    }

    public j m(boolean r1) {
        this.k = r1;
        return this;
    }

    public j n(String r3) {
    L9:
        this.c = r3;
    L10:
        return this;
    L3:
        if (com.yy.base.a.d == false) goto L5;
    L7:
        this.c = r3;     // Catch: Exception -> L9
    L11:
        goto L10
    L5:
        if (TextUtils.isEmpty(com.yy.base.h.c()) == true) goto L7;
        this.c = com.yy.base.h.c() + ":" + r3;     // Catch: Exception -> L9
        goto L11
    }

    public j o(Throwable r9) {
        this.g = r9;
        if (this.k == false) goto L12;
        if (r9 == null) goto L12;
        StackTraceElement[] r0 = r9.getStackTrace();
        int r1 = r0.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L11;
        StackTraceElement r3 = r0[r2];
        if (r3 == null) goto L10;
        this.j += q(r3.toString());
    L10:
        r2 = r2 + 1;
        goto L6
    L11:
        this.j += q(r9.getMessage());
    L12:
        return this;
    }

    public j p() {
        this.i = System.currentTimeMillis();
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        int r0 = this.b;
        if (r0 != com.yy.hago.xlog.i.a) goto L6;
        r();
    L17:
        g();
        return;
    L6:
        if (r0 != com.yy.hago.xlog.i.b) goto L9;
        b();
        goto L17
    L9:
        if (r0 != com.yy.hago.xlog.i.c) goto L12;
        d();
        goto L17
    L12:
        if (r0 != com.yy.hago.xlog.i.d) goto L15;
        s();
        goto L17
    L15:
        if (r0 != com.yy.hago.xlog.i.e) goto L17;
        c();
        goto L17
    }
}
