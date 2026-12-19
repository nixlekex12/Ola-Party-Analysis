package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class i0 {

    @Nullable
    private String meta;

    @NotNull
    private Sdk$SDKMetric.SDKMetricType metricType;

    public i0(@NotNull Sdk$SDKMetric.SDKMetricType r2) {
        Intrinsics.checkNotNullParameter(r2, "metricType");
        this.metricType = r2;
    }

    @Nullable
    public final String getMeta() {
        return this.meta;
    }

    @NotNull
    public final Sdk$SDKMetric.SDKMetricType getMetricType() {
        return this.metricType;
    }

    public abstract long getValue();

    public final void setMeta(@Nullable String r1) {
        this.meta = r1;
    }

    public final void setMetricType(@NotNull Sdk$SDKMetric.SDKMetricType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.metricType = r2;
    }
}
