package com.bytedance.sdk.openadsdk.multipro.aidl.pvs;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends pvs {
    private static volatile icD icD;
    private static final Map<String, RemoteCallbackList<IAppOpenAdInteractionListener>> pvs = null;

    static {
        pvs = Collections.synchronizedMap(new HashMap());
    }

    public icD() {
    }

    public static icD pvs() {
        if (icD != null) goto L15;
        monitor-enter(icD.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new icD();     // Catch: Throwable -> L11
    L9:
        monitor-exit(icD.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    private synchronized void pvs(String r7, String r8) {
        monitor-enter(this);
        Map<String, RemoteCallbackList<IAppOpenAdInteractionListener>> r0 = pvs;     // Catch: Throwable -> L40
        if (r0 != null) goto L6;
    L38:
        monitor-exit(this);
        return;
    L6:
        if ("recycleRes".equals(r8) == false) goto L9;
        RemoteCallbackList<IAppOpenAdInteractionListener> r9 = r0.remove(r7);     // Catch: Throwable -> L40
    L8:
        RemoteCallbackList<IAppOpenAdInteractionListener> r10 = r9;     // Catch: Throwable -> L40
        if (r10 == null) goto L38;
        int r1 = r10.beginBroadcast();     // Catch: Throwable -> L40
        int r2 = 0;
    L13:
        if (r2 >= r1) goto L35;
        IAppOpenAdInteractionListener r3 = (IAppOpenAdInteractionListener) r10.getBroadcastItem(r2);     // Catch: Throwable -> L32
        if (r3 == null) goto L34;
        if ("onAdShow".equals(r8) == false) goto L20;
        r3.onAdShow();     // Catch: Throwable -> L32
        goto L34
    L20:
        if ("onAdClicked".equals(r8) == false) goto L23;
        r3.onAdClicked();     // Catch: Throwable -> L32
        goto L34
    L23:
        if ("onAdSkip".equals(r8) == false) goto L26;
        r3.onAdSkip();     // Catch: Throwable -> L32
        goto L34
    L26:
        if ("onAdTimeOver".equals(r8) == false) goto L29;
        r3.onAdTimeOver();     // Catch: Throwable -> L32
        goto L34
    L29:
        if ("recycleRes".equals(r8) == false) goto L34;
        r3.onDestroy();     // Catch: Throwable -> L32
    L34:
        r2 = r2 + 1;     // Catch: Throwable -> L40
        goto L13
    L32:
        th = move-exception;
        Ju.pvs("MultiProcess", "appOpenAd2 method " + r8 + " throws Exception :", th);     // Catch: Throwable -> L40
        goto L34
    L35:
        r10.finishBroadcast();     // Catch: Throwable -> L40
        if ("recycleRes".equals(r8) == false) goto L38;
        r10.kill();     // Catch: Throwable -> L40
        goto L38
    L9:
        r9 = r0.get(r7);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        Ju.pvs("MultiProcess", "appOpenAd1 method " + r8 + " throws Exception :", th);     // Catch: Throwable -> L44
        return;
    L44:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeAppOpenAdCallback(String r1, String r2) throws RemoteException {
        pvs(r1, r2);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerAppOpenAdListener(String r2, IAppOpenAdInteractionListener r3) throws RemoteException {
        monitor-enter(this);
        RemoteCallbackList<IAppOpenAdInteractionListener> r0 = new RemoteCallbackList();     // Catch: Throwable -> L6
        r0.register(r3);     // Catch: Throwable -> L6
        pvs.put(r2, r0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
