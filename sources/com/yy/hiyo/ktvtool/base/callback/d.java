package com.yy.hiyo.ktvtool.base.callback;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public interface d<T> {
    @MainThread
    void onError(int r1, String r2);

    @MainThread
    void onSuccess(@NonNull T r1);
}
