package com.ycloud.audio;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    protected int a;
    protected int b;
    private byte[] c;
    private AudioConverter d;
    private boolean e;
    private boolean f;
    private long g;

    static {
    }

    public e() {
    }

    private void a() throws Exception {
        if (this.e == true) goto L23;
        int r0 = d();
        int r1 = c();
        if (this.b != 0) goto L8;
        this.b = r1;
    L8:
        if (this.a != 0) goto L10;
        this.a = r0;
    L10:
        AudioConverter r2 = this.d;
        if (r2 == null) goto L13;
        r2.c();
        this.d = null;
    L13:
        if (r1 == 0) goto L24;
        if (r0 != 0) goto L17;
        return;
    L17:
        if (this.a == r0) goto L19;
    L20:
        AudioConverter r3 = new AudioConverter();
        this.d = r3;
        r3.a(r0, r1, this.a, this.b);
    L21:
        this.e = true;
        return;
    L19:
        if (this.b == r1) goto L21;
    L24:
        return;
    }

    public void b() {
        AudioConverter r0 = this.d;
        if (r0 == null) goto L6;
        r0.c();
        this.d = null;
        return;
    }

    public abstract int c() throws Exception;

    public abstract int d() throws Exception;

    public int e() {
        return this.b;
    }

    public int f() {
        return this.a;
    }

    public abstract long g(String r1) throws Exception;

    public int h(byte[] r7, int r8) throws Exception {
        a();
        if (this.f == false) goto L6;
        k(this.g);
        this.f = false;
    L6:
        if (this.d == null) goto L20;
        int r0 = (int) (((((long) r8) * ((long) d())) * ((long) c())) / ((long) (this.b * this.a)));
        byte[] r2 = this.c;
        if (r2 != null) goto L10;
    L11:
        this.c = new byte[r0];
    L12:
        int r3 = i(this.c, r0);
        if (r3 <= 0) goto L17;
        if (r3 == r0) goto L21;
        Arrays.fill(this.c, r3, r0 - 1, (byte) 0);
    L21:
        return this.d.b(this.c, r0, r7, r8);
    L17:
        return -1;
    L10:
        if (r2.length >= r0) goto L12;
    L20:
        return i(r7, r8);
    }

    protected abstract int i(byte[] r1, int r2) throws Exception;

    public void j(long r2) {
        this.f = true;
        this.g = r2;
    }

    protected void k(long r4) throws Exception {
        if (this.d == null) goto L6;
        int r5 = d();
        int r6 = c();
        this.d.c();
        this.d.a(r5, r6, this.a, this.b);
        return;
    }

    public void l(int r1, int r2) {
        this.b = r2;
        this.a = r1;
    }
}
