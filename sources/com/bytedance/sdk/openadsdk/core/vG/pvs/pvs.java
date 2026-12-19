package com.bytedance.sdk.openadsdk.core.vG.pvs;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.icD.qh;
import com.bytedance.sdk.openadsdk.core.icD.vG;
import com.bytedance.sdk.openadsdk.core.model.IP;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends vG implements com.bytedance.sdk.component.adexpress.dynamic.NB.pvs {
    protected WeakReference<View> icD;
    protected WeakReference<View> pvs;
    private qh vG;

    public pvs() {
    }

    private void pvs(View r6, int r7, float r8, float r9, float r10, float r11, SparseArray<vG.pvs> r12) {
        if (this.vG == null) goto L21;
        int[] r1 = new int[2];
        int[] r0 = new int[2];
        WeakReference<View> r2 = this.icD;
        if (r2 == null) goto L12;
        int[] r3 = Pj.pvs(r2.get());
        if (r3 == null) goto L9;
        r1 = r3;
    L9:
        int[] r4 = Pj.vG(this.icD.get());
        if (r4 == null) goto L12;
        r0 = r4;
    L12:
        String r5 = "";
        int r13 = com.bytedance.sdk.component.adexpress.dynamic.pvs.rCZ;     // Catch: Exception -> L18
        if (r6.getTag(r13) == null) goto L16;
        r5 = String.valueOf(r6.getTag(r13));     // Catch: Exception -> L18
    L16:
        IP r14 = new IP.pvs().Jd(r8).vG(r9).icD(r10).pvs(r11).icD(this.dyT).pvs(this.dX).vG(r1[0]).Jd(r1[1]).NB(r0[0]).sUS(r0[1]).pvs(r12).pvs(this.jlb).pvs(r5).pvs();
        this.vG.pvs(r6, r7, r14);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.NB.pvs
    public void icD(View r2) {
        this.icD = new WeakReference(r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.NB.pvs
    public void pvs(View r2) {
        this.pvs = new WeakReference(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.vG
    public void pvs(View r9, float r10, float r11, float r12, float r13, SparseArray<vG.pvs> r14, boolean r15) {
        pvs(r9, ((Integer) r9.getTag()).intValue(), r10, r11, r12, r13, r14);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.NB.pvs
    public void pvs(qh r1) {
        this.vG = r1;
    }
}
