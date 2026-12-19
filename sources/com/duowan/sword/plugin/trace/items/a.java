package com.duowan.sword.plugin.trace.items;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public int a;
    public int b;
    public int c;
    public int d;

    public a(int r2, int r3, int r4) {
        this.d = 1;
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public void a(long r3) {
        this.d++;
        this.b = (int) (((long) this.b) + r3);
    }

    public String b() {
        StringBuffer r0 = new StringBuffer();
        int r1 = 0;
    L4:
        if (r1 >= this.c) goto L7;
        r0.append('.');
        r1 = r1 + 1;
        goto L4
    L7:
        return r0.toString() + this.a + " " + this.d + " " + this.b;
    }

    public String toString() {
        return this.c + "," + this.a + "," + this.d + "," + this.b;
    }
}
