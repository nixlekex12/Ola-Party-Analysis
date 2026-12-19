package com.yy.hiyo.wallet.recharge.internal.sdk;

import android.app.Activity;
import android.content.Intent;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.ProductType;
import com.yy.hiyo.wallet.base.n;
import com.yy.hiyo.wallet.base.o;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.platform.PlatformPayFactory;
import com.yy.mobile.framework.revenuesdk.baseapi.PurchaseStatus;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements n {

    @NotNull
    public static final a a = null;
    public static b b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a() {
            b r0 = d.b;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("sdkProvider");
            return null;
        }

        public final void b(@NotNull b r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            d.b = r2;
        }
    }

    public interface b {
        @NotNull
        IAppPayService a();
    }

    public static final class c implements com.yy.mobile.framework.revenuesdk.baseapi.a<String> {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.a> a;
        final /* synthetic */ com.yy.billing.base.a b;

        c(com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.a> r1, com.yy.billing.base.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(String r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r1, @Nullable String r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
            com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.a> r4 = this.a;
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            PayUtils.i(r4, r1, r2);
        }

        public void e(@Nullable String r1, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            PayUtils.l(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.recharge.internal.sdk.d$d, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C2544d implements com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.a>> a;

        C2544d(com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.a>> r1) {
            this.a = r1;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(List<PurchaseInfo> r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r5, @Nullable String r6, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r7) {
            if (r5 != 0) goto L5;
        L10:
            m.l("FTPay.SDK.GpPay", "queryPurchases onFail, purchase empty: " + r5 + ", " + r6, new Object[0]);
            PayUtils.l(this.a, r.m());
            return;
        L5:
            if (r5 == 301) goto L10;
            m.d("FTPay.SDK.GpPay", "queryPurchases onFail " + r5 + ", " + r6, new Object[0]);
            com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.a>> r8 = this.a;
            if (r6 != null) goto L9;
            r6 = "";
        L9:
            PayUtils.i(r8, r5, r6);
        }

        public void e(@Nullable List<PurchaseInfo> r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
            StringBuilder r5 = new StringBuilder();
            r5.append("queryPurchases onSuccess ");
            if (r3 == null) goto L5;
            Integer r0 = Integer.valueOf(r3.size());
        L6:
            r5.append(r0);
            m.l("FTPay.SDK.GpPay", r5.toString(), new Object[0]);
            com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.a>> r6 = this.a;
            if (r3 != null) goto L9;
            r3 = r.m();
        L9:
            ArrayList r1 = new ArrayList(r.w(r3, 10));
            Iterator<T> r7 = r3.iterator();
        L11:
            if (r7.hasNext() == false) goto L13;
            r1.add(com.yy.hiyo.wallet.recharge.internal.sdk.b.a((PurchaseInfo) r7.next()));
            goto L11
        L13:
            PayUtils.l(r6, r1);
            return;
        L5:
            r0 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.mobile.framework.revenuesdk.baseapi.a<List<com.yy.mobile.framework.revenuesdk.payapi.bean.l>> {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.c>> a;
        final /* synthetic */ d b;

        e(com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.c>> r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(List<com.yy.mobile.framework.revenuesdk.payapi.bean.l> r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r3, @Nullable String r4, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r5) {
            m.d("FTPay.SDK.GpPay", "querySkuDetails onFail " + r3 + ", " + r4, new Object[0]);
            com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.c>> r6 = this.a;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            PayUtils.i(r6, r3, r4);
        }

        public void e(@Nullable List<com.yy.mobile.framework.revenuesdk.payapi.bean.l> r5, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r6) {
            StringBuilder r7 = new StringBuilder();
            r7.append("querySkuDetails onSuccess ");
            boolean r0 = true;
            if (r5 == null) goto L5;
            Boolean r1 = Boolean.valueOf(!r5.isEmpty());
        L6:
            r7.append(r1);
            m.l("FTPay.SDK.GpPay", r7.toString(), new Object[0]);
            if (r5 != null) goto L9;
        L12:
            if (r0 == false) goto L14;
            PayUtils.i(this.a, 30001, "sku empty");
            return;
        L14:
            com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.c>> r8 = this.a;
            d r2 = this.b;
            ArrayList r3 = new ArrayList(r.w(r5, 10));
            Iterator<T> r9 = r5.iterator();
        L16:
            if (r9.hasNext() == false) goto L18;
            r3.add(d.i(r2, (com.yy.mobile.framework.revenuesdk.payapi.bean.l) r9.next()));
            goto L16
        L18:
            PayUtils.l(r8, r3);
            return;
        L9:
            if (r5.isEmpty() == true) goto L12;
            r0 = false;
            goto L12
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class f implements com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> {
        final /* synthetic */ String a;
        final /* synthetic */ o<com.yy.billing.base.b> b;

        f(String r1, o<com.yy.billing.base.b> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(Object r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e((PurchaseInfo) r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r1, @Nullable String r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
            PayUtils.i(this.b, r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.payapi.c
        public void c() {
        }

        @Override // com.yy.mobile.framework.revenuesdk.payapi.c
        public void d(@Nullable PurchaseStatus r1, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
        }

        public void e(@Nullable PurchaseInfo r8, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r9) {
            if (r8 == null) goto L8;
            String r1 = r8.data;
            String r2 = r8.signature;
            if (r9 == null) goto L6;
            String r10 = r9.d();
        L7:
            com.yy.billing.base.b r6 = new com.yy.billing.base.b(r1, r2, r10, this.a, "");
            PayUtils.l(this.b, r6);
            return;
        L6:
            r10 = null;
            goto L7
        L8:
            PayUtils.i(this.b, 30001, "result null");
        }
    }

    static {
        a = new a(null);
    }

    public d() {
    }

    public static /* synthetic */ void h(com.yy.hiyo.wallet.base.pay.callback.a r0, com.yy.billing.base.a r1, int r2, String r3) {
        j(r0, r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.billing.base.c i(d r0, com.yy.mobile.framework.revenuesdk.payapi.bean.l r1) {
        return r0.k(r1);
    }

    private static final void j(com.yy.hiyo.wallet.base.pay.callback.a r1, com.yy.billing.base.a r2, int r3, String r4) {
        Intrinsics.checkNotNullParameter(r2, "$purchase");
        if (r3 != 0) goto L5;
        PayUtils.l(r1, r2);
        return;
    L5:
        if (r4 != null) goto L7;
        r4 = "";
    L7:
        PayUtils.i(r1, r3, r4);
    }

    private final com.yy.billing.base.c k(com.yy.mobile.framework.revenuesdk.payapi.bean.l r6) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        String r1 = r6.k;
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        JSONObject r3 = r0.put("productId", r1);
        String r4 = r6.n;
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        JSONObject r5 = r3.put("type", r4);
        String r7 = r6.h;
        if (r7 != null) goto L11;
        r7 = "";
    L11:
        JSONObject r8 = r5.put("price", r7).put("price_amount_micros", r6.i);
        String r9 = r6.j;
        if (r9 != null) goto L14;
        r9 = "";
    L14:
        JSONObject r10 = r8.put("price_currency_code", r9);
        String r11 = r6.m;
        if (r11 != null) goto L17;
        r11 = "";
    L17:
        JSONObject r12 = r10.put("title", r11);
        String r13 = r6.a;
        if (r13 != null) goto L20;
        r13 = "";
    L20:
        JSONObject r14 = r12.put("description", r13);
        String r15 = r6.l;
        if (r15 != null) goto L23;
        r15 = "";
    L23:
        JSONObject r16 = r14.put("subscriptionPeriod", r15);
        String r17 = r6.b;
        if (r17 != null) goto L26;
        r17 = "";
    L26:
        JSONObject r18 = r16.put("freeTrialPeriod", r17);
        String r19 = r6.c;
        if (r19 != null) goto L29;
        r19 = "";
    L29:
        JSONObject r20 = r18.put("introductoryPrice", r19).put("introductoryPriceAmountMicros", r6.d);
        String r21 = r6.f;
        if (r21 != null) goto L32;
        r21 = "";
    L32:
        JSONObject r22 = r20.put("introductoryPricePeriod", r21).put("introductoryPriceCycles", r6.e);
        com.yy.billing.base.c.a r23 = new com.yy.billing.base.c.a();
        String r24 = r6.k;
        if (r24 != null) goto L35;
        r24 = "";
    L35:
        com.yy.billing.base.c.a r25 = r23.z(r24);
        String r26 = r6.n;
        if (r26 != null) goto L38;
        r26 = "";
    L38:
        com.yy.billing.base.c.a r27 = r25.C(r26);
        String r28 = r6.h;
        if (r28 != null) goto L41;
        r28 = "";
    L41:
        com.yy.billing.base.c.a r29 = r27.w(r28).x(Long.valueOf(r6.i));
        String r30 = r6.j;
        if (r30 == null) goto L46;
        r2 = r30;
    L46:
        return r29.y(r2).B(r6.m).b(r6.a).A(r6.l).c(r6.b).r(r6.c).s(Long.valueOf(r6.d)).u(r6.f).t(Integer.valueOf(r6.e)).v(r22.toString()).a();
    }

    @Override // com.yy.hiyo.wallet.base.n
    public void a(@NotNull com.yy.socialplatformbase.platform.google.billing.a r2, @NotNull Activity r3) {
        Intrinsics.checkNotNullParameter(r2, "iPayConnectCallback");
        Intrinsics.checkNotNullParameter(r3, "activity");
    }

    @Override // com.yy.hiyo.wallet.base.n
    public void b(@NotNull ProductType r8, @NotNull List<String> r9, @NotNull com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.c>> r10) {
        Intrinsics.checkNotNullParameter(r8, "type");
        Intrinsics.checkNotNullParameter(r9, "skus");
        Intrinsics.checkNotNullParameter(r10, "callback");
        m.l("FTPay.SDK.GpPay", "querySkuDetails " + r8 + ", " + r9, new Object[0]);
        a.a().a().querySkuDetails(com.yy.base.g.b, PayType.GOOGLE_PLAY, r9, PlatformPayFactory.a.e(r8), new e(r10, this));
    }

    @Override // com.yy.hiyo.wallet.base.n
    @NotNull
    public String c() {
        return "revenue";
    }

    @Override // com.yy.hiyo.wallet.base.n
    public void d(@NotNull ProductType r5, @NotNull final com.yy.billing.base.a r6, @Nullable final com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.a> r7) {
        Intrinsics.checkNotNullParameter(r5, "type");
        Intrinsics.checkNotNullParameter(r6, "purchase");
        m.l("FTPay.SDK.GpPay", "consume " + r5 + ", " + r6, new Object[0]);
        if (r5 != ProductType.INAPP) goto L5;
        a.a().a().consumeProduct(PayType.GOOGLE_PLAY, new PurchaseInfo(r6.a(), r6.f()), new c(r7, r6));
        return;
    L5:
        a.a().a().acknowledgePurchase(PayType.GOOGLE_PLAY, r6.e(), new com.yy.hiyo.wallet.recharge.internal.sdk.c(r7, r6));
    }

    @Override // com.yy.hiyo.wallet.base.n
    public void e(@NotNull Activity r7, @NotNull String r8, @NotNull ProductType r9, @NotNull String r10, @Nullable String r11, @Nullable String r12, @NotNull o<com.yy.billing.base.b> r13) {
        Intrinsics.checkNotNullParameter(r7, "activity");
        Intrinsics.checkNotNullParameter(r8, "productId");
        Intrinsics.checkNotNullParameter(r9, "type");
        Intrinsics.checkNotNullParameter(r10, "payload");
        Intrinsics.checkNotNullParameter(r13, "callback");
        f r5 = new f(r10, r13);
        if (r9 != ProductType.SUBS) goto L5;
        a.a().a().requestSubscription(r7, PayType.GOOGLE_PLAY, r8, r10, r5);
        return;
    L5:
        a.a().a().requestPay(r7, PayType.GOOGLE_PLAY, r8, r10, r5);
    }

    @Override // com.yy.hiyo.wallet.base.n
    public void f(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.wallet.base.n
    public void g(@NotNull ProductType r5, @NotNull com.yy.hiyo.wallet.base.pay.callback.a<List<com.yy.billing.base.a>> r6) {
        Intrinsics.checkNotNullParameter(r5, "type");
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("FTPay.SDK.GpPay", "queryPurchases " + r5, new Object[0]);
        a.a().a().queryHistoryPurchaseBySkuType(com.yy.base.g.b, PayType.GOOGLE_PLAY, PlatformPayFactory.a.e(r5), new C2544d(r6));
    }

    @Override // com.yy.hiyo.wallet.base.n
    public void onActivityResult(int r1, int r2, @Nullable Intent r3) {
        n.a.a(this, r1, r2, r3);
    }
}
