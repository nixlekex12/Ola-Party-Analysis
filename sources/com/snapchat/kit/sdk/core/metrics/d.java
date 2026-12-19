package com.snapchat.kit.sdk.core.metrics;

import android.content.Context;
import android.content.SharedPreferences;
import com.snap.kit.sdk.model.SnapKitStorySnapView;
import com.snapchat.kit.sdk.core.dagger.scope.SnapConnectScope;
import com.snapchat.kit.sdk.core.metrics.model.OpMetric;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import com.snapchat.kit.sdk.core.networking.ClientFactory;
import dagger.Module;
import dagger.Provides;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Named;

/* JADX INFO: loaded from: classes4.dex */
@Module
public abstract class d {
    @Provides
    @SnapConnectScope
    static MetricQueue<OpMetric> a(com.snapchat.kit.sdk.core.metrics.a.a r2, @Named ScheduledExecutorService r3, b r4) {
        a r0 = new a(r2, r3, r4, 10);
        r0.a();
        return r0;
    }

    @Provides
    static MetricQueue<SnapKitStorySnapView> a(l r2, @Named ScheduledExecutorService r3, b r4) {
        a r0 = new a(r2, r3, r4, 10);
        r0.a();
        return r0;
    }

    @Provides
    @SnapConnectScope
    static MetricsClient a(ClientFactory r2) {
        return (MetricsClient) r2.generateFingerprintedClient("https://api.snapkit.com", MetricsClient.class);
    }

    @Provides
    static a<ServerEvent> a(com.snapchat.kit.sdk.core.metrics.business.a r2, @Named ScheduledExecutorService r3, b r4) {
        a<ServerEvent> r0 = new a(r2, r3, r4, 10);
        r0.a();
        return r0;
    }

    @Provides
    @SnapConnectScope
    static b a(Context r1, @Named ScheduledExecutorService r2) {
        b r0 = new b(r2);
        r0.a(r1);
        return r0;
    }

    @Provides
    static com.snapchat.kit.sdk.core.metrics.business.h a(SharedPreferences r1) {
        com.snapchat.kit.sdk.core.metrics.business.h r0 = new com.snapchat.kit.sdk.core.metrics.business.h(r1);
        r0.a();
        return r0;
    }

    @Provides
    @SnapConnectScope
    @Named
    static ScheduledExecutorService a() {
        return com.yy.base.taskexecutor.hook.a.j("\u200bcom.snapchat.kit.sdk.core.metrics.d", "com.snapchat.kit.sdk.core.metrics.d#a");
    }
}
