package com.yy.hiyo.wallet.base.revenue.http;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class RevenueHttpRes<T> {
    private final int code;

    @Nullable
    private final T data;

    @NotNull
    private final String msg;

    public RevenueHttpRes() {
        this.msg = "";
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final T getData() {
        return this.data;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }
}
