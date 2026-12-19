package com.tradplus.ads.unity;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkInfo {
    public String appName;
    public long currBytes;
    public String fileName;
    public int progress;
    public long totalBytes;

    public NetworkInfo(long r1, long r3, String r5, String r6) {
        this.totalBytes = r1;
        this.currBytes = r3;
        this.fileName = r5;
        this.appName = r6;
    }

    public NetworkInfo(long r1, long r3, String r5, String r6, int r7) {
        this.totalBytes = r1;
        this.currBytes = r3;
        this.fileName = r5;
        this.appName = r6;
        this.progress = r7;
    }
}
