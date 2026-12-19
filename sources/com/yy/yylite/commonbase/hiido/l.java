package com.yy.yylite.commonbase.hiido;

import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.u;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiidostatis.api.StatisContent;

/* JADX INFO: loaded from: classes10.dex */
public class l {
    private static boolean a;

    class a implements Runnable {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = HiidoSDK.o().k(com.yy.base.g.b);
            if (p1.k(this.a, r0) == true) goto L9;
            d1.y("hyhdid", r0);
            if (com.yy.base.g.f == true) goto L8;
            StatisContent r1 = new StatisContent();
            r1.h("act", "hagoperf");
            r1.f("ifield", u.v() ? 1 : 0);
            r1.h("sfield", this.a);
            r1.h("sfieldtwo", r0);
            r1.h("sfieldthree", com.yy.base.utils.network.g.w(com.yy.base.g.b));
            r1.h("perftype", "hdid");
            i.M(r1);
            return;
        L8:
            throw new RuntimeException("hdid changed old:" + this.a + ", new:" + r0);
        }
    }

    static {
    }

    public static String a() {
        String r1 = d1.o("hyhdid");
        if (p1.G(r1) == true) goto L5;
        String r2 = HiidoSDK.o().k(com.yy.base.g.b);
        if (p1.G(r2) == false) goto L13;
        d1.y("hyhdid", r2);
    L13:
        if (r2 != null) goto L16;
        return "";
    L16:
        return r2;
    L5:
        if (a == true) goto L7;
        a = true;
        a r0 = new a(r1);
        com.yy.base.taskexecutor.u.A().execute(r0, 20000);
    L7:
        if (r1 == null) goto L9;
        return r1;
    L9:
        return "";
    }
}
