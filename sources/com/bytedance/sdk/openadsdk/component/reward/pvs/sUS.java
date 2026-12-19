package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.app.Activity;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class sUS {
    private final pvs pvs;

    public sUS(pvs r1) {
        this.pvs = r1;
    }

    static /* synthetic */ pvs pvs(sUS r0) {
        return r0.pvs;
    }

    public void pvs(float[] r17, final com.bytedance.sdk.openadsdk.core.video.vG.icD r18, final com.bytedance.sdk.openadsdk.component.reward.icD.icD r19) {
        Arrays.toString(r17);
        int r0 = this.pvs.icD.yTz();
        AdSlot r1 = new AdSlot.Builder().setCodeId(String.valueOf(r0)).setExpressViewAcceptedSize(r17[0], r17[1]).build();
        this.pvs.dX.pvs(r1);
        pvs r2 = this.pvs;
        qh r3 = r2.cRf;
        if (r3 == null) goto L7;
        com.bytedance.sdk.openadsdk.component.reward.view.vG r4 = r2.dX;
        if (r4 == null) goto L7;
        r3.pvs(r4.pvs());
    L7:
        this.pvs.dX.pvs(new AnonymousClass1(this, r18, r19));
        this.pvs.dX.pvs(new AnonymousClass2(this, r18, r19));
        pvs r5 = this.pvs;
        final Activity r6 = r5.od;
        final cR r7 = r5.icD;
        final String r8 = r5.NB;
        final int r9 = jlb.pvs(r8);
        com.bytedance.sdk.openadsdk.core.nativeexpress.yiw r13 = new AnonymousClass3(this, r6, r7, r8, r9, r18);
        HashMap r10 = new HashMap();
        if (rCZ.qh(this.pvs.icD) == false) goto L10;
        r10.put("click_scence", 3);
    L11:
        pvs r11 = this.pvs;
        if (r11.Ayu == false) goto L16;
        com.bytedance.sdk.openadsdk.activity.sUS r12 = r11.elv;
        if (r12 == null) goto L16;
        r10.put("ad_show_order", Integer.valueOf(r12.Mxy + 1));
    L16:
        r13.pvs(r10);
        pvs r14 = this.pvs;
        final Activity r15 = r14.od;
        final cR r16 = r14.icD;
        final String r20 = r14.NB;
        final int r21 = jlb.pvs(r20);
        com.bytedance.sdk.openadsdk.core.nativeexpress.sUS r110 = new AnonymousClass4(this, r15, r16, r20, r21, r18);
        HashMap r22 = new HashMap();
        if (rCZ.qh(this.pvs.icD) == false) goto L19;
        r22.put("click_scence", 3);
    L20:
        r110.pvs(r22);
        this.pvs.dX.pvs(r13, r110);
        if (this.pvs.icD.OBt() == false) goto L23;
        FrameLayout.LayoutParams r23 = new FrameLayout.LayoutParams(-1, -1);
    L24:
        r23.gravity = 17;
        this.pvs.gSd.sUS().addView(this.pvs.dX.pvs(), r23);
        if (this.pvs.dX.so() == true) goto L27;
        r19.pvs(false);
    L27:
        this.pvs.dX.qh();
        return;
    L23:
        r23 = new FrameLayout.LayoutParams(-2, -2);
        goto L24
    L19:
        r22.put("click_scence", 1);
        goto L20
    L10:
        r10.put("click_scence", 1);
        goto L11
    }
}
