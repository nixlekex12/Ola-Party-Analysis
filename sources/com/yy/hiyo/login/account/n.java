package com.yy.hiyo.login.account;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public class n {
    public long a;
    public long b;
    public long c;
    public String d;
    public String e;
    public boolean f;
    public int g;
    public String h;
    public String i;
    public String j;
    public int k;
    public String l;
    public String m;
    public String n;
    public String o;

    @SerializedName("auth_app")
    public boolean p;
    public boolean q;

    public n() {
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.d = "";
        this.e = "";
        this.g = -1;
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = -1;
        this.p = true;
    }

    public n(n r3) {
        this.a = -1;
        this.b = -1;
        this.c = -1;
        this.d = "";
        this.e = "";
        this.g = -1;
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = -1;
        this.p = true;
        this.a = r3.a;
        this.b = r3.b;
        this.c = r3.c;
        this.d = r3.d;
        this.e = r3.e;
        this.f = r3.f;
        this.g = r3.g;
        this.h = r3.h;
        this.i = r3.i;
        this.j = r3.j;
        this.k = r3.k;
        this.l = r3.l;
        this.m = r3.m;
        this.n = r3.n;
        this.o = r3.o;
        this.p = r3.p;
        this.q = r3.q;
    }

    public boolean a() {
        if (this.b > 0) goto L6;
        return false;
    L6:
        if (p1.E(this.d) == false) goto L8;
        return false;
    L8:
        return true;
    }

    public String toString() {
        if (com.yy.base.g.f == true) goto L7;
        return super.toString();
    L7:
        return " uuid:" + this.b + " timestamp:" + this.a + " lifecycle:" + this.c + " guest:" + this.f + " resultType:" + this.g + " registerCountry:" + this.l + " realCountry:" + this.m + "\nloginToken:" + this.d + "\ncredit:" + this.o;
    }
}
