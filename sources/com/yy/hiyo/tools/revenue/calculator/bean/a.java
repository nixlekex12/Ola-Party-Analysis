package com.yy.hiyo.tools.revenue.calculator.bean;

import net.ihago.room.api.calculator.SpecialEffect;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private int a;
    private int b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;

    public a() {
        this.b = 1;
        this.h = "#00FFFF";
    }

    public static a a(SpecialEffect r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        if (r2.effect_style.intValue() != 0) goto L8;
        return null;
    L8:
        a r0 = new a();
        r0.i(r2.content_url);
        r0.j(r2.effect_id.intValue());
        r0.k(r2.effect_style.intValue());
        r0.l(r2.gemstone_url);
        r0.m(r2.left_wing_url);
        r0.n(r2.right_wing_url);
        r0.o(r2.streamer_url);
        r0.p(r2.sweep_color);
        return r0;
    }

    public String b() {
        return this.g;
    }

    public int c() {
        return this.a;
    }

    public int d() {
        return this.b;
    }

    public String e() {
        return this.f;
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.d;
    }

    public String h() {
        return this.h;
    }

    public void i(String r1) {
        this.g = r1;
    }

    public void j(int r1) {
        this.a = r1;
    }

    public void k(int r1) {
        this.b = r1;
    }

    public void l(String r1) {
        this.f = r1;
    }

    public void m(String r1) {
        this.c = r1;
    }

    public void n(String r1) {
        this.d = r1;
    }

    public void o(String r1) {
        this.e = r1;
    }

    public void p(String r1) {
        this.h = r1;
    }

    public String toString() {
        return "CalculatorStyleData{effectId=" + this.a + ", effectStyle=" + this.b + ", leftWingUrl=" + this.c + ", rightWingUrl='" + this.d + "', streamerUrl='" + this.e + "', gemstoneUrl='" + this.f + "', contentUrl='" + this.g + "', sweepColor='" + this.h + "'}";
    }
}
