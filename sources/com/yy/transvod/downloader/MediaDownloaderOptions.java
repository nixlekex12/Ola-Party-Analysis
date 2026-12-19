package com.yy.transvod.downloader;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class MediaDownloaderOptions {
    public Context mApplicationContext;
    public String mCacheDir;
    public Object mExecutor;

    public MediaDownloaderOptions() {
        this.mCacheDir = "";
    }

    public MediaDownloaderOptions(String r1, Context r2, Object r3) {
        this.mCacheDir = r1;
        this.mApplicationContext = r2;
        this.mExecutor = r3;
    }
}
