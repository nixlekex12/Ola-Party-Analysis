package com.facebook.ads;

import com.facebook.ads.internal.bench.Benchmark;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a {
    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public static /* bridge */ /* synthetic */ Ad.LoadAdConfig a(AdView.AdViewLoadConfigBuilder r0) {
        return r0.build();
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public static /* bridge */ /* synthetic */ Ad.LoadConfigBuilder b(AdView.AdViewLoadConfigBuilder r0, String r1) {
        return r0.withBid(r1);
    }
}
