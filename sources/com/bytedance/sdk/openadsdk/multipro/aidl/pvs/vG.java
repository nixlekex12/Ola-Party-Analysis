package com.bytedance.sdk.openadsdk.multipro.aidl.pvs;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends pvs {
    private static volatile vG icD;
    private static final HashMap<String, RemoteCallbackList<ICommonPermissionListener>> pvs = null;

    static {
        pvs = new HashMap();
    }

    public vG() {
    }

    public static vG pvs() {
        if (icD != null) goto L15;
        monitor-enter(vG.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new vG();     // Catch: Throwable -> L11
    L9:
        monitor-exit(vG.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastPermissionListener(String r4, String r5) throws RemoteException {
        RemoteCallbackList<ICommonPermissionListener> r6 = pvs.remove(r4);
        if (r6 != null) goto L5;
        return;
    L5:
        int r0 = r6.beginBroadcast();
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L13;
        ICommonPermissionListener r2 = (ICommonPermissionListener) r6.getBroadcastItem(r1);
        if (r2 == null) goto L12;
        if (r5 != null) goto L11;
        r2.onGranted();
        goto L12
    L11:
        r2.onDenied(r5);
    L12:
        r1 = r1 + 1;
        goto L6
    L13:
        r6.finishBroadcast();
        r6.kill();
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public void registerPermissionListener(String r2, ICommonPermissionListener r3) throws RemoteException {
        if (r3 != null) goto L4;
        return;
    L4:
        RemoteCallbackList<ICommonPermissionListener> r0 = new RemoteCallbackList();
        r0.register(r3);
        pvs.put(r2, r0);
    }
}
