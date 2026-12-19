package com.bytedance.sdk.openadsdk.core.ugen.component.video;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.component.frame.UGFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends com.bytedance.adsdk.ugeno.component.pvs.pvs {
    public pvs(Context r1) {
        super(r1);
    }

    public UGVideoPlaceholderView cR() {
        UGVideoPlaceholderView r0 = new UGVideoPlaceholderView(this.icD);
        r0.pvs(this);
        return r0;
    }

    @Override // com.bytedance.adsdk.ugeno.component.pvs.pvs, com.bytedance.adsdk.ugeno.component.pvs, com.bytedance.adsdk.ugeno.component.icD
    public void icD() {
        super.icD();
    }

    @Override // com.bytedance.adsdk.ugeno.component.pvs.pvs, com.bytedance.adsdk.ugeno.component.icD
    public void pvs(String r1, String r2) {
        super.pvs(r1, r2);
    }

    @Override // com.bytedance.adsdk.ugeno.component.icD
    public /* synthetic */ View vG() {
        return cR();
    }

    public UGFrameLayout zM() {
        return ((UGVideoPlaceholderView) this.NB).getVideoView();
    }
}
