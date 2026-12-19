package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends icD {
    public pvs(@NonNull Context r1, cR r2, AdSlot r3) {
        super(r1, r2, r3);
    }

    public com.bytedance.sdk.openadsdk.multipro.icD.pvs icD() {
        NativeExpressView r0 = this.Wyp;
        if (r0 != null) goto L5;
        return null;
    L5:
        return ((NativeExpressVideoView) r0).getVideoModel();
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.icD
    protected void pvs() {
        NativeExpressVideoView r0 = new NativeExpressVideoView(this.so, this.icD, this.Mxy, this.qh);
        this.Wyp = r0;
        this.pvs.pvs(r0.getVideoController());
        vG();
    }
}
