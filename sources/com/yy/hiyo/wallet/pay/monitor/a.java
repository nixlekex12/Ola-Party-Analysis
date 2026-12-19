package com.yy.hiyo.wallet.pay.monitor;

import android.os.SystemClock;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.p1;
import com.yy.hiyo.wallet.base.pay.bean.c;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private final Map<String, com.yy.hiyo.wallet.monitor.a> a;
    private final Map<String, b> b;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.pay.monitor.a$a, reason: collision with other inner class name */
    class C2494a implements com.yy.hiyo.wallet.monitor.b {
        final /* synthetic */ a a;

        C2494a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.monitor.b
        public void a(com.yy.hiyo.wallet.monitor.a r2) {
            a.a(this.a, r2);
        }

        @Override // com.yy.hiyo.wallet.monitor.b
        public void b(com.yy.hiyo.wallet.monitor.a r2) {
            a.b(this.a, r2.a);
        }
    }

    private class b {
        String a;
        String b;
        long c;
        final /* synthetic */ a d;

        public b(a r1, String r2, String r3) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = SystemClock.elapsedRealtime();
        }

        int a() {
            return (int) Math.abs(SystemClock.elapsedRealtime() - this.c);
        }
    }

    public a() {
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
    }

    static /* synthetic */ void a(a r0, com.yy.hiyo.wallet.monitor.a r1) {
        r0.m(r1);
    }

    static /* synthetic */ void b(a r0, String r1) {
        r0.j(r1);
    }

    private void j(String r2) {
        this.a.remove(r2);
    }

    private void m(com.yy.hiyo.wallet.monitor.a r1) {
        com.yy.hiyo.wallet.pay.monitor.b.r(r1);
    }

    public void c(String r4, c r5, long r6) {
        HashMap r0 = new HashMap();
        r0.put("product_id", r4);
        r0.put("order_id", r5.e());
        r0.put("amount", String.valueOf(r5.b()));
        r0.put("currency_amount", String.valueOf(r5.g()));
        if (PayUtils.y() == false) goto L6;
        String r7 = "pay_huawei";
    L9:
        i.L(r7 + "notify_balance", r6, "0", r0);
        return;
    L6:
        if (PayUtils.z() == false) goto L8;
        r7 = "pay_xiaomi";
        goto L9
    L8:
        r7 = "pay_gp";
        goto L9
    }

    public void d(String r3, String r4, long r5) {
        HashMap r0 = new HashMap();
        r0.put("product_id", r3);
        r0.put("order_id", r4);
        if (PayUtils.y() == false) goto L6;
        String r6 = "pay_huawei";
    L9:
        i.L(r6 + "notify_timeout", r5, "0", r0);
        return;
    L6:
        if (PayUtils.z() == false) goto L8;
        r6 = "pay_xiaomi";
        goto L9
    L8:
        r6 = "pay_gp";
        goto L9
    }

    public void e(int r3, String r4, int r5, String... r6) {
        com.yy.hiyo.wallet.monitor.a r0 = new com.yy.hiyo.wallet.monitor.a(r4, r5, new C2494a(this));
        r0.d(RemoteMessageConst.FROM, Integer.valueOf(r3));
        r0.d("extend", com.yy.hiyo.wallet.pay.monitor.b.d(r6));
        this.a.put(r4, r0);
    }

    public void f(String r3, int r4, String r5) {
        com.yy.hiyo.wallet.monitor.a r6 = this.a.remove(r3);
        if (r6 == null) goto L6;
        com.yy.hiyo.wallet.pay.monitor.b.m(2, r6, r5);
        com.yy.hiyo.wallet.pay.monitor.b.l(r6.b, r6.a(), r4);
        r6.e();
        return;
    }

    public void g(String r2, int r3, int r4, String... r5) {
        com.yy.hiyo.wallet.monitor.a r6 = this.a.remove(r2);
        if (r6 == null) goto L6;
        com.yy.hiyo.wallet.pay.monitor.b.o(1, r6, r3, r4, com.yy.hiyo.wallet.pay.monitor.b.d(r5));
        r6.e();
        return;
    }

    public void h(String r4, String r5, int r6, String r7, int r8, String r9) {
        if (r6 != 20101) goto L5;
        r6 = 20001;
    L5:
        Map<String, b> r0 = this.b;
        if (p1.G(r5) == false) goto L8;
        String r1 = r5;
    L9:
        b r2 = r0.get(r1);
        HashMap r3 = new HashMap();
        r3.put("product_id", r4);
        r3.put("order_id", r5);
        r3.put("err_msg", r7);
        r3.put("gp_version", com.yy.hiyo.wallet.pay.monitor.b.f());
        if (r2 != null) goto L12;
        int r10 = -1;
    L13:
        r3.put("pay_use_time", String.valueOf(r10));
        r3.put("from_type", String.valueOf(r8));
        r3.put("native_pay_type", r9);
        r3.put("ab_value", com.yy.appbase.abtest.newab.a.f.getHiidoValue());
        if (PayUtils.y() == false) goto L17;
        String r11 = "pay_huawei";
    L20:
        if (r2 != null) goto L22;
        long r12 = -1;
    L23:
        i.L(r11, r12, String.valueOf(r6), r3);
        com.yy.hiyo.wallet.pay.monitor.b.j(r4, r5, 0);
        return;
    L22:
        r12 = r2.a();
        goto L23
    L17:
        if (PayUtils.z() == false) goto L19;
        r11 = "pay_xiaomi";
        goto L20
    L19:
        r11 = "pay_gp";
        goto L20
    L12:
        r10 = r2.a();
        goto L13
    L8:
        r1 = "";
        goto L9
    }

    public void i(String r5, String r6, String r7, int r8, String r9) {
        Map<String, b> r0 = this.b;
        if (p1.G(r6) == false) goto L5;
        String r1 = r6;
    L6:
        b r2 = r0.get(r1);
        HashMap r3 = new HashMap();
        r3.put("product_id", r5);
        r3.put("order_id", r6);
        r3.put("gp_order_id", r7);
        r3.put("gp_version", com.yy.hiyo.wallet.pay.monitor.b.f());
        StringBuilder r10 = new StringBuilder();
        if (r2 != null) goto L9;
        int r4 = -1;
    L10:
        r10.append(r4);
        r10.append("");
        r3.put("pay_use_time", r10.toString());
        r3.put("from_type", String.valueOf(r8));
        r3.put("native_pay_type", r9);
        r3.put("ab_value", com.yy.appbase.abtest.newab.a.f.getHiidoValue());
        if (PayUtils.y() == false) goto L14;
        String r11 = "pay_huawei";
    L17:
        if (r2 != null) goto L19;
        long r12 = -1;
    L20:
        i.L(r11, r12, "0", r3);
        com.yy.hiyo.wallet.pay.monitor.b.j(r5, r6, 0);
        return;
    L19:
        r12 = r2.a();
        goto L20
    L14:
        if (PayUtils.z() == false) goto L16;
        r11 = "pay_xiaomi";
        goto L17
    L16:
        r11 = "pay_gp";
        goto L17
    L9:
        r4 = r2.a();
        goto L10
    L5:
        r1 = "";
        goto L6
    }

    public void k(String r4) {
        i.I("google/recharge/", 0, r4);
    }

    public void l(String r4, String r5) {
        com.yy.hiyo.wallet.monitor.a r6 = this.a.get(r4);
        if (r6 == null) goto L13;
        StringBuilder r0 = new StringBuilder("revenue/cmd/");
        if (PayUtils.y() == false) goto L9;
        String r1 = "huawei/";
    L7:
        r0.append(r1);
    L11:
        r0.append(r6.b);
        i.I(r0.toString(), r6.a(), r5);
        return;
    L9:
        if (PayUtils.z() == false) goto L11;
        r1 = "xiaomi/";
        goto L7
    }

    public void n(String r6, String r7) {
        HashMap r0 = new HashMap();
        r0.put("product_id", r6);
        r0.put("order_id", r7);
        r0.put("gp_version", com.yy.hiyo.wallet.pay.monitor.b.f());
        if (PayUtils.y() == false) goto L6;
        String r1 = "pay_huawei";
    L9:
        i.L(r1 + "_start", 0, "0", r0);
        this.b.put(r7, new b(this, r6, r7));
        com.yy.hiyo.wallet.pay.monitor.b.j(r6, r7, System.currentTimeMillis());
        return;
    L6:
        if (PayUtils.z() == false) goto L8;
        r1 = "pay_xiaomi";
        goto L9
    L8:
        r1 = "pay_gp";
        goto L9
    }

    public void o() {
        Iterator r0 = new ArrayList(this.a.values()).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.hiyo.wallet.monitor.a r1 = (com.yy.hiyo.wallet.monitor.a) r0.next();
        com.yy.hiyo.wallet.pay.monitor.b.m(4, r1, "stop");
        com.yy.hiyo.wallet.pay.monitor.b.l(r1.b, r1.a(), -2);
        r1.e();
        goto L4
    L6:
        this.a.clear();
    }
}
