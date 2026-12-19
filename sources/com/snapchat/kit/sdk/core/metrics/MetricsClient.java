package com.snapchat.kit.sdk.core.metrics;

import com.snap.kit.sdk.model.SnapKitStorySnapViews;
import com.snapchat.kit.sdk.core.metrics.model.Metrics;
import com.snapchat.kit.sdk.core.metrics.model.ServerEventBatch;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes4.dex */
public interface MetricsClient {
    @POST("/v1/sdk/metrics/business")
    retrofit2.b<Void> postAnalytics(@Body ServerEventBatch r1);

    @POST("/v1/sdk/metrics/operational")
    retrofit2.b<Void> postOperationalMetrics(@Body Metrics r1);

    @POST("/v1/stories/app/view")
    retrofit2.b<Void> postViewEvents(@Body SnapKitStorySnapViews r1);
}
