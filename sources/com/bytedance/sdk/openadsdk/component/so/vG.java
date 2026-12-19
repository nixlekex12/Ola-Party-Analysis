package com.bytedance.sdk.openadsdk.component.so;

import android.content.Context;
import android.os.Build;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS;

/* JADX INFO: loaded from: classes2.dex */
public class vG implements com.bytedance.sdk.openadsdk.core.icD.pvs.InterfaceC0238pvs {
    private icD Jd;
    private FrameLayout icD;
    private Context pvs;
    private cR vG;

    public vG(Context r1) {
        this.pvs = r1.getApplicationContext();
    }

    public void Jd() {
    L6:
        th = move-exception;
        Ju.pvs("TTAppOpenVideoManager", new Object[]{"open_ad", "AppOpenVideoManager onPause throw Exception :" + th.getMessage()});
        return;
    L3:
        if (icD() == false) goto L11;
        this.Jd.pvs();     // Catch: Throwable -> L6
        return;
    }

    public long Mxy() {
        icD r0 = this.Jd;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.so() + this.Jd.sUS();
    }

    public void NB() {
        icD r0 = this.Jd;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.pvs.InterfaceC0238pvs
    public long getVideoProgress() {
        return yiw();
    }

    public boolean icD() {
        icD r0 = this.Jd;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.kj() != null) goto L7;
        return false;
    L7:
        if (this.Jd.kj().sUS() == false) goto L13;
        return true;
    L13:
        return false;
    }

    public void pvs(int r4) {
        if (this.Jd == null) goto L6;
        bNS.pvs r0 = new bNS.pvs();
        r0.pvs(yiw());
        r0.vG(Mxy());
        r0.icD(so());
        r0.vG(r4);
        r0.Jd(this.Jd.yiw());
        this.Jd.pvs(r0);
        return;
    }

    public void pvs(FrameLayout r3, cR r4) {
        this.icD = r3;
        this.vG = r4;
        this.Jd = new icD(this.pvs, r3, r4);
    }

    public void pvs(com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r2) {
        icD r0 = this.Jd;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public boolean pvs() {
        if (Build.VERSION.SDK_INT < 23) goto L10;
        String r0 = CacheDirFactory.getICacheDir(0).icD();
    L8:
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r1 = cR.pvs(r0, this.vG);
        r1.icD(this.vG.neB());
        r1.pvs(this.icD.getWidth());
        r1.icD(this.icD.getHeight());
        r1.vG(this.vG.HWd());
        r1.pvs(0);
        r1.pvs(true);
        return this.Jd.pvs(r1);
    L10:
        r0 = com.bytedance.sdk.openadsdk.component.yiw.pvs.pvs();     // Catch: Throwable -> L7
    L7:
        r0 = "";
        goto L8
    }

    public void sUS() {
        icD r0 = this.Jd;
        if (r0 != null) goto L5;
        return;
    L5:
        this.pvs = null;
        r0.vG();
        this.Jd = null;
    }

    public long so() {
        icD r0 = this.Jd;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.sUS();
    }

    public boolean vG() {
        icD r0 = this.Jd;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.kj() != null) goto L7;
        return false;
    L7:
        if (this.Jd.kj().yiw() == false) goto L13;
        return true;
    L13:
        return false;
    }

    public long yiw() {
        icD r0 = this.Jd;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.NB();
    }
}
