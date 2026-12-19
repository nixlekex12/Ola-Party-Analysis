package com.bytedance.sdk.openadsdk.component.reward.icD;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.FullInteractionStyleView;
import com.bytedance.sdk.openadsdk.core.model.cR;

/* JADX INFO: loaded from: classes2.dex */
public class so extends icD {
    private FullInteractionStyleView bNS;

    public so(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1) {
        super(r1);
    }

    private boolean jlb() {
        return cR.NB(this.icD);
    }

    static /* synthetic */ FullInteractionStyleView pvs(so r0) {
        return r0.bNS;
    }

    public static boolean pvs(cR r2) {
        if (r2.FJ() == false) goto L6;
        return false;
    L6:
        if (r2.UYh() == 100.0f) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public icD.pvs Jd() {
        return new AnonymousClass1(this);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public boolean NB() {
        return jlb();
    }

    public FrameLayout gA() {
        FullInteractionStyleView r0 = this.bNS;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getVideoContainer();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void pvs(FrameLayout r9) {
        FullInteractionStyleView r0 = new FullInteractionStyleView(this.pvs.od, this.qh);
        this.bNS = r0;
        r0.setDownloadListener(this.kj);
        FullInteractionStyleView r2 = this.bNS;
        cR r3 = this.icD;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.pvs;
        r2.pvs(r3, r1.OyE, r1.cnN, this.vG, this.Jd);
        r9.addView(this.bNS.getInteractionStyleRootView());
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public boolean sUS() {
        return jlb();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void yiw() {
        this.sUS.Jd(8);
        this.sUS.vG(8);
        if (this.icD.OT() != 2) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        this.so.pvs(false);
        this.so.vG(false);
        this.so.Jd(false);
        this.sUS.sUS(8);
        return;
    L9:
        this.so.pvs(this.icD.yhq());
        this.so.vG(jlb());
        this.so.Jd(jlb());
        if (jlb() == false) goto L13;
        this.sUS.sUS(8);
        return;
    L13:
        this.so.sUS();
        this.sUS.sUS(0);
        return;
    L5:
        r0 = false;
        goto L6
    }
}
