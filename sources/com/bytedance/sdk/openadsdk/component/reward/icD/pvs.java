package com.bytedance.sdk.openadsdk.component.reward.icD;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.openadsdk.component.reward.pvs.IP;
import com.bytedance.sdk.openadsdk.component.reward.pvs.bNS;
import com.bytedance.sdk.openadsdk.component.reward.pvs.qh;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.mnm;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    protected int Jd;
    protected com.bytedance.sdk.openadsdk.core.video.vG.icD Mxy;
    protected final IP NB;
    protected dyT Wyp;
    protected cR icD;
    protected com.bytedance.sdk.openadsdk.component.reward.pvs.pvs pvs;
    protected final com.bytedance.sdk.openadsdk.component.reward.view.NB sUS;
    protected final qh so;
    protected int vG;
    protected final bNS yiw;

    public pvs(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2) {
        this.pvs = r2;
        this.icD = r2.icD;
        this.vG = r2.joF;
        this.Jd = r2.thO;
        this.NB = r2.ny;
        this.sUS = r2.gSd;
        this.yiw = r2.dx;
        this.so = r2.cRf;
    }

    public boolean icD() {
        if (mnm.icD(this.pvs.icD) == false) goto L9;
        if (this.pvs.zM.get() == false) goto L9;
        FrameLayout r0 = this.pvs.gSd.sUS();
        r0.setVisibility(4);
        r0.setVisibility(0);
        return false;
    L9:
        if (this.pvs.Wyp.get() == false) goto L11;
    L16:
        return false;
    L11:
        if (this.pvs.qh.get() == true) goto L16;
        if (rCZ.qh(this.pvs.icD) == true) goto L16;
        return true;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.video.vG.icD r1, dyT r2) {
        this.Mxy = r1;
        this.Wyp = r2;
    }

    public void pvs(boolean r6) {
        if (this.pvs.Wyp.get() == false) goto L5;
        return;
    L5:
        cR r0 = this.icD;
        if (r0 != null) goto L8;
    L11:
        qh r1 = this.so;
        if (r6 == true) goto L14;
        r1.vG(false);
        this.so.pvs(false);
        this.so.Jd(false);
        this.pvs.gSd.sUS(8);
    L28:
        if (r6 == true) goto L30;
        this.pvs.gSd.vG(4);
        this.pvs.gSd.Jd(8);
        return;
    L30:
        if (this.pvs.OyE == FullRewardExpressView.pvs) goto L32;
    L36:
        this.pvs.gSd.vG(8);
        this.pvs.gSd.Jd(8);
        return;
    L32:
        if (pvs() == false) goto L36;
        this.pvs.gSd.vG(0);
        this.pvs.gSd.Jd(0);
        return;
    L14:
        r1.pvs(this.pvs.icD.yhq());
        if (rCZ.qh(this.pvs.icD) == false) goto L17;
    L18:
        this.so.vG(true);
    L20:
        if (pvs() == false) goto L22;
    L27:
        this.so.Jd(true);
        goto L28
    L22:
        if ((this instanceof yiw) == true) goto L24;
    L26:
        this.so.sUS();
        this.pvs.gSd.sUS(0);
        goto L28
    L24:
        if (this.pvs.icD.pvs() == false) goto L26;
    L17:
        if (pvs() == false) goto L20;
    L8:
        if (r0.OBt() == false) goto L11;
        this.so.vG(false);
        this.so.pvs(true);
        this.pvs.gSd.vG(8);
        this.pvs.gSd.Jd(8);
    }

    public boolean pvs() {
        if (this.pvs.icD.SJ() == false) goto L5;
        return true;
    L5:
        if (this.pvs.icD.Ye() != 15) goto L7;
        return true;
    L7:
        if (this.pvs.icD.Ye() != 5) goto L9;
        return true;
    L9:
        if (this.pvs.icD.Ye() == 50) goto L17;
        return false;
    L17:
        return true;
    }

    protected void vG() {
        if (rCZ.icD(this.pvs.icD) == true) goto L5;
    L7:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        r0.cRf.icD(r0.ea);
        return;
    L5:
        if (DeviceUtils.yiw() != 0) goto L7;
        this.pvs.ea = true;
        goto L7
    }
}
