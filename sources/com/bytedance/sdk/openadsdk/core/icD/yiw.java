package com.bytedance.sdk.openadsdk.core.icD;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yiw extends vG {
    private final com.bytedance.sdk.openadsdk.core.yiw.pvs icD;
    private final String pvs;
    private vG vG;

    public yiw(String r2, com.bytedance.sdk.openadsdk.core.yiw.pvs r3) {
        this(r2, r3, null);
    }

    public yiw(String r1, com.bytedance.sdk.openadsdk.core.yiw.pvs r2, vG r3) {
        this.pvs = r1;
        this.icD = r2;
        this.vG = r3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.vG, android.view.View.OnTouchListener
    public boolean onTouch(View r1, MotionEvent r2) {
        return super.onTouch(r1, r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.vG
    protected void pvs(View r10, float r11, float r12, float r13, float r14, SparseArray<vG.pvs> r15, boolean r16) {
        com.bytedance.sdk.openadsdk.core.yiw.pvs r1 = this.icD;
        if (r1 == null) goto L5;
        r1.NB(this.pvs);
    L5:
        if (r10 != null) goto L7;
    L14:
        vG r2 = this.vG;
        if (r2 == null) goto L18;
        r2.dyT = this.dyT;
        r2.dX = this.dX;
        r2.CvL = this.CvL;
        int r3 = this.CvL;
        r2.Gp = r3;
        r2.ae = r3;
        r2.pvs(r10, r11, r12, r13, r14, r15, r16);
        return;
    L18:
        return;
    L7:
        if (r10.getId() != kj.vG) goto L11;
        String r4 = "VAST_TITLE";
    L9:
        r10.setTag(570425345, r4);
        goto L14
    L11:
        if (r10.getId() != kj.yiw) goto L13;
        r4 = "VAST_DESCRIPTION";
        goto L9
    L13:
        r4 = this.pvs;
        goto L9
    }

    public void pvs(vG r1) {
        this.vG = r1;
    }
}
