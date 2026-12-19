package com.tradplus.ads.open;

import com.tradplus.ads.base.bean.TPAdInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface DownloadListener {
    void onDownloadFail(TPAdInfo r1, long r2, long r4, String r6, String r7);

    void onDownloadFinish(TPAdInfo r1, long r2, long r4, String r6, String r7);

    void onDownloadPause(TPAdInfo r1, long r2, long r4, String r6, String r7);

    void onDownloadStart(TPAdInfo r1, long r2, long r4, String r6, String r7);

    void onDownloadUpdate(TPAdInfo r1, long r2, long r4, String r6, String r7, int r8);

    void onInstalled(TPAdInfo r1, long r2, long r4, String r6, String r7);
}
