package com.yy.hiyo.wallet.pay.sku.strategy;

import com.yy.hiyo.wallet.base.ProductType;
import com.yy.hiyo.wallet.base.n;
import com.yy.hiyo.wallet.pay.PayUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends ISkuStrategy {

    @Nullable
    private ConcurrentHashMap<String, com.yy.billing.base.c> f;

    public a(int r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy
    @Nullable
    public com.yy.billing.base.c i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sku");
        com.yy.billing.base.c r0 = g().get(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return k(r2);
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy
    @Nullable
    public com.yy.billing.base.c k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sku");
        ConcurrentHashMap<String, com.yy.billing.base.c> r0 = this.f;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get(r2);
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy
    public void r(@NotNull n r2, @NotNull ProductType r3, @NotNull String r4, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.c> r5) {
        Intrinsics.checkNotNullParameter(r2, "pay");
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "sku");
        com.yy.billing.base.c r0 = i(r4);
        if (r0 != null) goto L5;
        super.r(r2, r3, r4, r5);
        return;
    L5:
        PayUtils.l(r5, r0);
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy
    public void t(@NotNull List<com.yy.billing.base.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.f = g();
        super.t(r2);
    }
}
