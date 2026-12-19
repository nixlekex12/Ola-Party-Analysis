package com.tencent.monet.api.config;

import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class MonetConfig {
    private String mChipBlackList;
    private String mChipWhiteList;
    private boolean mConfigEnable;
    private boolean mConfigEnableAlive;
    private String mManufacturerBlackList;
    private String mManufacturerWhiteList;
    private String mModelBlackList;
    private String mModelWhiteList;
    private int mSupportApiVersion;

    public static class Builder {
        private String mChipBlackList;
        private String mChipWhiteList;
        private boolean mConfigEnable;
        private boolean mConfigEnableAlive;
        private String mManufacturerBlackList;
        private String mManufacturerWhiteList;
        private String mModelBlackList;
        private String mModelWhiteList;
        private int mSupportApiVersion;

        public Builder() {
            this.mConfigEnableAlive = false;
        }

        public MonetConfig build() {
            MonetConfig r0 = new MonetConfig();
            MonetConfig.access$002(r0, this.mConfigEnable);
            MonetConfig.access$102(r0, this.mConfigEnableAlive);
            MonetConfig.access$202(r0, this.mModelBlackList);
            MonetConfig.access$302(r0, this.mModelWhiteList);
            MonetConfig.access$402(r0, this.mManufacturerBlackList);
            MonetConfig.access$502(r0, this.mManufacturerWhiteList);
            MonetConfig.access$602(r0, this.mChipBlackList);
            MonetConfig.access$702(r0, this.mChipWhiteList);
            MonetConfig.access$802(r0, this.mSupportApiVersion);
            return r0;
        }

        public Builder setChipBlackList(@NonNull String r1) {
            this.mChipBlackList = r1;
            return this;
        }

        public Builder setChipWhiteList(@NonNull String r1) {
            this.mChipWhiteList = r1;
            return this;
        }

        public Builder setConfigEnable(boolean r1) {
            this.mConfigEnable = r1;
            this.mConfigEnableAlive = true;
            return this;
        }

        public Builder setManufacturerBlackList(@NonNull String r1) {
            this.mManufacturerBlackList = r1;
            return this;
        }

        public Builder setManufacturerWhiteList(@NonNull String r1) {
            this.mManufacturerWhiteList = r1;
            return this;
        }

        public Builder setModelBlackList(@NonNull String r1) {
            this.mModelBlackList = r1;
            return this;
        }

        public Builder setModelWhiteList(@NonNull String r1) {
            this.mModelWhiteList = r1;
            return this;
        }

        public Builder setSupportApiVersion(int r1) {
            this.mSupportApiVersion = r1;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MonetConfigType {
    }

    protected MonetConfig() {
        this.mConfigEnable = true;
        this.mConfigEnableAlive = false;
        this.mModelBlackList = null;
        this.mModelWhiteList = null;
        this.mManufacturerBlackList = null;
        this.mManufacturerWhiteList = null;
        this.mChipBlackList = null;
        this.mChipWhiteList = null;
        this.mSupportApiVersion = 0;
    }

    static /* synthetic */ boolean access$002(MonetConfig r0, boolean r1) {
        r0.mConfigEnable = r1;
        return r1;
    }

    static /* synthetic */ boolean access$102(MonetConfig r0, boolean r1) {
        r0.mConfigEnableAlive = r1;
        return r1;
    }

    static /* synthetic */ String access$202(MonetConfig r0, String r1) {
        r0.mModelBlackList = r1;
        return r1;
    }

    static /* synthetic */ String access$302(MonetConfig r0, String r1) {
        r0.mModelWhiteList = r1;
        return r1;
    }

    static /* synthetic */ String access$402(MonetConfig r0, String r1) {
        r0.mManufacturerBlackList = r1;
        return r1;
    }

    static /* synthetic */ String access$502(MonetConfig r0, String r1) {
        r0.mManufacturerWhiteList = r1;
        return r1;
    }

    static /* synthetic */ String access$602(MonetConfig r0, String r1) {
        r0.mChipBlackList = r1;
        return r1;
    }

    static /* synthetic */ String access$702(MonetConfig r0, String r1) {
        r0.mChipWhiteList = r1;
        return r1;
    }

    static /* synthetic */ int access$802(MonetConfig r0, int r1) {
        r0.mSupportApiVersion = r1;
        return r1;
    }

    public String getChipBlackList() {
        return this.mChipBlackList;
    }

    public String getChipWhiteList() {
        return this.mChipWhiteList;
    }

    public boolean getConfigEnable() {
        return this.mConfigEnable;
    }

    public boolean getConfigEnableAlive() {
        return this.mConfigEnableAlive;
    }

    public String getManufacturerBlackList() {
        return this.mManufacturerBlackList;
    }

    public String getManufacturerWhiteList() {
        return this.mManufacturerWhiteList;
    }

    public String getModelBlackList() {
        return this.mModelBlackList;
    }

    public String getModelWhiteList() {
        return this.mModelWhiteList;
    }

    public int getSupportApiVersion() {
        return this.mSupportApiVersion;
    }
}
