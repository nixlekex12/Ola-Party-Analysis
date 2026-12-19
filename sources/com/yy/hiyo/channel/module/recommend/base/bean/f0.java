package com.yy.hiyo.channel.module.recommend.base.bean;

/* JADX INFO: loaded from: classes7.dex */
public class f0 {
    private long a;
    private boolean b;
    private String c;
    private long d;

    public f0(String r1, long r2) {
        this.a = r2;
        this.c = r1;
    }

    public String a() {
        return this.c;
    }

    public long b() {
        long r0 = this.d;
        if (r0 <= 0) goto L6;
        return r0;
    L6:
        return this.a;
    }

    public boolean c() {
        return this.b;
    }

    public void d(boolean r1) {
        this.b = r1;
    }

    public void e(long r1) {
        this.d = r1;
    }
}
