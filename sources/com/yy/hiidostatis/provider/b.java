package com.yy.hiidostatis.provider;

import android.app.Application;
import android.content.Context;
import com.yy.hiidostatis.api.f;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private Application a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private boolean k;
    private float l;
    private float m;
    private float n;
    private boolean o;
    private boolean p;
    private String q;
    private String r;
    private int s;
    private int t;
    private f u;
    private com.yy.hiidostatis.defs.listener.b v;
    private final boolean w;
    private boolean x;

    b(Context r3, String r4, boolean r5) {
        this.b = "hdcommon_module_used_file";
        this.g = true;
        this.i = 1800;
        this.j = 60;
        this.k = true;
        this.l = 0.5f;
        this.m = 0.6f;
        this.n = 15.0f;
        this.s = 30;
        this.t = 20;
        this.v = new com.yy.hiidostatis.defs.listener.b();
        this.x = true;
        if ((r3 instanceof Application) == true) goto L6;
        r3 = r3.getApplicationContext();
    L6:
        this.a = (Application) r3;
        this.c = r4;
        this.w = r5;
        this.b = com.yy.hiidostatis.pref.a.l(r4).a();
    }

    public void A(boolean r1) {
        this.x = r1;
    }

    public void B(String r1) {
        this.q = r1;
    }

    public void C(f r1) {
        this.u = r1;
    }

    public void D(String r1) {
        this.f = r1;
    }

    public float a() {
        return this.m;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.c;
    }

    public Context d() {
        return this.a;
    }

    public String e() {
        return this.r;
    }

    public int f() {
        return this.t;
    }

    public String g() {
        return this.b;
    }

    public String h() {
        return this.e;
    }

    public float i() {
        return this.l;
    }

    public int j() {
        return this.s;
    }

    public float k() {
        return this.n;
    }

    public String l() {
        return this.q;
    }

    public f m() {
        return this.u;
    }

    public String n() {
        return this.f;
    }

    public boolean o() {
        return this.p;
    }

    public boolean p() {
        return this.w;
    }

    public boolean q() {
        return this.g;
    }

    public boolean r() {
        return this.o;
    }

    public boolean s() {
        return this.x;
    }

    public void t(String r1) {
        this.d = r1;
    }

    public void u(String r1) {
        this.r = r1;
    }

    public void v(int r1) {
        this.i = r1;
    }

    public void w(String r1) {
        this.e = r1;
    }

    public void x(boolean r1) {
        this.p = r1;
    }

    public void y(int r1) {
        this.s = r1;
    }

    public void z(boolean r1) {
        this.h = r1;
    }
}
