package com.yy.hiyo.wallet.base.revenue.privilege;

import androidx.annotation.UiThread;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface c<T> {
    @UiThread
    void b(@Nullable T r1);

    @UiThread
    void onFailed(int r1, @Nullable String r2);
}
