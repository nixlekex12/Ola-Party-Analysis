package com.bytedance.sdk.open.tiktok;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class TikTokConfig {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract TikTokConfig build();

        public abstract Builder clientKey(String r1);
    }

    public TikTokConfig() {
    }

    public static Builder builder() {
        return new AutoValue_TikTokConfig.Builder();
    }

    public abstract String getClientKey();
}
