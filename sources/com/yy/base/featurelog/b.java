package com.yy.base.featurelog;

import android.os.Build;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
class b {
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
    private int l;

    private b() {
        this.b = SystemUtils.g();
        this.c = VersionUtils.g();
        this.d = Build.VERSION.RELEASE;
        this.e = Build.MODEL;
        this.l = -1;
    }

    /* synthetic */ b(a r1) {
        this();
    }

    static /* synthetic */ String a(b r0, String r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ String b(b r0, String r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ String c(b r0, String r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ String d(b r0, String r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ String e(b r0, String r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ String f(b r0, String r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ String g(b r0, String r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ int h(b r0, int r1) {
        r0.l = r1;
        return r1;
    }

    private String i() {
        return "\"ctx-app\":{\"ver\":\"" + this.c + "\",\"os\":\"" + this.d + "\",\"lang\":\"" + this.b + "\",\"phoneType\":\"" + this.e + "\"}";
    }

    private String j(String r2) {
        if (p1.E(r2) == false) goto L6;
        return "";
    L6:
        return r2;
    }

    private String k(String r2) {
        if (p1.E(r2) == false) goto L6;
        return "";
    L6:
        return r2 + ",";
    }

    private String l() {
        if (p1.E(this.h) == false) goto L5;
    L8:
        return "";
    L5:
        if (p1.E(this.i) == true) goto L8;
        return "\"ctx-game\":{\"id\":\"" + this.h + "\",\"ver\":\"" + this.i + "\"}";
    }

    private String m() {
        if (p1.E(this.f) == false) goto L5;
    L8:
        return "";
    L5:
        if (p1.E(this.g) == true) goto L8;
        return "\"ctx-room\":{\"id\":\"" + this.f + "\",\"name\":\"" + this.g + "\"}";
    }

    private String n() {
        if (p1.E(this.j) == false) goto L5;
    L8:
        return "";
    L5:
        if (p1.E(this.k) == true) goto L8;
        return "\"ctx-scenes\":{\"name\":\"" + this.j + "\",\"result\":\"" + this.k + "\",\"status\":\"" + this.l + "\"}";
    }

    public String toString() {
        return "{\"tag\":\"" + this.a + "\"," + k(i()) + k(m()) + k(l()) + j(n()) + "}";
    }
}
