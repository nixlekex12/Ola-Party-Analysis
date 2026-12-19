package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.ads.internal.bench.Benchmark;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public interface AdListener {
    @Benchmark
    void onAdClicked(Ad r1);

    @Benchmark
    void onAdLoaded(Ad r1);

    @Benchmark
    void onError(Ad r1, AdError r2);

    @Benchmark
    void onLoggingImpression(Ad r1);
}
