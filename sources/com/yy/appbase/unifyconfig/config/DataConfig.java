package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class DataConfig {
    private final boolean enableSilence;
    private final boolean onlyPreloadDefaultTab;
    private final int preloadCount;
    private final int silenceCount;

    public DataConfig() {
        this.preloadCount = 8;
        this.enableSilence = true;
        this.silenceCount = 10;
    }

    public final boolean getEnableSilence() {
        return this.enableSilence;
    }

    public final boolean getOnlyPreloadDefaultTab() {
        return this.onlyPreloadDefaultTab;
    }

    public final int getPreloadCount() {
        return this.preloadCount;
    }

    public final int getSilenceCount() {
        return this.silenceCount;
    }
}
