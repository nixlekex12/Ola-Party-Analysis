package com.tencent.monet.api.config;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class MonetCropConfig extends MonetConfig {

    public static class Builder extends MonetConfig.Builder {
        public Builder() {
        }

        @Override // com.tencent.monet.api.config.MonetConfig.Builder
        public MonetConfig.Builder setManufacturerBlackList(@NonNull String r1) {
            super.setManufacturerBlackList(r1);
            return this;
        }

        @Override // com.tencent.monet.api.config.MonetConfig.Builder
        public MonetConfig.Builder setModelBlackList(@NonNull String r1) {
            super.setModelBlackList(r1);
            return this;
        }
    }

    public MonetCropConfig() {
    }
}
