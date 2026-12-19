package com.bytedance.sdk.openadsdk.multipro.aidl.pvs;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.ICommonDialogListener;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pvs extends IListenerManager.Stub {
    public pvs() {
    }

    @Override // com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastDialogListener(String r1, int r2) throws RemoteException {
    }

    @Override // com.bytedance.sdk.openadsdk.IListenerManager
    public void broadcastPermissionListener(String r1, String r2) throws RemoteException {
    }

    public void executeAppOpenAdCallback(String r1, String r2) throws RemoteException {
    }

    public void executeDisLikeClosedCallback(String r1, String r2) throws RemoteException {
    }

    public void executeFullVideoCallback(String r1, String r2) throws RemoteException {
    }

    @Override // com.bytedance.sdk.openadsdk.IListenerManager
    public void executeRewardVideoCallback(String r1, String r2, boolean r3, int r4, String r5, int r6, String r7) throws RemoteException {
    }

    public void registerAppOpenAdListener(String r1, IAppOpenAdInteractionListener r2) throws RemoteException {
    }

    @Override // com.bytedance.sdk.openadsdk.IListenerManager
    public void registerDialogListener(String r1, ICommonDialogListener r2) throws RemoteException {
    }

    public void registerDisLikeClosedListener(String r1, IDislikeClosedListener r2) throws RemoteException {
    }

    public void registerFullVideoListener(String r1, IFullScreenVideoAdInteractionListener r2) throws RemoteException {
    }

    @Override // com.bytedance.sdk.openadsdk.IListenerManager
    public void registerPermissionListener(String r1, ICommonPermissionListener r2) throws RemoteException {
    }

    @Override // com.bytedance.sdk.openadsdk.IListenerManager
    public void registerRewardVideoListener(String r1, IRewardAdInteractionListener r2) throws RemoteException {
    }

    public void unregisterDisLikeClosedListener(String r1) throws RemoteException {
    }
}
