package com.yy.hiidostatis.defs.interf;

import android.content.Context;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.message.h;

/* JADX INFO: loaded from: classes5.dex */
public interface d {

    public interface a {
        void a(boolean r1);
    }

    String a();

    void b(long r1, String r3, StatisContent r4);

    void c(long r1, String r3);

    void d(String r1);

    Long e();

    void f(long r1, String r3, long r4);

    void g(int r1, h.a r2);

    com.yy.hiidostatis.api.h h();

    void i(long r1, String r3);

    void j(long r1, Throwable r3);

    @Deprecated
    boolean l(long r1, StatisContent r3);

    void n(Context r1, com.yy.hiidostatis.api.h r2);
}
