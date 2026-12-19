package com.yy.hiidostatis.defs;

import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.defs.obj.DoStage;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.hiidostatis.message.h;

/* JADX INFO: loaded from: classes5.dex */
interface c extends com.yy.hiidostatis.defs.interf.d {
    @Override // com.yy.hiidostatis.defs.interf.d
    String a();

    @Override // com.yy.hiidostatis.defs.interf.d
    void b(long r1, String r3, StatisContent r4);

    @Override // com.yy.hiidostatis.defs.interf.d
    void c(long r1, String r3);

    @Override // com.yy.hiidostatis.defs.interf.d
    void d(String r1);

    @Override // com.yy.hiidostatis.defs.interf.d
    Long e();

    @Override // com.yy.hiidostatis.defs.interf.d
    void f(long r1, String r3, long r4);

    @Override // com.yy.hiidostatis.defs.interf.d
    void g(int r1, h.a r2);

    @Override // com.yy.hiidostatis.defs.interf.d
    com.yy.hiidostatis.api.h h();

    @Override // com.yy.hiidostatis.defs.interf.d
    void i(long r1, String r3);

    @Override // com.yy.hiidostatis.defs.interf.d
    void j(long r1, Throwable r3);

    void k(String r1);

    @Override // com.yy.hiidostatis.defs.interf.d
    boolean l(long r1, StatisContent r3);

    void m(String r1, StatisContent r2, boolean r3, boolean r4);

    void o(boolean r1);

    void p(long r1, String r3, String r4);

    void q(long r1, String r3, String r4, String r5, String r6, String r7);

    void r(int r1);

    void s(long r1, String r3, String r4, long r5, String r7);

    void t(long r1, DoStage r3);

    void u(long r1, String r3, String r4, Property r5);

    void v(String r1, StatisContent r2, boolean r3, boolean r4, boolean r5);
}
