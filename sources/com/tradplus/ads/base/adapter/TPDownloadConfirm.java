package com.tradplus.ads.base.adapter;

/* JADX INFO: loaded from: classes4.dex */
public class TPDownloadConfirm {
    private static TPDownloadConfirm mInstance;
    private boolean ToutiaoConfirmDownload;

    public TPDownloadConfirm() {
        this.ToutiaoConfirmDownload = true;
    }

    public static TPDownloadConfirm getInstance() {
        if (mInstance != null) goto L6;
        mInstance = new TPDownloadConfirm();
    L6:
        return mInstance;
    }

    public boolean isToutiaoConfirmDownload() {
        return this.ToutiaoConfirmDownload;
    }

    public void setToutiaoConfirmDownload(boolean r1) {
        this.ToutiaoConfirmDownload = r1;
    }
}
