package com.yy.hiyo.wallet.base.action;

import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    private String a;
    private String b;
    private int c;
    private int d;
    private int e;
    private String f;
    private int g;
    private String h;
    private int i;
    private int j;
    public String k;

    public c(int r2) {
        this.a = "";
        this.b = "";
        this.c = -1;
        this.g = r2;
    }

    public c(int r2, String r3, String r4) {
        this.c = -1;
        this.g = r2;
        this.b = r3;
        this.a = r4;
    }

    public c(String r2, String r3) {
        this.c = -1;
        this.b = r2;
        this.a = r3;
    }

    public c(String r1, String r2, int r3) {
        this(r1, r2);
        this.c = r3;
    }

    public static boolean i(c r4, c r5) {
        if (r4 != null) goto L8;
        if (r5 == null) goto L21;
        return false;
    L21:
        return true;
    L8:
        if (r5 != null) goto L11;
        return false;
    L11:
        if (p1.k(r4.g(), r5.g()) == true) goto L13;
    L19:
        return false;
    L13:
        if (r4.d() != r5.d()) goto L19;
        if (p1.k(r4.b(), r5.b()) == false) goto L19;
        if (p1.j(Integer.valueOf(r4.c()), Integer.valueOf(r5.c())) == false) goto L19;
        return true;
    }

    public int a() {
        return this.j;
    }

    public String b() {
        return this.h;
    }

    public int c() {
        return this.i;
    }

    public int d() {
        return this.g;
    }

    public int e() {
        return this.e;
    }

    public String f() {
        return this.a;
    }

    public String g() {
        return this.b;
    }

    public int h() {
        return this.c;
    }

    public void j(int r1) {
        this.j = r1;
    }

    public void k(String r1) {
        this.h = r1;
    }

    public void l(int r1) {
        this.i = r1;
    }

    public void m(int r1) {
        this.g = r1;
    }

    public String toString() {
        return "ActivityTagInfo{roomTag='" + this.a + "', roomTagId='" + this.b + "', seatIndex=" + this.c + ", roomType=" + this.d + ", roomRole=" + this.e + ", topId='" + this.f + "', pluginType=" + this.g + ", pluginSubType=" + this.i + ", pluginId=" + this.h + '}';
    }
}
