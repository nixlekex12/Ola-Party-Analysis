package com.snapchat.kit.sdk.core.metrics.a;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.snapchat.kit.sdk.core.dagger.scope.SnapConnectScope;
import com.snapchat.kit.sdk.core.metrics.MetricPublisher;
import com.snapchat.kit.sdk.core.metrics.MetricsClient;
import com.snapchat.kit.sdk.core.metrics.c;
import com.snapchat.kit.sdk.core.metrics.model.CounterMetric;
import com.snapchat.kit.sdk.core.metrics.model.LevelMetric;
import com.snapchat.kit.sdk.core.metrics.model.Metrics;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.core.metrics.model.TimerMetric;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
@SnapConnectScope
public class a implements MetricPublisher<OpMetric> {
    private final SharedPreferences a;
    private final MetricsClient b;
    private final com.snapchat.kit.sdk.core.metrics.b.a c;

    @Inject
    a(SharedPreferences r1, MetricsClient r2, com.snapchat.kit.sdk.core.metrics.b.a r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private static Metrics a(List<OpMetric> r5) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        ArrayList r2 = new ArrayList();
        Iterator<OpMetric> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L15;
        OpMetric r3 = r6.next();
        CounterMetric r4 = r3.counter_metric;
        if (r4 != null) goto L7;
        TimerMetric r7 = r3.timer_metric;
        if (r7 != null) goto L10;
        LevelMetric r8 = r3.level_metric;
        if (r8 == null) goto L4;
        r2.add(r8);
        goto L4
    L10:
        r1.add(r7);
        goto L4
    L7:
        r0.add(r4);
        goto L4
    L15:
        return new Metrics.Builder().counters(r0).timers(r1).levels(r2).build();
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricPublisher
    @WorkerThread
    public List<c<OpMetric>> getPersistedEvents() {
        return this.c.a(OpMetric.ADAPTER, this.a.getString("unsent_operational_metrics", null));
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricPublisher
    @WorkerThread
    public void persistMetrics(List<c<OpMetric>> r3) {
        this.a.edit().putString("unsent_operational_metrics", this.c.a(r3)).apply();
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricPublisher
    @WorkerThread
    public void publishMetrics(List<OpMetric> r2, final MetricPublisher.PublishCallback r3) {
        this.b.postOperationalMetrics(a(r2)).a(new AnonymousClass1(this, r3));
    }
}
