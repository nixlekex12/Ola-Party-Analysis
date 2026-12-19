package com.yy.mobile.framework.revenuesdk.payapi;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import com.yy.mobile.framework.revenuesdk.payapi.bean.h;
import com.yy.mobile.framework.revenuesdk.payapi.bean.l;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.GetChargeOrderStatusResult;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.j;
import com.yy.mobile.framework.revenuesdk.payapi.request.i;
import com.yy.mobile.framework.revenuesdk.payapi.request.k;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public interface IAppPayService {
    void GetChargeCouponDiscount(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.c r1, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.a> r2);

    void GetHasChargeInActivity(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.e r1, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.c> r2);

    void GetUserCouponStore(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.f r1, com.yy.mobile.framework.revenuesdk.baseapi.a<j> r2);

    void acknowledgePurchase(@NonNull PayType r1, @NonNull String r2, @NonNull a r3);

    void addPayListener(b r1);

    void consumeProduct(@NonNull PayType r1, PurchaseInfo r2, com.yy.mobile.framework.revenuesdk.baseapi.a<String> r3);

    boolean doHangJob(@NonNull Context r1, @NonNull k r2, @NonNull PayType r3, com.yy.mobile.framework.revenuesdk.baseapi.a<String> r4);

    boolean doReportPurchase(@NonNull Context r1, long r2, @NonNull String r4, @NonNull PayType r5, com.yy.mobile.framework.revenuesdk.baseapi.a<String> r6);

    void exchangeCurrency(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.b r1, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.b> r2);

    void getChargeOrderStatus(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.d r1, com.yy.mobile.framework.revenuesdk.baseapi.a<GetChargeOrderStatusResult> r2);

    void getPaidProducts(@NonNull Context r1, long r2, @NonNull d r4);

    boolean hasHangPayJobs(@NonNull Context r1, @NonNull PayType r2, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r3);

    boolean hasHangSubscribeJobs(@NonNull Context r1, @NonNull PayType r2, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r3);

    boolean isSupported(@NonNull Context r1, @NonNull PayType r2);

    void onDeliverResult(boolean r1, int r2, com.yy.mobile.framework.revenuesdk.baseapi.deliver.a r3);

    void payWithProductId(@NonNull Activity r1, @NonNull h r2, @NonNull com.yy.mobile.framework.revenuesdk.payapi.request.a r3, String r4, @NonNull PayType r5, c<String> r6);

    void payWithProductInfo(@NonNull Activity r1, @NonNull com.yy.mobile.framework.revenuesdk.payapi.request.a r2, @NonNull h r3, @NonNull PayType r4, String r5, c<String> r6);

    boolean queryHistoryPurchaseBySkuType(@NonNull Context r1, @NonNull PayType r2, String r3, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r4);

    void queryMyBalance(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.h r1, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.d> r2);

    void queryProductList(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.h r1, @NonNull String r2, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f> r3);

    void queryProductListChannels(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.g r1, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f> r2);

    void queryRechargeHistory(@NonNull i r1, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.g> r2);

    void queryRevenueRecordByUid(@NonNull com.yy.mobile.framework.revenuesdk.payapi.request.j r1, com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.i> r2);

    void querySkuDetails(@NonNull Context r1, PayType r2, List<String> r3, String r4, com.yy.mobile.framework.revenuesdk.baseapi.a<List<l>> r5);

    void registerPayReporter(com.yy.mobile.framework.revenuesdk.payapi.reporter.a r1);

    void removePayListener(b r1);

    void reportPayEntrancePage(int r1);

    void requestPay(@NonNull Activity r1, @NonNull PayType r2, String r3, String r4, c<PurchaseInfo> r5);

    void requestSubscription(@NonNull Activity r1, @NonNull PayType r2, String r3, String r4, c<PurchaseInfo> r5);

    void setCountryCode(@NonNull String r1);
}
