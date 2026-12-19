package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.cR;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Jd {
    private boolean Jd;
    private final com.bytedance.sdk.openadsdk.component.reward.pvs.pvs NB;
    private final cR icD;
    com.com.bytedance.overseas.sdk.pvs.vG pvs;
    private final String vG;

    public interface pvs {
        void pvs(View r1, float r2, float r3, float r4, float r5, SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r6, int r7, int r8, int r9);

        void pvs(String r1, JSONObject r2);
    }

    public Jd(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2) {
        this.NB = r2;
        this.icD = r2.icD;
        this.vG = r2.NB;
    }

    private void Jd() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L8;
        if (this.icD.jhZ() != 4) goto L8;
        this.pvs = com.com.bytedance.overseas.sdk.pvs.Jd.pvs(this.NB.jhZ, this.icD, this.vG);
    L8:
        if (this.pvs != null) goto L11;
        this.pvs = com.com.bytedance.overseas.sdk.pvs.Jd.pvs(this.NB.od, this.icD, this.vG);
        return;
    }

    public void icD() {
        com.com.bytedance.overseas.sdk.pvs.vG r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.Jd();
        return;
    }

    public void pvs() {
        if (this.Jd == false) goto L5;
        return;
    L5:
        this.Jd = true;
        Jd();
    }

    public void pvs(View r12, float r13, float r14, float r15, float r16, SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r17, int r18, int r19, int r20, pvs r21) {
        if (this.pvs == null) goto L20;
        int r2 = r12.getId();
        if (r2 != com.bytedance.sdk.openadsdk.utils.kj.NB) goto L9;
        r21.pvs("click_play_star_level", null);
        return;
    L9:
        if (r2 != com.bytedance.sdk.openadsdk.utils.kj.Jd) goto L13;
        r21.pvs("click_play_star_nums", null);
        return;
    L13:
        if (r2 != com.bytedance.sdk.openadsdk.utils.kj.vG) goto L17;
        r21.pvs("click_play_source", null);
        return;
    L17:
        if (r2 != com.bytedance.sdk.openadsdk.utils.kj.icD) goto L22;
        r21.pvs("click_play_logo", null);
        return;
    L22:
        return;
    L20:
        r21.pvs(r12, r13, r14, r15, r16, r17, r18, r19, r20);
    }

    public com.com.bytedance.overseas.sdk.pvs.vG vG() {
        return this.pvs;
    }
}
