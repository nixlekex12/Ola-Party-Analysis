package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class z0 extends i0 {

    @Nullable
    private Long value;

    public z0(@NotNull Sdk$SDKMetric.SDKMetricType r2) {
        Intrinsics.checkNotNullParameter(r2, "metricType");
        super(r2);
    }

    public final void addValue(long r3) {
        Long r0 = this.value;
        if (r0 == null) goto L5;
        long r1 = r0.longValue();
    L6:
        this.value = Long.valueOf(r1 + r3);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // com.vungle.ads.i0
    public long getValue() {
        Long r0 = this.value;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.longValue();
    }

    @Nullable
    /* JADX INFO: renamed from: getValue, reason: collision with other method in class */
    public final Long m164getValue() {
        return this.value;
    }

    public final void markTime() {
        this.value = Long.valueOf(System.currentTimeMillis());
    }

    public final void setValue(@Nullable Long r1) {
        this.value = r1;
    }
}
