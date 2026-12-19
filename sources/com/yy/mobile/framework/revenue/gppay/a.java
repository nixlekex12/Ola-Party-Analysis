package com.yy.mobile.framework.revenue.gppay;

import android.app.Activity;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.k;
import com.android.billingclient.api.n;
import com.android.billingclient.api.p;
import com.android.billingclient.api.q;
import com.yy.mobile.framework.revenuesdk.payapi.bean.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenue.gppay.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2660a implements k {
        final /* synthetic */ h a;

        C2660a(h r1) {
            this.a = r1;
        }

        @Override // com.android.billingclient.api.k
        public void a(@NotNull com.android.billingclient.api.g r4, @NotNull List<ProductDetails> r5) {
            Intrinsics.checkNotNullParameter(r4, "billingResult");
            Intrinsics.checkNotNullParameter(r5, "result");
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.BillingCompat", "queryProductDetailsAsync: responseCode = " + r4.b() + ", result.size = " + r5.size());
            StringBuilder r0 = new StringBuilder();
            r0.append("querySkuDetailsAsync: result = ");
            r0.append(r5);
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.BillingCompat", r0.toString());
            if (r4.b() == 0) goto L5;
            this.a.onFail(r4.b(), "query sku details fail");
            return;
        L5:
            if (r5.isEmpty() == false) goto L8;
            h r6 = this.a;
            GPInAppBillingStatus r7 = GPInAppBillingStatus.ERROR_PURCHASES_INFO_EMPTY;
            int r1 = r7.code;
            String r8 = r7.message;
            Intrinsics.checkNotNullExpressionValue(r8, "ERROR_PURCHASES_INFO_EMPTY.message");
            r6.onFail(r1, r8);
            return;
        L8:
            this.a.a(true, r.m(), r.e0(r5));
        }
    }

    @Metadata
    public static final class b implements q {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // com.android.billingclient.api.q
        public void b(@NotNull com.android.billingclient.api.g r4, @Nullable List<? extends SkuDetails> r5) {
            Intrinsics.checkNotNullParameter(r4, "billingResult");
            StringBuilder r0 = new StringBuilder();
            r0.append("querySkuDetailsAsync: responseCode = ");
            r0.append(r4.b());
            r0.append(", result.size = ");
            if (r5 == null) goto L5;
            Object r1 = Integer.valueOf(r5.size());
        L6:
            r0.append(r1);
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.BillingCompat", r0.toString());
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.BillingCompat", "querySkuDetailsAsync: result = " + r5);
            if (r4.b() != 0) goto L14;
            if (r5 == null) goto L14;
            if (r5.isEmpty() == false) goto L13;
            h r6 = this.a;
            GPInAppBillingStatus r7 = GPInAppBillingStatus.ERROR_PURCHASES_INFO_EMPTY;
            int r2 = r7.code;
            String r8 = r7.message;
            Intrinsics.checkNotNullExpressionValue(r8, "ERROR_PURCHASES_INFO_EMPTY.message");
            r6.onFail(r2, r8);
            return;
        L13:
            this.a.a(false, r.e0(r5), r.m());
            return;
        L14:
            this.a.onFail(r4.b(), "query sku details fail");
            return;
        L5:
            r1 = "null";
            goto L6
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    private final boolean a(BillingClient r2) {
        if (r2.c("fff").b() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @JvmStatic
    @NotNull
    public static final com.android.billingclient.api.g b(@NotNull BillingClient r2, @NotNull Activity r3, long r4, @Nullable SkuDetails r6, @Nullable ProductDetails r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r2, "billingClient");
        Intrinsics.checkNotNullParameter(r3, "activity");
        Intrinsics.checkNotNullParameter(r8, "developerPayload");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.BillingCompat", "launchBillingFlow: uid = " + r4 + ", skuDetails = " + r6 + ", productDetails = " + r7 + ", developerPayload = " + r8);
        BillingFlowParams.a r0 = BillingFlowParams.a();
        Intrinsics.checkNotNullExpressionValue(r0, "newBuilder()");
        r0.b(com.yy.mobile.framework.revenuesdk.baseapi.utils.a.a(String.valueOf(r4)));
        if (r8.length() <= 0) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L8;
        r0.c(r8);
    L8:
        if (r6 == null) goto L10;
        r0.e(r6);
    L10:
        if (r7 == null) goto L17;
        BillingFlowParams.b.a r9 = BillingFlowParams.b.a().c(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "newBuilder()\n           …ctDetails(productDetails)");
        List<ProductDetails.d> r10 = r7.e();
        if (r10 == null) goto L16;
        ProductDetails.d r11 = (ProductDetails.d) r.j0(r10);
        if (r11 == null) goto L16;
        r9.b(r11.a());
    L16:
        r0.d(r.r(new BillingFlowParams.b[]{r9.a()}));
    L17:
        com.android.billingclient.api.g r12 = r2.e(r3, r0.a());
        Intrinsics.checkNotNullExpressionValue(r12, "billingClient.launchBill…y, paramsBuilder.build())");
        return r12;
    L5:
        r5 = false;
        goto L6
    }

    @JvmStatic
    public static final void c(@NotNull BillingClient r4, @NotNull List<String> r5, @NotNull String r6, @NotNull h r7) {
        Intrinsics.checkNotNullParameter(r4, "billingClient");
        Intrinsics.checkNotNullParameter(r5, "productIdList");
        Intrinsics.checkNotNullParameter(r6, "productType");
        Intrinsics.checkNotNullParameter(r7, "callback");
        boolean r0 = a.a(r4);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.BillingCompat", "queryProductDetailsAsync: productIdList = " + r5 + ", productType = " + r6 + ", isProductDetailsSupported = " + r0);
        if (r5.isEmpty() == false) goto L7;
        r7.onFail(-1, "productIdList cannot be empty");
        return;
    L7:
        if (r0 == false) goto L13;
        ArrayList r1 = new ArrayList(r.w(r5, 10));
        Iterator<T> r8 = r5.iterator();
    L10:
        if (r8.hasNext() == false) goto L12;
        r1.add(n.b.a().b((String) r8.next()).c(r6).a());
        goto L10
    L12:
        n r9 = n.a().b(r1).a();
        Intrinsics.checkNotNullExpressionValue(r9, "newBuilder()\n           …\n                .build()");
        r4.g(r9, new C2660a(r7));
        return;
    L13:
        p r10 = p.c().b(r5).c(r6).a();
        Intrinsics.checkNotNullExpressionValue(r10, "newBuilder()\n           …\n                .build()");
        r4.i(r10, new b(r7));
    }

    @JvmStatic
    @NotNull
    public static final l d(@NotNull ProductDetails r7) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        l r0 = new l();
        r0.m = r7.f();
        r0.a = r7.a();
        r0.k = r7.c();
        r0.n = r7.d();
        r0.h = "";
        r0.i = 0;
        r0.j = "";
        r0.l = "";
        r0.b = "";
        r0.c = "";
        r0.d = 0;
        r0.e = 0;
        r0.f = "";
        ProductDetails.a r1 = r7.b();
        if (r1 == null) goto L5;
        r0.h = r1.a();
        r0.i = r1.b();
        r0.j = r1.c();
    L5:
        List<ProductDetails.d> r8 = r7.e();
        ProductDetails.b r2 = null;
        if (r8 == null) goto L12;
        ProductDetails.d r9 = (ProductDetails.d) r.j0(r8);
        if (r9 == null) goto L12;
        ProductDetails.c r10 = r9.b();
        if (r10 == null) goto L12;
        List<ProductDetails.b> r11 = r10.a();
    L13:
        if (r11 == null) goto L15;
        r2 = (ProductDetails.b) r.j0(r11);
    L15:
        if (r2 == null) goto L22;
        r0.h = r2.c();
        r0.i = r2.d();
        r0.j = r2.e();
        r0.l = r2.b();
        if (r2.d() != 0) goto L20;
        r0.b = r2.b();
    L20:
        if (r11.size() <= 1) goto L22;
        r0.c = r2.c();
        r0.d = r2.d();
        r0.e = r2.a();
        r0.f = r2.b();
    L22:
        return r0;
    L12:
        r11 = null;
        goto L13
    }

    @JvmStatic
    @NotNull
    public static final l e(@NotNull SkuDetails r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        l r0 = new l();
        r0.m = r3.l();
        r0.a = r3.a();
        r0.k = r3.j();
        r0.n = r3.m();
        r0.h = r3.g();
        r0.i = r3.h();
        r0.j = r3.i();
        r0.l = r3.k();
        r0.b = r3.b();
        r0.c = r3.c();
        r0.d = r3.d();
        r0.e = r3.e();
        r0.f = r3.f();
        return r0;
    }
}
