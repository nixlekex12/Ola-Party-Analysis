package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sUS extends com.bytedance.sdk.openadsdk.core.icD.pvs {
    public sUS(@NonNull Context r1, @NonNull cR r2, @NonNull String r3, int r4) {
        super(r1, r2, r3, r4);
    }

    @Override // com.bytedance.sdk.openadsdk.core.icD.icD
    protected com.bytedance.sdk.openadsdk.core.model.Wyp pvs(float r17, float r18, float r19, float r20, SparseArray<com.bytedance.sdk.openadsdk.core.icD.vG.pvs> r21, long r22, long r24, View r26, View r27, String r28, float r29, int r30, float r31, int r32, JSONObject r33, JSONObject r34) {
        int[] r1 = Pj.pvs(r26);
        int r4 = 0;
        if (r1 != null) goto L5;
    L10:
        float r8 = r17;
        float r10 = r18;
        float r11 = r19;
        float r12 = r20;
        int r5 = 0;
        int r6 = 0;
    L11:
        int[] r7 = new int[2];
        int[] r9 = new int[2];
        com.bytedance.sdk.openadsdk.core.model.IP r13 = this.NB;
        if (r13 == null) goto L23;
        long r14 = r13.NB;
        long r2 = r13.sUS;
        if (this.uc != 0) goto L16;
        r7[0] = Pj.icD(this.Jd, r13.yiw) + r5;
        r7[1] = Pj.icD(this.Jd, this.NB.so) + r6;
        int r15 = Pj.icD(this.Jd, this.NB.Mxy);
        int r16 = Pj.icD(this.Jd, this.NB.Wyp);
        char r23 = 0;
        char r25 = 1;
    L17:
        r9[r23] = r15;
        r9[r25] = r16;
        if (r15 != 0) goto L22;
        if (r16 != 0) goto L22;
        if (r27 == null) goto L22;
        r7 = Pj.pvs(r27);
        r9 = Pj.vG(r27);
    L22:
        r4 = 0;
    L24:
        this.uc = r4;
        com.bytedance.sdk.openadsdk.core.model.Wyp.pvs r3 = new com.bytedance.sdk.openadsdk.core.model.Wyp.pvs().sUS(r8).NB(r10).Jd(r11).vG(r12).icD(r14).pvs(r2).icD(r1).pvs(r7).vG(Pj.vG(r26)).Jd(r9).Jd(this.CvL).NB(this.Gp).sUS(this.ae);
        if (com.bytedance.sdk.openadsdk.core.so.icD().pvs() == false) goto L27;
        int r35 = 1;
    L29:
        return r3.icD(r35).pvs(r21).pvs(r28).pvs(r29).vG(r30).icD(r31).pvs(r32).pvs(r33).icD(r34).pvs();
    L27:
        r35 = 2;
        goto L29
    L16:
        r23 = 0;
        r7[0] = r13.yiw;
        r25 = 1;
        r7[1] = r13.so;
        r15 = r13.Mxy;
        r16 = r13.Wyp;
        goto L17
    L23:
        r14 = r22;
        r2 = r24;
        goto L24
    L5:
        if (r1.length != 2) goto L10;
        r5 = r1[0];
        r6 = r1[1];
        if (this.uc != 0) goto L9;
        float r36 = (Pj.icD(this.Jd, r17) + r5) - 0.5f;
        float r37 = (Pj.icD(this.Jd, r18) + r6) - 0.5f;
        float r110 = (Pj.icD(this.Jd, r19) + r5) - 0.5f;
        r12 = (Pj.icD(this.Jd, r20) + r6) - 0.5f;
        r11 = r110;
        r8 = r36;
        r10 = r37;
        goto L11
    L9:
        r8 = r17;
        r10 = r18;
        r11 = r19;
        r12 = r20;
        goto L11
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.model.IP r1) {
        this.NB = r1;
    }
}
