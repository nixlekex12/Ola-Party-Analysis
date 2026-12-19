package com.yy.hiyo.wallet.recharge.internal;

import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.revenue.internal.c;
import com.yy.hiyo.wallet.pay.proto.bean.a;
import com.yy.hiyo.wallet.pay.sku.SkuDetailManager;
import com.yy.hiyo.wallet.recharge.internal.nonsdk.DefaultRechargeImpl;
import com.yy.hiyo.wallet.recharge.internal.sdk.SdkRechargeImpl;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class RechargeService {

    @NotNull
    public static final RechargeService a = null;

    @NotNull
    private static final j b = null;
    private static c<a> c;

    static {
        a = new RechargeService();
        b = k.b(RechargeService$isUseSdk$2.INSTANCE);
    }

    private RechargeService() {
    }

    @NotNull
    public final c<a> a(@NotNull SkuDetailManager r4) {
        Intrinsics.checkNotNullParameter(r4, "skuDetailManager");
        m.l("FTPay", "createRechargeService isUseSdk " + b(), new Object[0]);
        if (b() == true) goto L5;
        c<a> r0 = new DefaultRechargeImpl(r4);
    L6:
        c = r0;
        return r0;
    L5:
        r0 = new SdkRechargeImpl();
        goto L6
    }

    public final boolean b() {
        return ((Boolean) b.getValue()).booleanValue();
    }
}
