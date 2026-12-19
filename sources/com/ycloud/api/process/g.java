package com.ycloud.api.process;

import com.ycloud.mediaprocess.h;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    com.ycloud.mediaprocess.d a;
    private String b;
    private String c;
    private boolean d;

    static {
    }

    public g() {
        this.b = "";
        this.c = "";
        this.d = true;
        this.a = new h();
    }

    public void a() {
        this.a.cancel();
    }

    public void b(int r2, int r3) {
        this.a.c(r2, r3);
    }

    public void c() {
        this.a.release();
    }

    public void d(int r2) {
        this.a.f(r2);
    }

    public void e(b r2) {
        this.a.setMediaListener(r2);
    }

    public void f(String r2, String r3) {
        this.b = r2;
        this.c = r3;
        this.a.setPath(r2, r3);
    }

    public void g(com.ycloud.mediaprocess.e r2) {
        this.a.d(r2);
    }

    public void h(String r2) {
        this.a.b(r2);
    }

    public void i(int r2) {
        this.a.e(r2);
    }

    public void j(int r2, int r3) {
        this.a.a(r2, r3);
    }
}
