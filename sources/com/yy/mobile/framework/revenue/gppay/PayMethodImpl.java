package com.yy.mobile.framework.revenue.gppay;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.m;
import com.android.billingclient.api.o;
import com.google.android.gms.common.GoogleApiAvailability;
import com.yy.mobile.framework.revenuesdk.baseapi.PurchaseStatus;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import com.yy.mobile.framework.revenuesdk.payapi.payload.PayloadHelper;
import com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class PayMethodImpl extends DefaultPayMethod implements m {
    private Context b;
    private com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> c;

    @Nullable
    private BillingErrorHandler d;
    private long e;
    private boolean f;

    @VisibleForTesting
    public com.yy.mobile.framework.revenuesdk.baseapi.utils.e<BillingClient> g;

    class a implements com.yy.mobile.framework.revenue.gppay.h {
        final /* synthetic */ Activity a;
        final /* synthetic */ long b;
        final /* synthetic */ boolean c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ PayMethodImpl f;

        a(PayMethodImpl r1, Activity r2, long r3, boolean r5, String r6, String r7) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.e = r7;
        }

        @Override // com.yy.mobile.framework.revenue.gppay.h
        public void a(boolean r12, @NonNull List<? extends SkuDetails> r13, @NonNull List<ProductDetails> r14) {
            if (r12 == false) goto L5;
            ProductDetails r10 = r14.get(0);
            SkuDetails r9 = null;
        L6:
            PayMethodImpl.m(this.f, this.a, this.b, this.c, this.d, this.e, r9, r10);
            return;
        L5:
            r9 = r13.get(0);
            r10 = null;
            goto L6
        }

        @Override // com.yy.mobile.framework.revenue.gppay.h
        public void onFail(int r3, @NonNull String r4) {
            if (PayMethodImpl.j(this.f) == null) goto L6;
            PayMethodImpl.j(this.f).b(r3, r4, null);
            return;
        }
    }

    class b implements com.android.billingclient.api.f {
        final /* synthetic */ l a;
        final /* synthetic */ com.yy.mobile.framework.revenue.gppay.diy.a b;
        final /* synthetic */ PayMethodImpl c;

        b(PayMethodImpl r1, l r2, com.yy.mobile.framework.revenue.gppay.diy.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.android.billingclient.api.f
        public void a(@NonNull com.android.billingclient.api.g r2) {
            this.a.a();
            com.yy.mobile.framework.revenue.gppay.diy.a r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r2.b());
            return;
        }

        @Override // com.android.billingclient.api.f
        public void d() {
            this.a.a();
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayMethodImpl", "onBillingServiceDisconnected");
        }
    }

    class c extends com.yy.mobile.framework.revenuesdk.baseapi.utils.e<BillingClient> {
        final /* synthetic */ PayMethodImpl b;

        c(PayMethodImpl r1) {
            this.b = r1;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.utils.e
        protected /* bridge */ /* synthetic */ BillingClient a() {
            return c();
        }

        protected BillingClient c() {
            return BillingClient.f(PayMethodImpl.f(this.b)).c(this.b).b().a();
        }
    }

    class d implements com.yy.mobile.framework.revenue.gppay.diy.a {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a a;
        final /* synthetic */ Context b;
        final /* synthetic */ PayMethodImpl c;

        d(PayMethodImpl r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2, Context r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void a() {
            com.yy.mobile.framework.revenuesdk.baseapi.a r0 = this.a;
            if (r0 == null) goto L5;
            GPInAppBillingStatus r1 = GPInAppBillingStatus.SERVICE_TIMEOUT;
            r0.b(r1.code, r1.message, null);
            return;
        L5:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PayMethodImpl", "hasHangPayJobs onTimeOut: callback is null", new Object[0]);
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void b(int r4) {
            GPInAppBillingStatus r0 = GPInAppBillingStatus.BILLING_UNAVAILABLE;
            if (r4 != r0.code) goto L8;
            com.yy.mobile.framework.revenuesdk.baseapi.a r1 = this.a;
            if (r1 == null) goto L7;
            r1.b(r4, r0.message, null);
            return;
        L7:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PayMethodImpl", "hasHangPayJobs onSetupFinished: callback is null", new Object[0]);
            return;
        L8:
            PayMethodImpl.g(this.c, this.b, "inapp", this.a);
        }
    }

    class e implements com.yy.mobile.framework.revenue.gppay.diy.a {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a a;
        final /* synthetic */ Context b;
        final /* synthetic */ PayMethodImpl c;

        e(PayMethodImpl r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2, Context r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void a() {
            com.yy.mobile.framework.revenuesdk.baseapi.a r0 = this.a;
            if (r0 == null) goto L5;
            GPInAppBillingStatus r1 = GPInAppBillingStatus.SERVICE_TIMEOUT;
            r0.b(r1.code, r1.message, null);
            return;
        L5:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PayMethodImpl", "hasHangSubscribeJobs onTimeOut: callback is null", new Object[0]);
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void b(int r4) {
            GPInAppBillingStatus r0 = GPInAppBillingStatus.BILLING_UNAVAILABLE;
            if (r4 != r0.code) goto L8;
            com.yy.mobile.framework.revenuesdk.baseapi.a r1 = this.a;
            if (r1 == null) goto L7;
            r1.b(r4, r0.message, null);
            return;
        L7:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PayMethodImpl", "hasHangSubscribeJobs onSetupFinished: callback is null", new Object[0]);
            return;
        L8:
            PayMethodImpl.g(this.c, this.b, "subs", this.a);
        }
    }

    class f implements com.yy.mobile.framework.revenue.gppay.diy.a {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a a;
        final /* synthetic */ PurchaseInfo b;
        final /* synthetic */ PayMethodImpl c;

        f(PayMethodImpl r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2, PurchaseInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void a() {
            com.yy.mobile.framework.revenuesdk.baseapi.a r0 = this.a;
            GPInAppBillingStatus r1 = GPInAppBillingStatus.SERVICE_TIMEOUT;
            r0.b(r1.code, r1.message, null);
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void b(int r4) {
            GPInAppBillingStatus r0 = GPInAppBillingStatus.BILLING_UNAVAILABLE;
            if (r4 != r0.code) goto L8;
            com.yy.mobile.framework.revenuesdk.baseapi.a r1 = this.a;
            if (r1 == null) goto L7;
            r1.b(r4, r0.message, null);
            return;
        L7:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PayMethodImpl", "doHangJob onSetupFinished: callback is null", new Object[0]);
            return;
        L8:
            PayMethodImpl.h(this.c, this.b, this.a);
        }
    }

    class g implements com.yy.mobile.framework.revenue.gppay.diy.a {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.c a;
        final /* synthetic */ Activity b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;
        final /* synthetic */ boolean f;
        final /* synthetic */ PayMethodImpl g;

        g(PayMethodImpl r1, com.yy.mobile.framework.revenuesdk.payapi.c r2, Activity r3, String r4, String r5, long r6, boolean r8) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r8;
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void a() {
            if (PayMethodImpl.j(this.g) == null) goto L5;
            com.yy.mobile.framework.revenuesdk.payapi.c r0 = PayMethodImpl.j(this.g);
            GPInAppBillingStatus r1 = GPInAppBillingStatus.SERVICE_TIMEOUT;
            int r2 = r1.code;
            String r3 = "connection gp service: " + r1.message;
            com.yy.mobile.framework.revenuesdk.baseapi.c.a r4 = com.yy.mobile.framework.revenuesdk.baseapi.c.m;
            r0.b(r2, r3, r4.a());
            PayMethodImpl.j(this.g).d(PurchaseStatus.PAY_FAIL, r4.a());
            return;
        L5:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PayMethodImpl", "requestPay onTimeOut: callback is null", new Object[0]);
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void b(int r10) {
            GPInAppBillingStatus r0 = GPInAppBillingStatus.BILLING_UNAVAILABLE;
            if (r10 != r0.code) goto L5;
            com.yy.mobile.framework.revenuesdk.payapi.c r1 = this.a;
            String r2 = "connection gp service: " + r0.message;
            com.yy.mobile.framework.revenuesdk.baseapi.c.a r3 = com.yy.mobile.framework.revenuesdk.baseapi.c.m;
            r1.b(r10, r2, r3.a());
            this.a.d(PurchaseStatus.PAY_FAIL, r3.a());
            return;
        L5:
            PayMethodImpl.i(this.g, this.b, this.c, this.d, this.e, this.f);
        }
    }

    class h implements com.yy.mobile.framework.revenue.gppay.diy.a {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.c a;
        final /* synthetic */ Activity b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;
        final /* synthetic */ boolean f;
        final /* synthetic */ PayMethodImpl g;

        h(PayMethodImpl r1, com.yy.mobile.framework.revenuesdk.payapi.c r2, Activity r3, String r4, String r5, long r6, boolean r8) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r8;
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void a() {
            com.yy.mobile.framework.revenuesdk.payapi.c r0 = this.a;
            GPInAppBillingStatus r1 = GPInAppBillingStatus.SERVICE_TIMEOUT;
            r0.b(r1.code, "connection gp service: " + r1.message, null);
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void b(int r11) {
            GPInAppBillingStatus r0 = GPInAppBillingStatus.BILLING_UNAVAILABLE;
            if (r11 != r0.code) goto L5;
            this.a.b(r11, "connection gp service: " + r0.message, null);
            return;
        L5:
            PayMethodImpl.k(this.g, this.b, this.c, this.d, this.e, this.f);
        }
    }

    class i implements com.yy.mobile.framework.revenue.gppay.diy.a {
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a a;
        final /* synthetic */ List b;
        final /* synthetic */ String c;
        final /* synthetic */ PayMethodImpl d;

        i(PayMethodImpl r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2, List r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void a() {
            com.yy.mobile.framework.revenuesdk.baseapi.a r0 = this.a;
            GPInAppBillingStatus r1 = GPInAppBillingStatus.SERVICE_TIMEOUT;
            r0.b(r1.code, r1.message, null);
        }

        @Override // com.yy.mobile.framework.revenue.gppay.diy.a
        public void b(int r4) {
            GPInAppBillingStatus r0 = GPInAppBillingStatus.BILLING_UNAVAILABLE;
            if (r4 != r0.code) goto L5;
            this.a.b(r4, r0.message, null);
            return;
        L5:
            PayMethodImpl.l(this.d, this.b, this.c, this.a);
        }
    }

    class j implements com.yy.mobile.framework.revenue.gppay.h {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.a b;
        final /* synthetic */ PayMethodImpl c;

        j(PayMethodImpl r1, List r2, com.yy.mobile.framework.revenuesdk.baseapi.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.mobile.framework.revenue.gppay.h
        public void a(boolean r1, @NonNull List<? extends SkuDetails> r2, @NonNull List<ProductDetails> r3) {
            if (r1 == false) goto L7;
            Iterator<ProductDetails> r4 = r3.iterator();
        L5:
            if (r4.hasNext() == false) goto L11;
            ProductDetails r5 = r4.next();
            this.a.add(com.yy.mobile.framework.revenue.gppay.a.d(r5));
        L11:
            com.yy.mobile.framework.revenuesdk.baseapi.a r6 = this.b;
            if (r6 == null) goto L17;
            r6.a(this.a, null);
            return;
        L17:
            return;
        L7:
            Iterator<? extends SkuDetails> r7 = r2.iterator();
        L9:
            if (r7.hasNext() == false) goto L11;
            SkuDetails r8 = r7.next();
            this.a.add(com.yy.mobile.framework.revenue.gppay.a.e(r8));
            goto L9
        }

        @Override // com.yy.mobile.framework.revenue.gppay.h
        public void onFail(int r3, @NonNull String r4) {
            com.yy.mobile.framework.revenuesdk.baseapi.a r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r3, r4, null);
            return;
        }
    }

    class k implements com.yy.mobile.framework.revenue.gppay.h {
        final /* synthetic */ Activity a;
        final /* synthetic */ long b;
        final /* synthetic */ boolean c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ PayMethodImpl f;

        k(PayMethodImpl r1, Activity r2, long r3, boolean r5, String r6, String r7) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.e = r7;
        }

        @Override // com.yy.mobile.framework.revenue.gppay.h
        public void a(boolean r12, @NonNull List<? extends SkuDetails> r13, @NonNull List<ProductDetails> r14) {
            if (r12 == false) goto L5;
            ProductDetails r10 = r14.get(0);
            SkuDetails r9 = null;
        L6:
            PayMethodImpl.m(this.f, this.a, this.b, this.c, this.d, this.e, r9, r10);
            return;
        L5:
            r9 = r13.get(0);
            r10 = null;
            goto L6
        }

        @Override // com.yy.mobile.framework.revenue.gppay.h
        public void onFail(int r3, @NonNull String r4) {
            if (PayMethodImpl.j(this.f) == null) goto L6;
            PayMethodImpl.j(this.f).b(r3, r4, null);
            return;
        }
    }

    private static class l {
        com.yy.mobile.framework.revenue.gppay.diy.a a;
        Runnable b;

        class a implements Runnable {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.a.a();
            }
        }

        l(com.yy.mobile.framework.revenue.gppay.diy.a r4) {
            this.b = new a(this);
            this.a = r4;
            com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().u(this.b, 60000);
        }

        void a() {
            com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().W(this.b);
        }
    }

    public PayMethodImpl() {
        this.g = new c(this);
    }

    private void A(com.yy.mobile.framework.revenue.gppay.diy.a r4) {
        l r0 = new l(r4);
        this.g.b().j(new b(this, r0, r4));
    }

    private void B(final Activity r17, final long r18, boolean r20, String r21, String r22, @Nullable final SkuDetails r23, @Nullable final ProductDetails r24) {
        PayloadHelper.j(new PayloadHelper.c.a().f(r21).g(r22).c(r17).h(Long.valueOf(r18)).b(Arrays.asList(new PayloadHelper.CacheSource[]{PayloadHelper.CacheSource.Sp})).a());
        if (r20 == false) goto L5;
        String r2 = PayloadHelper.f(r21);
    L6:
        final String r15 = r2;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", "startPay: uid = " + r18 + ", isSetProfileId = " + r20 + ", productId = " + r22 + ", enablePaymentFailureRetries = " + this.f);
        if (this.f == false) goto L9;
        this.d = new BillingErrorHandler(this.g.b(), new com.yy.mobile.framework.revenue.gppay.d(this, r17, r18, r23, r24, r15));
    L10:
        com.yy.mobile.framework.revenue.gppay.a.b(this.g.b(), r17, r18, r23, r24, r15);
        com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> r0 = this.c;
        if (r0 == null) goto L14;
        r0.c();
        return;
    L14:
        return;
    L9:
        this.d = null;
        goto L10
    L5:
        r2 = "";
        goto L6
    }

    public static /* synthetic */ void a(PayMethodImpl r0, com.yy.mobile.framework.revenuesdk.baseapi.a r1, com.android.billingclient.api.g r2, List r3) {
        r0.s(r1, r2, r3);
    }

    public static /* synthetic */ void b(com.yy.mobile.framework.revenuesdk.baseapi.a r0, com.android.billingclient.api.g r1, String r2) {
        r(r0, r1, r2);
    }

    public static /* synthetic */ void c(PayMethodImpl r0, com.yy.mobile.framework.revenuesdk.baseapi.c r1, BillingErrorHandler r2, com.yy.mobile.framework.revenuesdk.payapi.c r3, com.android.billingclient.api.g r4, int r5) {
        r0.t(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void d(PayMethodImpl r0, Activity r1, long r2, SkuDetails r4, ProductDetails r5, String r6) {
        r0.u(r1, r2, r4, r5, r6);
    }

    public static /* synthetic */ void e(com.yy.mobile.framework.revenuesdk.payapi.a r0, com.android.billingclient.api.g r1) {
        q(r0, r1);
    }

    static /* synthetic */ Context f(PayMethodImpl r0) {
        return r0.b;
    }

    static /* synthetic */ void g(PayMethodImpl r0, Context r1, String r2, com.yy.mobile.framework.revenuesdk.baseapi.a r3) {
        r0.o(r1, r2, r3);
    }

    static /* synthetic */ void h(PayMethodImpl r0, PurchaseInfo r1, com.yy.mobile.framework.revenuesdk.baseapi.a r2) {
        r0.n(r1, r2);
    }

    static /* synthetic */ void i(PayMethodImpl r0, Activity r1, String r2, String r3, long r4, boolean r6) {
        r0.y(r1, r2, r3, r4, r6);
    }

    static /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.c j(PayMethodImpl r0) {
        return r0.c;
    }

    static /* synthetic */ void k(PayMethodImpl r0, Activity r1, String r2, String r3, long r4, boolean r6) {
        r0.z(r1, r2, r3, r4, r6);
    }

    static /* synthetic */ void l(PayMethodImpl r0, List r1, String r2, com.yy.mobile.framework.revenuesdk.baseapi.a r3) {
        r0.x(r1, r2, r3);
    }

    static /* synthetic */ void m(PayMethodImpl r0, Activity r1, long r2, boolean r4, String r5, String r6, SkuDetails r7, ProductDetails r8) {
        r0.B(r1, r2, r4, r5, r6, r7, r8);
    }

    private void n(PurchaseInfo r4, final com.yy.mobile.framework.revenuesdk.baseapi.a<String> r5) {
        this.g.b().b(com.android.billingclient.api.h.b().b(new Purchase(r4.data, r4.signature).c()).a(), new com.yy.mobile.framework.revenue.gppay.e(r5));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PayMethodImpl", "onPaySuccess errorMsg = " + e.getMessage(), new Object[0]);
        if (r5 == null) goto L11;
        r5.b(-1, "consume fail! Exception:" + e.getMessage(), null);
        return;
    }

    private void o(Context r2, String r3, final com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r4) {
        o r5 = o.a().b(r3).a();
        this.g.b().h(r5, new com.yy.mobile.framework.revenue.gppay.c(this, r4));
    }

    private boolean p() {
        return this.g.b().d();
    }

    private static /* synthetic */ void q(com.yy.mobile.framework.revenuesdk.payapi.a r1, com.android.billingclient.api.g r2) {
        r1.a(r2.b(), r2.a());
    }

    private static /* synthetic */ void r(com.yy.mobile.framework.revenuesdk.baseapi.a r7, com.android.billingclient.api.g r8, String r9) {
        Locale r0 = Locale.ENGLISH;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", String.format(r0, "onConsumeResponse responseCode = %d,purchaseToken=%s", new Object[]{Integer.valueOf(r8.b()), r9}));
        if (r7 == null) goto L9;
        Object[] r1 = new Object[2];
        if (r8.b() != 0) goto L7;
        r1[0] = Integer.valueOf(r8.b());
        r1[1] = r9;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", String.format(r0, "onConsumeResponse---onSuccess responseCode = %d, purchaseToken=%s", r1));
        r7.a(r9, null);
        return;
    L7:
        r1[0] = Integer.valueOf(r8.b());
        r1[1] = r9;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("Revenue.PayMethodImpl", String.format(r0, "onConsumeResponse---onFail responseCode = %d, purchaseToken=%s", r1), new Object[0]);
        r7.b(r8.b(), "consume fail", null);
        return;
    }

    private /* synthetic */ void s(com.yy.mobile.framework.revenuesdk.baseapi.a r1, com.android.billingclient.api.g r2, List r3) {
        v(r2, r3, r1);
    }

    private /* synthetic */ void t(com.yy.mobile.framework.revenuesdk.baseapi.c r3, BillingErrorHandler r4, com.yy.mobile.framework.revenuesdk.payapi.c r5, com.android.billingclient.api.g r6, int r7) {
        if (r7 <= 0) goto L4;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayMethodImpl", "Retry has no effect, disable enablePaymentFailureRetries");
        this.f = false;
    L4:
        GPInAppBillingStatus r8 = GPInAppBillingStatus.valueOf(r6.b());
        r3.r(r7);
        if (r4 == null) goto L7;
        r3.s(r4.g());
    L7:
        r5.b(r8.getCode(), r8.getMessage(), r3);
    }

    private /* synthetic */ void u(Activity r9, long r10, SkuDetails r12, ProductDetails r13, String r14) {
        com.yy.mobile.framework.revenue.gppay.a.b(this.g.b(), r9, r10, r12, r13, r14);
    }

    private void v(@NonNull com.android.billingclient.api.g r8, @NonNull List<Purchase> r9, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r10) {
        if (r8.b() == 0) goto L5;
        r10.b(r8.b(), "query fail!", null);
        return;
    L5:
        if (r9.size() == 0) goto L13;
        ArrayList r11 = new ArrayList();
        Iterator<Purchase> r12 = r9.iterator();
    L8:
        if (r12.hasNext() == false) goto L10;
        Purchase r3 = r12.next();
        r11.add(new PurchaseInfo(r3.a(), r3.d(), com.yy.mobile.framework.revenue.gppay.purchase.a.a(r3.b())));
        goto L8
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", "resultList size: " + r11.size());
        if (r11.size() <= 0) goto L13;
        r10.a(r11, null);
        return;
    L13:
        r10.b(301, " PurchasesList size=0", null);
    }

    private String w(@Nullable List<Purchase> r3) {
        if (r3 != null) goto L4;
        return "empty";
    L4:
        if (r3.isEmpty() == true) goto L14;
        StringBuilder r0 = new StringBuilder();
        Iterator<Purchase> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L10;
        r0.append(r4.next().toString());
        r0.append(" | ");
        goto L7
    L10:
        return r0.toString();
    L14:
        return "empty";
    }

    private void x(List<String> r4, String r5, com.yy.mobile.framework.revenuesdk.baseapi.a<List<com.yy.mobile.framework.revenuesdk.payapi.bean.l>> r6) {
        ArrayList r0 = new ArrayList();
        com.yy.mobile.framework.revenue.gppay.a.c(this.g.b(), r4, r5, new j(this, r0, r6));
    }

    private void y(Activity r13, String r14, String r15, long r16, boolean r18) {
        ArrayList r0 = new ArrayList();
        r0.add(r14);
        com.yy.mobile.framework.revenue.gppay.a.c(this.g.b(), r0, "inapp", new k(this, r13, r16, r18, r15, r14));
    }

    private void z(Activity r13, String r14, String r15, long r16, boolean r18) {
        com.android.billingclient.api.g r0 = this.g.b().c("subscriptions");
        if (r0.b() == 0) goto L9;
        com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> r1 = this.c;
        if (r1 == null) goto L7;
        GPInAppBillingStatus r2 = GPInAppBillingStatus.FEATURE_NOT_SUPPORTED;
        r1.b(r2.code, r2.message, null);
    L7:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", String.format(Locale.ENGLISH, "requestPaySubscription %s", new Object[]{r0.a()}));
        return;
    L9:
        ArrayList r9 = new ArrayList();
        r9.add(r14);
        com.yy.mobile.framework.revenue.gppay.a.c(this.g.b(), r9, "subs", new a(this, r13, r16, r18, r15, r14));
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public void acknowledgePurchase(String r3, final com.yy.mobile.framework.revenuesdk.payapi.a r4) {
        com.android.billingclient.api.a r5 = com.android.billingclient.api.a.b().b(r3).a();
        this.g.b().a(r5, new com.yy.mobile.framework.revenue.gppay.f(r4));
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean doHangJob(Context r1, String r2, @NonNull PurchaseInfo r3, com.yy.mobile.framework.revenuesdk.baseapi.a<String> r4) {
        if (p() == true) goto L5;
        A(new f(this, r4, r3));
        return true;
    L5:
        n(r3, r4);
        return true;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public void enablePaymentFailureRetries(boolean r3) {
        this.f = r3;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", "enablePaymentFailureRetries = " + r3);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean hasHangPayJobs(@Nullable Context r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r4) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", "---hasHangPayJobs---");
        this.b = r3;
        if (p() == true) goto L5;
        A(new d(this, r4, r3));
        return true;
    L5:
        o(r3, "inapp", r4);
        return true;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean hasHangSubscribeJobs(@Nullable Context r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r4) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", "---hasHangSubscribeJobs---");
        this.b = r3;
        if (p() == true) goto L5;
        A(new e(this, r4, r3));
        return true;
    L5:
        o(r3, "subs", r4);
        return true;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean isSupported(Context r2) {
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(r2) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.android.billingclient.api.m
    public void onPurchasesUpdated(@NonNull com.android.billingclient.api.g r11, @Nullable List<Purchase> r12) {
        final com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> r0 = this.c;
        final BillingErrorHandler r1 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        final com.yy.mobile.framework.revenuesdk.baseapi.c r2 = new com.yy.mobile.framework.revenuesdk.baseapi.c();
        if (r1 == null) goto L8;
        r2.r(r1.c());
        r2.s(r1.g());
    L8:
        int r3 = r11.b();
        if (TextUtils.isEmpty(r11.a()) == false) goto L11;
        String r4 = "";
    L12:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.g("Revenue.PayMethodImpl", "onPurchasesUpdated responseCode = %d, debugMessage = %s, purchases = %s", new Object[]{Integer.valueOf(r3), r4, w(r12)});
        if (r3 != 0) goto L19;
        if (r12 != null) goto L16;
    L18:
        GPInAppBillingStatus r13 = GPInAppBillingStatus.ERROR_PURCHASES_INFO_EMPTY;
        r0.b(r13.getCode(), r13.getMessage(), r2);
        return;
    L16:
        if (r12.size() <= 0) goto L18;
        PurchaseInfo r14 = new PurchaseInfo(r12.get(0).a(), r12.get(0).d(), com.yy.mobile.framework.revenue.gppay.purchase.a.a(r12.get(0).b()));
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", String.format(Locale.ENGLISH, "onPurchasesUpdate -- PurchaseInfo：data =%s , sign =%s", new Object[]{r14.data, r14.signature}));
        r0.a(r14, r2);
        return;
    L19:
        com.yy.mobile.framework.revenue.gppay.b r15 = new com.yy.mobile.framework.revenue.gppay.g(this, r2, r1, r0);
        if (r1 == null) goto L22;
        r1.d(r11, r15);
        return;
    L22:
        r15.a(r11, 0);
        return;
    L11:
        r4 = r11.a();
        goto L12
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean queryHistoryPurchaseBySkuType(@NonNull Context r2, String r3, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r4) {
        if (TextUtils.equals(r3, "inapp") == false) goto L6;
        hasHangPayJobs(r2, r4);
        return false;
    L6:
        if (TextUtils.equals(r3, "subs") == false) goto L8;
        hasHangSubscribeJobs(r2, r4);
        return false;
    L8:
        r4.b(-1, "no support skutype", null);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean querySkuDetails(Context r2, List<String> r3, String r4, com.yy.mobile.framework.revenuesdk.baseapi.a<List<com.yy.mobile.framework.revenuesdk.payapi.bean.l>> r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        this.b = r2;
        if (p() == true) goto L8;
        A(new i(this, r5, r3, r4));
    L9:
        return false;
    L8:
        x(r3, r4, r5);
        goto L9
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod
    public void requestPay(Activity r9, long r10, com.yy.mobile.framework.revenuesdk.payapi.bean.h r12, String r13, boolean r14, com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> r15) {
        requestPay(r9, r10, r12.A, r13, r14, r15);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public void requestPay(Activity r12, long r13, String r15, String r16, boolean r17, com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> r18) {
        if (r18 != null) goto L5;
        return;
    L5:
        this.e = System.currentTimeMillis();
        this.c = r18;
        this.b = r12.getApplication();
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", String.format(Locale.ENGLISH, "---requestPay uid = %d,productId = %s, payload = %s ,requestTime = %s ---", new Object[]{Long.valueOf(r13), r15, r16, Long.valueOf(this.e)}));
        if (p() == true) goto L8;
        A(new g(this, r18, r12, r15, r16, r13, r17));
        return;
    L8:
        y(r12, r15, r16, r13, r17);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.DefaultPayMethod, com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public void requestSubscription(Activity r12, long r13, String r15, String r16, boolean r17, com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> r18) {
        if (r18 != null) goto L5;
        return;
    L5:
        this.c = r18;
        this.b = r12;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayMethodImpl", String.format(Locale.ENGLISH, "---requestSubscription uid = %d,productId = %s, payload = %s---", new Object[]{Long.valueOf(r13), r15, r16}));
        if (p() == true) goto L8;
        A(new h(this, r18, r12, r15, r16, r13, r17));
        return;
    L8:
        z(r12, r15, r16, r13, r17);
    }
}
