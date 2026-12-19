package com.yy.hiyo.channel.base.bean;

import android.text.TextUtils;
import java.util.Iterator;
import net.ihago.money.api.medal.MedalConf;
import net.ihago.money.api.medal.Resource;
import net.ihago.money.api.medal.ResourceType;

/* JADX INFO: loaded from: classes6.dex */
public class h0 {
    private int a;
    private int b;
    private int c;
    private String d;
    private int e;
    private int f;
    private int g;
    private String h;
    private String i;
    private String j;
    private String k;

    public h0() {
    }

    public static h0 r(MedalConf r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        h0 r0 = new h0();
        r0.k(r4.height.intValue());
        r0.l(r4.id.intValue());
        r0.n(r4.getMedal_typeValue());
        r0.o(r4.url);
        r0.p(r4.valid_secs.intValue());
        r0.q(r4.width.intValue());
        r0.m(r4.getLocationValue());
        r0.i(r4.big_url);
        r0.j(r4.gray_url);
        r0.h = r4.uri;
        Iterator<Resource> r5 = r4.resources.iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        Resource r1 = r5.next();
        if (r1.res_type.intValue() != ResourceType.ResourceTypeSVGA.getValue()) goto L7;
        r0.j = r1.res_value;
        goto L7
    L11:
        return r0;
    }

    public String a() {
        if (TextUtils.isEmpty(this.j) == false) goto L6;
        return this.k;
    L6:
        return this.j;
    }

    public String b() {
        return this.i;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.a;
    }

    public int e() {
        return this.g;
    }

    public String f() {
        return this.h;
    }

    public String g() {
        if (TextUtils.isEmpty(this.j) == false) goto L6;
        return this.d;
    L6:
        return this.j;
    }

    public int h() {
        return this.f;
    }

    public void i(String r1) {
        this.k = r1;
    }

    public void j(String r1) {
        this.i = r1;
    }

    public void k(int r1) {
        this.e = r1;
    }

    public void l(int r1) {
        this.a = r1;
    }

    public void m(int r1) {
        this.g = r1;
    }

    public void n(int r1) {
        this.b = r1;
    }

    public void o(String r1) {
        this.d = r1;
    }

    public void p(int r1) {
        this.c = r1;
    }

    public void q(int r1) {
        this.f = r1;
    }

    public String toString() {
        return "HonorBean{id=" + this.a + ", type=" + this.b + ", validTime=" + this.c + ", url='" + this.d + "', height=" + this.e + ", width=" + this.f + ", grayUrl=" + this.i + ", bigUrl=" + this.k + '}';
    }
}
