package com.tradplus.ads.base.network.util;

import com.tradplus.ads.common.task.TPWorker;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ResourceDownloadBaseUrlLoader {
    private final String TAG;
    protected long downloadEndTime;
    protected long downloadSize;
    protected long downloadStartTime;
    protected boolean mIsStop;
    protected String mURL;

    public ResourceDownloadBaseUrlLoader(String r2) {
        this.TAG = getClass().getSimpleName();
        this.mURL = r2;
    }

    private void load() {
        startWorker(new AnonymousClass1(this));
    }

    protected int getConnectTimeout() {
        return 60000;
    }

    protected int getReadTimeout() {
        return 20000;
    }

    protected abstract void onErrorAgent(String r1, String r2);

    protected abstract void onLoadFailedCallback(String r1, String r2);

    protected abstract void onLoadFinishCallback();

    protected abstract Map<String, String> onPrepareHeaders();

    protected abstract boolean saveHttpResource(InputStream r1);

    public void start() {
        this.mIsStop = false;
        load();
    }

    protected abstract void startWorker(TPWorker r1);

    public void stop() {
        this.mIsStop = true;
    }
}
