package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class SingleFilter {

    @Nullable
    private final String fallback;

    @Nullable
    private final String url;

    public SingleFilter(@Nullable String r1) {
        this.url = r1;
    }

    @Nullable
    public final String getFallback() {
        return this.fallback;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }
}
