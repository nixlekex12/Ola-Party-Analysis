package com.tradplus.ads.base.adapter;

/* JADX INFO: loaded from: classes4.dex */
public interface TPDownloadAdapterListener {
    void onDownloadFail(long r1, long r3, String r5, String r6);

    void onDownloadFinish(long r1, long r3, String r5, String r6);

    void onDownloadPause(long r1, long r3, String r5, String r6);

    void onDownloadStart(long r1, long r3, String r5, String r6);

    void onDownloadUpdate(long r1, long r3, String r5, String r6, int r7);

    void onInstalled(long r1, long r3, String r5, String r6);
}
