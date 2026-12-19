package com.bytedance.sdk.openadsdk.mnm.pvs;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.cR;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends icD {
    private int Jd;

    public vG(Integer r7, View r8, cR r9, NB.pvs r10) {
        super(r7, r8, r9, 1000, r10);
        this.Jd = -1;
        icD(r8);
    }

    private void icD(View r2) {
        if (r2 == null) goto L12;
        int r0 = r2.getWidth();
        int r3 = r2.getHeight();
        if (r0 <= 0) goto L13;
        if (r3 > 0) goto L7;
        return;
    L7:
        if ((r0 * r3) < 242500) goto L9;
        int r4 = 1;
    L10:
        this.Jd = r4;
        return;
    L9:
        r4 = 0;
        goto L10
    L13:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.mnm.pvs.icD
    protected void Jd() {
        super.Jd();
    }

    @Override // com.bytedance.sdk.openadsdk.mnm.pvs.icD
    protected void icD(int r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.mnm.pvs.icD
    public int sUS() {
        return 100;
    }

    @Override // com.bytedance.sdk.openadsdk.mnm.pvs.icD
    protected boolean vG() {
        WeakReference<View> r0 = this.pvs;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L14:
        return false;
    L5:
        if (r0.get() == null) goto L14;
        View r2 = this.pvs.get();
        if (this.Jd != (-1)) goto L10;
        icD(r2);
    L10:
        if (this.Jd != 1) goto L13;
        r1 = true;
    L13:
        return sUS.pvs(r2, r1, this.icD.LDD());
    }
}
