package com.bytedance.sdk.openadsdk.component.reward.icD;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy extends icD {
    public Mxy(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1) {
        super(r1);
    }

    public static boolean pvs(cR r1) {
        if (rCZ.icD(r1) == false) goto L5;
        return true;
    L5:
        if (rCZ.qh(r1) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public boolean NB() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void OT() {
        super.OT();
        if (rCZ.qh(this.pvs.icD) == false) goto L6;
        this.Wyp.removeMessages(600);
        this.pvs.dyT.pvs("go_background");
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void cR() {
        if (rCZ.vG(this.icD) == false) goto L10;
        if (this.pvs.dx.cRf() == false) goto L10;
        if (this.pvs.dx.qD() == true) goto L10;
        zM();
    L10:
        if (rCZ.icD(this.pvs.icD) == true) goto L12;
    L17:
        this.pvs.Ye.pvs();
        return;
    L12:
        if (DeviceUtils.yiw() != 0) goto L14;
        this.pvs.ea = true;
    L14:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        if (r0.ea == false) goto L17;
        r0.cRf.icD(true);
        this.pvs.jlb.pvs(true);
        goto L17
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void pvs(FrameLayout r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void rCZ() {
        super.rCZ();
        if (rCZ.qh(this.pvs.icD) == false) goto L6;
        this.Wyp.removeMessages(600);
        this.pvs.dyT.pvs("go_background");
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public boolean sUS() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void uc() {
        if (this.pvs.dyT.Wyp() == true) goto L5;
        return;
    L5:
        if (rCZ.qh(this.pvs.icD) == false) goto L15;
        this.pvs.dyT.pvs("return_foreground");
        com.bytedance.sdk.openadsdk.core.widget.pvs r0 = this.Ju;
        if (r0 == null) goto L11;
        if (r0.isShowing() == false) goto L11;
        return;
    L11:
        if (this.pvs.dyT.kj() < 0) goto L17;
        this.pvs.dyT.pvs(0);
        return;
    L17:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void yiw() {
    }
}
