package com.bytedance.sdk.openadsdk.multipro.aidl.icD;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends IFullScreenVideoAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.apiImpl.icD.icD pvs;

    public vG(com.bytedance.sdk.openadsdk.apiImpl.icD.icD r1) {
        this.pvs = r1;
    }

    static /* synthetic */ void icD(vG r0) {
        r0.pvs();
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.icD.icD pvs(vG r0) {
        return r0.pvs;
    }

    private void pvs() {
        this.pvs = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass3(this));
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass1(this));
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass2(this));
    }

    @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
    public void onDestroy() throws RemoteException {
    }
}
