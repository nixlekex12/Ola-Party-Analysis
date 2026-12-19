package com.bytedance.sdk.openadsdk.multipro.aidl.pvs;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Jd extends pvs {
    private static volatile Jd icD;
    public static ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> pvs;

    static {
        pvs = new ConcurrentHashMap();
    }

    public Jd() {
    }

    public static Jd pvs() {
        if (icD != null) goto L15;
        monitor-enter(Jd.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new Jd();     // Catch: Throwable -> L11
    L9:
        monitor-exit(Jd.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    private synchronized void pvs(String r7, String r8) {
        monitor-enter(this);
        ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> r0 = pvs;     // Catch: Throwable -> L22
        if (r0 == null) goto L20;
        RemoteCallbackList<IDislikeClosedListener> r9 = r0.get(r7);     // Catch: Throwable -> L22
        if (r9 == null) goto L20;
        int r1 = r9.beginBroadcast();     // Catch: Throwable -> L22
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L19;
        IDislikeClosedListener r3 = (IDislikeClosedListener) r9.getBroadcastItem(r2);     // Catch: Throwable -> L16
        if (r3 == null) goto L18;
        if ("onItemClickClosed".equals(r8) == false) goto L18;
        r3.onItemClickClosed();     // Catch: Throwable -> L16
    L18:
        r2 = r2 + 1;     // Catch: Throwable -> L22
    L16:
        th = move-exception;
        Ju.pvs("MultiProcess", "dislike '" + r8 + "'  throws Exception :", th);     // Catch: Throwable -> L22
        goto L18
    L19:
        r9.finishBroadcast();     // Catch: Throwable -> L22
    L20:
        monitor-exit(this);
        return;
    L22:
        th = move-exception;
        Ju.pvs("MultiProcess", "dislike '" + r8 + "'  throws Exception :", th);     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeDisLikeClosedCallback(String r1, String r2) throws RemoteException {
        pvs(r1, r2);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerDisLikeClosedListener(String r2, IDislikeClosedListener r3) throws RemoteException {
        monitor-enter(this);
        RemoteCallbackList<IDislikeClosedListener> r0 = new RemoteCallbackList();     // Catch: Throwable -> L6
        r0.register(r3);     // Catch: Throwable -> L6
        pvs.put(r2, r0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public void unregisterDisLikeClosedListener(String r2) throws RemoteException {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        pvs.remove(r2);
        return;
    }
}
