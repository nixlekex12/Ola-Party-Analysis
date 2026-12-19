package com.bytedance.sdk.openadsdk.component.reward.view;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.component.reward.pvs.IP;
import com.bytedance.sdk.openadsdk.component.reward.pvs.mnm;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private mnm Jd;

    @Nullable
    private RFEndCardBackUpLayout icD;
    private final com.bytedance.sdk.openadsdk.component.reward.pvs.pvs pvs;
    private boolean vG;

    public icD(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1) {
        this.pvs = r1;
    }

    public void Jd() {
        mnm r0 = this.Jd;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    public boolean NB() {
        mnm r0 = this.Jd;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.vG();
    }

    public void icD() {
        Pj.pvs(this.icD, 0);
    }

    public void pvs() {
        if (this.vG == false) goto L5;
        return;
    L5:
        this.vG = true;
        RFEndCardBackUpLayout r0 = (RFEndCardBackUpLayout) this.pvs.qD.findViewById(kj.yhq);
        this.icD = r0;
        if (r0 == null) goto L9;
        r0.pvs(this.pvs);
    L9:
        if (this.pvs.icD.SJ() == false) goto L12;
        this.Jd = new mnm(this.pvs);
        return;
    }

    public void pvs(int r2) {
        RFEndCardBackUpLayout r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setShownAdCount(r2);
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.icD.NB r4) {
        RFEndCardBackUpLayout r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        Pj.pvs(r0, new AnonymousClass1(this), "TTBaseVideoActivity#mFLEndCardBackupContainer");
        mnm r1 = this.Jd;
        if (r1 == null) goto L9;
        r1.pvs(r4);
        return;
    }

    public boolean pvs(IP r3) {
        mnm r0 = this.Jd;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.pvs(r3) == false) goto L9;
        Pj.pvs(this.icD, 0);
        return true;
    L9:
        return false;
    }

    public void vG() {
        mnm r0 = this.Jd;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }
}
