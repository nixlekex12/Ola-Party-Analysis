package com.yy.hiyo.share.base;

/* JADX INFO: loaded from: classes9.dex */
public class a implements Comparable<a> {
    protected int a;
    protected int b;
    protected int c;

    public a() {
    }

    public int a(a r2) {
        return r2.c - this.c;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(a r1) {
        return a(r1);
    }

    public void d(int r1) {
        this.a = r1;
    }

    public void e(int r1) {
        this.c = r1;
    }
}
