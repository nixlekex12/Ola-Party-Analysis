package com.bytedance.sdk.openadsdk.multipro.aidl.icD;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class Jd extends IRewardAdInteractionListener.Stub {
    private com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs pvs;

    public Jd(com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r1) {
        this.pvs = r1;
    }

    static /* synthetic */ void icD(Jd r0) {
        r0.pvs();
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs pvs(Jd r0) {
        return r0.pvs;
    }

    private void pvs() {
        this.pvs = null;
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdClose() throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass3(this));
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdShow() throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass1(this));
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onAdVideoBarClick() throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass2(this));
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onDestroy() throws RemoteException {
    }

    @Override // com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
    public void onRewardVerify(final boolean r9, final int r10, final String r11, final int r12, final String r13) throws RemoteException {
        if (this.pvs != null) goto L5;
        return;
    L5:
        ae.pvs(new AnonymousClass4(this, r9, r10, r11, r12, r13));
    }
}
