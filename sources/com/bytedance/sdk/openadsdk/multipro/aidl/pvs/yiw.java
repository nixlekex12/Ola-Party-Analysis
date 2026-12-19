package com.bytedance.sdk.openadsdk.multipro.aidl.pvs;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class yiw extends pvs {
    private static volatile yiw icD;
    private static final Map<String, RemoteCallbackList<IRewardAdInteractionListener>> pvs = null;

    static {
        pvs = Collections.synchronizedMap(new HashMap());
    }

    public yiw() {
    }

    public static yiw pvs() {
        if (icD != null) goto L15;
        monitor-enter(yiw.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new yiw();     // Catch: Throwable -> L11
    L9:
        monitor-exit(yiw.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    private synchronized void pvs(String r12, String r13, boolean r14, int r15, String r16, int r17, String r18) {
        monitor-enter(this);
        Map<String, RemoteCallbackList<IRewardAdInteractionListener>> r2 = pvs;     // Catch: Throwable -> L41
        if (r2 != null) goto L7;
    L39:
        monitor-exit(this);
        return;
    L7:
        if ("recycleRes".equals(r13) == false) goto L9;
        RemoteCallbackList<IRewardAdInteractionListener> r0 = r2.remove(r12);     // Catch: Throwable -> L41
    L10:
        RemoteCallbackList<IRewardAdInteractionListener> r1 = r0;     // Catch: Throwable -> L41
        if (r1 == null) goto L39;
        int r3 = r1.beginBroadcast();     // Catch: Throwable -> L41
        int r4 = 0;
    L14:
        if (r4 >= r3) goto L36;
        IRewardAdInteractionListener r5 = (IRewardAdInteractionListener) r1.getBroadcastItem(r4);     // Catch: Throwable -> L33
        if (r5 == null) goto L35;
        if ("onAdShow".equals(r13) == false) goto L21;
        r5.onAdShow();     // Catch: Throwable -> L33
        goto L35
    L21:
        if ("onAdClose".equals(r13) == false) goto L24;
        r5.onAdClose();     // Catch: Throwable -> L33
        goto L35
    L24:
        if ("onAdVideoBarClick".equals(r13) == false) goto L27;
        r5.onAdVideoBarClick();     // Catch: Throwable -> L33
        goto L35
    L27:
        if ("onRewardVerify".equals(r13) == false) goto L30;
        r5.onRewardVerify(r14, r15, r16, r17, r18);     // Catch: Throwable -> L33
        goto L35
    L30:
        if ("recycleRes".equals(r13) == false) goto L35;
        r5.onDestroy();     // Catch: Throwable -> L33
    L35:
        r4 = r4 + 1;     // Catch: Throwable -> L41
        goto L14
    L33:
        th = move-exception;
        Ju.pvs("MultiProcess", "reward1 '" + r13 + "'  throws Exception :", th);     // Catch: Throwable -> L41
        goto L35
    L36:
        r1.finishBroadcast();     // Catch: Throwable -> L41
        if ("recycleRes".equals(r13) == false) goto L39;
        r1.kill();     // Catch: Throwable -> L41
        goto L39
    L9:
        r0 = r2.get(r12);     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        Ju.pvs("MultiProcess", "reward2 '" + r13 + "'  throws Exception :", th);     // Catch: Throwable -> L45
        return;
    L45:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public void executeRewardVideoCallback(String r1, String r2, boolean r3, int r4, String r5, int r6, String r7) throws RemoteException {
        pvs(r1, r2, r3, r4, r5, r6, r7);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs, com.bytedance.sdk.openadsdk.IListenerManager
    public synchronized void registerRewardVideoListener(String r2, IRewardAdInteractionListener r3) throws RemoteException {
        monitor-enter(this);
        RemoteCallbackList<IRewardAdInteractionListener> r0 = new RemoteCallbackList();     // Catch: Throwable -> L6
        r0.register(r3);     // Catch: Throwable -> L6
        pvs.put(r2, r0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
