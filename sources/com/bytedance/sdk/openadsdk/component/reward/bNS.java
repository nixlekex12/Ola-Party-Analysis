package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: classes2.dex */
class bNS implements TTClientBidding {
    private final so pvs;

    bNS(Context r2, com.bytedance.sdk.openadsdk.core.model.pvs r3, AdSlot r4) {
        this.pvs = new so(r2, r3, r4);
    }

    public void icD() {
        this.pvs.pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double r2, String r3, String r4) {
        this.pvs.loss(r2, r3, r4);
    }

    public so pvs() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double r2) {
        this.pvs.win(r2);
    }
}
