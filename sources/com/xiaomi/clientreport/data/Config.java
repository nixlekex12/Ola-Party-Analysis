package com.xiaomi.clientreport.data;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class Config {
    private String mAESKey;
    private boolean mEventEncrypted;
    private long mEventUploadFrequency;
    private boolean mEventUploadSwitchOpen;
    private long mMaxFileLength;
    private long mPerfUploadFrequency;
    private boolean mPerfUploadSwitchOpen;

    public static class Builder {
        private String mAESKey;
        private int mEventEncrypted;
        private long mEventUploadFrequency;
        private int mEventUploadSwitchOpen;
        private long mMaxFileLength;
        private long mPerfUploadFrequency;
        private int mPerfUploadSwitchOpen;

        public Builder() {
            this.mEventEncrypted = -1;
            this.mEventUploadSwitchOpen = -1;
            this.mPerfUploadSwitchOpen = -1;
            this.mMaxFileLength = -1;
            this.mEventUploadFrequency = -1;
            this.mPerfUploadFrequency = -1;
        }

        public Config build(Context r3) {
            return new Config(r3, this, null);
        }

        public Builder setAESKey(String r1) {
            this.mAESKey = r1;
            return this;
        }

        public Builder setEventEncrypted(boolean r1) {
            this.mEventEncrypted = r1 ? 1 : 0;
            return this;
        }

        public Builder setEventUploadFrequency(long r1) {
            this.mEventUploadFrequency = r1;
            return this;
        }

        public Builder setEventUploadSwitchOpen(boolean r1) {
            this.mEventUploadSwitchOpen = r1 ? 1 : 0;
            return this;
        }

        public Builder setMaxFileLength(long r1) {
            this.mMaxFileLength = r1;
            return this;
        }

        public Builder setPerfUploadFrequency(long r1) {
            this.mPerfUploadFrequency = r1;
            return this;
        }

        public Builder setPerfUploadSwitchOpen(boolean r1) {
            this.mPerfUploadSwitchOpen = r1 ? 1 : 0;
            return this;
        }
    }

    private Config() {
        this.mEventEncrypted = true;
        this.mMaxFileLength = 1048576;
        this.mEventUploadFrequency = 86400;
        this.mPerfUploadFrequency = 86400;
    }

    private Config(Context r1, Builder r2) {
        this.mEventEncrypted = true;
        this.mMaxFileLength = 1048576;
        this.mEventUploadFrequency = 86400;
        this.mPerfUploadFrequency = 86400;
    }

    /* synthetic */ Config(Context r1, Builder r2, b r3) {
        this(r1, r2);
    }

    public static Config defaultConfig(Context r1) {
        return getBuilder().build(r1);
    }

    public static Builder getBuilder() {
        return new Builder();
    }

    public long getEventUploadFrequency() {
        return this.mEventUploadFrequency;
    }

    public long getMaxFileLength() {
        return this.mMaxFileLength;
    }

    public long getPerfUploadFrequency() {
        return this.mPerfUploadFrequency;
    }

    public boolean isEventEncrypted() {
        return this.mEventEncrypted;
    }

    public boolean isEventUploadSwitchOpen() {
        return this.mEventUploadSwitchOpen;
    }

    public boolean isPerfUploadSwitchOpen() {
        return this.mPerfUploadSwitchOpen;
    }

    public String toString() {
        return "";
    }
}
