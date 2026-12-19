package com.yy.mobile.framework.revenuesdk.payapi.payservice;

import android.app.Activity;
import android.content.Context;
import com.yy.mobile.framework.revenuesdk.baseapi.log.b;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import com.yy.mobile.framework.revenuesdk.payapi.bean.h;
import com.yy.mobile.framework.revenuesdk.payapi.bean.l;
import com.yy.mobile.framework.revenuesdk.payapi.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class DefaultPayMethod implements IPayMethod {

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

    public DefaultPayMethod() {
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public void acknowledgePurchase(@Nullable String r2, @Nullable com.yy.mobile.framework.revenuesdk.payapi.a r3) {
        b.e("DefaultPayMethod", "acknowledgePurchase be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean doHangJob(@NotNull Context r1, @NotNull String r2, @NotNull PurchaseInfo r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<String> r4) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, "productId");
        Intrinsics.checkNotNullParameter(r3, "info");
        b.e("DefaultPayMethod", "doHangJob be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public void enablePaymentFailureRetries(boolean r3) {
        b.e("DefaultPayMethod", "enablePaymentFailureRetries be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean hasHangPayJobs(@Nullable Context r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r4) {
        b.e("DefaultPayMethod", "hasHangPayJobs be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean hasHangSubscribeJobs(@Nullable Context r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r4) {
        b.e("DefaultPayMethod", "hasHangSubscribeJobs be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean isSupported(@Nullable Context r4) {
        b.e("DefaultPayMethod", "isSupported be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean queryHistoryPurchaseBySkuType(@NotNull Context r3, @Nullable String r4, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r5) {
        Intrinsics.checkNotNullParameter(r3, "act");
        b.e("DefaultPayMethod", "requestPay be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
        if (r5 == null) goto L5;
        IPayMethod.Status r6 = IPayMethod.Status.ERROR;
        r5.b(r6.code, r6.message, null);
    L5:
        return false;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public boolean querySkuDetails(@NotNull Context r1, @NotNull List<String> r2, @NotNull String r3, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<List<l>> r4) {
        Intrinsics.checkNotNullParameter(r1, "act");
        Intrinsics.checkNotNullParameter(r2, "skusList");
        Intrinsics.checkNotNullParameter(r3, "skuType");
        b.e("DefaultPayMethod", "querySkuDetailsAsync be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
        return false;
    }

    public void requestPay(@Nullable Activity r1, long r2, @Nullable h r4, @Nullable String r5, boolean r6, @Nullable c<PurchaseInfo> r7) {
        b.e("DefaultPayMethod", "requestPay be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
        if (r7 == null) goto L6;
        IPayMethod.Status r3 = IPayMethod.Status.ERROR;
        r7.b(r3.code, r3.message, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public void requestPay(@Nullable Activity r1, long r2, @Nullable String r4, @Nullable String r5, boolean r6, @Nullable c<PurchaseInfo> r7) {
        b.e("DefaultPayMethod", "requestPay be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
        if (r7 == null) goto L6;
        IPayMethod.Status r3 = IPayMethod.Status.ERROR;
        r7.b(r3.code, r3.message, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod
    public void requestSubscription(@Nullable Activity r1, long r2, @Nullable String r4, @Nullable String r5, boolean r6, @Nullable c<PurchaseInfo> r7) {
        b.e("DefaultPayMethod", "requestSubscription be invoked but nothing could be done in DefaultPayMethod", new Object[0]);
        if (r7 == null) goto L6;
        IPayMethod.Status r3 = IPayMethod.Status.ERROR;
        r7.b(r3.code, r3.message, null);
        return;
    }
}
