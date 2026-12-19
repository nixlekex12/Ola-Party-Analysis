package com.yy.hiyo.wallet.base.pay.callback;

import androidx.annotation.Nullable;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes9.dex */
public interface a<T> {
    @UiThread
    void b(@Nullable T r1);

    @UiThread
    void onFailed(int r1, String r2);
}
