package com.bytedance.sdk.openadsdk.core.icD;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.cR;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NB extends pvs {
    public NB(@NonNull Context r1, @NonNull cR r2, @NonNull String r3, int r4) {
        super(r1, r2, r3, r4);
    }

    protected abstract void pvs(View r1, float r2, float r3, float r4, float r5, SparseArray<vG.pvs> r6, int r7, int r8, int r9, boolean r10);

    @Override // com.bytedance.sdk.openadsdk.core.icD.pvs, com.bytedance.sdk.openadsdk.core.icD.icD, com.bytedance.sdk.openadsdk.core.icD.vG
    public void pvs(View r15, float r16, float r17, float r18, float r19, SparseArray<vG.pvs> r20, boolean r21) {
        if (pvs(r15, r21) == false) goto L5;
        pvs(r15, r16, r17, r18, r19, r20, this.ae, this.CvL, this.Gp, r21);
    L5:
        super.pvs(r15, r16, r17, r18, r19, r20, r21);
    }
}
