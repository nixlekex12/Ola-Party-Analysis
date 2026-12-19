package com.yy.appbase.service.callback;

import androidx.annotation.Nullable;
import androidx.annotation.UiThread;

/* JADX INFO: loaded from: classes5.dex */
public interface b<T> {
    @UiThread
    void b(@Nullable T r1);

    @UiThread
    void onFailed(int r1, String r2);
}
