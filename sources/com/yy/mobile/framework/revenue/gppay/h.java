package com.yy.mobile.framework.revenue.gppay;

import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.SkuDetails;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface h {
    void a(boolean r1, @NotNull List<? extends SkuDetails> r2, @NotNull List<ProductDetails> r3);

    void onFail(int r1, @NotNull String r2);
}
