package com.yy.webservice;

/* JADX INFO: loaded from: classes10.dex */
public class StatParams {
    public int configHit;
    public long configLoadedTime;
    public boolean localZipCacheHit;
    public String localZipMd5;
    public String reqid;
    public int resCacheHitWhenStartLoad;
    public long resDownloadedTimeAfterStartLoad;
    public boolean resPatchDownloadTypeAfterStartLoad;
    public long startLoadPageTime;

    public StatParams() {
        this.configHit = -1;
        this.configLoadedTime = -1;
        this.resCacheHitWhenStartLoad = -1;
    }
}
