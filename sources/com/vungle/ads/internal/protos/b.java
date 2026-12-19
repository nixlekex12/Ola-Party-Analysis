package com.vungle.ads.internal.protos;

import com.google.protobuf.m0;
import com.google.protobuf.n0;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface b extends n0 {
    @Override // com.google.protobuf.n0
    /* synthetic */ m0 getDefaultInstanceForType();

    Sdk$SDKMetric getMetrics(int r1);

    int getMetricsCount();

    List<Sdk$SDKMetric> getMetricsList();

    @Override // com.google.protobuf.n0
    /* synthetic */ boolean isInitialized();
}
