package com.yy.hiyo.wallet.prop.buy.monitor;

import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.wallet.base.pay.bean.d;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.prop.data.bean.c;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private final Map<String, com.yy.hiyo.wallet.monitor.a> a;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.buy.monitor.a$a, reason: collision with other inner class name */
    class C2500a implements com.yy.hiyo.wallet.monitor.b {
        final /* synthetic */ a a;

        C2500a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.monitor.b
        public void a(com.yy.hiyo.wallet.monitor.a r2) {
            this.a.j(r2.a);
        }

        @Override // com.yy.hiyo.wallet.monitor.b
        public void b(com.yy.hiyo.wallet.monitor.a r2) {
            a.a(this.a).remove(r2.a);
        }
    }

    public a() {
        this.a = new ConcurrentHashMap();
    }

    static /* synthetic */ Map a(a r0) {
        return r0.a;
    }

    private String b(com.yy.hiyo.wallet.prop.buy.proto.param.a r5) {
        String r0 = "";
        if (r5 != null) goto L5;
        return "";
    L5:
        if (r5.c() == null) goto L16;
        d r1 = r5.c();
        if (r1 == null) goto L11;
        r0 = r1.i() + "_" + r1.m();
    L11:
        if (r5.b() != null) goto L13;
        return r0;
    L13:
        return r0 + "_" + r5.b().j();
    L16:
        return "";
    }

    private String d(com.yy.hiyo.wallet.prop.buy.proto.param.a r4) {
        if (r4 != null) goto L5;
        return "";
    L5:
        String r0 = "" + r4.d();
        com.yy.hiyo.wallet.prop.data.param.d r5 = r4.b();
        if (r5 != null) goto L8;
        return r0;
    L8:
        return r0 + "_" + r5.f() + "_" + r5.c();
    }

    private void e(com.yy.hiyo.wallet.monitor.a r4, int r5, String r6, int r7) {
        if (r4 != null) goto L4;
        return;
    L4:
        StatisContent r0 = b.a();
        r0.f("ifield", r4.b);
        r0.f("ifieldtwo", r4.b("type"));
        r0.f("ifieldthree", r4.a());
        r0.f("ifieldfour", r5);
        r0.f("ifieldfive", r7);
        r0.h("sfield", "request");
        r0.h("sfieldtwo", r6);
        r0.h("sfieldthree", r4.c("propInfo"));
        r0.h("sfieldfour", r4.c("userInfo"));
        r0.h("sfieldfive", r4.c("chargeInfo"));
        i.M(r0);
    }

    public static void g(int r2, long r3, int r5) {
        if (r5 != 1) goto L5;
        r5 = 0;
    L5:
        StringBuilder r0 = new StringBuilder("revenue/result/cmd/");
        if (PayUtils.y() == false) goto L10;
        String r1 = "huawei/";
    L8:
        r0.append(r1);
    L12:
        r0.append(r2);
        i.I(r0.toString(), r3, "" + r5);
        return;
    L10:
        if (PayUtils.z() == false) goto L12;
        r1 = "xiaomi/";
        goto L8
    }

    private String k(com.yy.hiyo.wallet.prop.buy.proto.param.a r6) {
        if (r6 != null) goto L4;
        return "";
    L4:
        if (r6.b() == null) goto L19;
        com.yy.hiyo.wallet.prop.data.param.d r7 = r6.b();
        StringBuilder r0 = new StringBuilder();
        if (r7 == null) goto L15;
        if (r7.g() == null) goto L15;
        Iterator<c> r2 = r7.g().iterator();
    L12:
        if (r2.hasNext() == false) goto L15;
        r0.append(r2.next().b() + "_");
    L15:
        return r0.toString() + r7.h() + "_" + r7.a();
    L19:
        return "";
    }

    public void c(String r4, int r5, String r6) {
        com.yy.hiyo.wallet.monitor.a r7 = this.a.remove(r4);
        if (r7 != null) goto L5;
        return;
    L5:
        g(r7.b, r7.a(), r5);
        e(r7, 2, r6, r5);
    }

    public void f(String r4, String r5) {
        com.yy.hiyo.wallet.monitor.a r6 = this.a.get(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        StringBuilder r0 = new StringBuilder("revenue/cmd/");
        if (PayUtils.y() == false) goto L10;
        String r1 = "huawei/";
    L8:
        r0.append(r1);
    L12:
        r0.append(r6.b);
        i.I(r0.toString(), r6.a(), r5);
        return;
    L10:
        if (PayUtils.z() == false) goto L12;
        r1 = "xiaomi/";
        goto L8
    }

    public void h(String r3, int r4, int r5, com.yy.hiyo.wallet.prop.buy.proto.param.a r6) {
        com.yy.hiyo.wallet.monitor.a r0 = new com.yy.hiyo.wallet.monitor.a(r3, r4, new C2500a(this));
        r0.d("type", Integer.valueOf(r5));
        r0.d("propInfo", d(r6));
        r0.d("userInfo", k(r6));
        r0.d("chargeInfo", b(r6));
        this.a.put(r3, r0);
    }

    public void i(String r5) {
        com.yy.hiyo.wallet.monitor.a r6 = this.a.remove(r5);
        if (r6 != null) goto L5;
        return;
    L5:
        g(r6.b, r6.a(), 1);
        e(r6, 1, "success", 1);
    }

    public void j(String r4) {
        com.yy.hiyo.wallet.monitor.a r5 = this.a.remove(r4);
        if (r5 != null) goto L5;
        return;
    L5:
        e(r5, 3, "timeout", -1);
    }
}
