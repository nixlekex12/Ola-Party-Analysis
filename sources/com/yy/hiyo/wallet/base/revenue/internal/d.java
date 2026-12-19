package com.yy.hiyo.wallet.base.revenue.internal;

import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface d {
    void a(@Nullable a r1);

    void clear();

    @Nullable
    List<ProductItemInfo> getResponse();
}
