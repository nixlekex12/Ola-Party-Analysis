package com.tradplus.ads.base.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkChangeReceiver extends BroadcastReceiver {
    private static boolean isRegister;
    private List<NetStateChangeObserver> mObservers;
    private boolean mType;

    private static class InstanceHolder {
        private static final NetworkChangeReceiver INSTANCE = null;

        static {
            INSTANCE = new NetworkChangeReceiver();
        }

        private InstanceHolder() {
        }

        static /* synthetic */ NetworkChangeReceiver access$000() {
            return INSTANCE;
        }
    }

    static {
    }

    public NetworkChangeReceiver() {
        this.mObservers = new ArrayList();
    }

    private void notifyObservers(int r3) {
        if (r3 == 2) goto L11;
        if (r3 == 1) goto L11;
        this.mType = false;
        Iterator<NetStateChangeObserver> r4 = this.mObservers.iterator();
    L8:
        if (r4.hasNext() == false) goto L19;
        r4.next().onDisconnect();
        goto L8
    L19:
        return;
    L11:
        if (this.mType == true) goto L16;
        Iterator<NetStateChangeObserver> r5 = this.mObservers.iterator();
    L14:
        if (r5.hasNext() == false) goto L20;
        r5.next().onConnect();
        this.mType = true;
        goto L14
    L20:
        return;
    }

    public static void registerObserver(NetStateChangeObserver r1) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (InstanceHolder.access$000().mObservers.contains(r1) == true) goto L8;
        InstanceHolder.access$000().mObservers.add(r1);
        return;
    }

    public static void registerReceiver(Context r2) {
        IntentFilter r0 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        r2.registerReceiver(InstanceHolder.access$000(), r0);
        isRegister = true;
    }

    public static void unRegisterObserver(NetStateChangeObserver r1) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (InstanceHolder.access$000().mObservers != null) goto L7;
        return;
    L7:
        InstanceHolder.access$000().mObservers.remove(r1);
    }

    public static void unRegisterReceiver(Context r1) {
        if (isRegister == false) goto L6;
        isRegister = false;
        r1.unregisterReceiver(InstanceHolder.access$000());
        return;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r2, Intent r3) {
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(r3.getAction()) == false) goto L6;
        notifyObservers(NetworkChangeUtil.getConnectivityStatus(r2));
        return;
    }
}
