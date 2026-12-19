package com.yy.hiyo.wallet.pay.monitor;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.t0;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private static final Map<String, com.yy.hiyo.wallet.monitor.a> a = null;

    class a implements com.yy.hiyo.wallet.monitor.b {
        a() {
        }

        @Override // com.yy.hiyo.wallet.monitor.b
        public void a(com.yy.hiyo.wallet.monitor.a r1) {
            b.r(r1);
        }

        @Override // com.yy.hiyo.wallet.monitor.b
        public void b(com.yy.hiyo.wallet.monitor.a r1) {
            b.a(r1.a);
        }
    }

    static {
        a = new ConcurrentHashMap();
    }

    static /* synthetic */ void a(String r0) {
        k(r0);
    }

    public static void b() {
        q();
    }

    static StatisContent c() {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        if (PayUtils.y() == false) goto L7;
        String r1 = "pay_huawei";
    L5:
        r0.h("perftype", r1);
        return r0;
    L7:
        if (PayUtils.z() == false) goto L9;
        r1 = "pay_xiaomi";
        goto L5
    L9:
        r1 = "pay";
        goto L5
    }

    static String d(String... r6) {
        if (r6 != null) goto L5;
        return "";
    L5:
        StringBuilder r1 = null;
        int r2 = r6.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L12;
        String r4 = r6[r3];
        if (r1 != null) goto L10;
        r1 = new StringBuilder();
    L11:
        r1.append(r4);
        r3 = r3 + 1;
        goto L6
    L10:
        r1.append("--h--");
        goto L11
    L12:
        if (r1 != null) goto L15;
        return "";
    L15:
        return r1.toString();
    }

    private static String e(com.yy.hiyo.wallet.monitor.a r1) {
        if (r1 != null) goto L6;
        return "";
    L6:
        return r1.c("extend");
    }

    static String f() {
        return t0.b("com.google.android.gms") + "--h--" + t0.b("com.android.vending");
    }

    public static void g(int r2, String r3, int r4, String... r5) {
        com.yy.hiyo.wallet.monitor.a r0 = new com.yy.hiyo.wallet.monitor.a(r3, r4, new a());
        r0.d(RemoteMessageConst.FROM, Integer.valueOf(r2));
        r0.d("extend", d(r5));
        a.put(r3, r0);
    }

    public static void h(String r2, int r3, String r4) {
        com.yy.hiyo.wallet.monitor.a r5 = a.remove(r2);
        if (r5 == null) goto L6;
        m(2, r5, r4);
        l(r5.b, r5.a(), r3);
        r5.e();
        return;
    }

    public static void i(String r1, int r2, int r3, String... r4) {
        com.yy.hiyo.wallet.monitor.a r5 = a.remove(r1);
        if (r5 == null) goto L6;
        o(1, r5, r2, r3, d(r4));
        r5.e();
        return;
    }

    public static void j(String r4, String r5, long r6) {
        if (p1.k(r5, d1.o("RECHARGE_ORDER_ID")) == false) goto L5;
        d1.t("RECHARGE_PRODUCT_ID");
        d1.t("RECHARGE_ORDER_ID");
        d1.t("RECHARGE_TIME");
        return;
    L5:
        q();
        d1.y("RECHARGE_PRODUCT_ID", r4);
        d1.y("RECHARGE_ORDER_ID", r5);
        d1.x("RECHARGE_TIME", r6);
    }

    private static void k(String r1) {
        a.remove(r1);
    }

    public static void l(int r2, long r3, int r5) {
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

    static void m(int r3, com.yy.hiyo.wallet.monitor.a r4, String r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        StatisContent r0 = c();
        r0.h("sfield", "request");
        r0.h("sfieldtwo", r4.a);
        r0.h("sfieldthree", e(r4));
        r0.h("sfieldfour", r5);
        r0.f("sfieldfive", r4.b(RemoteMessageConst.FROM));
        r0.f("ifield", r4.b);
        r0.f("ifieldtwo", r3);
        r0.f("ifieldthree", r4.a());
        i.M(r0);
    }

    public static void n(String r3, String r4) {
        com.yy.hiyo.wallet.monitor.a r5 = a.get(r3);
        if (r5 == null) goto L13;
        StringBuilder r0 = new StringBuilder("revenue/cmd/");
        if (PayUtils.y() == false) goto L9;
        String r1 = "huawei/";
    L7:
        r0.append(r1);
    L11:
        r0.append(r5.b);
        i.I(r0.toString(), r5.a(), r4);
        return;
    L9:
        if (PayUtils.z() == false) goto L11;
        r1 = "xiaomi/";
        goto L7
    }

    static void o(int r4, com.yy.hiyo.wallet.monitor.a r5, int r6, int r7, String r8) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r0 = r5.a();
        StatisContent r1 = c();
        r1.h("sfield", "request");
        r1.h("sfieldtwo", r5.a);
        r1.h("sfieldthree", e(r5));
        r1.h("sfieldfour", r8);
        r1.f("sfieldfive", r5.b(RemoteMessageConst.FROM));
        r1.f("ifield", r5.b);
        r1.f("ifieldtwo", r4);
        r1.f("ifieldthree", r0);
        r1.f("ifieldfour", r6);
        r1.f("ifieldfive", r7);
        i.M(r1);
        l(r5.b, r0, r7);
    }

    public static void p(int r3, long r4) {
        StatisContent r0 = c();
        r0.h("sfield", "riskChallenge");
        r0.h("sfieldtwo", "" + r4);
        r0.f("ifield", r3);
        i.M(r0);
    }

    private static void q() {
        String r1 = d1.o("RECHARGE_PRODUCT_ID");
        String r3 = d1.o("RECHARGE_ORDER_ID");
        String r5 = s1.o(d1.m("RECHARGE_TIME"), "%04d-%02d-%02d_%02d-%02d-%02d");
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        StatisContent r6 = c();
        r6.h("sfield", "recharge");
        r6.h("sfieldtwo", r1);
        r6.h("sfieldthree", r3);
        r6.h("sfieldfour", r5);
        r6.h("sfieldfive", f());
        r6.f("ifield", 5);
        i.M(r6);
        d1.t("RECHARGE_PRODUCT_ID");
        d1.t("RECHARGE_ORDER_ID");
        d1.t("RECHARGE_TIME");
    }

    public static void r(com.yy.hiyo.wallet.monitor.a r3) {
        m(3, r3, "timeout");
        if (r3 == null) goto L6;
        l(r3.b, r3.a(), -1);
        return;
    }
}
