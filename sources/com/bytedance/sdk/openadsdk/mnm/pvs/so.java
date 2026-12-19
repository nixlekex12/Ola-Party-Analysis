package com.bytedance.sdk.openadsdk.mnm.pvs;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.facebook.ads.AdError;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes2.dex */
public class so extends icD {
    private int Jd;

    public so(Integer r7, View r8, cR r9, NB.pvs r10) {
        super(r7, r8, r9, AdError.SERVER_ERROR_CODE, r10);
    }

    @Override // com.bytedance.sdk.openadsdk.mnm.pvs.icD
    protected void Jd() {
        super.Jd();
    }

    @Override // com.bytedance.sdk.openadsdk.mnm.pvs.icD
    protected void icD(int r3) {
        if (Mxy() == false) goto L6;
        return;
    L6:
        if (r3 != 6) goto L8;
    L9:
        this.Jd = 0;
        so();
    L11:
        if (r3 == 3) goto L13;
        if (r3 == 2) goto L13;
    L15:
        if (this.Jd == 1) goto L19;
        if (r3 != 0) goto L20;
        this.Jd = 1;
        pvs();
        return;
    L20:
        return;
    L19:
        return;
    L13:
        this.Jd = 2;
        so();
        goto L15
    L8:
        if (r3 != 5) goto L11;
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.mnm.pvs.icD
    public boolean kj() {
        int r0 = this.Jd;
        if (r0 == 2) goto L7;
        if (r0 == 0) goto L7;
        boolean r1 = false;
    L8:
        if (r1 == false) goto L10;
        this.vG.set(false);
    L10:
        if (r1 == true) goto L12;
    L15:
        return true;
    L12:
        if (super.kj() == true) goto L15;
        return false;
    L7:
        r1 = true;
        goto L8
    }

    @Override // com.bytedance.sdk.openadsdk.mnm.pvs.icD
    public void pvs() {
        if (this.Jd == 1) goto L5;
        return;
    L5:
        super.pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.mnm.pvs.icD
    public int sUS() {
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    }

    @Override // com.bytedance.sdk.openadsdk.mnm.pvs.icD
    protected boolean vG() {
        if (sUS.pvs(this.pvs.get(), this.icD.LDD()) == true) goto L5;
        return false;
    L5:
        if (this.Jd != 1) goto L9;
        return true;
    L9:
        return false;
    }
}
