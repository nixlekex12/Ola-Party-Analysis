package com.yy.base.taskexecutor.job;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface e<E> {
    void onError(@NonNull Throwable r1);

    void onResult(@NonNull E r1);
}
