package com.yy.hiyo.wallet.recharge.internal.sdk;

import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.pay.PayUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class SdkHangJob$fixHangJob$1 implements com.yy.mobile.framework.revenuesdk.baseapi.a<String> {
    final /* synthetic */ Ref$ObjectRef<Function1<Boolean, Unit>> a;
    final /* synthetic */ com.yy.billing.base.a b;

    SdkHangJob$fixHangJob$1(Ref$ObjectRef<Function1<Boolean, Unit>> r1, com.yy.billing.base.a r2) {
        this.a = r1;
        this.b = r2;
    }

    public static final /* synthetic */ void e(SdkHangJob$fixHangJob$1 r0, String r1, String r2, ProductItemInfo r3) {
        r0.g(r1, r2, r3);
    }

    private final void g(String r8, String r9, ProductItemInfo r10) {
        m.l("FTPay.SDK.SdkHangJob", "sendIm orderId " + r8 + ", gpOrder: " + r9 + ", product " + r10, new Object[0]);
        com.yy.hiyo.wallet.base.pay.bean.d r2 = com.yy.hiyo.wallet.base.pay.bean.d.z().v(r10.productType).u(r10.productId).y(r10.srcAmount).q(r10.destAmount).p(r10.mOffersCurrencyType).x(r10.getSrcCurrencySymbol()).n();
        Intrinsics.checkNotNullExpressionValue(r2, "rechargeInfo");
        PayUtils.D(r8, r9, r2, 20, null, 16, null);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
    public /* bridge */ /* synthetic */ void a(String r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
        f(r1, r2);
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
    public void b(int r3, @Nullable String r4, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("consumeHangJob onFail ");
        r0.append(r3);
        r0.append(", ");
        r0.append(r4);
        r0.append(", ");
        String r6 = null;
        if (r5 == null) goto L5;
        String r1 = r5.e();
    L6:
        r0.append(r1);
        r0.append(", ");
        if (r5 == null) goto L9;
        r6 = r5.i();
    L9:
        r0.append(r6);
        m.l("FTPay.SDK.SdkHangJob", r0.toString(), new Object[0]);
        final Ref$ObjectRef<Function1<Boolean, Unit>> r7 = this.a;
        com.yy.weight.extensions.k.w(this, new SdkHangJob$fixHangJob$1$onFail$1(r7));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public void f(@Nullable String r4, @Nullable final com.yy.mobile.framework.revenuesdk.baseapi.c r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("consumeHangJob onSuccess ");
        r0.append(r4);
        r0.append(", ");
        String r1 = null;
        if (r5 == null) goto L5;
        String r2 = r5.e();
    L6:
        r0.append(r2);
        r0.append(", ");
        if (r5 == null) goto L9;
        r1 = r5.i();
    L9:
        r0.append(r1);
        m.l("FTPay.SDK.SdkHangJob", r0.toString(), new Object[0]);
        final Ref$ObjectRef<Function1<Boolean, Unit>> r3 = this.a;
        final com.yy.billing.base.a r6 = this.b;
        com.yy.weight.extensions.k.w(this, new SdkHangJob$fixHangJob$1$onSuccess$1(r3, r5, r6, this));
        return;
    L5:
        r2 = null;
        goto L6
    }
}
