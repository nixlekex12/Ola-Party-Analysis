package com.yy.hiyo.channel.base.bean;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public class j1 {
    private int A;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private long m;
    private boolean n;
    private boolean o;
    private String p;
    private String q;
    private String r;
    private String s;
    private String t;
    private String u;
    private String v;
    private String w;
    private String x;
    private String y;
    private boolean z;

    public j1() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.w = "-1";
        this.y = "-1";
    }

    public boolean A() {
        return this.n;
    }

    public void B(String r1) {
        this.v = r1;
    }

    public void C(boolean r1) {
        this.z = r1;
    }

    public void D(String r1) {
        this.c = r1;
    }

    public void E(long r1) {
        this.m = r1;
    }

    public void F(String r1) {
        this.y = r1;
    }

    public void G(String r1) {
        this.x = r1;
    }

    public void H(String r1) {
        this.p = r1;
    }

    public void I(String r1) {
        this.r = r1;
    }

    public void J(int r1) {
        this.A = r1;
    }

    public void K(boolean r1) {
        this.o = r1;
    }

    public void L(String r1) {
        this.e = r1;
    }

    public void M(String r1) {
        this.w = r1;
    }

    public void N(String r1) {
        this.t = r1;
    }

    public void O(String r1) {
        this.g = r1;
    }

    public void P(String r1) {
        this.u = r1;
    }

    public void Q(String r1) {
        this.a = r1;
    }

    public void R(String r1) {
        this.k = r1;
    }

    public void S(String r1) {
        this.f = r1;
    }

    public void T(String r1) {
        this.b = r1;
    }

    public void U(String r1) {
        this.q = r1;
    }

    public void V(String r1) {
        this.s = r1;
    }

    public void W(String r1) {
        this.i = r1;
    }

    public void X(String r1) {
        this.l = r1;
    }

    public void Y(String r1) {
        this.h = r1;
    }

    public void Z(String r1) {
        this.j = r1;
    }

    public String a() {
        return this.v;
    }

    public void a0(String r1) {
        this.d = r1;
    }

    public String b() {
        return this.c;
    }

    public void b0(boolean r1) {
        this.n = r1;
    }

    public long c() {
        return this.m;
    }

    public String d() {
        return this.y;
    }

    public String e() {
        return this.x;
    }

    public String f() {
        return this.p;
    }

    public String g() {
        return this.r;
    }

    public int h() {
        return this.A;
    }

    public String i() {
        return this.e;
    }

    public String j() {
        return this.w;
    }

    public String k() {
        if (TextUtils.isEmpty(this.t) == false) goto L6;
        return "";
    L6:
        return this.t;
    }

    public String l() {
        return this.g;
    }

    public String m() {
        return this.u;
    }

    public String n() {
        return this.a;
    }

    public String o() {
        return this.k;
    }

    public String p() {
        return this.f;
    }

    public String q() {
        return this.b;
    }

    public String r() {
        return this.q;
    }

    public String s() {
        return this.s;
    }

    public String t() {
        return this.i;
    }

    public String toString() {
        if (com.yy.base.env.l.E() == true) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append("RoomlistEventBean{tabCatId='");
        r0.append(this.l);
        r0.append('\'');
        r0.append(", modelId=");
        r0.append(this.e);
        r0.append(", roomModel=");
        r0.append(this.f);
        r0.append(", isVideo=");
        r0.append(this.n);
    L5:
        r0.append('}');
        return r0.toString();
    L7:
        r0 = new StringBuilder();
        r0.append("RoomlistEventBean{tabCatId='");
        r0.append(this.l);
        r0.append('\'');
        r0.append(", modelId=");
        r0.append(this.e);
        r0.append(", roomModel=");
        r0.append(this.f);
        r0.append(", isVideo=");
        r0.append(this.n);
        r0.append(", row=");
        r0.append(this.b);
        r0.append(", column=");
        r0.append(this.c);
        r0.append(", token");
        r0.append(this.d);
        r0.append(", pageLevelId");
        r0.append(this.g);
        r0.append(", tabType");
        r0.append(this.h);
        r0.append(", subjectId");
        r0.append(this.i);
        r0.append(", tagId");
        r0.append(this.j);
        r0.append(", radioModel");
        r0.append(this.k);
        r0.append(", contentTagId");
        r0.append(this.m);
        r0.append(", micConnected");
        r0.append(this.o);
        r0.append(", firstLevelTab");
        r0.append(this.p);
        r0.append(", secondLevelTab");
        r0.append(this.q);
        r0.append(", iconStyle");
        r0.append(this.r);
        r0.append(", serverModuleId");
        r0.append(this.s);
        r0.append(", nationCode");
        r0.append(this.t);
        r0.append(", partyEnterSource");
        r0.append(this.u);
        goto L5
    }

    public String u() {
        return this.l;
    }

    public String v() {
        return this.h;
    }

    public String w() {
        return this.j;
    }

    public String x() {
        return this.d;
    }

    public boolean y() {
        return this.z;
    }

    public boolean z() {
        return this.o;
    }
}
