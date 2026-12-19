package com.yy.hiyo.wallet.base.revenue.gift.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class n extends GiftItemInfo.UrlPrefix {

    @SerializedName("svga")
    @NotNull
    private String a;

    @SerializedName("num")
    private long b;

    public n() {
        this.a = "";
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final String getSvga() {
        String r0 = com.yy.hiyo.wallet.base.revenue.gift.c.C(this.a, this.urlPrefix);
        Intrinsics.checkNotNullExpressionValue(r0, "tryReplaceUrlPrefix(svga, urlPrefix)");
        return r0;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo.UrlPrefix
    public void urlPrefix(@Nullable String r1) {
        this.urlPrefix = r1;
    }
}
