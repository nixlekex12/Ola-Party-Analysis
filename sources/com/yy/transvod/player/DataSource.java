package com.yy.transvod.player;

/* JADX INFO: loaded from: classes10.dex */
public class DataSource {
    private int mCachePolicy;
    private int mDashLiveMode;
    private boolean mIsLiveMode;
    private int mProtocol;
    private int mSourceFormat;
    private String mUrl;
    private int quality;

    public DataSource(String r2) {
        this.quality = -1;
        this.mUrl = r2;
        this.mSourceFormat = 1;
        this.mCachePolicy = 1;
    }

    public DataSource(String r2, int r3) {
        this.quality = -1;
        this.mUrl = r2;
        this.mProtocol = r3;
        this.mSourceFormat = 1;
        this.mCachePolicy = 1;
    }

    public DataSource(String r2, int r3, int r4, int r5) {
        this.quality = -1;
        this.mUrl = r2;
        this.mProtocol = r3;
        this.mSourceFormat = r4;
        this.mCachePolicy = r5;
    }

    public DataSource(String r2, int r3, int r4, int r5, boolean r6) {
        this.quality = -1;
        this.mUrl = r2;
        this.mProtocol = r3;
        this.mSourceFormat = r4;
        this.mCachePolicy = r5;
        this.mIsLiveMode = r6;
    }

    public DataSource(String r1, int r2, int r3, int r4, boolean r5, int r6) {
        this.mUrl = r1;
        this.mProtocol = r2;
        this.mSourceFormat = r3;
        this.mCachePolicy = r4;
        this.mIsLiveMode = r5;
        this.quality = r6;
    }

    public int getCachePolicy() {
        return this.mCachePolicy;
    }

    public boolean getLiveMode() {
        return this.mIsLiveMode;
    }

    public int getQuality() {
        return this.quality;
    }

    public int getSourceFormat() {
        return this.mSourceFormat;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public int getUrlProtocol() {
        return this.mProtocol;
    }

    public void setQuality(int r1) {
        this.quality = r1;
    }

    public void setUrlProtocol(int r1) {
        this.mProtocol = r1;
    }
}
