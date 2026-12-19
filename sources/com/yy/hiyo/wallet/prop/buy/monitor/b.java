package com.yy.hiyo.wallet.prop.buy.monitor;

import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    public b() {
    }

    static StatisContent a() {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "revenue_prop");
        return r0;
    }

    public void b(int r3, int r4, String r5) {
        StatisContent r0 = a();
        r0.f("ifield", r3);
        r0.f("ifieldtwo", r4);
        r0.h("sfield", "giftBag");
        r0.h("sfieldtwo", r5);
        i.M(r0);
    }

    public void c(int r3) {
        StatisContent r0 = a();
        r0.f("ifield", r3);
        r0.h("sfield", "giftBag");
        i.M(r0);
    }
}
