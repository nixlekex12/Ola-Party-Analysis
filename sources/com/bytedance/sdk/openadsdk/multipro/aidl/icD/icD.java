package com.bytedance.sdk.openadsdk.multipro.aidl.icD;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends IDislikeClosedListener.Stub {
    private final String icD;
    private final com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs pvs;

    public icD(String r1, com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs r2) {
        this.icD = r1;
        this.pvs = r2;
    }

    static /* synthetic */ String icD(icD r0) {
        return r0.icD;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.bannerexpress.pvs.InterfaceC0237pvs pvs(icD r0) {
        return r0.pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.IDislikeClosedListener
    public void onItemClickClosed() throws RemoteException {
        ae.pvs(new AnonymousClass1(this));
    }
}
