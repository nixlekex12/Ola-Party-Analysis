package com.yy.hiyo.login.account;

import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public class o extends n {
    public String r;
    public String s;
    public String t;
    public String u;
    public int v;

    public o() {
        this.r = "";
        this.s = "";
        this.t = "";
        this.u = "";
    }

    public o(n r2) {
        super(r2);
        this.r = "";
        this.s = "";
        this.t = "";
        this.u = "";
        if ((r2 instanceof o) == false) goto L6;
        o r3 = (o) r2;
        this.r = r3.r;
        this.s = r3.s;
        this.t = r3.t;
        this.u = r3.u;
        this.v = r3.v;
        return;
    }

    @Override // com.yy.hiyo.login.account.n
    public boolean a() {
        if (super.a() == true) goto L6;
        return false;
    L6:
        if (p1.E(this.r) == false) goto L8;
    L12:
        return false;
    L8:
        if (p1.E(this.s) == true) goto L12;
        return true;
    }

    public String b() {
        String r0 = this.r;
        if (p1.G(r0) == false) goto L10;
        String r1 = this.s;
        if (r1 == null) goto L7;
        int r2 = r1.length();
    L9:
        return r0.substring(r2);
    L7:
        r2 = 0;
        goto L9
    L10:
        return r0;
    }

    @Override // com.yy.hiyo.login.account.n
    public String toString() {
        if (com.yy.base.g.f == true) goto L7;
        return super.toString();
    L7:
        return "phoneNumFull:" + this.r + " countryCode:" + this.s + " passwordHash:" + this.u + " phoneMode:" + this.v + " " + super.toString();
    }
}
