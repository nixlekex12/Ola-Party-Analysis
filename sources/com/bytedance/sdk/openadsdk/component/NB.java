package com.bytedance.sdk.openadsdk.component;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class NB implements com.bytedance.sdk.openadsdk.apiImpl.vG.icD {
    private final AtomicBoolean icD;
    private final PAGAppOpenAdInteractionListener pvs;

    public NB(PAGAppOpenAdInteractionListener r3) {
        this.icD = new AtomicBoolean(false);
        this.pvs = r3;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.vG.icD
    public void icD() {
        PAGAppOpenAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdDismissed();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGAppOpenAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.vG.icD
    public void pvs() {
        PAGAppOpenAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.onAdShowed();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.vG.icD
    public void vG() {
        if (this.icD.getAndSet(true) == true) goto L8;
        PAGAppOpenAdInteractionListener r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.onAdDismissed();
        return;
    L9:
        return;
    }
}
