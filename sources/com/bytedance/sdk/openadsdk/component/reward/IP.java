package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: classes2.dex */
class IP implements TTClientBidding {
    private final sUS pvs;

    IP(Context r2, com.bytedance.sdk.openadsdk.core.model.pvs r3) {
        this.pvs = new sUS(r2, r3);
    }

    public void icD() {
        this.pvs.pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double r2, String r3, String r4) {
        this.pvs.loss(r2, r3, r4);
    }

    public sUS pvs() {
        return this.pvs;
    }

    public void pvs(boolean r2) {
        this.pvs.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double r2) {
        this.pvs.win(r2);
    }
}
