package com.yy.hiyo.videorecord.base;

import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    public String a;
    public int b;
    public int c;
    public int d;
    public String e;
    public String f;
    public int g;
    public String h;
    public String i;
    private byte[] j;
    private String k;

    public a() {
    }

    public a(String r1, int r2, int r3, int r4, String r5, int r6, String r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.g = r6;
        this.h = r7;
    }

    public byte[] a() {
        return this.j;
    }

    public String b() {
        return this.k;
    }

    public String c() {
        String r0 = this.i;
        if (p1.E(r0) == true) goto L5;
        return r0;
    L5:
        return this.a;
    }

    public void d(byte[] r1) {
        this.j = r1;
    }

    public void e(String r1) {
        this.k = r1;
    }
}
