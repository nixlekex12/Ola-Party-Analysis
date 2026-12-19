package com.yy.gslbsdk.protocol;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    private int a;
    private String b;
    private String c;
    private LinkedHashMap<String, b> d;
    private d e;
    private com.yy.gslbsdk.device.b f;
    private List<Map<String, String>> g;
    private String h;
    private String i;
    public String[] j;

    public g() {
        this.g = new LinkedList();
        this.j = new String[0];
        this.a = 2;
    }

    public void a(Map<String, String> r2) {
        if (this.g != null) goto L5;
        this.g = new LinkedList();
    L5:
        this.g.add(r2);
    }

    public LinkedHashMap<String, b> b() {
        return this.d;
    }

    public d c() {
        return this.e;
    }

    public com.yy.gslbsdk.device.b d() {
        return this.f;
    }

    public String e() {
        return this.h;
    }

    public String f() {
        return this.i;
    }

    public String[] g() {
        return this.j;
    }

    public int h() {
        return this.a;
    }

    public String i() {
        return this.b;
    }

    public String j() {
        return this.c;
    }

    public void k(LinkedHashMap<String, b> r1) {
        this.d = r1;
    }

    public void l(d r1) {
        this.e = r1;
    }

    public void m(com.yy.gslbsdk.device.b r1) {
        this.f = r1;
    }

    public void n(String r1) {
        this.h = r1;
    }

    public void o(String r1) {
        this.i = r1;
    }

    public void p(String[] r1) {
        this.j = r1;
    }

    public void q(int r1) {
        this.a = r1;
    }

    public void r(String r1) {
        this.b = r1;
    }

    public void s(String r1) {
        this.c = r1;
    }

    public void t(g r2) {
        this.a = r2.h();
        this.c = r2.j();
        this.b = r2.i();
        this.d = r2.b();
        this.e = r2.c();
        this.f = r2.d();
        this.h = r2.e();
        this.i = r2.f();
        this.j = r2.g();
    }
}
