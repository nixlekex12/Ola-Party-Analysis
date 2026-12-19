package com.yy.mobile.framework.revenuesdk.service;

import android.app.Activity;
import android.content.Context;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import com.yy.mobile.framework.revenuesdk.payapi.PayType;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import com.yy.mobile.framework.revenuesdk.payapi.bean.h;
import com.yy.mobile.framework.revenuesdk.payapi.bean.l;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.GetChargeOrderStatusResult;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.j;
import com.yy.mobile.framework.revenuesdk.payapi.request.c;
import com.yy.mobile.framework.revenuesdk.payapi.request.d;
import com.yy.mobile.framework.revenuesdk.payapi.request.e;
import com.yy.mobile.framework.revenuesdk.payapi.request.f;
import com.yy.mobile.framework.revenuesdk.payapi.request.g;
import com.yy.mobile.framework.revenuesdk.payapi.request.i;
import com.yy.mobile.framework.revenuesdk.payapi.request.k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b implements IAppPayService {

    @NotNull
    public static final a a = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public b() {
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void GetChargeCouponDiscount(@NotNull c r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.a> r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "GetChargeCouponDiscount be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void GetHasChargeInActivity(@NotNull e r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.c> r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "GetHasChargeInActivityReqParams be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void GetUserCouponStore(@NotNull f r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<j> r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "getUserCouponStoreRequest be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void acknowledgePurchase(@NotNull PayType r2, @NotNull String r3, @NotNull com.yy.mobile.framework.revenuesdk.payapi.a r4) {
        Intrinsics.checkNotNullParameter(r2, "payType");
        Intrinsics.checkNotNullParameter(r3, "purchaseToken");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "acknowledgePurchase be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void addPayListener(@Nullable com.yy.mobile.framework.revenuesdk.payapi.b r3) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "addPayListener be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void consumeProduct(@NotNull PayType r1, @Nullable PurchaseInfo r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<String> r3) {
        Intrinsics.checkNotNullParameter(r1, "payType");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "consumeAsync be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean doHangJob(@NotNull Context r1, @NotNull k r2, @NotNull PayType r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<String> r4) {
        Intrinsics.checkNotNullParameter(r1, "act");
        Intrinsics.checkNotNullParameter(r2, "params");
        Intrinsics.checkNotNullParameter(r3, "payType");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "doHangJob be invoked but nothing could be done in DefaultPayService", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean doReportPurchase(@NotNull Context r1, long r2, @NotNull String r4, @NotNull PayType r5, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<String> r6) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r4, "orderId");
        Intrinsics.checkNotNullParameter(r5, "payType");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "doReportPurchase be invoked but nothing could be done in DefaultPayService", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void exchangeCurrency(@NotNull com.yy.mobile.framework.revenuesdk.payapi.request.b r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.b> r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "exchangeCurrency be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void getChargeOrderStatus(@NotNull d r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<GetChargeOrderStatusResult> r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "getChargeOrderStatus be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void getPaidProducts(@NotNull Context r1, long r2, @NotNull com.yy.mobile.framework.revenuesdk.payapi.d r4) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "getPaidProducts be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean hasHangPayJobs(@NotNull Context r2, @NotNull PayType r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r4) {
        Intrinsics.checkNotNullParameter(r2, "act");
        Intrinsics.checkNotNullParameter(r3, "payType");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "hasHangPayJobs be invoked but nothing could be done in DefaultPayService", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean hasHangSubscribeJobs(@NotNull Context r2, @NotNull PayType r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r4) {
        Intrinsics.checkNotNullParameter(r2, "act");
        Intrinsics.checkNotNullParameter(r3, "payType");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "hasHangSubscribeJobs be invoked but nothing could be done in DefaultPayService", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean isSupported(@NotNull Context r3, @NotNull PayType r4) {
        Intrinsics.checkNotNullParameter(r3, "act");
        Intrinsics.checkNotNullParameter(r4, "payType");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "isSupported be invoked but nothing could be done in DefaultPayService", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void onDeliverResult(boolean r1, int r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.deliver.a r3) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "onDeliverResult be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void payWithProductId(@NotNull Activity r1, @NotNull h r2, @NotNull com.yy.mobile.framework.revenuesdk.payapi.request.a r3, @Nullable String r4, @NotNull PayType r5, @Nullable com.yy.mobile.framework.revenuesdk.payapi.c<String> r6) {
        Intrinsics.checkNotNullParameter(r1, "act");
        Intrinsics.checkNotNullParameter(r2, "info");
        Intrinsics.checkNotNullParameter(r3, "params");
        Intrinsics.checkNotNullParameter(r5, "payType");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "payWithProductId be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void payWithProductInfo(@NotNull Activity r1, @NotNull com.yy.mobile.framework.revenuesdk.payapi.request.a r2, @NotNull h r3, @NotNull PayType r4, @NotNull String r5, @Nullable com.yy.mobile.framework.revenuesdk.payapi.c<String> r6) {
        Intrinsics.checkNotNullParameter(r1, "act");
        Intrinsics.checkNotNullParameter(r2, "params");
        Intrinsics.checkNotNullParameter(r3, "product");
        Intrinsics.checkNotNullParameter(r4, "payType");
        Intrinsics.checkNotNullParameter(r5, "pageId");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "payWithProductInfo be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public boolean queryHistoryPurchaseBySkuType(@NotNull Context r1, @NotNull PayType r2, @Nullable String r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r4) {
        Intrinsics.checkNotNullParameter(r1, "act");
        Intrinsics.checkNotNullParameter(r2, "payType");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "queryHistoryPurchaseBySkuType be invoked but nothing could be done in DefaultPayService", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void queryMyBalance(@NotNull com.yy.mobile.framework.revenuesdk.payapi.request.h r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.d> r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "queryMyBalance be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void queryProductList(@NotNull com.yy.mobile.framework.revenuesdk.payapi.request.h r1, @NotNull String r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f> r3) {
        Intrinsics.checkNotNullParameter(r1, "params");
        Intrinsics.checkNotNullParameter(r2, "pageId");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "queryProductList be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void queryProductListChannels(@NotNull g r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f> r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "queryProductListChannels be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void queryRechargeHistory(@NotNull i r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.g> r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "queryRechargeHistory be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void queryRevenueRecordByUid(@NotNull com.yy.mobile.framework.revenuesdk.payapi.request.j r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.i> r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "queryRevenueRecordByUid be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void querySkuDetails(@NotNull Context r1, @Nullable PayType r2, @Nullable List<String> r3, @Nullable String r4, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<List<l>> r5) {
        Intrinsics.checkNotNullParameter(r1, "act");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "querySkuDetails be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void registerPayReporter(@Nullable com.yy.mobile.framework.revenuesdk.payapi.reporter.a r3) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "registerPayReporter be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void removePayListener(@Nullable com.yy.mobile.framework.revenuesdk.payapi.b r3) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "removePayListener be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void reportPayEntrancePage(int r3) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "reportPayEntrancePage be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void requestPay(@NotNull Activity r1, @NotNull PayType r2, @Nullable String r3, @Nullable String r4, @Nullable com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> r5) {
        Intrinsics.checkNotNullParameter(r1, "act");
        Intrinsics.checkNotNullParameter(r2, "payType");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "requestPay be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void requestSubscription(@NotNull Activity r1, @NotNull PayType r2, @Nullable String r3, @Nullable String r4, @Nullable com.yy.mobile.framework.revenuesdk.payapi.c<PurchaseInfo> r5) {
        Intrinsics.checkNotNullParameter(r1, "act");
        Intrinsics.checkNotNullParameter(r2, "payType");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "requestSubscription be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.IAppPayService
    public void setCountryCode(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "countryCode");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultPayService", "setCountryCode be invoked but nothing could be done in DefaultPayService", new Object[0]);
    }
}
