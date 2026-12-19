package com.yy.hiidostatis.defs;

import android.content.Context;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.defs.obj.DoStage;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.hiidostatis.message.h;

/* JADX INFO: loaded from: classes5.dex */
public class d implements com.yy.hiidostatis.defs.interf.d {
    c a;

    public d() {
        this.a = new g();
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public String a() {
        return this.a.a();
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public void b(long r2, String r4, StatisContent r5) {
        this.a.b(r2, r4, r5);
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public void c(long r2, String r4) {
        this.a.c(r2, r4);
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public void d(String r2) {
        this.a.d(r2);
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public Long e() {
        return this.a.e();
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public void f(long r7, String r9, long r10) {
        this.a.f(r7, r9, r10);
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public void g(int r2, h.a r3) {
        this.a.g(r2, r3);
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public com.yy.hiidostatis.api.h h() {
        return this.a.h();
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public void i(long r2, String r4) {
        this.a.i(r2, r4);
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public void j(long r2, Throwable r4) {
        this.a.j(r2, r4);
    }

    public void k(String r2) {
        this.a.k(r2);
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public boolean l(long r2, StatisContent r4) {
        return this.a.l(r2, r4);
    }

    public void m(String r2, StatisContent r3, boolean r4, boolean r5) {
        this.a.m(r2, r3, r4, r5);
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public void n(Context r2, com.yy.hiidostatis.api.h r3) {
        com.yy.hiidostatis.config.a.c(r2);
        com.yy.hiidostatis.provider.b r4 = com.yy.hiidostatis.provider.c.a(r2, r3.b());
        r4.w(r3.c());
        r4.t(r3.a());
        r4.D(r3.d());
        f r5 = new f(r4);
        r5.B();
        this.a = r5;
    }

    public void o(boolean r2) {
        this.a.o(r2);
    }

    public void p(long r2, String r4, String r5) {
        this.a.p(r2, r4, r5);
    }

    public void q(long r9, String r11, String r12, String r13, String r14, String r15) {
        this.a.q(r9, r11, r12, r13, r14, r15);
    }

    public void r(int r2) {
        this.a.r(r2);
    }

    public void s(long r9, String r11, String r12, long r13, String r15) {
        this.a.s(r9, r11, r12, r13, r15);
    }

    public void t(long r2, DoStage r4) {
        this.a.t(r2, r4);
    }

    public void u(long r7, String r9, String r10, Property r11) {
        this.a.u(r7, r9, r10, r11);
    }

    public void v(String r7, StatisContent r8, boolean r9, boolean r10, boolean r11) {
        this.a.v(r7, r8, r9, r10, r11);
    }

    public void w(long r2) {
        t(r2, DoStage.UNKNOWN);
    }
}
