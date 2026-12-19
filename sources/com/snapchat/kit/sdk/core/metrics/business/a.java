package com.snapchat.kit.sdk.core.metrics.business;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.snapchat.kit.sdk.core.dagger.scope.SnapConnectScope;
import com.snapchat.kit.sdk.core.metrics.MetricPublisher;
import com.snapchat.kit.sdk.core.metrics.MetricsClient;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import com.snapchat.kit.sdk.core.metrics.model.ServerEventBatch;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
@SnapConnectScope
public class a implements MetricPublisher<ServerEvent> {
    private final SharedPreferences a;
    private final h b;
    private final MetricsClient c;
    private final com.snapchat.kit.sdk.core.metrics.b.a d;

    @Inject
    a(SharedPreferences r1, h r2, MetricsClient r3, com.snapchat.kit.sdk.core.metrics.b.a r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    private ServerEventBatch a(List<ServerEvent> r3) {
        return new ServerEventBatch.Builder().server_events(r3).max_sequence_id_on_instance(Long.valueOf(this.b.c())).build();
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricPublisher
    @WorkerThread
    public List<com.snapchat.kit.sdk.core.metrics.c<ServerEvent>> getPersistedEvents() {
        return this.d.a(ServerEvent.ADAPTER, this.a.getString("unsent_analytics_events", null));
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricPublisher
    @WorkerThread
    public void persistMetrics(List<com.snapchat.kit.sdk.core.metrics.c<ServerEvent>> r3) {
        this.a.edit().putString("unsent_analytics_events", this.d.a(r3)).apply();
    }

    @Override // com.snapchat.kit.sdk.core.metrics.MetricPublisher
    @WorkerThread
    public void publishMetrics(List<ServerEvent> r2, final MetricPublisher.PublishCallback r3) {
        this.c.postAnalytics(a(r2)).a(new AnonymousClass1(this, r3));
    }
}
