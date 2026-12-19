package com.yy.hiyo.tools.revenue.turntable;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private int a;
    private String b;
    private int c;

    public b() {
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public void c(int r1) {
        this.a = r1;
    }

    public void d(int r1) {
        this.c = r1;
    }

    public void e(String r1) {
        this.b = r1;
    }

    public String toString() {
        return "TurnTableItem{count=" + this.a + ", url='" + this.b + "', type=" + this.c + '}';
    }
}
