package com.tp.adx.sdk.util;

import com.tp.adx.common.v;
import com.tp.adx.sdk.common.task.InnerWorker;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ResourceDownloadBaseUrlLoader {
    public long downloadEndTime;
    public long downloadSize;
    public long downloadStartTime;
    public boolean mIsStop;
    public String mURL;

    public ResourceDownloadBaseUrlLoader(String r1) {
        this.mURL = r1;
    }

    public int getConnectTimeout() {
        return 60000;
    }

    public int getReadTimeout() {
        return 20000;
    }

    public abstract void onErrorAgent(String r1, String r2);

    public abstract void onLoadFailedCallback(String r1, String r2);

    public abstract void onLoadFinishCallback();

    public abstract Map<String, String> onPrepareHeaders();

    public abstract boolean saveHttpResource(InputStream r1);

    public void start() {
        this.mIsStop = false;
        startWorker(new v(this));
    }

    public abstract void startWorker(InnerWorker r1);

    public void stop() {
        this.mIsStop = true;
    }
}
