package com.yy.mobile.framework.revenuesdk.payservice;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.mobile.framework.revenuesdk.baseapi.PurchaseStatus;
import com.yy.mobile.framework.revenuesdk.baseapi.RevenuePurchaseState;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.GetChargeOrderStatusResult;
import com.yy.mobile.framework.revenuesdk.payapi.payload.PayloadHelper;
import com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class j implements IAppPayService, com.yy.mobile.framework.revenuesdk.baseapi.data.b, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.g {
    int a;
    int b;
    String c;
    private String d;
    private String e;
    private com.yy.mobile.framework.revenuesdk.payservice.revenueservice.i f;
    private com.yy.mobile.framework.revenuesdk.payapi.reporter.a g;
    private List<com.yy.mobile.framework.revenuesdk.payapi.b> h;
    private String i;
    private String j;
    private String k;
    private String l;

    @NonNull
    private final com.yy.mobile.framework.revenuesdk.payapi.g m;
    private final boolean n;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ long b;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.d c;
        final /* synthetic */ j d;

        a(j r1, Context r2, long r3, com.yy.mobile.framework.revenuesdk.payapi.d r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<com.yy.mobile.framework.revenuesdk.payapi.e> r0 = com.yy.mobile.framework.revenuesdk.payservice.n.b(this.a, this.b);
            this.c.a(r0);
        }
    }

    class b implements com.yy.mobile.framework.revenuesdk.baseapi.a<List<com.yy.mobile.framework.revenuesdk.payapi.bean.l>> {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a a;
        final /* synthetic */ j b;

        b(j r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(List<com.yy.mobile.framework.revenuesdk.payapi.bean.l> r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r4, String r5, com.yy.mobile.framework.revenuesdk.baseapi.c r6) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "querySkuDetails onFail code = %s, failReason = %s", new Object[]{Integer.valueOf(r4), r5});
            this.a.b(r4, r5, r6);
        }

        public void e(List<com.yy.mobile.framework.revenuesdk.payapi.bean.l> r4, com.yy.mobile.framework.revenuesdk.baseapi.c r5) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "querySkuDetails onSuccess result = %s", new Object[]{r4.toString()});
            this.a.a(r4, r5);
        }
    }

    class c implements com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a a;
        final /* synthetic */ j b;

        c(j r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(List<PurchaseInfo> r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r2, String r3, com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
            this.a.b(r2, r3, null);
        }

        public void e(List<PurchaseInfo> r3, com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
            if (r3 != null) goto L5;
        L7:
            this.a.b(301, " List size=0", null);
            return;
        L5:
            if (r3.size() <= 0) goto L7;
            this.a.a(r3.get(0), null);
        }
    }

    class d implements com.yy.mobile.framework.revenuesdk.payservice.challenge.b.a {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a a;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.request.a b;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e c;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a d;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c e;
        final /* synthetic */ long f;
        final /* synthetic */ j g;

        d(j r1, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r2, com.yy.mobile.framework.revenuesdk.payapi.request.a r3, com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e r4, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r5, com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r6, long r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.yy.mobile.framework.revenuesdk.payservice.challenge.b.a
        public void a(int r9) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onOrderProduc -- order fail！trigger risk,but verify fail! verify fail code = %d, code = %d, errMsg = %s", new Object[]{Integer.valueOf(r9), Integer.valueOf(this.a.getResponseCode()), this.a.getMessage()});
            com.yy.mobile.framework.revenuesdk.payapi.request.a r0 = this.b;
            if (r0 == null) goto L9;
            com.yy.mobile.framework.revenuesdk.baseapi.c r7 = com.yy.mobile.framework.revenuesdk.payapi.f.a.a(r0);
            PurchaseStatus r1 = PurchaseStatus.ORDER_FAIL;
            r7.w(r1);
            if ((this.b.c() instanceof com.yy.mobile.framework.revenuesdk.payapi.c) == false) goto L7;
            ((com.yy.mobile.framework.revenuesdk.payapi.c) this.b.c()).d(r1, r7);
        L7:
            this.g.c0(this.d.e(), r9, this.a.getMessage(), this.b.c(), r7);
            return;
        }

        @Override // com.yy.mobile.framework.revenuesdk.payservice.challenge.b.a
        public void b() {
            j.m(this.g, this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @Override // com.yy.mobile.framework.revenuesdk.payservice.challenge.b.a
        public void c() {
            com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = j.n(this.g).f(1022, this.b);
            r0.a(this.b);
            j.n(this.g).g(r0);
        }
    }

    class e implements com.yy.mobile.framework.revenuesdk.baseapi.a<String> {
        final /* synthetic */ long a;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;
        final /* synthetic */ String f;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.callbackresult.h g;
        final /* synthetic */ j h;

        e(j r1, long r2, com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r4, long r5, String r7, long r8, String r10, com.yy.mobile.framework.revenuesdk.payapi.callbackresult.h r11) {
            this.h = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r7;
            this.e = r8;
            this.f = r10;
            this.g = r11;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(String r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r7, String r8, com.yy.mobile.framework.revenuesdk.baseapi.c r9) {
            long r0 = System.currentTimeMillis() - this.a;
            this.b.p = j.r(this.h);
            this.b.q = j.u(this.h);
            this.b.o = this.c + "";
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r10 = this.b;
            r10.n = this.d;
            r10.d = this.e;
            r10.l = r0 + "";
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11 = this.b;
            r11.a = "9";
            r11.i = "继续完成未完成的订单失败";
            r11.b = r7 + "";
            this.b.c = "dohangJob fail,failReason:" + r8 + "data:" + this.g.a() + "sign:" + this.g.b();
            j.v(this.h).c(this.b);
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "dohangJob fail code = %d, errMsg = %s, orderid= %s, uid= %s, delay= %s, purchaseTime = %s, gpOrderId = %s", new Object[]{Integer.valueOf(r7), r8, this.f, Long.valueOf(this.e), Long.valueOf(r0), Long.valueOf(this.c), this.d});
        }

        public void e(String r6, com.yy.mobile.framework.revenuesdk.baseapi.c r7) {
            long r8 = System.currentTimeMillis() - this.a;
            this.b.p = j.r(this.h);
            this.b.q = j.u(this.h);
            this.b.o = this.c + "";
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r0 = this.b;
            r0.n = this.d;
            r0.d = this.e;
            r0.l = r8 + "";
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r1 = this.b;
            r1.a = "8";
            r1.i = "继续完成未完成的订单成功 ";
            r1.b = "0";
            r1.c = "dohangJob success";
            j.v(this.h).c(this.b);
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "dohangJob success: delay= %s, orderid= %s, uid= %s, purchaseTime = %s, gpOrderId = %s", new Object[]{Long.valueOf(r8), this.f, Long.valueOf(this.e), Long.valueOf(this.c), this.d});
        }
    }

    class f implements com.yy.mobile.framework.revenuesdk.baseapi.a<String> {
        final /* synthetic */ Activity a;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.request.a b;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.bean.h c;
        final /* synthetic */ PayType d;
        final /* synthetic */ String e;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.c f;
        final /* synthetic */ j g;

        f(j r1, Activity r2, com.yy.mobile.framework.revenuesdk.payapi.request.a r3, com.yy.mobile.framework.revenuesdk.payapi.bean.h r4, PayType r5, String r6, com.yy.mobile.framework.revenuesdk.payapi.c r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(String r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r8, String r9, com.yy.mobile.framework.revenuesdk.baseapi.c r10) {
            j.w(this.g, this.a, this.b, this.c, this.d, this.e, this.f);
        }

        public void e(String r8, com.yy.mobile.framework.revenuesdk.baseapi.c r9) {
            j.w(this.g, this.a, this.b, this.c, this.d, this.e, this.f);
        }
    }

    class g implements com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ Long c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;
        final /* synthetic */ PayType g;
        final /* synthetic */ int h;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.b i;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a j;
        final /* synthetic */ j k;

        class a implements com.yy.mobile.framework.revenuesdk.baseapi.a<String> {
            final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a a;
            final /* synthetic */ g b;

            a(g r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
            public /* bridge */ /* synthetic */ void a(String r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
                e(r1, r2);
            }

            @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
            public void b(int r4, String r5, com.yy.mobile.framework.revenuesdk.baseapi.c r6) {
                com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "doHangJobAndPayProduct onFail code=$code,failReason=$failReason", new Object[0]);
                com.yy.mobile.framework.revenuesdk.baseapi.a r0 = this.a;
                if (r0 == null) goto L6;
                r0.b(r4, r5, r6);
                return;
            }

            public void e(String r3, com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
                com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "doHangJobAndPayProduct onSuccess result=$result");
                com.yy.mobile.framework.revenuesdk.baseapi.a r0 = this.a;
                if (r0 == null) goto L6;
                r0.a(r3, r4);
                return;
            }
        }

        g(j r1, String r2, Context r3, Long r4, String r5, int r6, int r7, PayType r8, int r9, com.yy.mobile.framework.revenuesdk.baseapi.b r10, com.yy.mobile.framework.revenuesdk.baseapi.a r11) {
            this.k = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
            this.i = r10;
            this.j = r11;
        }

        public static /* synthetic */ void e(g r0, Context r1, com.yy.mobile.framework.revenuesdk.payapi.request.k r2, com.yy.mobile.framework.revenuesdk.baseapi.a r3) {
            r0.f(r1, r2, r3);
        }

        private /* synthetic */ void f(Context r4, com.yy.mobile.framework.revenuesdk.payapi.request.k r5, com.yy.mobile.framework.revenuesdk.baseapi.a r6) {
            this.k.doHangJob(r4, r5, PayType.GOOGLE_PLAY, new a(this, r6));
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(List<PurchaseInfo> r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            g(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r4, String r5, com.yy.mobile.framework.revenuesdk.baseapi.c r6) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.i("AppPayServiceImpl", "没有未消耗的订单,code=%d, failReason=%s", new Object[]{Integer.valueOf(r4), r5});
            com.yy.mobile.framework.revenuesdk.baseapi.a r0 = this.j;
            if (r0 == null) goto L6;
            r0.b(r4, r5, r6);
            return;
        }

        public void g(List<PurchaseInfo> r13, com.yy.mobile.framework.revenuesdk.baseapi.c r14) {
            PurchaseInfo r8 = j.x(this.k, this.a, r13);
            if (r8 == null) goto L5;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "有未消耗的订单，purchaseInfo=" + r8);
            final com.yy.mobile.framework.revenuesdk.payapi.request.k r15 = j.y(this.k, this.b, this.c, this.d, this.e, this.f, r8, this.g, this.h, this.i);
            r15.F(com.yy.mobile.framework.revenuesdk.baseapi.utils.g.a());
            com.yy.mobile.framework.revenuesdk.baseapi.utils.f.c r16 = com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c();
            final Context r0 = this.b;
            final com.yy.mobile.framework.revenuesdk.baseapi.a r1 = this.j;
            r16.u(new com.yy.mobile.framework.revenuesdk.payservice.k(this, r0, r15, r1), 0);
            return;
        L5:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "该商品没有未消耗的订单");
            com.yy.mobile.framework.revenuesdk.baseapi.a r17 = this.j;
            if (r17 == null) goto L10;
            r17.b(-1, "该商品没有未消耗的订单", r14);
            return;
        }
    }

    class h implements com.yy.mobile.framework.revenuesdk.baseapi.a<String> {
        final /* synthetic */ Activity a;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.request.a b;
        final /* synthetic */ PayType c;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.bean.h d;
        final /* synthetic */ String e;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.c f;
        final /* synthetic */ j g;

        h(j r1, Activity r2, com.yy.mobile.framework.revenuesdk.payapi.request.a r3, PayType r4, com.yy.mobile.framework.revenuesdk.payapi.bean.h r5, String r6, com.yy.mobile.framework.revenuesdk.payapi.c r7) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(String r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r8, String r9, com.yy.mobile.framework.revenuesdk.baseapi.c r10) {
            j.z(this.g, this.a, this.b, this.c, this.d.A, this.e, this.f);
        }

        public void e(String r8, com.yy.mobile.framework.revenuesdk.baseapi.c r9) {
            j.z(this.g, this.a, this.b, this.c, this.d.A, this.e, this.f);
        }
    }

    class i implements com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.bean.j> {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.request.d a;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a b;
        final /* synthetic */ j c;

        i(j r1, com.yy.mobile.framework.revenuesdk.payapi.request.d r2, com.yy.mobile.framework.revenuesdk.baseapi.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(com.yy.mobile.framework.revenuesdk.payapi.bean.j r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r2, String r3, com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
            this.b.b(r2, r3, null);
        }

        public void e(com.yy.mobile.framework.revenuesdk.payapi.bean.j r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
            this.a.K(r2.b);
            com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r4 = j.n(this.c).f(1061, this.a);
            r4.a(this.a);
            j.n(this.c).g(r4);
        }
    }

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.payservice.j$j, reason: collision with other inner class name */
    class C2670j implements com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a a;
        final /* synthetic */ j b;

        C2670j(j r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(List<PurchaseInfo> r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r4, String r5, com.yy.mobile.framework.revenuesdk.baseapi.c r6) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "hasHangPayJobs fail code = %d, failReason = %s", new Object[]{Integer.valueOf(r4), r5});
            this.a.b(r4, r5, r6);
        }

        public void e(List<PurchaseInfo> r4, com.yy.mobile.framework.revenuesdk.baseapi.c r5) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "hasHangPayJobs result =%s", new Object[]{r4});
            this.a.a(r4, r5);
        }
    }

    class k implements com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a a;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c b;
        final /* synthetic */ j c;

        k(j r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2, com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(List<PurchaseInfo> r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r4, String r5, com.yy.mobile.framework.revenuesdk.baseapi.c r6) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "hasHangSubscribeJob fail code = %d, failReason = %s", new Object[]{Integer.valueOf(r4), r5});
            this.a.b(r4, r5, r6);
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r7 = this.b;
            r7.a = "101";
            r7.b = r4 + "";
            this.b.c = r5;
            j.v(this.c).g(this.b);
        }

        public void e(List<PurchaseInfo> r4, com.yy.mobile.framework.revenuesdk.baseapi.c r5) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "hasHangSubscribeJob result =%s", new Object[]{r4});
            this.a.a(r4, r5);
        }
    }

    class l implements com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.bean.j> {
        final /* synthetic */ long a;
        final /* synthetic */ PayType b;
        final /* synthetic */ Context c;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a d;
        final /* synthetic */ j e;

        class a implements com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> {
            final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.bean.j a;
            final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.request.k b;
            final /* synthetic */ l c;

            /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.payservice.j$l$a$a, reason: collision with other inner class name */
            class C2671a implements com.yy.mobile.framework.revenuesdk.baseapi.a<String> {
                final /* synthetic */ a a;

                C2671a(a r1) {
                    this.a = r1;
                }

                @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
                public /* bridge */ /* synthetic */ void a(String r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
                    e(r1, r2);
                }

                @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
                public void b(int r2, String r3, com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
                    this.a.c.d.b(r2, r3, r4);
                }

                public void e(String r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
                    this.a.c.d.a(r2, r3);
                }
            }

            a(l r1, com.yy.mobile.framework.revenuesdk.payapi.bean.j r2, com.yy.mobile.framework.revenuesdk.payapi.request.k r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
            public /* bridge */ /* synthetic */ void a(List<PurchaseInfo> r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
                e(r1, r2);
            }

            @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
            public void b(int r2, String r3, com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
                this.c.d.b(r2, r3, r4);
            }

            public void e(List<PurchaseInfo> r5, com.yy.mobile.framework.revenuesdk.baseapi.c r6) {
                Iterator<PurchaseInfo> r7 = r5.iterator();
            L4:
                if (r7.hasNext() == false) goto L8;
                PurchaseInfo r8 = r7.next();
                if (com.yy.mobile.framework.revenuesdk.baseapi.utils.c.f(r8.data).equals(this.a.a) == false) goto L4;
                this.b.a0(r8);
                l r9 = this.c;
                r9.e.doHangJob(r9.c, this.b, r9.b, new C2671a(this));
                goto L4
            }
        }

        l(j r1, long r2, PayType r4, Context r5, com.yy.mobile.framework.revenuesdk.baseapi.a r6) {
            this.e = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r6;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(com.yy.mobile.framework.revenuesdk.payapi.bean.j r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r2, String r3, com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
            this.d.b(r2, r3, r4);
        }

        public void e(com.yy.mobile.framework.revenuesdk.payapi.bean.j r5, com.yy.mobile.framework.revenuesdk.baseapi.c r6) {
            com.yy.mobile.framework.revenuesdk.payapi.request.k r7 = new com.yy.mobile.framework.revenuesdk.payapi.request.k();
            r7.s(this.e.a);
            r7.W(r5.b);
            r7.G(this.a);
            r7.Z(r5.a);
            r7.Y(this.b);
            r7.F(com.yy.mobile.framework.revenuesdk.baseapi.utils.g.a());
            r7.u(j.A(this.e));
            JSONObject r0 = new JSONObject();     // Catch: JSONException -> L5
            r0.put("retryType", "2");     // Catch: JSONException -> L5
            r7.w(r0.toString());     // Catch: JSONException -> L5
        L7:
            this.e.hasHangPayJobs(this.c, r7.N(), new a(this, r5, r7));
            return;
        L5:
            e = move-exception;
            e.printStackTrace();
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", String.format(Locale.ENGLISH, "doReportPurchase Exception =%s", new Object[]{e.getMessage()}), new Object[0]);
            goto L7
        }
    }

    private class m implements com.yy.mobile.framework.revenuesdk.baseapi.a<String> {
        private com.yy.mobile.framework.revenuesdk.baseapi.a<String> a;
        private PurchaseInfo b;
        private com.yy.mobile.framework.revenuesdk.payapi.request.k c;
        final /* synthetic */ j d;

        public m(j r1, com.yy.mobile.framework.revenuesdk.payapi.request.k r2, PurchaseInfo r3, PayType r4, com.yy.mobile.framework.revenuesdk.baseapi.a<String> r5) {
            this.d = r1;
            this.b = r3;
            this.a = r5;
            this.c = r2;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("AppPayServiceImpl", "payType: " + r4);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(String r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r3, String r4, com.yy.mobile.framework.revenuesdk.baseapi.c r5) {
            if (r3 != (-20)) goto L5;
        L12:
            com.yy.mobile.framework.revenuesdk.payapi.request.k r6 = this.c;
            if (r6 != null) goto L15;
        L17:
            this.a.b(r3, "DoHangJobProxy, already reported!", r5);
            return;
        L15:
            if (r6.S() != 0) goto L17;
            this.d.consumeProduct(PayType.GOOGLE_PLAY, this.b, null);
            this.a.b(r3, "DoHangJobProxy, already reported! consumeOrder directly", null);
            return;
        L5:
            if (r3 == (-10)) goto L12;
            if (r3 == (-500)) goto L12;
            if (r3 == (-400)) goto L12;
            this.a.b(r3, r4, r5);
        }

        public void e(String r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
            this.a.a(r2, r3);
        }

        public boolean equals(Object r1) {
            return super.equals(r1);
        }

        public int hashCode() {
            return super.hashCode();
        }
    }

    private class n implements com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> {
        private com.yy.mobile.framework.revenuesdk.payapi.c a;
        private com.yy.mobile.framework.revenuesdk.payapi.request.a b;
        private PayType c;
        private String d;
        private com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c e;
        private long f;
        private String g;
        private final o h;
        private boolean i;
        final /* synthetic */ j j;

        class a implements com.yy.mobile.framework.revenuesdk.baseapi.a<PurchaseInfo> {
            final /* synthetic */ long a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;
            final /* synthetic */ int d;
            final /* synthetic */ String e;
            final /* synthetic */ n f;

            /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.payservice.j$n$a$a, reason: collision with other inner class name */
            class C2672a implements com.yy.mobile.framework.revenuesdk.baseapi.a<PurchaseInfo> {
                final /* synthetic */ long a;
                final /* synthetic */ int b;
                final /* synthetic */ String c;
                final /* synthetic */ String d;
                final /* synthetic */ a e;

                C2672a(a r1, long r2, int r4, String r5, String r6) {
                    this.e = r1;
                    this.a = r2;
                    this.b = r4;
                    this.c = r5;
                    this.d = r6;
                }

                @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
                public /* bridge */ /* synthetic */ void a(PurchaseInfo r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
                    e(r1, r2);
                }

                @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
                public void b(int r1, String r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
                }

                public void e(PurchaseInfo r7, com.yy.mobile.framework.revenuesdk.baseapi.c r8) {
                    if (com.yy.mobile.framework.revenuesdk.baseapi.utils.c.f(r7.data).equals(n.f(this.e.f).P()) == false) goto L9;
                    long r0 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.g(r7.data);
                    String r9 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.e(r7.data);
                    if (j.v(this.e.f.j) == null) goto L7;
                    n.h(this.e.f).n = r9;
                    n.h(this.e.f).o = r0 + "";
                    n.h(this.e.f).l = this.a + "";
                    n.h(this.e.f).a = "5";
                    n.h(this.e.f).i = "支付失败";
                    n.h(this.e.f).b = this.b + "";
                    n.h(this.e.f).c = "pay Fail! but hasHangPayJob-- 60s retry!, dohangProductId=" + this.c + ",current productId=" + n.f(this.e.f).P() + ",orderid:" + n.g(this.e.f) + ", gpOrderIdHas:" + r9 + ",failReason" + this.d;
                    j.v(this.e.f.j).b(n.h(this.e.f));
                L7:
                    n r10 = this.e.f;
                    j.p(r10.j, n.f(r10), r7.data, r7.signature, n.g(this.e.f), n.i(this.e.f));
                    return;
                }
            }

            a(n r1, long r2, int r4, String r5, int r6, String r7) {
                this.f = r1;
                this.a = r2;
                this.b = r4;
                this.c = r5;
                this.d = r6;
                this.e = r7;
            }

            public static /* synthetic */ void e(a r0, long r1, int r3, String r4, String r5) {
                r0.f(r1, r3, r4, r5);
            }

            private /* synthetic */ void f(long r13, int r15, String r16, String r17) {
                n r0 = this.f;
                j.q(r0.j, n.f(r0).f(), n.k(this.f), new C2672a(this, r13, r15, r16, r17));
            }

            @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
            public /* bridge */ /* synthetic */ void a(PurchaseInfo r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
                g(r1, r2);
            }

            @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
            public void b(int r1, String r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
                n.j(this.f, this.d, this.e);
            }

            public void g(PurchaseInfo r13, com.yy.mobile.framework.revenuesdk.baseapi.c r14) {
                final String r5 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.f(r13.data);
                Locale r15 = Locale.ENGLISH;
                com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format(r15, "---PayCallbackProxy, pay onFail--hasHangPayJob: requestTime = %s, delay = %s, uid = %s, orderid = %s, dohangProductId = %s", new Object[]{Long.valueOf(n.e(this.f)), this.a + "", Long.valueOf(n.f(this.f).q()), n.g(this.f), r5}));
                if (r5.equals(n.f(this.f).P()) == false) goto L8;
                com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format(r15, "---PayCallbackProxy, pay onFail--hasHangPayJob, dohangProductId = productId, start to reportPurchase", new Object[0]));
                long r0 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.g(r13.data);
                String r16 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.e(r13.data);
                if (j.v(this.f.j) == null) goto L7;
                n.h(this.f).n = r16;
                n.h(this.f).o = r0 + "";
                n.h(this.f).l = this.a + "";
                n.h(this.f).a = "5";
                n.h(this.f).i = "支付失败";
                n.h(this.f).b = this.b + "";
                n.h(this.f).c = "pay Fail! but hasHangPayJob, dohangProductId=" + r5 + ",current productId=" + n.f(this.f).P() + ",orderid:" + n.g(this.f) + ", gpOrderIdHas:" + r16 + ",failReason" + this.c;
                j.v(this.f.j).b(n.h(this.f));
            L7:
                n r17 = this.f;
                j.p(r17.j, n.f(r17), r13.data, r13.signature, n.g(this.f), n.i(this.f));
                return;
            L8:
                com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format(r15, "---PayCallbackProxy, pay onFail--no hasHangPayJob: requestTime = %s, delay = %s, uid = %s, orderid = %s, dohangProductId = %s", new Object[]{Long.valueOf(n.e(this.f)), this.a + "", Long.valueOf(n.f(this.f).q()), n.g(this.f), r5}));
                n.j(this.f, this.d, this.e);
                com.yy.mobile.framework.revenuesdk.baseapi.utils.f.c r18 = com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c();
                final long r2 = this.a;
                final int r4 = this.b;
                final String r6 = this.c;
                r18.u(new com.yy.mobile.framework.revenuesdk.payservice.l(this, r2, r4, r5, r6), 60000);
            }
        }

        public n(j r2, PayType r3, String r4, com.yy.mobile.framework.revenuesdk.payapi.request.a r5, String r6, com.yy.mobile.framework.revenuesdk.payapi.c r7) {
            this.j = r2;
            this.d = "";
            this.h = new o();
            this.i = false;
            this.c = r3;
            if (r4 == null) goto L5;
            this.d = r4;
        L5:
            this.f = System.currentTimeMillis();
            this.b = r5;
            this.a = r7;
            this.g = r6;
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r8 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
            this.e = r8;
            r8.e = r5.K();
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r9 = this.e;
            r9.d = r5.q();
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r10 = this.e;
            r10.m = this.d;
            r10.p = j.r(r2);
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11 = this.e;
            r11.q = j.u(r2);
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r12 = this.e;
            r12.t = r5.p();
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r13 = this.e;
            r13.r = j.o(r2);
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r14 = this.e;
            r14.u = PayMethodFactory.enablePaymentFailureRetries.a();
        }

        static /* synthetic */ long e(n r2) {
            return r2.f;
        }

        static /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.request.a f(n r0) {
            return r0.b;
        }

        static /* synthetic */ String g(n r0) {
            return r0.d;
        }

        static /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c h(n r0) {
            return r0.e;
        }

        static /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.c i(n r0) {
            return r0.a;
        }

        static /* synthetic */ void j(n r0, int r1, String r2) {
            r0.l(r1, r2);
        }

        static /* synthetic */ PayType k(n r0) {
            return r0.c;
        }

        private void l(int r10, String r11) {
            String r12 = "pay fail! failReason:" + r11;
            if (this.a == null) goto L10;
            com.yy.mobile.framework.revenuesdk.baseapi.c r0 = com.yy.mobile.framework.revenuesdk.payapi.f.a.a(this.b);
            if (this.c != PayType.GOOGLE_PLAY) goto L8;
            if (r10 != 1) goto L8;
            PurchaseStatus r2 = PurchaseStatus.PAY_CANCEL;
        L9:
            r0.w(r2);
            this.a.d(r2, r0);
            this.a.b(r10, r12, r0);
        L8:
            r2 = PurchaseStatus.PAY_FAIL;
        L10:
            long r3 = System.currentTimeMillis();
            long r4 = this.f;
            long r5 = r3 - r4;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format(Locale.ENGLISH, "---PayCallbackProxy, pay onFail: requestTime = %s, delay = %s, uid = %s, orderid = %s", new Object[]{Long.valueOf(r4), r5 + "", Long.valueOf(this.b.q()), this.d}));
            if (j.v(this.j) == null) goto L14;
            this.e.l = r5 + "";
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r1 = this.e;
            r1.a = "5";
            r1.i = "支付失败";
            r1.b = r10 + "";
            this.e.c = r12;
            j.v(this.j).b(this.e);
            this.e.a = "101";
            j.v(this.j).g(this.e);
            return;
        }

        private com.yy.mobile.framework.revenuesdk.payapi.c m(boolean r1) {
            if (r1 == false) goto L5;
            return this.a;
        L5:
            return this.h;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(Object r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            n((PurchaseInfo) r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r13, String r14, com.yy.mobile.framework.revenuesdk.baseapi.c r15) {
            if (this.c != PayType.GOOGLE_PLAY) goto L12;
            long r6 = System.currentTimeMillis() - this.f;
            j.q(this.j, this.b.f(), this.c, new a(this, r6, r13, r14, r13, r14));
            if (r15 == null) goto L7;
            int r7 = r15.g();
        L8:
            if (r15 == null) goto L10;
            String r16 = r15.h();
        L11:
            String r9 = r16;
            com.yy.mobile.framework.revenuesdk.payapi.trace.a r17 = com.yy.mobile.framework.revenuesdk.payapi.trace.a.a;
            r17.f(this.b, null, this.d, null, r13, r7, r14, r9);
            r17.e(this.b, r13, null);
            return;
        L10:
            r16 = "";
            goto L11
        L7:
            r7 = 0;
            goto L8
        L12:
            l(r13, r14);
        }

        @Override // com.yy.mobile.framework.revenuesdk.payapi.c
        public void c() {
            if (this.a == null) goto L6;
            com.yy.mobile.framework.revenuesdk.baseapi.c r0 = com.yy.mobile.framework.revenuesdk.payapi.f.a.a(this.b);
            PurchaseStatus r1 = PurchaseStatus.PAY_START;
            r0.w(r1);
            this.a.d(r1, r0);
            this.a.c();
        L6:
            if (this.b.O() != PayType.GOOGLE_PLAY) goto L8;
            com.yy.mobile.framework.revenuesdk.payapi.bean.j r2 = new com.yy.mobile.framework.revenuesdk.payapi.bean.j(com.yy.mobile.framework.revenuesdk.baseapi.utils.c.b(this.g));
            r2.c = this.b.q();
            r2.d = PurchaseStatus.PAY_START.getCode();
            r2.a = this.b.P();
            r2.b = this.d;
            r2.e = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.d(this.g);
            com.yy.mobile.framework.revenuesdk.payapi.purchasestatus.c.n(this.b.f(), r2);
        L8:
            long r3 = System.currentTimeMillis();
            long r4 = this.f;
            long r5 = r3 - r4;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format(Locale.ENGLISH, "---PayCallbackProxy-onPayStart: requestTime = %s, delay = %s, uid = %s, orderid = %s", new Object[]{Long.valueOf(r4), r5 + "", Long.valueOf(this.b.q()), this.d}));
            if (j.v(this.j) == null) goto L11;
            this.e.l = r5 + "";
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r6 = this.e;
            r6.a = "3";
            r6.i = "支付页面被拉起";
            r6.b = "0";
            r6.c = "start pay---Pull up the payment page";
            j.v(this.j).d(this.e);
        L11:
            com.yy.mobile.framework.revenuesdk.payapi.trace.a.a.i(this.b, j.s(this.j), j.t(this.j), this.d);
        }

        @Override // com.yy.mobile.framework.revenuesdk.payapi.c
        public void d(PurchaseStatus r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
            com.yy.mobile.framework.revenuesdk.baseapi.c r4 = com.yy.mobile.framework.revenuesdk.payapi.f.a.a(this.b);
            r4.w(r2);
            this.a.d(r2, r4);
        }

        public void n(PurchaseInfo r29, com.yy.mobile.framework.revenuesdk.baseapi.c r30) {
            long r11 = System.currentTimeMillis() - this.f;
            PayType r1 = this.c;
            PayType r2 = PayType.GOOGLE_PLAY;
            if (r1 != r2) goto L12;
            if (r29 != null) goto L6;
            String r3 = "";
        L7:
            String r4 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.f(r3);
            boolean r8 = r4.equals(this.b.P());
            if (this.i == false) goto L10;
            r8 = false;
        L11:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.c("AppPayServiceImpl", "returnProductId = %s,productId = %s,needCallRealCallback = %s, alreadyCallOnSuccess = %s", new Object[]{r4, this.b.P(), String.valueOf(r8), String.valueOf(this.i)});
        L13:
            com.yy.mobile.framework.revenuesdk.baseapi.c r5 = com.yy.mobile.framework.revenuesdk.payapi.f.a.a(this.b);
            if (r29 == null) goto L22;
            r5.x(r29.revenuePurchaseState);
            PurchaseStatus r9 = PurchaseStatus.PAY_SUCCESS;
            r5.w(r9);
            if (this.c != r2) goto L21;
            long r16 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.g(r29.data);
            String r6 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.e(r29.data);
            if (this.b.O() != r2) goto L20;
            com.yy.mobile.framework.revenuesdk.payapi.bean.j r7 = new com.yy.mobile.framework.revenuesdk.payapi.bean.j(com.yy.mobile.framework.revenuesdk.baseapi.utils.c.b(this.g));
            r7.c = this.b.q();
            r7.d = r9.getCode();
            r7.a = this.b.P();
            r7.b = this.d;
            r7.e = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.d(this.g);
            r7.f = r29.revenuePurchaseState;
            r7.g = r6;
            com.yy.mobile.framework.revenuesdk.payapi.purchasestatus.c.n(this.b.f(), r7);
            PayloadHelper r10 = PayloadHelper.a;
            PayloadHelper.j(new PayloadHelper.c.a().f(this.g).g(this.b.P()).c(this.b.f()).h(Long.valueOf(this.b.q())).d(r6).b(Arrays.asList(new PayloadHelper.CacheSource[]{PayloadHelper.CacheSource.Sp})).a());
        L20:
            j.p(this.j, this.b, r29.data, r29.signature, this.d, m(r8));
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format(Locale.ENGLISH, "pay success, start to reportPurchase! ---PayCallbackProxy requestTime =%s , Uid =%s, OrderId =%s", new Object[]{Long.valueOf(this.f), Long.valueOf(this.b.q()), this.d}));
            r5.o(r6);
            r5.u(r29.data);
            r5.v(r29.signature);
            String r12 = r6;
            long r13 = r16;
            r11 = r11;
        L23:
            m(r8).d(PurchaseStatus.PAY_SUCCESS, r5);
            com.yy.mobile.framework.revenuesdk.payservice.n.c(this.b.f(), this.b.q(), this.b.P());
            if (r30 == null) goto L26;
            int r14 = r30.g();
        L27:
            if (r30 == null) goto L29;
            String r17 = r30.h();
        L30:
            com.yy.mobile.framework.revenuesdk.payapi.trace.a r15 = com.yy.mobile.framework.revenuesdk.payapi.trace.a.a;
            long r26 = r13;
            String r18 = r12;
            r15.f(this.b, r29, this.d, r12, 0, r14, "", r17);
            r15.e(this.b, 0, r18);
            if (j.v(this.j) == null) goto L42;
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r19 = this.e;
            r19.n = r18;
            r19.o = r26 + "";
            this.e.l = r11 + "";
            com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r20 = this.e;
            r20.a = "4";
            r20.i = "支付成功";
            r20.b = "0";
            if (r29 != null) goto L35;
            r20.c = "fail";
        L40:
            j.v(this.j).b(this.e);
            return;
        L35:
            if (r29.revenuePurchaseState != RevenuePurchaseState.PENDING) goto L37;
            String r110 = "pending";
        L38:
            r20.c = r110;
            goto L40
        L37:
            r110 = "pay success!";
            goto L38
        L42:
            return;
        L29:
            r17 = "";
            goto L30
        L26:
            r14 = 0;
            goto L27
        L21:
            com.yy.mobile.framework.revenuesdk.payapi.callback.e.d(m(r8), this.g, r5, "pay success!");
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format(Locale.ENGLISH, "---PayCallbackProxy-pay-onSuccess: requestTime = %s, delay = %s, Uid =%s, OrderId =%s", new Object[]{Long.valueOf(this.f), r11 + "", Long.valueOf(this.b.q()), this.d}));
        L22:
            r12 = "";
            r13 = 0;
            goto L23
        L10:
            this.i = true;
            goto L11
        L6:
            r3 = r29.data;
            goto L7
        L12:
            r8 = true;
            goto L13
        }
    }

    public j(int r2, int r3, String r4, String r5, String r6, String r7, boolean r8, com.yy.mobile.framework.revenuesdk.baseapi.data.c r9, com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r10, @NonNull com.yy.mobile.framework.revenuesdk.payapi.g r11, boolean r12, boolean r13, boolean r14) {
        this.c = "";
        this.d = "";
        this.e = "";
        this.h = new ArrayList();
        this.i = "";
        this.k = "";
        this.l = "";
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.j = r5;
        this.d = r6;
        this.e = r7;
        this.f = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.i(r2, r9, this);
        this.g = new com.yy.mobile.framework.revenuesdk.payservice.reporter.a(r10, r5, r4);
        this.m = r11;
        PayMethodFactory.enablePaymentFailureRetries.b(r12);
        com.yy.mobile.framework.revenuesdk.payservice.m.b(r13);
        this.n = r14;
    }

    static /* synthetic */ String A(j r0) {
        return r0.j;
    }

    private boolean B(com.yy.mobile.framework.revenuesdk.payapi.request.l r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2) {
        if (r1 == null) goto L5;
        if (r2 == null) goto L5;
        return true;
    L5:
        return false;
    }

    private void C(final com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r18, final com.yy.mobile.framework.revenuesdk.payapi.request.a r19, @Nullable final com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e r20, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r21, com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r22, long r23) {
        if (r18.isSuccess() == false) goto L25;
        if (r19 == null) goto L25;
        if (r20 == null) goto L25;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "onOrderProduct --- order sucess! orderid = %s ,uid = %s , mDelay = %d", new Object[]{r20.b(), Long.valueOf(r19.q()), Long.valueOf(r23)});
        String r11 = r20.c();
        String r1 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.b(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.d(r11);
        final com.yy.mobile.framework.revenuesdk.baseapi.c r3 = com.yy.mobile.framework.revenuesdk.payapi.f.a.a(r19);
        PurchaseStatus r12 = PurchaseStatus.ORDER_SUCCESS;
        r3.w(r12);
        r3.p(r20.b());
        r3.n(r1);
        r3.q(r11);
        if (r19.O() != PayType.PAYTM_PAY) goto L13;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L11;
        ((com.yy.mobile.framework.revenuesdk.payapi.c) r19.c()).a(r20, r3);
    L23:
        if (this.g == null) goto L44;
        r22.a = "1";
        r22.i = "支付下单成功";
        r22.b = r18.getResponseCode() + "";
        r22.c = "order success!" + r18.getMessage();
        this.g.i(r22);
        return;
    L44:
        return;
    L11:
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new com.yy.mobile.framework.revenuesdk.payservice.h(r19, r20, r3));
        goto L23
    L13:
        if (r19.O() != PayType.GOOGLE_PLAY) goto L15;
        com.yy.mobile.framework.revenuesdk.payapi.bean.j r13 = new com.yy.mobile.framework.revenuesdk.payapi.bean.j(r1);
        r13.c = r19.q();
        r13.d = r12.getCode();
        r13.a = r19.P();
        r13.b = r20.b();
        r13.e = r2;
        com.yy.mobile.framework.revenuesdk.payapi.purchasestatus.c.n(r19.f(), r13);
        PayloadHelper r4 = PayloadHelper.a;
        PayloadHelper.j(new PayloadHelper.c.a().f(r11).g(r19.P()).c(r19.f()).h(Long.valueOf(r19.q())).e(r20.b()).b(Arrays.asList(new PayloadHelper.CacheSource[]{PayloadHelper.CacheSource.Memory})).a());
    L15:
        com.yy.mobile.framework.revenuesdk.payapi.c r14 = (com.yy.mobile.framework.revenuesdk.payapi.c) r19.c();
        if (r14 == null) goto L18;
        r14.d(r12, r3);
    L18:
        Context r5 = r19.f();
        if ((r5 instanceof Activity) == false) goto L21;
        u0((Activity) r5, r19, r19.O(), r19.P(), r11, new n(this, r19.O(), r20.b(), r19, r11, r14));
        goto L23
    L21:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "dealOnOrderInter -- context error!", new Object[0]);
        Log.e("AppPayServiceImpl", "dealOnOrderInter -- context error!");
    L25:
        if (r19 == null) goto L28;
        if (r20 == null) goto L28;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onOrderProduct -- order fail! orderid = %s ,uid = %s , mDelay = %d, code = %d, errMsg = %s", new Object[]{r20.b(), Long.valueOf(r19.q()), Long.valueOf(r23), Integer.valueOf(r18.getResponseCode()), r18.getMessage()});
    L29:
        if (r19 == null) goto L46;
        final com.yy.mobile.framework.revenuesdk.baseapi.c r6 = com.yy.mobile.framework.revenuesdk.payapi.f.a.a(r19);
        PurchaseStatus r0 = PurchaseStatus.ORDER_FAIL;
        r6.w(r0);
        if (r19.O() != PayType.PAYTM_PAY) goto L37;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L35;
        ((com.yy.mobile.framework.revenuesdk.payapi.c) r19.c()).b(r18.getResponseCode(), r18.getMessage(), null);
        goto L37
    L35:
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new com.yy.mobile.framework.revenuesdk.payservice.i(r19, r18, r6));
    L37:
        com.yy.mobile.framework.revenuesdk.payapi.c r7 = (com.yy.mobile.framework.revenuesdk.payapi.c) r19.c();
        if (r7 == null) goto L40;
        r7.d(r0, r6);
    L40:
        c0(r21.e(), r18.getResponseCode(), r18.getMessage(), r19.c(), r6);
        String r8 = "order fail, failReason:" + r18.getMessage();
        if (this.g == null) goto L47;
        r22.a = "2";
        r22.i = "支付下单失败";
        r22.b = r18.getResponseCode() + "";
        r22.c = r8;
        this.g.i(r22);
        r22.a = "101";
        r22.i = "购买业务失败";
        this.g.g(r22);
        return;
    L47:
        return;
    L46:
        return;
    L28:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onOrderProduc -- order fail ! code = %d, errMsg = %s", new Object[]{Integer.valueOf(r18.getResponseCode()), r18.getMessage()});
        goto L29
    }

    private void D(com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r2) {
        r2.b = "-1";
        r2.a = "101";
        this.g.g(r2);
        r2.a = "9";
        r2.i = "继续完成未完成的订单失败";
        this.g.c(r2);
    }

    private void E(@NonNull Activity r19, @NonNull com.yy.mobile.framework.revenuesdk.payapi.request.a r20, @NonNull com.yy.mobile.framework.revenuesdk.payapi.bean.h r21, @NonNull PayType r22, String r23, com.yy.mobile.framework.revenuesdk.payapi.c r24) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "---doOrderRequest---");
        if (B(r20, r24) == true) goto L5;
        return;
    L5:
        long r7 = System.currentTimeMillis();
        if (isSupported(r19, r22) == true) goto L9;
        com.yy.mobile.framework.revenuesdk.baseapi.c r1 = com.yy.mobile.framework.revenuesdk.payapi.f.a.a(r20);
        r1.y(r20.i());
        r1.t(r20.P());
        r1.w(PurchaseStatus.ORDER_FAIL);
        IPayMethod.Status r2 = IPayMethod.Status.NOT_SUPPORT;
        r24.b(r2.getCode(), r2.getMessage(), r1);
        return;
    L9:
        r20.v(r19);
        r20.t(r24);
        r20.Z(r22.getChannel());
        r20.a0(r22.getMethod());
        r20.f0(r21.e.doubleValue());
        r20.c0(r21.A);
        r20.V(r21.a);
        r20.w(p0(r20.g(), "sdkVersion", "4.2.2", true));
        this.k = r22.getChannel();
        this.l = r22.getMethod();
        com.yy.mobile.framework.revenuesdk.payapi.request.a r3 = com.yy.mobile.framework.revenuesdk.payapi.request.a.F.a(r20);
        r3.Z(r22.getChannel());
        r3.a0(r22.getMethod());
        r3.f0(r21.e.doubleValue());
        r3.c0(r21.A);
        r3.V(r21.a);
        r3.b0(r22);
        r3.c0(r20.P());
        r3.X(r20.K());
        r3.g0(r20.U());
        r3.Y(r20.L());
        r3.d0(r20.Q());
        r3.e0(r20.R());
        r3.w(r20.g());
        r3.z(r7);
        r3.E(r20.o());
        r3.F(r20.p());
        r3.X(r20.K());
        com.yy.mobile.framework.revenuesdk.baseapi.b r4 = r20.o();
        if (r4 == null) goto L14;
        String r5 = r4.a();
        if (r5 == null) goto L14;
        r3.D(r5);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "doOrderRequest---newToken:" + r5);
    L14:
        r3.V(r20.I());
        if (r22 == PayType.GOOGLE_PLAY) goto L17;
    L19:
        r3.W(r20.J());
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "doOrderRequest---reqParams:" + r3.O() + " " + r3.U() + " " + r3.I() + "requestTime:" + r7 + "--uid:" + r3.q() + "--productId:" + r3.P());
        String r9 = r3.P();
        long r11 = r3.i();
        PurchaseStatus r6 = PurchaseStatus.ORDER_START;
        com.yy.mobile.framework.revenuesdk.baseapi.c r8 = new com.yy.mobile.framework.revenuesdk.baseapi.c(null, r9, null, r11, null, null, null, null, r6);
        com.yy.mobile.framework.revenuesdk.payapi.f.a.c(r3, r8);
        r24.d(r6, r8);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r10 = this.f.f(1022, r20);
        r10.a(r3);
        this.f.g(r10);
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r12 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        r12.e = r20.K();
        r12.d = r20.q();
        r12.t = r20.p();
        r12.r = this.i;
        r12.p = this.d;
        r12.q = this.e;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "doOrderRequest---mServiceName:" + r12.p + "---mFunctionName" + r12.q);
        com.yy.mobile.framework.revenuesdk.payapi.reporter.a r13 = this.g;
        if (r13 == null) goto L22;
        r12.a = "0";
        r12.i = "支付请求";
        r12.b = "0";
        r12.c = "doOrderRequest";
        r13.h(r12);
    L22:
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.h(r23);
        com.yy.mobile.framework.revenuesdk.payapi.trace.a.a.h(r20);
        return;
    L17:
        if (r20.U() == 0) goto L19;
        int r14 = r20.r();
        r20.H(r14);
        r3.H(r14);
        goto L19
    }

    private void F(com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r5, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r6, com.yy.mobile.framework.revenuesdk.payapi.request.l r7) {
        if (r5 == null) goto L7;
        if (r6 == null) goto L8;
        if (r7 == null) goto L9;
        r5.l = (System.currentTimeMillis() - r7.i()) + "";
        r5.p = this.d;
        r5.q = this.e;
        r5.r = this.i;
        r5.s = r7.p();
        return;
    L9:
        return;
    L8:
        return;
    }

    private PurchaseInfo G(@Nullable String r4, List<PurchaseInfo> r5) {
        Iterator<PurchaseInfo> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L11;
        PurchaseInfo r0 = r6.next();
        if (TextUtils.equals(r4, new JSONObject(r0.data).optString("productId")) == false) goto L4;
        return r0;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L4
    L11:
        return null;
    }

    private com.yy.mobile.framework.revenuesdk.payapi.request.k H(Context r3, Long r4, String r5, int r6, int r7, PurchaseInfo r8, PayType r9, int r10, com.yy.mobile.framework.revenuesdk.baseapi.b r11) {
        com.yy.mobile.framework.revenuesdk.payapi.request.k r12 = new com.yy.mobile.framework.revenuesdk.payapi.request.k();
        r12.G(r4.longValue());
        r12.D(r5);
        r12.s(this.a);
        r12.b0(0);
        r12.H(r6);
        r12.T(r7);
        r12.u(this.j);
        r12.a0(r8);
        r12.Y(r9);
        r12.d0(r10);
        r12.E(r11);
        return r12;
    }

    @Nullable
    private <T> T I(Class<T> r1, @NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r2) {
        Object r3 = r2.b();
        if (r3 != null) goto L5;
        return null;
    L5:
        return r1.cast(r3);
    }

    private boolean J(Context r2, PayType r3, com.yy.mobile.framework.revenuesdk.baseapi.a<PurchaseInfo> r4) {
        return hasHangPayJobs(r2, r3, new c(this, r4));
    }

    private void K(Context r15, PayType r16, String r17, Long r18, String r19, int r20, int r21, int r22, com.yy.mobile.framework.revenuesdk.baseapi.b r23, com.yy.mobile.framework.revenuesdk.baseapi.a<String> r24) {
        PayType r12 = PayType.GOOGLE_PLAY;
        if (r16 != r12) goto L5;
        hasHangPayJobs(r15, r12, new g(this, r17, r15, r18, r19, r20, r21, r16, r22, r23, r24));
        return;
    L5:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "该支付方式没有处理卡单流程");
        if (r24 == null) goto L10;
        r24.b(-1, "该支付方式没有处理卡单流程", null);
        return;
    }

    private static /* synthetic */ void L(com.yy.mobile.framework.revenuesdk.payapi.request.a r0, com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
        ((com.yy.mobile.framework.revenuesdk.payapi.c) r0.c()).a(r1, r2);
    }

    private static /* synthetic */ void M(com.yy.mobile.framework.revenuesdk.payapi.request.a r1, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
        ((com.yy.mobile.framework.revenuesdk.payapi.c) r1.c()).b(r2.getResponseCode(), r2.getMessage(), r3);
    }

    private /* synthetic */ void N(com.yy.mobile.framework.revenuesdk.payapi.bean.a r1) {
        U(r1);
    }

    private /* synthetic */ void O(com.yy.mobile.framework.revenuesdk.payapi.bean.c r1) {
        W(r1);
    }

    private /* synthetic */ void P(com.yy.mobile.framework.revenuesdk.payapi.bean.e r1) {
        Y(r1);
    }

    private static /* synthetic */ void Q(com.yy.mobile.framework.revenuesdk.baseapi.a r0, int r1, String r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
        r0.b(r1, r2, r3);
    }

    private static /* synthetic */ void R(com.yy.mobile.framework.revenuesdk.baseapi.a r0, Object r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ Unit S(String r13, JSONObject r14, com.yy.mobile.framework.revenuesdk.payapi.request.a r15, String r16, String r17, com.yy.mobile.framework.revenuesdk.payapi.c r18, PayloadHelper.b r19) {
        String r4 = "";
        if (r19 != null) goto L21;
        String r7 = r13;
    L17:
        q0(r15, r7, r16, r17, r4, r18);
        return null;
    L21:
        r14.put("developerPayload", r19.b());     // Catch: JSONException -> L12
        if (r14.has("chOrderId") == true) goto L7;
        r14.put("chOrderId", r19.a());     // Catch: JSONException -> L12
    L7:
        String r2 = r14.toString();     // Catch: JSONException -> L12
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("AppPayServiceImpl", "ReportPurchase read payload success");     // Catch: JSONException -> L10
        r4 = PayloadHelper.a.g(r19);     // Catch: JSONException -> L10
    L15:
        r7 = r2;
    L10:
        e = e;
    L14:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("AppPayServiceImpl", "ReportPurchase parse payload err: " + e.getMessage(), e);
    L12:
        e = e;
        r2 = r13;
        goto L14
    }

    private /* synthetic */ Unit T(String r6, JSONObject r7, com.yy.mobile.framework.revenuesdk.payapi.request.k r8, String r9, PayloadHelper.b r10) {
        String r2 = "";
        if (r10 != null) goto L13;
    L11:
        r0(r8, r6, r9, r2);
        return null;
    L13:
        r7.put("developerPayload", r10.b());     // Catch: JSONException -> L9
        if (r7.has("chOrderId") == true) goto L7;
        r7.put("chOrderId", r10.a());     // Catch: JSONException -> L9
    L7:
        r6 = r7.toString();     // Catch: JSONException -> L9
        r2 = PayloadHelper.a.g(r10);     // Catch: JSONException -> L9
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "ReportPurchaseOnDoHangJob read payload success %s", new Object[]{r6});     // Catch: JSONException -> L9
    L9:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("AppPayServiceImpl", "ReportPurchaseOnDoHangJob parse payload err: " + e.getMessage(), e);
        goto L11
    }

    private void U(@NonNull com.yy.mobile.framework.revenuesdk.payapi.bean.a r3) {
        Iterator<com.yy.mobile.framework.revenuesdk.payapi.b> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().c(r3);
        goto L4
    }

    private void V(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r3) {
        final com.yy.mobile.framework.revenuesdk.payapi.bean.a r4 = (com.yy.mobile.framework.revenuesdk.payapi.bean.a) I(com.yy.mobile.framework.revenuesdk.payapi.bean.a.class, r3);
        if (r4 != null) goto L6;
        return;
    L6:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L8;
        U(r4);
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new com.yy.mobile.framework.revenuesdk.payservice.a(this, r4));
    }

    private void W(@NonNull com.yy.mobile.framework.revenuesdk.payapi.bean.c r3) {
        Iterator<com.yy.mobile.framework.revenuesdk.payapi.b> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(r3);
        goto L4
    }

    private void X(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r3) {
        final com.yy.mobile.framework.revenuesdk.payapi.bean.c r4 = (com.yy.mobile.framework.revenuesdk.payapi.bean.c) I(com.yy.mobile.framework.revenuesdk.payapi.bean.c.class, r3);
        if (r4 != null) goto L6;
        return;
    L6:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L8;
        W(r4);
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new com.yy.mobile.framework.revenuesdk.payservice.d(this, r4));
    }

    private void Y(@NonNull com.yy.mobile.framework.revenuesdk.payapi.bean.e r3) {
        Iterator<com.yy.mobile.framework.revenuesdk.payapi.b> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().b(r3);
        goto L4
    }

    private void Z(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r3) {
        final com.yy.mobile.framework.revenuesdk.payapi.bean.e r4 = (com.yy.mobile.framework.revenuesdk.payapi.bean.e) I(com.yy.mobile.framework.revenuesdk.payapi.bean.e.class, r3);
        if (r4 != null) goto L6;
        return;
    L6:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L8;
        Y(r4);
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new com.yy.mobile.framework.revenuesdk.payservice.c(this, r4));
    }

    private void a0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r8) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r8.a();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "---onErrorRespone---");
        if (r0 == null) goto L6;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "---onErrorRespone---onFail：" + r8.getResponseCode());
        c0("", r8.getResponseCode(), r8.getMessage(), ((com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c()).c(), null);
        return;
    }

    private void b0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r11) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r11.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.b r1 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.b) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.b.class, r11);
        if (r0 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.payapi.request.l r2 = (com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c();
        if (r11.isSuccess() == false) goto L8;
        if (r1 == null) goto L8;
        o0(r2, r1, null);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onExchangeCurrency success");
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onExchangeCurrency fail code = %d, errMsg = %s", new Object[]{Integer.valueOf(r11.getResponseCode()), r11.getMessage()});
        c0("", r11.getResponseCode(), r11.getMessage(), r2.c(), null);
        return;
    }

    public static /* synthetic */ Unit c(j r0, String r1, JSONObject r2, com.yy.mobile.framework.revenuesdk.payapi.request.a r3, String r4, String r5, com.yy.mobile.framework.revenuesdk.payapi.c r6, PayloadHelper.b r7) {
        return r0.S(r1, r2, r3, r4, r5, r6, r7);
    }

    private void d0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r12) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r12.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.a r1 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.a) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.a.class, r12);
        if (r0 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.payapi.request.l r2 = (com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c();
        if (r12.isSuccess() == false) goto L8;
        if (r1 == null) goto L8;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onGetChargeCouponDiscount success");
        o0(r2, r1, null);
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onGetChargeCouponDiscount fail code = %d, errMsg = %s", new Object[]{Integer.valueOf(r12.getResponseCode()), r12.getMessage()});
        c0(r0.e(), r12.getResponseCode(), r12.getMessage(), r2.c(), null);
        return;
    }

    public static /* synthetic */ Unit e(j r0, String r1, JSONObject r2, com.yy.mobile.framework.revenuesdk.payapi.request.k r3, String r4, PayloadHelper.b r5) {
        return r0.T(r1, r2, r3, r4, r5);
    }

    private void e0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r11) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r11.a();
        GetChargeOrderStatusResult r1 = (GetChargeOrderStatusResult) I(GetChargeOrderStatusResult.class, r11);
        if (r0 == null) goto L12;
        com.yy.mobile.framework.revenuesdk.payapi.request.l r2 = (com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c();
        if (r11.isSuccess() == false) goto L8;
        if (r1 == null) goto L8;
        o0(r2, r1, null);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onGetChargeOrderStatus success");
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onGetChargeOrderStatus fail code = %d, errMsg = %s", new Object[]{Integer.valueOf(r11.getResponseCode()), r11.getMessage()});
        if (r2 == null) goto L14;
        c0("", r11.getResponseCode(), r11.getMessage(), r2.c(), null);
        return;
    L14:
        return;
    }

    public static /* synthetic */ void f(j r0, com.yy.mobile.framework.revenuesdk.payapi.bean.a r1) {
        r0.N(r1);
    }

    private void f0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r12) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r12.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.c r1 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.c) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.c.class, r12);
        if (r0 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.payapi.request.l r2 = (com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c();
        if (r12.isSuccess() == false) goto L8;
        if (r1 == null) goto L8;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onGetHasChargeInActivity success");
        o0(r2, r1, null);
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onGetHasChargeInActivity fail code = %d, errMsg = %s", new Object[]{Integer.valueOf(r12.getResponseCode()), r12.getMessage()});
        c0(r0.e(), r12.getResponseCode(), r12.getMessage(), r2.c(), null);
        return;
    }

    public static /* synthetic */ void g(com.yy.mobile.framework.revenuesdk.payapi.request.a r0, com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
        L(r0, r1, r2);
    }

    private void g0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r12) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r12.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.j r1 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.j) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.j.class, r12);
        if (r0 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.payapi.request.l r2 = (com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c();
        if (r12.isSuccess() == false) goto L8;
        if (r1 == null) goto L8;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onGetUserCouponStore success");
        o0(r2, r1, null);
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onGetUserCouponStore fail code = %d, errMsg = %s", new Object[]{Integer.valueOf(r12.getResponseCode()), r12.getMessage()});
        c0(r0.e(), r12.getResponseCode(), r12.getMessage(), r2.c(), null);
        return;
    }

    public static /* synthetic */ void h(com.yy.mobile.framework.revenuesdk.baseapi.a r0, Object r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
        R(r0, r1, r2);
    }

    private void h0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r15) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r5 = r15.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e r9 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e.class, r15);
        if (r5 == null) goto L14;
        com.yy.mobile.framework.revenuesdk.payapi.request.a r10 = (com.yy.mobile.framework.revenuesdk.payapi.request.a) r5.c();
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        long r0 = 0;
        if (r10 == null) goto L7;
        r11.e = r10.K();
        r11.d = r10.q();
        r0 = System.currentTimeMillis() - r10.i();
        r11.l = r0 + "";
        r11.p = this.d;
        r11.q = this.e;
    L7:
        long r7 = r0;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onOrderProduct---mDefalutServiceName:" + this.d + "---mDefalutFunctionName:" + this.e + "---mServiceName:" + r11.p + "---mFunctionName:" + r11.q);
        if (r9 == null) goto L10;
        r11.m = r9.b();
    L10:
        com.yy.mobile.framework.revenuesdk.payservice.challenge.b.b(this.m, r9, new d(this, r15, r10, r9, r5, r11, r7));
        if (r9 == null) goto L15;
        r11.m = r9.b();
        com.yy.mobile.framework.revenuesdk.payapi.trace.a.a.d(r10, r9, r15.getResponseCode(), r15.getMessage());
        return;
    L15:
        return;
    }

    public static /* synthetic */ void i(j r0, com.yy.mobile.framework.revenuesdk.payapi.bean.e r1) {
        r0.P(r1);
    }

    private void i0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r15) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r15.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f r1 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f.class, r15);
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r2 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        if (r0 == null) goto L16;
        com.yy.mobile.framework.revenuesdk.payapi.request.l r3 = (com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c();
        F(r2, r0, r3);
        if (r15.isSuccess() == false) goto L10;
        if (r1 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onQueryProductList success");
        o0(r3, r1, null);
        if (this.g == null) goto L14;
        r2.a = "-5";
        r2.i = "获取配置列表成功";
        r2.b = r15.getResponseCode() + "";
        StringBuilder r4 = new StringBuilder();
        String r5 = "queryProductList success!";
    L13:
        r4.append(r5);
        r4.append(r15.getMessage());
        r2.c = r4.toString();
        this.g.e(r2);
    L14:
        com.yy.mobile.framework.revenuesdk.payapi.trace.a.a.c(r3, r1, r15.getResponseCode(), r15.getMessage());
        return;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onQueryProductList fail code = %d, errMsg = %s", new Object[]{Integer.valueOf(r15.getResponseCode()), r15.getMessage()});
        c0(r0.e(), r15.getResponseCode(), r15.getMessage(), r3.c(), null);
        if (this.g == null) goto L14;
        r2.a = "-4";
        r2.i = "获取配置列表失败";
        r2.b = r15.getResponseCode() + "";
        r4 = new StringBuilder();
        r5 = "queryProductList fail!";
        goto L13
    }

    public static /* synthetic */ void j(j r0, com.yy.mobile.framework.revenuesdk.payapi.bean.c r1) {
        r0.O(r1);
    }

    private void j0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r14) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r14.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f r1 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f.class, r14);
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r2 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        if (r0 == null) goto L15;
        com.yy.mobile.framework.revenuesdk.payapi.request.l r3 = (com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c();
        F(r2, r0, r3);
        if (r14.isSuccess() == false) goto L10;
        if (r1 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onQueryProductChannelsList success");
        o0(r3, r1, null);
        if (this.g == null) goto L16;
        r2.a = "-5";
        r2.i = "获取配置列表成功";
        r2.b = r14.getResponseCode() + "";
        StringBuilder r4 = new StringBuilder();
        String r5 = "onQueryProductListChannels success!";
    L13:
        r4.append(r5);
        r4.append(r14.getMessage());
        r2.c = r4.toString();
        this.g.e(r2);
        return;
    L16:
        return;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onQueryProductChannelsList fail code = %d, errMsg = %s", new Object[]{Integer.valueOf(r14.getResponseCode()), r14.getMessage()});
        c0(r0.e(), r14.getResponseCode(), r14.getMessage(), r3.c(), null);
        if (this.g == null) goto L17;
        r2.a = "-4";
        r2.i = "获取配置列表失败";
        r2.b = r14.getResponseCode() + "";
        r4 = new StringBuilder();
        r5 = "onQueryProductListChannels fail!";
        goto L13
    L17:
        return;
    }

    public static /* synthetic */ void k(com.yy.mobile.framework.revenuesdk.payapi.request.a r0, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
        M(r0, r1, r2);
    }

    private void k0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r11) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r11.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.g r1 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.g) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.g.class, r11);
        if (r0 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.payapi.request.l r2 = (com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c();
        if (r11.isSuccess() == false) goto L8;
        if (r1 == null) goto L8;
        o0(r2, r1, null);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onQueryRechargeHistory success");
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onQueryRechargeHistory fail code = %d, errMsg = %s", new Object[]{Integer.valueOf(r11.getResponseCode()), r11.getMessage()});
        c0("", r11.getResponseCode(), r11.getMessage(), r2.c(), null);
        return;
    }

    public static /* synthetic */ void l(com.yy.mobile.framework.revenuesdk.baseapi.a r0, int r1, String r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
        Q(r0, r1, r2, r3);
    }

    private void l0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r11) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r11.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.d r1 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.d) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.d.class, r11);
        if (r0 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.payapi.request.l r2 = (com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c();
        if (r11.isSuccess() == false) goto L8;
        if (r1 == null) goto L8;
        o0(r2, r1, null);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onQueryUserAccount success");
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onQueryUserAccount fail code = %d, errMsg = %s", new Object[]{Integer.valueOf(r11.getResponseCode()), r11.getMessage()});
        c0("", r11.getResponseCode(), r11.getMessage(), r2.c(), null);
        return;
    }

    static /* synthetic */ void m(j r0, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r1, com.yy.mobile.framework.revenuesdk.payapi.request.a r2, com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e r3, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r4, com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r5, long r6) {
        r0.C(r1, r2, r3, r4, r5, r6);
    }

    private void m0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r11) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r11.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.i r1 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.i) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.i.class, r11);
        if (r0 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.payapi.request.l r2 = (com.yy.mobile.framework.revenuesdk.payapi.request.l) r0.c();
        if (r11.isSuccess() == false) goto L8;
        if (r1 == null) goto L8;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onQueryUserAccountHistory success");
        o0(r2, r1, null);
        return;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onQueryUserAccountHistory fail code = %d, errMsg = %s", new Object[]{Integer.valueOf(r11.getResponseCode()), r11.getMessage()});
        c0("", r11.getResponseCode(), r11.getMessage(), r2.c(), null);
        return;
    }

    static /* synthetic */ com.yy.mobile.framework.revenuesdk.payservice.revenueservice.i n(j r0) {
        return r0.f;
    }

    private void n0(@NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r30) {
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r0 = r30.a();
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.h r11 = (com.yy.mobile.framework.revenuesdk.payapi.callbackresult.h) I(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.h.class, r30);
        com.yy.mobile.framework.revenuesdk.payservice.m.c(r30, r11);
        if (r0 == null) goto L56;
        com.yy.mobile.framework.revenuesdk.payapi.request.k r14 = (com.yy.mobile.framework.revenuesdk.payapi.request.k) r0.c();
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r15 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        long r6 = 0;
        if (r14 == null) goto L7;
        r6 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.g(r14.J());
        String r9 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.e(r14.J());
        String r16 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.a(r14.J());
        String r17 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.d(r14.J());
        long r1 = System.currentTimeMillis() - r14.i();
        r15.o = r6 + "";
        r15.n = r9;
        r15.e = r14.K();
        r15.d = r14.q();
        r15.l = r1 + "";
        r15.t = r14.p();
        r15.r = this.i;
        String r3 = r14.L();
        long r20 = r14.q();
        r15.m = r14.L();
        r15.p = this.d;
        r15.q = this.e;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "onReportPurchase---mDefalutServiceName:" + this.d + "---mDefalutFunctionName:" + this.e + "---mRealFunctionName:" + r15.p + "---mRealFunctionName:" + r15.q);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "onReportPurchase-reportResult - delay = %s, orderid = %s, uid = %s, purchaseTime = %s, gpOrderId = %s", new Object[]{Long.valueOf(r1), r14.L(), Long.valueOf(r14.q()), Long.valueOf(r6), r9});
        String r5 = r3;
        String r4 = r16;
        String r7 = r17;
    L9:
        if (r30.isSuccess() == true) goto L13;
        String r18 = "";
        if (r30.getResponseCode() == (-20)) goto L14;
    L38:
        String r13 = r5;
        String r12 = r18;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", "onReportPurchase fail code = %d, errMsg = %s, orderid= %s, uid= %s, delay= %s, purchaseTime = %s, gpOrderId = %s", new Object[]{Integer.valueOf(r30.getResponseCode()), r30.getMessage(), r13, Long.valueOf(r20), Long.valueOf(r1), Long.valueOf(r6), r9});
        if (r14 != null) goto L41;
    L43:
        com.yy.mobile.framework.revenuesdk.payapi.request.k r8 = r14;
        com.yy.mobile.framework.revenuesdk.baseapi.c r10 = com.yy.mobile.framework.revenuesdk.payapi.f.a.b(r8);
        PurchaseStatus r19 = PurchaseStatus.REPORT_FAIL;
        r10.w(r19);
        int r2 = r30.getResponseCode();
        String r21 = "purchase report fail:" + r30.getMessage();
        if (r8 == null) goto L46;
        com.yy.mobile.framework.revenuesdk.baseapi.a<?> r22 = r8.c();
    L47:
        c0("", r2, r21, r22, r10);
        if (this.g == null) goto L50;
        r15.a = "7";
        r15.i = "凭证上报失败";
        r15.b = r30.getResponseCode() + r12;
        r15.c = "purchase report fail:" + r30.getMessage();
        this.g.f(r15);
        r15.a = "101";
        r15.i = "购买业务失败";
        this.g.g(r15);
    L50:
        if (r8 != null) goto L52;
    L54:
        com.yy.mobile.framework.revenuesdk.payapi.trace.a.a.g(r8, r30.getResponseCode(), r30.getMessage());
        return;
    L52:
        if ((r8.c() instanceof com.yy.mobile.framework.revenuesdk.payapi.c) == false) goto L54;
        ((com.yy.mobile.framework.revenuesdk.payapi.c) r8.c()).d(r19, r10);
        goto L54
    L46:
        r22 = null;
        goto L47
    L41:
        if (r14.N() != PayType.GOOGLE_PLAY) goto L43;
        com.yy.mobile.framework.revenuesdk.payapi.bean.j r23 = new com.yy.mobile.framework.revenuesdk.payapi.bean.j(r4);
        r23.c = r14.q();
        r23.d = PurchaseStatus.REPORT_FAIL.getCode();
        r23.a = r14.O();
        r23.b = r13;
        r23.e = r7;
        com.yy.mobile.framework.revenuesdk.payapi.purchasestatus.c.n(r14.f(), r23);
    L14:
        if (r11 == null) goto L38;
        if (r14 == null) goto L38;
        if (r14.N() != PayType.GOOGLE_PLAY) goto L19;
        com.yy.mobile.framework.revenuesdk.payapi.bean.j r24 = new com.yy.mobile.framework.revenuesdk.payapi.bean.j(r4);
        r24.c = r14.q();
        r24.d = PurchaseStatus.REPORT_SUCCESS.getCode();
        r24.a = r14.O();
        r24.b = r5;
        r24.e = r7;
        com.yy.mobile.framework.revenuesdk.payapi.purchasestatus.c.n(r14.f(), r24);
    L19:
        com.yy.mobile.framework.revenuesdk.baseapi.c r110 = com.yy.mobile.framework.revenuesdk.payapi.f.a.b(r14);
        PurchaseStatus r25 = PurchaseStatus.REPORT_SUCCESS;
        r110.w(r25);
        if ((r14.c() instanceof com.yy.mobile.framework.revenuesdk.payapi.c) == false) goto L22;
        ((com.yy.mobile.framework.revenuesdk.payapi.c) r14.c()).d(r25, r110);
    L22:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "onReportPurchase-reportResult: success  orderid= %s ,delay = %s ,uid = %s, purchaseTime = %s, gpOrderId = %s ， SubscriptionType = %s", new Object[]{r14.L(), String.valueOf(r1), String.valueOf(r14.q()), String.valueOf(r6), r9, String.valueOf(r14.S())});
        if (r30.getResponseCode() != (-20)) goto L25;
        c0("", r30.getResponseCode(), "already reported! consumeOrder directly，code = -20!", r14.c(), r110);
    L27:
        if (r14.S() != 0) goto L30;
        r14.M().doHangJob(r14.f(), r14.L(), new PurchaseInfo(r11.a(), r11.b()), new e(this, System.currentTimeMillis(), r15, r6, r9, r20, r5, r11));
    L30:
        int r26 = r30.getResponseCode();
        if (this.g == null) goto L37;
        r15.a = "6";
        r15.i = "凭证上报成功";
        r15.b = r26 + r18;
        if (r30.getResponseCode() != (-20)) goto L35;
        StringBuilder r27 = new StringBuilder();
        String r28 = "already report success,consumeOrder directly，code = -20!:";
    L36:
        r27.append(r28);
        r27.append(r30.getMessage());
        r15.c = r27.toString();
        this.g.f(r15);
        r15.a = "100";
        r15.i = "购买业务成功";
        this.g.g(r15);
        goto L37
    L35:
        r27 = new StringBuilder();
        r28 = "purchase report success:";
    L37:
        r8 = r14;
        goto L54
    L25:
        com.yy.mobile.framework.revenuesdk.payapi.callback.e.d(r14.c(), r14.J(), r110, "Report Purchase Success!");
        goto L27
    L13:
        r18 = "";
        goto L14
    L7:
        r1 = 0;
        r20 = 0;
        r4 = "";
        r7 = r4;
        r5 = r7;
        r9 = r5;
        goto L9
    }

    static /* synthetic */ String o(j r0) {
        return r0.i;
    }

    static /* synthetic */ void p(j r0, com.yy.mobile.framework.revenuesdk.payapi.request.a r1, String r2, String r3, String r4, com.yy.mobile.framework.revenuesdk.payapi.c r5) {
        r0.s0(r1, r2, r3, r4, r5);
    }

    private String p0(String r5, String r6, String r7, boolean r8) {
        if (TextUtils.isEmpty(r5) == false) goto L15;
    L14:
        return r5;
    L15:
        JSONObject r3 = new JSONObject(r5);     // Catch: JSONException -> L12
        if (r8 == false) goto L8;
    L9:
        r3.put(r6, r7);     // Catch: JSONException -> L12
    L10:
        String r9 = r3.toString();     // Catch: JSONException -> L12
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format(Locale.ENGLISH, "data parser success ---putExpandAppend data = %s", new Object[]{r9}));     // Catch: JSONException -> L12
        return r9;
    L8:
        if (r3.has(r6) == true) goto L10;
    L12:
        e = move-exception;
        e.printStackTrace();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("AppPayServiceImpl", String.format(Locale.ENGLISH, "data parser fail --putExpandAppend data =%s , Exception =%s", new Object[]{r5, e.getMessage()}), new Object[0]);
        goto L14
    }

    static /* synthetic */ boolean q(j r0, Context r1, PayType r2, com.yy.mobile.framework.revenuesdk.baseapi.a r3) {
        return r0.J(r1, r2, r3);
    }

    private void q0(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.a r8, @NonNull String r9, @NonNull String r10, @NonNull String r11, @NonNull String r12, @NonNull com.yy.mobile.framework.revenuesdk.payapi.c r13) {
        long r0 = System.currentTimeMillis();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format("---reportPurchase purchaseData = %s, purchaseSign = %s, requestTime = %s, payloadFrom = %s---", new Object[]{r9, r10, Long.valueOf(r0), r12}));
        com.yy.mobile.framework.revenuesdk.payapi.request.k r2 = new com.yy.mobile.framework.revenuesdk.payapi.request.k();
        r2.a(r8);
        r2.T(r8.J());
        r2.U(r9);
        r2.c0(r10);
        r2.W(r11);
        r2.V(r8.K());
        r2.X(PayMethodFactory.valueOf(r8.O()));
        r2.Y(r8.O());
        r2.d0(r8.U());
        r2.B(1);
        r2.y(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        r2.A(50);
        r2.z(r0);
        r2.D(r8.n());
        r2.E(r8.o());
        r2.F(r8.p());
        r2.Z(r8.P());
        r2.t(r13);
        r2.w(r8.g());
        r2.w(p0(r2.g(), "retryType", "0", false));
        com.yy.mobile.framework.revenuesdk.baseapi.b r14 = r8.o();
        if (r14 == null) goto L7;
        String r15 = r14.a();
        if (r15 == null) goto L7;
        r2.D(r15);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "reportPurchase--1-newToken:" + r15);
    L7:
        if (r13 == null) goto L9;
        com.yy.mobile.framework.revenuesdk.payapi.f r16 = com.yy.mobile.framework.revenuesdk.payapi.f.a;
        com.yy.mobile.framework.revenuesdk.baseapi.c r17 = r16.a(r8);
        PurchaseStatus r1 = PurchaseStatus.REPORT_START;
        r17.w(r1);
        r16.d(r2, r8, r17);
        r13.d(r1, r17);
    L9:
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r18 = this.f.f(1045, r2);
        r18.a(r2);
        this.f.g(r18);
        com.yy.mobile.framework.revenuesdk.payapi.trace.a.a.l(r2, r11, r12);
    }

    static /* synthetic */ String r(j r0) {
        return r0.d;
    }

    private void r0(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.k r8, @NonNull String r9, @NonNull String r10, @NonNull String r11) {
        long r0 = System.currentTimeMillis();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format("--start-reportPurchase, purchaseData = %s, purchaseSign = %s, requestTime = %s ，uid = %s，orderid = %s", new Object[]{r9, r10, Long.valueOf(r0), Long.valueOf(r8.q()), r8.L()}));
        r8.U(r9);
        r8.c0(r10);
        r8.B(1);
        r8.y(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        r8.A(50);
        r8.z(r0);
        r8.w(p0(r8.g(), "retryType", "1", false));
        com.yy.mobile.framework.revenuesdk.baseapi.b r12 = r8.o();
        if (r12 == null) goto L7;
        String r13 = r12.a();
        if (r13 == null) goto L7;
        r8.D(r13);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "reportPurchase--1-newToken:" + r13);
    L7:
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r14 = this.f.f(1045, r8);
        r14.a(r8);
        this.f.g(r14);
        com.yy.mobile.framework.revenuesdk.payapi.trace.a.a.k(r8, r11);
    }

    static /* synthetic */ String s(j r0) {
        return r0.k;
    }

    private synchronized void s0(@NonNull final com.yy.mobile.framework.revenuesdk.payapi.request.a r14, @NonNull final String r15, @NonNull final String r16, @NonNull final String r17, @NonNull final com.yy.mobile.framework.revenuesdk.payapi.c r18) {
        monitor-enter(this);
        final JSONObject r4 = new JSONObject(r15);     // Catch: JSONException -> L15 Throwable -> L17
        if (r4.has("developerPayload") == true) goto L23;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("AppPayServiceImpl", "ReportPurchase need read payload");     // Catch: JSONException -> L15 Throwable -> L17
        PayloadHelper.a.a(new PayloadHelper.c.a().c(r14.f()).g(r4.optString("productId", r14.P())).h(Long.valueOf(r14.q())).e(r17).d(com.yy.mobile.framework.revenuesdk.baseapi.utils.c.e(r15)).a(), new com.yy.mobile.framework.revenuesdk.payservice.g(this, r15, r4, r14, r16, r17, r18));     // Catch: JSONException -> L12 Throwable -> L17
        monitor-exit(this);
        return;
    L12:
        e = e;
    L22:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("AppPayServiceImpl", "ReportPurchase parse payload err: " + e.getMessage(), e);     // Catch: Throwable -> L17
    L23:
        q0(r14, r15, r16, r17, "", r18);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L15:
        e = e;
    L17:
        th = move-exception;
        throw th;
    L19:
        e = e;
        goto L22
    }

    static /* synthetic */ String t(j r0) {
        return r0.l;
    }

    private void t0(@NonNull final com.yy.mobile.framework.revenuesdk.payapi.request.k r12, @NonNull final String r13, @NonNull final String r14) {
        final JSONObject r5 = new JSONObject(r13);     // Catch: JSONException -> L7
        if (r5.has("developerPayload") == true) goto L9;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("AppPayServiceImpl", "ReportPurchaseOnDoHangJob need read payload");     // Catch: JSONException -> L7
        PayloadHelper.a.a(new PayloadHelper.c.a().c(r12.f()).h(Long.valueOf(r12.q())).g(r5.optString("productId", "")).d(com.yy.mobile.framework.revenuesdk.baseapi.utils.c.e(r13)).a(), new com.yy.mobile.framework.revenuesdk.payservice.b(this, r13, r5, r12, r14));     // Catch: JSONException -> L7
        return;
    L9:
        r0(r12, r13, r14, "");
        return;
    L7:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("AppPayServiceImpl", "ReportPurchaseOnDoHangJob parse payload err: " + e.getMessage(), e);
        goto L9
    }

    static /* synthetic */ String u(j r0) {
        return r0.e;
    }

    private void u0(Activity r9, com.yy.mobile.framework.revenuesdk.payapi.request.a r10, PayType r11, String r12, String r13, com.yy.mobile.framework.revenuesdk.payapi.c r14) {
        r10.c0(r12);
        IPayMethod r0 = PayMethodFactory.valueOf(r11);
        com.yy.mobile.framework.revenuesdk.payapi.trace.a.a.j(r10, PayMethodFactory.enablePaymentFailureRetries.a());
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("AppPayServiceImpl", String.format("---requestPay SubscriptionType=%s ProductId = %s", new Object[]{Integer.valueOf(r10.U()), r10.P()}));
        if (r10.O() == PayType.GOOGLE_PLAY) goto L5;
    L7:
        r0.requestPay(r9, r10.q(), r12, r13, this.n, r14);
        return;
    L5:
        if (r10.U() != 1) goto L7;
        r0.requestSubscription(r9, r10.q(), r12, r13, this.n, r14);
    }

    static /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.reporter.a v(j r0) {
        return r0.g;
    }

    private void v0(Activity r20, com.yy.mobile.framework.revenuesdk.payapi.request.a r21, PayType r22, String r23, String r24, com.yy.mobile.framework.revenuesdk.payapi.c<String> r25) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", String.format("---requestPayWithRetry productId = %s, payload = %s---", new Object[]{r23, r24}));
        if (B(r21, r25) == true) goto L5;
        return;
    L5:
        r21.v(r20);
        r21.b0(r22);
        r21.t(r25);
        com.yy.mobile.framework.revenuesdk.payapi.f.a.c(r21, new com.yy.mobile.framework.revenuesdk.baseapi.c(null, r21.P(), null, r21.i(), com.yy.mobile.framework.revenuesdk.baseapi.utils.c.a(r24), r24, null, null, PurchaseStatus.ORDER_SUCCESS));
        u0(r20, r21, r22, r23, r24, new n(this, r22, "", r21, r24, r25));
    }

    static /* synthetic */ void w(j r0, Activity r1, com.yy.mobile.framework.revenuesdk.payapi.request.a r2, com.yy.mobile.framework.revenuesdk.payapi.bean.h r3, PayType r4, String r5, com.yy.mobile.framework.revenuesdk.payapi.c r6) {
        r0.E(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ PurchaseInfo x(j r0, String r1, List r2) {
        return r0.G(r1, r2);
    }

    static /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.request.k y(j r0, Context r1, Long r2, String r3, int r4, int r5, PurchaseInfo r6, PayType r7, int r8, com.yy.mobile.framework.revenuesdk.baseapi.b r9) {
        return r0.H(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    static /* synthetic */ void z(j r0, Activity r1, com.yy.mobile.framework.revenuesdk.payapi.request.a r2, PayType r3, String r4, String r5, com.yy.mobile.framework.revenuesdk.payapi.c r6) {
        r0.v0(r1, r2, r3, r4, r5, r6);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void GetChargeCouponDiscount(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.c r2, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.a> r3) {
        if (B(r2, r3) == true) goto L5;
        return;
    L5:
        r2.t(r3);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r4 = this.f.f(1052, r2);
        r4.a(r2);
        this.f.g(r4);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void GetHasChargeInActivity(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.e r2, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.c> r3) {
        if (B(r2, r3) == true) goto L5;
        return;
    L5:
        r2.t(r3);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r4 = this.f.f(1026, r2);
        r4.a(r2);
        this.f.g(r4);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void GetUserCouponStore(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.f r2, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.j> r3) {
        if (B(r2, r3) == true) goto L5;
        return;
    L5:
        r2.t(r3);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r4 = this.f.f(1047, r2);
        r4.a(r2);
        this.f.g(r4);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.g
    public void a(int r4, @NonNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.a r5) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "onRevenueResponse command = %d", new Object[]{Integer.valueOf(r4)});
        switch(r4) {
            case 1005: goto L19;
            case 1021: goto L18;
            case 1022: goto L17;
            case 1025: goto L16;
            case 1026: goto L15;
            case 1045: goto L14;
            case 1046: goto L13;
            case 1047: goto L12;
            case 1052: goto L11;
            case 1054: goto L10;
            case 1060: goto L9;
            case 1061: goto L8;
            case 40423235: goto L7;
            case 40423898: goto L6;
            case 40424536: goto L5;
            default: goto L4;
        };
    L4:
        a0(r5);
        return;
    L5:
        V(r5);
        return;
    L6:
        Z(r5);
        return;
    L7:
        X(r5);
        return;
    L8:
        e0(r5);
        return;
    L9:
        j0(r5);
        return;
    L10:
        k0(r5);
        return;
    L11:
        d0(r5);
        return;
    L12:
        g0(r5);
        return;
    L13:
        m0(r5);
        return;
    L14:
        n0(r5);
        return;
    L15:
        f0(r5);
        return;
    L16:
        b0(r5);
        return;
    L17:
        h0(r5);
        return;
    L18:
        i0(r5);
        return;
    L19:
        l0(r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void acknowledgePurchase(@NonNull PayType r3, @NonNull String r4, @NonNull com.yy.mobile.framework.revenuesdk.payapi.a r5) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "acknowledgePurchase,payType:" + r3);
        PayMethodFactory.valueOf(r3).acknowledgePurchase(r4, r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void addPayListener(com.yy.mobile.framework.revenuesdk.payapi.b r2) {
        if (r2 == null) goto L5;
        this.h.add(r2);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.b
    public void b(int r2, com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r3) {
        this.f.b(r2, r3);
    }

    public void c0(String r2, final int r3, final String r4, final com.yy.mobile.framework.revenuesdk.baseapi.a r5, final com.yy.mobile.framework.revenuesdk.baseapi.c r6) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L7;
        r5.b(r3, r4, r6);
        return;
    L7:
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new com.yy.mobile.framework.revenuesdk.payservice.f(r5, r3, r4, r6));
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void consumeProduct(PayType r3, PurchaseInfo r4, com.yy.mobile.framework.revenuesdk.baseapi.a<String> r5) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "consumeProduct, payType:" + r3 + ",info:" + r4);
        PayMethodFactory.valueOf(r3).doHangJob(null, "", r4, r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.b
    public void d(int r2, String r3, int r4, @NonNull com.yy.mobile.framework.revenuesdk.baseapi.data.j r5) {
        this.f.d(r2, r3, r4, r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean doHangJob(@NonNull Context r10, @NonNull com.yy.mobile.framework.revenuesdk.payapi.request.k r11, PayType r12, com.yy.mobile.framework.revenuesdk.baseapi.a<String> r13) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "---doHangJob---");
        if (B(r11, r13) == true) goto L5;
        return false;
    L5:
        IPayMethod r2 = PayMethodFactory.valueOf(r12);
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r4 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        r4.e = r11.K();
        r4.d = r11.q();
        r4.m = r11.L();
        if (r2 != null) goto L8;
    L23:
        if (r13 == null) goto L25;
        r13.b(-1, "doHangJob fail : not support pay method", null);
        r4.c = "doHangJob fail : not support pay method";
        D(r4);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("AppPayServiceImpl", "doHangJob fail: not support pay method");
    L25:
        return false;
    L8:
        if (r2.isSupported(r10) == false) goto L23;
        if (r11.P() != null) goto L16;
        String r0 = "doHangJob fail: please call hasHangPayJob first";
    L13:
        r13.b(-1, r0, null);
        r4.c = r0;
        D(r4);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("AppPayServiceImpl", r0);
        return false;
    L16:
        if (com.yy.mobile.framework.revenuesdk.payservice.m.a(r11.P()) == false) goto L18;
        r0 = "doHangJob fail: Unpaid orders do not need to be reported";
        goto L13
    L18:
        r11.v(r10);
        r11.X(r2);
        r11.t(new m(this, r11, r11.P(), r12, r13));
        r11.z(System.currentTimeMillis());
        if (TextUtils.isEmpty(r11.p()) == false) goto L21;
        r11.F(com.yy.mobile.framework.revenuesdk.baseapi.utils.g.a());
    L21:
        t0(r11, r11.P().data, r11.P().signature);
        return true;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean doReportPurchase(@NonNull Context r10, long r11, @NonNull String r13, @NonNull PayType r14, com.yy.mobile.framework.revenuesdk.baseapi.a<String> r15) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "---doReportPurchase---");
        com.yy.mobile.framework.revenuesdk.payapi.purchasestatus.c.l(r10, r13, new l(this, r11, r14, r10, r15));
        return true;
    }

    public boolean equals(Object r1) {
        return super.equals(r1);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void exchangeCurrency(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.b r2, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.b> r3) {
        if (B(r2, r3) == true) goto L5;
        return;
    L5:
        r2.t(r3);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r4 = this.f.f(1025, r2);
        r4.a(r2);
        this.f.g(r4);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void getChargeOrderStatus(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.d r8, com.yy.mobile.framework.revenuesdk.baseapi.a<GetChargeOrderStatusResult> r9) {
        if (B(r8, r9) == true) goto L7;
        String r10 = "getChargeOrderStatus fail: params is null or iResult is null";
    L5:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("AppPayServiceImpl", r10);
        return;
    L7:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("AppPayServiceImpl", "getChargeOrderStatus: chOrderId = %s", new Object[]{r8.I()});
        r8.s(this.a);
        r8.t(r9);
        if (TextUtils.isEmpty(r8.J()) == true) goto L10;
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r11 = this.f.f(1061, r8);
        r11.a(r8);
        this.f.g(r11);
        return;
    L10:
        if (r8.f() != null) goto L13;
        r9.b(IPayMethod.Status.ILLEGAL_ARGUMENT.getCode(), "context is null", null);
        r10 = "getChargeOrderStatus fail: context is null";
        goto L5
    L13:
        if (r8.q() != 0) goto L15;
        IPayMethod.Status r12 = IPayMethod.Status.ILLEGAL_ARGUMENT;
        r9.b(r12.getCode(), r12.getMessage(), null);
        r10 = "getChargeOrderStatus fail: uid is 0";
        goto L5
    L15:
        com.yy.mobile.framework.revenuesdk.payapi.purchasestatus.c.l(r8.f(), r8.I(), new i(this, r8, r9));
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void getPaidProducts(@NonNull Context r9, long r10, @NonNull com.yy.mobile.framework.revenuesdk.payapi.d r12) {
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().a().execute(new a(this, r9, r10, r12));
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean hasHangPayJobs(Context r3, PayType r4, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (isSupported(r3, r4) == true) goto L9;
        IPayMethod.Status r6 = IPayMethod.Status.NOT_SUPPORT;
        r5.b(r6.getCode(), r6.getMessage(), null);
        return false;
    L9:
        IPayMethod r7 = PayMethodFactory.valueOf(r4);
        if (r7 == null) goto L14;
        r7.hasHangPayJobs(r3, new C2670j(this, r5));
        return true;
    L14:
        return true;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean hasHangSubscribeJobs(Context r3, PayType r4, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (isSupported(r3, r4) == true) goto L9;
        r5.b(-1, "not support", null);
        return false;
    L9:
        IPayMethod r6 = PayMethodFactory.valueOf(r4);
        if (r6 == null) goto L14;
        r6.hasHangSubscribeJobs(r3, new k(this, r5, new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c()));
        return true;
    L14:
        return true;
    }

    public int hashCode() {
        return super.hashCode();
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean isSupported(Context r1, PayType r2) {
        IPayMethod r3 = PayMethodFactory.valueOf(r2);
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.isSupported(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void o0(com.yy.mobile.framework.revenuesdk.payapi.request.l r3, final T r4, final com.yy.mobile.framework.revenuesdk.baseapi.c r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        final com.yy.mobile.framework.revenuesdk.baseapi.a<?> r6 = r3.c();
        if (r6 != null) goto L8;
        return;
    L8:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L10;
        r6.a(r4, r5);
        return;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new com.yy.mobile.framework.revenuesdk.payservice.e(r6, r4, r5));
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void onDeliverResult(boolean r1, int r2, com.yy.mobile.framework.revenuesdk.baseapi.deliver.a r3) {
        com.yy.mobile.framework.revenuesdk.payapi.callback.e.f(r1, r2, r3);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void payWithProductId(@NonNull Activity r21, @NonNull com.yy.mobile.framework.revenuesdk.payapi.bean.h r22, @NonNull com.yy.mobile.framework.revenuesdk.payapi.request.a r23, String r24, PayType r25, com.yy.mobile.framework.revenuesdk.payapi.c<String> r26) {
        r23.c0(r22.A);
        r23.F(com.yy.mobile.framework.revenuesdk.baseapi.utils.g.a());
        K(r21, r25, r22.A, Long.valueOf(r23.q()), r23.n(), r23.r(), r23.J(), r23.U(), r23.o(), new h(this, r21, r23, r25, r22, r24, r26));
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r0 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        r0.e = r23.K();
        r0.d = r23.q();
        com.yy.mobile.framework.revenuesdk.payapi.reporter.a r2 = this.g;
        if (r2 == null) goto L5;
        r0.a = "0";
        r0.i = "支付请求";
        r0.b = "0";
        r0.c = "payWithProductId-doOrderRequest(发起下单请求)";
        r2.h(r0);
    L5:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "doOrderRequest(下单请求)---reqParams:" + r23.O() + " " + r23.U() + " " + r23.I() + "requestTime:" + r23 + "--uid:" + r23.q() + "--productId:" + r23.P());
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void payWithProductInfo(@NonNull Activity r17, @NonNull com.yy.mobile.framework.revenuesdk.payapi.request.a r18, @NonNull com.yy.mobile.framework.revenuesdk.payapi.bean.h r19, @NonNull PayType r20, String r21, com.yy.mobile.framework.revenuesdk.payapi.c<String> r22) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "---payWithProductInfo---");
        if (TextUtils.isEmpty(r18.P()) == false) goto L5;
        r18.c0(r19.A);
    L5:
        r18.F(com.yy.mobile.framework.revenuesdk.baseapi.utils.g.a());
        K(r17, r20, r18.P(), Long.valueOf(r18.q()), r18.n(), r18.r(), r18.J(), r18.U(), r18.o(), new f(this, r17, r18, r19, r20, r21, r22));
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean queryHistoryPurchaseBySkuType(@NonNull Context r3, @NonNull PayType r4, String r5, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (isSupported(r3, r4) == true) goto L9;
        r6.b(-1, "not support payType", null);
        return false;
    L9:
        IPayMethod r7 = PayMethodFactory.valueOf(r4);
        if (r7 == null) goto L14;
        r7.queryHistoryPurchaseBySkuType(r3, r5, r6);
        return true;
    L14:
        return true;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void queryMyBalance(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.h r2, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.d> r3) {
        if (B(r2, r3) == true) goto L5;
        return;
    L5:
        r2.t(r3);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r4 = this.f.f(1005, r2);
        r4.a(r2);
        this.f.g(r4);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void queryProductList(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.h r3, @NonNull String r4, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f> r5) {
        if (B(r3, r5) == true) goto L5;
        return;
    L5:
        r3.t(r5);
        r3.z(System.currentTimeMillis());
        r3.F(com.yy.mobile.framework.revenuesdk.baseapi.utils.g.a());
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r6 = this.f.f(1021, r3);
        r6.a(r3);
        this.f.g(r6);
        if (r4.equals("") == true) goto L9;
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.h(r4);
        com.yy.mobile.framework.revenuesdk.payapi.trace.a.a.a(r3);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void queryProductListChannels(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.g r3, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f> r4) {
        if (B(r3, r4) == true) goto L5;
        return;
    L5:
        r3.t(r4);
        r3.z(System.currentTimeMillis());
        r3.F(com.yy.mobile.framework.revenuesdk.baseapi.utils.g.a());
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r5 = this.f.f(1060, r3);
        r5.a(r3);
        this.f.g(r5);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void queryRechargeHistory(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.i r2, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.g> r3) {
        if (B(r2, r3) == true) goto L5;
        return;
    L5:
        r2.t(r3);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r4 = this.f.f(1054, r2);
        r4.a(r2);
        this.f.g(r4);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void queryRevenueRecordByUid(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.j r2, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.i> r3) {
        if (B(r2, r3) == true) goto L5;
        return;
    L5:
        r2.t(r3);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r4 = this.f.f(1046, r2);
        r4.a(r2);
        this.f.g(r4);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void querySkuDetails(Context r2, PayType r3, List<String> r4, String r5, com.yy.mobile.framework.revenuesdk.baseapi.a<List<com.yy.mobile.framework.revenuesdk.payapi.bean.l>> r6) {
        IPayMethod r7 = PayMethodFactory.valueOf(r3);
        if (r7 != null) goto L5;
    L8:
        IPayMethod.Status r8 = IPayMethod.Status.NOT_SUPPORT;
        r6.b(r8.getCode(), r8.getMessage(), null);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "querySkuDetails onFail no support ");
        return;
    L5:
        if (r7.isSupported(r2) == false) goto L8;
        r7.querySkuDetails(r2, r4, r5, new b(this, r6));
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void registerPayReporter(com.yy.mobile.framework.revenuesdk.payapi.reporter.a r1) {
        this.g = r1;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void removePayListener(com.yy.mobile.framework.revenuesdk.payapi.b r3) {
        Iterator<com.yy.mobile.framework.revenuesdk.payapi.b> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        if (r3 != r0.next()) goto L4;
        r0.remove();
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void reportPayEntrancePage(int r3) {
        this.i = com.yy.mobile.framework.revenuesdk.baseapi.utils.b.a();
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r0 = new com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c();
        r0.a = "-10";
        r0.i = "支付入口页面";
        r0.r = this.i;
        r0.e = r3;
        r0.b = "0";
        r0.c = "pay-entrance-page（支付入口页面）";
        com.yy.mobile.framework.revenuesdk.payapi.reporter.a r4 = this.g;
        if (r4 == null) goto L6;
        r4.a(r0);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void requestPay(Activity r11, PayType r12, String r13, String r14, com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> r15) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "requstPay,payType:" + r12 + ",productId:" + r13 + ",payload:" + r14);
        PayMethodFactory.valueOf(r12).requestPay(r11, 0, r13, r14, this.n, r15);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void requestSubscription(Activity r11, PayType r12, String r13, String r14, com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> r15) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("AppPayServiceImpl", "requestSubscription,payType:" + r12 + ",productId:" + r13 + ",payload:" + r14);
        PayMethodFactory.valueOf(r12).requestSubscription(r11, 0, r13, r14, this.n, r15);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void setCountryCode(String r1) {
        this.c = r1;
    }
}
