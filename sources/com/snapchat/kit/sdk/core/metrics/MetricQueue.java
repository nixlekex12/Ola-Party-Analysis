package com.snapchat.kit.sdk.core.metrics;

import androidx.annotation.AnyThread;

/* JADX INFO: loaded from: classes4.dex */
public interface MetricQueue<T> {
    @AnyThread
    void push(T r1);
}
