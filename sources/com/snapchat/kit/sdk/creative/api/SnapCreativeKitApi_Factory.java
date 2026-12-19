package com.snapchat.kit.sdk.creative.api;

import android.content.Context;
import com.snapchat.kit.sdk.core.metrics.MetricQueue;
import com.snapchat.kit.sdk.core.metrics.model.ServerEvent;
import dagger.internal.c;
import javax.inject.a;

/* JADX INFO: loaded from: classes4.dex */
public final class SnapCreativeKitApi_Factory implements c<SnapCreativeKitApi> {
    private final a<String> clientIdProvider;
    private final a<Context> contextProvider;
    private final a<com.snapchat.kit.sdk.creative.b.c> creativeKitOpMetricsManagerProvider;
    private final a<com.snapchat.kit.sdk.creative.b.a> eventFactoryProvider;
    private final a<MetricQueue<ServerEvent>> eventQueueProvider;
    private final a<String> redirectUrlProvider;

    public SnapCreativeKitApi_Factory(a<Context> r1, a<String> r2, a<String> r3, a<com.snapchat.kit.sdk.creative.b.c> r4, a<MetricQueue<ServerEvent>> r5, a<com.snapchat.kit.sdk.creative.b.a> r6) {
        this.contextProvider = r1;
        this.clientIdProvider = r2;
        this.redirectUrlProvider = r3;
        this.creativeKitOpMetricsManagerProvider = r4;
        this.eventQueueProvider = r5;
        this.eventFactoryProvider = r6;
    }

    public static c<SnapCreativeKitApi> create(a<Context> r8, a<String> r9, a<String> r10, a<com.snapchat.kit.sdk.creative.b.c> r11, a<MetricQueue<ServerEvent>> r12, a<com.snapchat.kit.sdk.creative.b.a> r13) {
        return new SnapCreativeKitApi_Factory(r8, r9, r10, r11, r12, r13);
    }

    public static SnapCreativeKitApi newSnapCreativeKitApi(Context r8, String r9, String r10, com.snapchat.kit.sdk.creative.b.c r11, MetricQueue<ServerEvent> r12, com.snapchat.kit.sdk.creative.b.a r13) {
        return new SnapCreativeKitApi(r8, r9, r10, r11, r12, r13);
    }

    @Override // javax.inject.a
    public SnapCreativeKitApi get() {
        return new SnapCreativeKitApi(this.contextProvider.get(), this.clientIdProvider.get(), this.redirectUrlProvider.get(), this.creativeKitOpMetricsManagerProvider.get(), this.eventQueueProvider.get(), this.eventFactoryProvider.get());
    }

    @Override // javax.inject.a
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }
}
