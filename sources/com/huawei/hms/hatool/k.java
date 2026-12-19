package com.huawei.hms.hatool;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class k {
    public boolean a;
    public boolean b;
    public String c;
    public String d;
    public String e;
    public String f;
    public j g;
    public String h;
    public Map<String, String> i;
    public String j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public String p;
    public long q;

    public k() {
        this.e = "";
        this.f = "";
        this.g = new j();
        this.h = "";
        this.j = "";
        this.k = 10;
        this.l = 7;
        this.m = true;
        this.n = true;
        this.o = false;
        this.q = 0;
    }

    public k(k r3) {
        this.e = "";
        this.f = "";
        this.g = new j();
        this.h = "";
        this.j = "";
        this.k = 10;
        this.l = 7;
        this.m = true;
        this.n = true;
        this.o = false;
        this.q = 0;
        this.g = r3.g;
        b(r3.a);
        a(r3.c);
        b(r3.d);
        e(r3.e);
        g(r3.f);
        d(r3.h);
        f(r3.j);
        c(r3.b);
        a(r3.k);
        b(r3.l);
        d(r3.m);
        a(r3.n);
        e(r3.o);
        a(r3.i);
        c(r3.p);
        a(r3.q);
    }

    public void a(int r1) {
        this.k = r1;
    }

    public void a(long r1) {
        this.q = r1;
    }

    public void a(String r1) {
        this.c = r1;
    }

    public void a(Map<String, String> r1) {
        this.i = r1;
    }

    public void a(boolean r1) {
        this.n = r1;
    }

    public boolean a() {
        return this.n;
    }

    public int b() {
        return this.k;
    }

    public void b(int r1) {
        this.l = r1;
    }

    public void b(String r1) {
        this.d = r1;
    }

    public void b(boolean r1) {
        this.a = r1;
    }

    public void c(String r1) {
        this.p = r1;
    }

    public void c(boolean r1) {
        this.b = r1;
    }

    public boolean c() {
        return this.a;
    }

    public int d() {
        return this.l;
    }

    public void d(String r1) {
        this.h = r1;
    }

    public void d(boolean r1) {
        this.m = r1;
    }

    public void e(String r1) {
        this.e = r1;
    }

    public void e(boolean r1) {
        this.o = r1;
    }

    public boolean e() {
        return this.b;
    }

    public String f() {
        return this.c;
    }

    public void f(String r1) {
        this.j = r1;
    }

    public void g(String r1) {
        this.f = r1;
    }

    public boolean g() {
        return this.m;
    }

    public String h() {
        return this.d;
    }

    public boolean i() {
        return this.o;
    }

    public j j() {
        return this.g;
    }

    public Map<String, String> k() {
        return this.i;
    }

    public long l() {
        return this.q;
    }

    public String m() {
        return this.p;
    }

    public String n() {
        return this.h;
    }

    public String o() {
        return this.e;
    }

    public String p() {
        return this.j;
    }

    public String q() {
        return this.f;
    }
}
