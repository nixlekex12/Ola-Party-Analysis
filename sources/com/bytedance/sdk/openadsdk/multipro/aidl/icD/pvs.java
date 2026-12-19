package com.bytedance.sdk.openadsdk.multipro.aidl.icD;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends IAppOpenAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.apiImpl.vG.icD pvs;

    public pvs(com.bytedance.sdk.openadsdk.apiImpl.vG.icD r1) {
        this.pvs = r1;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.vG.icD pvs(pvs r0) {
        return r0.pvs;
    }

    private void pvs() {
        this.pvs = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdClicked() throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass2(this));
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass1(this));
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdSkip() throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass3(this));
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onAdTimeOver() throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass4(this));
    }

    @Override // com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener
    public void onDestroy() throws RemoteException {
        pvs();
    }
}
