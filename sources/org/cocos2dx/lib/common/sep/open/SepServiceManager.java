package org.cocos2dx.lib.common.sep.open;

import android.app.Activity;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.util.Log;
import org.cocos2dx.lib.common.sep.DefaultServiceStarter;

/* JADX INFO: loaded from: classes12.dex */
public class SepServiceManager {
    private static volatile SepServiceManager mInstance;
    private IServiceStarter mServiceStarterDelegate;

    public SepServiceManager() {
        this.mServiceStarterDelegate = new DefaultServiceStarter();
    }

    public static SepServiceManager getInstance() {
        if (mInstance != null) goto L15;
        monitor-enter(SepServiceManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new SepServiceManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(SepServiceManager.class);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    public void onServiceCrash(Activity r4, ServiceConnection r5, int r6) {
        this.mServiceStarterDelegate.onServiceDisconnect(r4, r5, r6);     // Catch: Exception -> L5
        Log.i("SepServiceManager", "onServiceCrash " + r6);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        Log.e("SepServiceManager", "onServiceCrash " + r6 + " failed", e);
    }

    public void setGameServiceProvider(IServiceStarter r1) {
        this.mServiceStarterDelegate = r1;
    }

    public int startService(Activity r2, IServiceConnection r3, Bundle r4) {
        return this.mServiceStarterDelegate.bindGameService(r2, r3, r4);
    }

    public void stopService(Activity r4, ServiceConnection r5, int r6) {
        this.mServiceStarterDelegate.unbindGameService(r4, r5);     // Catch: Exception -> L5
        Log.i("SepServiceManager", "Unbind service " + r6);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        Log.e("SepServiceManager", "Unbind service " + r6 + " failed", e);
    }
}
