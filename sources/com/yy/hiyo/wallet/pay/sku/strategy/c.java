package com.yy.hiyo.wallet.pay.sku.strategy;

import com.yy.hiyo.wallet.base.ProductType;
import com.yy.hiyo.wallet.base.n;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends ISkuStrategy {
    public c(int r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy
    public void r(@NotNull n r2, @NotNull ProductType r3, @NotNull String r4, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.c> r5) {
        Intrinsics.checkNotNullParameter(r2, "pay");
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "sku");
        super.r(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy
    public void t(@NotNull List<com.yy.billing.base.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        super.t(r2);
    }
}
