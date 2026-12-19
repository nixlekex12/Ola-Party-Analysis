package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.R;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private TTAdDislikeDialog icD;
    private final pvs pvs;
    private TTAdDislikeToast vG;

    public vG(pvs r1) {
        this.pvs = r1;
    }

    static /* synthetic */ TTAdDislikeDialog icD(vG r0) {
        return r0.icD;
    }

    private void icD(final com.bytedance.sdk.openadsdk.component.reward.icD.icD r5) {
        if (this.icD != null) goto L6;
        pvs r2 = this.pvs;
        TTAdDislikeDialog r0 = new TTAdDislikeDialog(r2.od, r2.icD);
        this.icD = r0;
        r0.setCallback(new AnonymousClass1(this, r5));
        ((FrameLayout) this.pvs.od.findViewById(R.id.content)).addView(this.icD);
    L6:
        if (this.vG != null) goto L9;
        this.vG = new TTAdDislikeToast(this.pvs.od);
        ((FrameLayout) this.pvs.od.findViewById(R.id.content)).addView(this.vG);
        return;
    }

    static /* synthetic */ pvs pvs(vG r0) {
        return r0.pvs;
    }

    private void vG() {
        this.vG.pvs(TTAdDislikeToast.getDislikeSendTip());
    }

    static /* synthetic */ void vG(vG r0) {
        r0.vG();
    }

    public void icD() {
        TTAdDislikeToast r0 = this.vG;
        if (r0 == null) goto L6;
        r0.vG();
        return;
    }

    public void pvs() {
        TTAdDislikeToast r0 = this.vG;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    public void pvs(com.bytedance.sdk.openadsdk.component.reward.icD.icD r3) {
        if (this.pvs.od.isFinishing() == false) goto L6;
        return;
    L6:
        if (this.pvs.kj.get() == false) goto L10;
        this.vG.pvs(TTAdDislikeToast.getDislikeTip());
        return;
    L10:
        if (this.icD == null) goto L19;
    L15:
        TTAdDislikeDialog r4 = this.icD;
        if (r4 == null) goto L21;
        r4.pvs();
        return;
    L21:
        return;
    L19:
        icD(r3);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th);
        goto L15
    }
}
