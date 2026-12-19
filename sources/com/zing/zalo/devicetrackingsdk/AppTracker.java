package com.zing.zalo.devicetrackingsdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.zing.zalo.zalosdk.core.http.HttpClientFactory;
import com.zing.zalo.zalosdk.core.log.Log;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class AppTracker {
    private String appId;
    private Context context;
    private DeviceTracking deviceTracker;
    long expiredTime;
    private Handler handler;
    List<String> installedPackagedNames;
    private Listener listener;
    HttpClientFactory mHttpClientFactory;
    List<String> packageNames;
    String scanId;
    private BaseAppInfoStorage storage;
    int submitRetry;
    private HandlerThread thread;
    private boolean waitDeviceIdToSubmitInstallApps;

    public interface Listener {
        void onAppTrackerCompleted(boolean r1, long r2, String r4, List<String> r5, List<String> r6);
    }

    public AppTracker(Context r3, BaseAppInfoStorage r4, String r5, DeviceTracking r6) {
        this.submitRetry = 0;
        this.mHttpClientFactory = new HttpClientFactory();
        this.waitDeviceIdToSubmitInstallApps = false;
        this.storage = r4;
        this.context = r3.getApplicationContext();
        this.deviceTracker = r6;
        this.appId = r5;
        Log.d("AppTracker", "AppTracker has been disable");
    }

    private void cleanUp() {
        HandlerThread r0 = this.thread;
        if (r0 == null) goto L12;
        r0.quit();
        this.thread = null;
        this.handler = null;
        Listener r1 = this.listener;
        if (r1 == null) goto L13;
        List<String> r7 = this.installedPackagedNames;
        if (r7 == null) goto L9;
        boolean r2 = true;
    L10:
        r1.onAppTrackerCompleted(r2, this.expiredTime, this.scanId, this.packageNames, r7);
        return;
    L9:
        r2 = false;
        goto L10
    L13:
        return;
    }

    public void setListener(Listener r1) {
        this.listener = r1;
    }
}
