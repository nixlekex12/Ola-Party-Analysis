package com.yy.hiidostatis.api;

import android.app.Activity;
import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface b {
    void a(int r1, String r2, long r3, String r5, Map<String, String> r6);

    void b(String r1);

    boolean c(String r1, String r2);

    boolean d(String r1, Set<String> r2);

    void e(int r1, String r2, String r3, long r4);

    boolean f(String r1, String r2, List<com.yy.hiidostatis.message.module.sessionreport.e> r3, Map<String, String> r4, Map<String, String> r5);

    void g(String r1, String r2, long r3, Map<String, Long> r5);

    void h(Activity r1, HiidoSDK.PageActionReportOption r2);

    void i(String r1, StatisContent r2);

    void j(long r1);

    void k(Context r1, h r2, f r3);

    void l(String r1);

    void m(String r1);

    void n(long r1, String r3);

    void o(String r1, StatisContent r2);

    void p(com.yy.hiidostatis.defs.listener.d r1);

    f q();

    String r();

    void s(long r1, Activity r3);
}
