package com.snapchat.kit.sdk.creative.b;

import androidx.annotation.NonNull;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.OpMetricFactory;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.creative.dagger.scope.CreativeScope;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
@CreativeScope
public class c {
    private static final String a = null;
    private final MetricQueue<OpMetric> b;

    static {
        a = "1.6.1".replace('.', '_');
    }

    @Inject
    public c(MetricQueue<OpMetric> r1) {
        this.b = r1;
    }

    private static String a(@NonNull String r3) {
        return String.format("%s:creative:%s", new Object[]{a, r3});
    }

    public synchronized void a(@NonNull String r2, long r3) {
        monitor-enter(this);
        this.b.push(OpMetricFactory.createCount(a(r2), r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void b(@NonNull String r2, long r3) {
        monitor-enter(this);
        this.b.push(OpMetricFactory.createTimer(a(r2), r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
