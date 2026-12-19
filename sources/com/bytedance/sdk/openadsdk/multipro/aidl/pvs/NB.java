package com.bytedance.sdk.openadsdk.multipro.aidl.pvs;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class NB extends pvs {
    private static volatile NB icD;
    private static final Map<String, RemoteCallbackList<IFullScreenVideoAdInteractionListener>> pvs = null;

    static {
        pvs = Collections.synchronizedMap(new HashMap());
    }

    public NB() {
    }

    public static NB pvs() {
        if (icD != null) goto L15;
        monitor-enter(NB.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new NB();     // Catch: Throwable -> L11
    L9:
        monitor-exit(NB.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    private synchronized void pvs(String r7, String r8) {
        monitor-enter(this);
        Map<String, RemoteCallbackList<IFullScreenVideoAdInteractionListener>> r0 = pvs;     // Catch: Throwable -> L37
        if (r0 != null) goto L6;
    L35:
        monitor-exit(this);
        return;
    L6:
        if ("recycleRes".equals(r8) == false) goto L9;
        RemoteCallbackList<IFullScreenVideoAdInteractionListener> r9 = r0.remove(r7);     // Catch: Throwable -> L37
    L8:
        RemoteCallbackList<IFullScreenVideoAdInteractionListener> r10 = r9;     // Catch: Throwable -> L37
        if (r10 == null) goto L35;
        int r1 = r10.beginBroadcast();     // Catch: Throwable -> L37
        int r2 = 0;
    L13:
        if (r2 >= r1) goto L32;
        IFullScreenVideoAdInteractionListener r3 = (IFullScreenVideoAdInteractionListener) r10.getBroadcastItem(r2);     // Catch: Throwable -> L29
        if (r3 == null) goto L31;
        if ("onAdShow".equals(r8) == false) goto L20;
        r3.onAdShow();     // Catch: Throwable -> L29
        goto L31
    L20:
        if ("onAdClose".equals(r8) == false) goto L23;
        r3.onAdClose();     // Catch: Throwable -> L29
        goto L31
    L23:
        if ("onAdVideoBarClick".equals(r8) == false) goto L26;
        r3.onAdVideoBarClick();     // Catch: Throwable -> L29
        goto L31
    L26:
        if ("recycleRes".equals(r8) == false) goto L31;
        r3.onDestroy();     // Catch: Throwable -> L29
    L31:
        r2 = r2 + 1;     // Catch: Throwable -> L37
        goto L13
    L29:
        th = move-exception;
        Ju.pvs("MultiProcess", "fullScreen2 method " + r8 + " throws Exception :", th);     // Catch: Throwable -> L37
        goto L31
    L32:
        r10.finishBroadcast();     // Catch: Throwable -> L37
        if ("recycleRes".equals(r8) == false) goto L35;
        r10.kill();     // Catch: Throwable -> L37
        goto L35
    L9:
        r9 = r0.get(r7);     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        Ju.pvs("MultiProcess", "fullScreen1 method " + r8 + " throws Exception :", th);     // Catch: Throwable -> L41
        return;
    L41:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeFullVideoCallback(String r1, String r2) throws RemoteException {
        pvs(r1, r2);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerFullVideoListener(String r2, IFullScreenVideoAdInteractionListener r3) throws RemoteException {
        monitor-enter(this);
        RemoteCallbackList<IFullScreenVideoAdInteractionListener> r0 = new RemoteCallbackList();     // Catch: Throwable -> L6
        r0.register(r3);     // Catch: Throwable -> L6
        pvs.put(r2, r0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
