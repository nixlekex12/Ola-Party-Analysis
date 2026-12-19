package com.yy.hiyo.wallet.js;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
final class e {

    @SerializedName("productType")
    private int a;

    @SerializedName("productsIds")
    @Nullable
    private List<String> b;

    public e() {
    }

    public final int a() {
        return this.a;
    }

    @Nullable
    public final List<String> b() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "QueryParam(productType=" + this.a + ", productsIds=" + this.b + ')';
    }
}
