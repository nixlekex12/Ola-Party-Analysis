package com.yy.base.taskexecutor;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements Runnable, n, Comparable<n> {
    private static volatile int l = 1;
    private static final Object m = null;
    private static int n;
    private static b o;
    Runnable a;
    Runnable b;
    int c;
    int d;
    private b f;
    long g;
    long h;
    long i;
    boolean j;
    private String k;

    static {
        m = new Object();
    }

    public b() {
        this.j = true;
        i();
    }

    public static b f() {
        Object r0 = m;
        monitor-enter(r0);
        b r1 = o;     // Catch: Throwable -> L11
        if (r1 == null) goto L9;
        o = r1.f;     // Catch: Throwable -> L11
        r1.f = null;     // Catch: Throwable -> L11
        n--;     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r1;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    private void h() {
        this.a = null;
        this.b = null;
        this.c = 10;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        i();
        this.j = true;
        this.k = null;
    }

    private void i() {
        monitor-enter(b.class);
        this.d = l;     // Catch: Throwable -> L7
        l++;     // Catch: Throwable -> L7
        monitor-exit(b.class);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public int a(n r2) {
        return r2.getPriority() - this.c;
    }

    public long b() {
        return this.h;
    }

    public long c() {
        return this.g;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(n r1) {
        return a(r1);
    }

    public Runnable d() {
        return this.a;
    }

    public String e() {
        return this.k;
    }

    void g() {
        h();
        Object r0 = m;
        monitor-enter(r0);
        int r1 = n;     // Catch: Throwable -> L9
        if (r1 >= 100) goto L7;
        this.f = o;     // Catch: Throwable -> L9
        o = this;     // Catch: Throwable -> L9
        n = r1 + 1;     // Catch: Throwable -> L9
        this.j = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.base.taskexecutor.n
    public int getPriority() {
        return this.c;
    }

    public int hashCode() {
        return this.d;
    }

    public void o(String r1) {
        this.k = r1;
    }

    public String toString() {
        if (this.a == null) goto L7;
        return super.toString() + "_origin:" + this.a.toString();
    L7:
        return super.toString();
    }
}
