package com.tradplus.ads.base.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.util.PrivacyDataInfo;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkChangeManager {
    private static NetworkChangeManager instance;
    private boolean isStart;
    private NetStateChangeObserver netStateChangeObserver;

    public NetworkChangeManager() {
        if (checkHasChangeNetworkPermission() == true) goto L6;
        this.isStart = true;
        return;
    }

    static /* synthetic */ NetStateChangeObserver access$000(NetworkChangeManager r0) {
        return r0.netStateChangeObserver;
    }

    public static synchronized NetworkChangeManager getInstance() {
        monitor-enter(NetworkChangeManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (instance != null) goto L7;
        instance = new NetworkChangeManager();     // Catch: Throwable -> L10
    L7:
        NetworkChangeManager r1 = instance;     // Catch: Throwable -> L10
        monitor-exit(NetworkChangeManager.class);
        return r1;
    }

    public boolean checkHasChangeNetworkPermission() {
        Context r1 = GlobalTradPlus.getInstance().getContext();     // Catch: Exception -> L10
        if (r1 != null) goto L6;
        return false;
    L6:
        if (r1.getPackageManager().checkPermission("android.permission.CHANGE_NETWORK_STATE", r1.getPackageName()) != 0) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public void setCloseNetworkChangeReceiver(boolean r1) {
        this.isStart = r1;
    }

    public void setNetStateChangeObserver(NetStateChangeObserver r1) {
        this.netStateChangeObserver = r1;
    }

    public void startConnectivityNetwork(Context r3) {
        if (this.isStart == true) goto L10;
        this.isStart = true;     // Catch: Exception -> L9
        if (PrivacyDataInfo.getInstance().getOSVersion() < 21) goto L7;
        ((ConnectivityManager) r3.getSystemService("connectivity")).requestNetwork(new NetworkRequest.Builder().build(), new AnonymousClass1(this));     // Catch: Exception -> L9
        goto L10
    L7:
        NetworkChangeReceiver.registerReceiver(r3);     // Catch: Exception -> L9
        NetworkChangeReceiver.registerObserver(this.netStateChangeObserver);     // Catch: Exception -> L9
    L10:
        return;
    }

    public void stopConnectivityNetwork(Context r3) {
        if (PrivacyDataInfo.getInstance().getOSVersion() >= 21) goto L5;
        NetworkChangeReceiver.unRegisterReceiver(r3);
        NetworkChangeReceiver.unRegisterObserver(this.netStateChangeObserver);
    L5:
        setNetStateChangeObserver(null);
    }
}
