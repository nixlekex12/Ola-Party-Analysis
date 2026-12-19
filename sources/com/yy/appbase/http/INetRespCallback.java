package com.yy.appbase.http;

import androidx.annotation.Nullable;
import com.hiyo.grace.v1;

/* JADX INFO: loaded from: classes5.dex */
public interface INetRespCallback<T> {
    long getCacheEffectiveTime();

    @Nullable
    v1 getRetryStrategy();

    boolean needToken();

    void onError(com.hiyo.grace.g r1, Exception r2, int r3);

    void onResponse(String r1, BaseResponseBean<T> r2, int r3);
}
