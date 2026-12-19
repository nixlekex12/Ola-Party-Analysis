package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class a0 extends i0 {

    @Nullable
    private Long valueFirst;

    @Nullable
    private Long valueSecond;

    public a0(@NotNull Sdk$SDKMetric.SDKMetricType r2) {
        Intrinsics.checkNotNullParameter(r2, "metricType");
        super(r2);
    }

    @Nullable
    public final Long getValueFirst() {
        return this.valueFirst;
    }

    @Nullable
    public final Long getValueSecond() {
        return this.valueSecond;
    }

    public final void setValueFirst(@Nullable Long r1) {
        this.valueFirst = r1;
    }

    public final void setValueSecond(@Nullable Long r1) {
        this.valueSecond = r1;
    }
}
