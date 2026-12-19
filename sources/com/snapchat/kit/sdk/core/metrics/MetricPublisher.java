package com.snapchat.kit.sdk.core.metrics;

import androidx.annotation.WorkerThread;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface MetricPublisher<T> {

    public interface PublishCallback {
        void onNetworkError();

        void onServerError(Error r1);

        void onSuccess();
    }

    @WorkerThread
    List<c<T>> getPersistedEvents();

    @WorkerThread
    void persistMetrics(List<c<T>> r1);

    @WorkerThread
    void publishMetrics(List<T> r1, PublishCallback r2);
}
