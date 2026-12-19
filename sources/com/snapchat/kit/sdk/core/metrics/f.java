package com.snapchat.kit.sdk.core.metrics;

import com.snap.kit.sdk.model.SnapKitStorySnapView;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements dagger.internal.c<MetricQueue<SnapKitStorySnapView>> {
    private final javax.inject.a<l> a;
    private final javax.inject.a<ScheduledExecutorService> b;
    private final javax.inject.a<b> c;

    public static MetricQueue<SnapKitStorySnapView> a(l r0, ScheduledExecutorService r1, Object r2) {
        return d.a(r0, r1, (b) r2);
    }

    public MetricQueue<SnapKitStorySnapView> a() {
        return (MetricQueue) dagger.internal.d.b(d.a(this.a.get(), this.b.get(), this.c.get()), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.a
    public /* synthetic */ Object get() {
        return a();
    }
}
