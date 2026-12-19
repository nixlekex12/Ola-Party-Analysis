package com.snapchat.kit.sdk.core.metrics;

import androidx.annotation.NonNull;
import com.snapchat.kit.sdk.core.metrics.model.CounterMetric;
import com.snapchat.kit.sdk.core.metrics.model.LevelMetric;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.core.metrics.model.TimerMetric;
import com.snapchat.kit.sdk.core.metrics.model.Timestamp;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class OpMetricFactory {
    private static final long a = 0;
    private static final int b = 0;

    static {
        a = TimeUnit.SECONDS.toMillis(1);
        b = (int) TimeUnit.MILLISECONDS.toNanos(1);
    }

    public OpMetricFactory() {
    }

    private static Timestamp a() {
        long r0 = System.currentTimeMillis();
        Timestamp.Builder r2 = new Timestamp.Builder();
        long r3 = a;
        return r2.seconds(Long.valueOf(r0 / r3)).nanos(Integer.valueOf(((int) (r0 % r3)) * b)).build();
    }

    @NonNull
    public static OpMetric createCount(String r2, long r3) {
        return new OpMetric.Builder().counter_metric(new CounterMetric.Builder().name(r2).count(Long.valueOf(r3)).timestamp(a()).build()).build();
    }

    @NonNull
    public static OpMetric createLevel(String r2, long r3) {
        return new OpMetric.Builder().level_metric(new LevelMetric.Builder().name(r2).level(Long.valueOf(r3)).timestamp(a()).build()).build();
    }

    @NonNull
    public static OpMetric createTimer(String r2, long r3) {
        return new OpMetric.Builder().timer_metric(new TimerMetric.Builder().name(r2).latency_millis(Long.valueOf(r3)).timestamp(a()).build()).build();
    }
}
