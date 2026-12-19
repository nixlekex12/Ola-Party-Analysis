package com.ycloud.toolbox.statistics;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    long a;
    long b;

    public a() {
        this.a = -1;
        this.b = -1;
    }

    public long a() {
        if (c() == true) goto L7;
        return -1;
    L7:
        return Math.abs(this.b - this.a);
    }

    public void b(long r1) {
        this.b = r1;
    }

    public boolean c() {
        if (this.a != (-1)) goto L5;
    L7:
        return false;
    L5:
        if (this.b == (-1)) goto L7;
        return true;
    }

    public void d() {
        this.a = -1;
        this.b = -1;
    }

    public void e(long r1) {
        this.a = r1;
    }
}
