package com.yy.hiyo.wallet.pay.request;

import android.text.TextUtils;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.pay.bean.OrderInfoRes;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final String a;

    public a() {
        this.a = "OrderInfoRequest";
    }

    public final void a(long r7, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<OrderInfoRes> r9) {
        com.yy.hiyo.wallet.base.revenue.http.c.a r0 = com.yy.hiyo.wallet.base.revenue.http.c.a;
        String r1 = r0.d("charge_currency/queryChargeOrderByIdV2");
        if (TextUtils.isEmpty(r1) == false) goto L8;
        m.d(this.a, "url illegal %s", new Object[]{r1});
        if (r9 == null) goto L10;
        r9.onFailed(-1, "url illegal");
        return;
    L10:
        return;
    L8:
        com.yy.hiyo.wallet.base.revenue.http.d r8 = com.yy.hiyo.wallet.base.revenue.http.d.a.b(com.yy.hiyo.wallet.base.revenue.http.d.f, 0, 1, null).b(1802).a("chargeOrderId", Long.valueOf(r7)).c();
        Intrinsics.e(r1);
        r0.h(r1, r8, r9);
    }
}
