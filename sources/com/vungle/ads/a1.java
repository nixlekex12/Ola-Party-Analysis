package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class a1 extends a0 {
    public a1(@NotNull Sdk$SDKMetric.SDKMetricType r2) {
        Intrinsics.checkNotNullParameter(r2, "metricType");
        super(r2);
    }

    private final long getCurrentTime() {
        return System.currentTimeMillis();
    }

    public final long calculateIntervalDuration() {
        long r0 = getCurrentTime();
        Long r2 = getValueSecond();
        if (r2 == null) goto L5;
        long r3 = r2.longValue();
    L6:
        Long r4 = getValueFirst();
        if (r4 == null) goto L10;
        r0 = r4.longValue();
    L10:
        return r3 - r0;
    L5:
        r3 = r0;
        goto L6
    }

    @Override // com.vungle.ads.i0
    public long getValue() {
        return calculateIntervalDuration();
    }

    public void markEnd() {
        setValueSecond(Long.valueOf(getCurrentTime()));
    }

    public void markStart() {
        setValueFirst(Long.valueOf(getCurrentTime()));
    }
}
