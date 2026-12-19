package com.facebook.ads;

import android.content.Context;
import android.content.res.Configuration;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import com.facebook.ads.internal.api.AdViewApi;
import com.facebook.ads.internal.api.AdViewParentApi;
import com.facebook.ads.internal.bench.Benchmark;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdView extends RelativeLayout implements Ad {
    private final AdViewApi mAdViewApi;
    private final AdViewParentApi mAdViewParentApi;

    @Keep
    public interface AdViewLoadConfig extends Ad.LoadAdConfig {
    }

    @Keep
    public interface AdViewLoadConfigBuilder extends Ad.LoadConfigBuilder {
        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        /* bridge */ /* synthetic */ Ad.LoadAdConfig build();

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        AdViewLoadConfig build();

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        AdViewLoadConfigBuilder withAdListener(AdListener r1);

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        /* bridge */ /* synthetic */ Ad.LoadConfigBuilder withBid(String r1);

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        AdViewLoadConfigBuilder withBid(String r1);
    }

    class a implements AdViewParentApi {
        final /* synthetic */ AdView a;

        a(AdView r1) {
            this.a = r1;
        }

        @Override // com.facebook.ads.internal.api.AdViewParentApi
        @Benchmark
        public void onConfigurationChanged(Configuration r2) {
            AdView.access$001(this.a, r2);
        }
    }

    @Benchmark
    public AdView(Context r7, String r8, AdSize r9) {
        super(r7);
        a r4 = new a(this);
        this.mAdViewParentApi = r4;
        this.mAdViewApi = DynamicLoaderFactory.makeLoader(r7).createAdViewApi(r7, r8, r9, r4, this);
    }

    @Benchmark
    public AdView(Context r7, String r8, String r9) throws Exception {
        super(r7);
        a r4 = new a(this);
        this.mAdViewParentApi = r4;
        this.mAdViewApi = DynamicLoaderFactory.makeLoader(r7).createAdViewApi(r7, r8, r9, r4, this);
    }

    static /* synthetic */ void access$001(AdView r0, Configuration r1) {
        super.onConfigurationChanged(r1);
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public AdViewLoadConfigBuilder buildLoadAdConfig() {
        return this.mAdViewApi.buildLoadAdConfig();
    }

    @Override // com.facebook.ads.Ad
    public void destroy() {
        this.mAdViewApi.destroy();
    }

    @Override // com.facebook.ads.Ad
    public String getPlacementId() {
        return this.mAdViewApi.getPlacementId();
    }

    @Override // com.facebook.ads.Ad
    public boolean isAdInvalidated() {
        return this.mAdViewApi.isAdInvalidated();
    }

    @Override // com.facebook.ads.Ad
    @Benchmark
    public void loadAd() {
        this.mAdViewApi.loadAd();
    }

    @Benchmark
    public void loadAd(AdViewLoadConfig r2) {
        this.mAdViewApi.loadAd(r2);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration r2) {
        this.mAdViewApi.onConfigurationChanged(r2);
    }

    @Override // com.facebook.ads.Ad
    @Deprecated
    public void setExtraHints(ExtraHints r2) {
        this.mAdViewApi.setExtraHints(r2);
    }
}
