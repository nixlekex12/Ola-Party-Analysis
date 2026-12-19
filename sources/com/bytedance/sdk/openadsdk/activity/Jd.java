package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.icD.so;
import com.bytedance.sdk.openadsdk.component.reward.pvs.IP;
import com.bytedance.sdk.openadsdk.component.reward.pvs.qh;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.yiw;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Jd extends pvs {
    int NB;
    private boolean sUS;

    public Jd(icD r1, cR r2, int r3) {
        super(r1, r2, r3);
    }

    private void Jd(int r5) {
        int r0 = mnm.Jd().zM(String.valueOf(this.vG.sUS));
        if (mnm.Jd().sUS(String.valueOf(this.vG.sUS)) == true) goto L5;
    L16:
        if (r5 < r0) goto L23;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r6 = this.vG;
        if (r6.rW == true) goto L20;
        r6.pvs(true);
    L20:
        icD();
        return;
    L23:
        return;
    L5:
        if (cR.NB(this.vG.icD) == false) goto L7;
    L9:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.vG;
        if (r1.rW == true) goto L12;
        r1.pvs(true);
    L12:
        if (r5 > r0) goto L15;
        NB(r0 - r5);
        this.vG.cRf.NB(false);
        return;
    L15:
        icD();
        return;
    L7:
        if (this.vG.vG == true) goto L9;
        goto L9
    }

    private void NB(int r4) {
        this.vG.cRf.pvs(null, new SpannableStringBuilder(String.format(uc.pvs(mnm.pvs(), "tt_skip_ad_time_text"), new Object[]{Integer.valueOf(r4)})));
    }

    private boolean icD(cR r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        return mnm.Jd().uc(String.valueOf(this.vG.sUS));
    }

    static /* synthetic */ void pvs(Jd r0, int r1) {
        r0.Jd(r1);
    }

    private boolean pvs(cR r3) {
        if (r3 != null) goto L6;
        return true;
    L6:
        if (r3.UYh() != 100.0f) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    protected boolean a_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public String b_() {
        return "fullscreen_interstitial_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void c_() {
        if (this.vG.icD.UYh() == 100.0f) goto L5;
        this.sUS = true;
    L5:
        Gp();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs
    public void icD() {
        if (cR.NB(this.vG.icD) == true) goto L7;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.vG;
        if (r0.vG == true) goto L7;
        qh r1 = r0.cRf;
        String r2 = "X";
    L8:
        r1.pvs(null, r2);
        this.vG.cRf.NB(true);
        return;
    L7:
        r1 = this.vG.cRf;
        r2 = TTAdDislikeToast.getSkipText();
        goto L8
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void pvs(Bundle r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public boolean pvs(long r10, boolean r12) {
        if (this.so.pvs() == false) goto L31;
        com.bytedance.sdk.openadsdk.component.reward.view.vG r0 = this.vG.dX;
        if (r0 != null) goto L7;
    L9:
        yiw r1 = new yiw();
    L10:
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r2 = this.icD;
        if (r2 != null) goto L13;
    L17:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.vG;
        IP r4 = r3.ny;
        FrameLayout r5 = r3.dX.icD();
    L18:
        r4.pvs(r5, r1);
        HashMap r7 = new HashMap();
        com.bytedance.sdk.openadsdk.component.reward.view.vG r6 = this.vG.dX;
        if (r6 == null) goto L29;
        r7.put("dynamic_show_type", Integer.valueOf(r6.Mxy()));
        JSONObject r8 = this.vG.dX.pvs(null);
        if (r8 == null) goto L29;
        Iterator<String> r9 = r8.keys();
    L24:
        if (r9.hasNext() == false) goto L29;
        String r11 = r9.next();
        r7.put(r11, r8.get(r11));     // Catch: JSONException -> L28
    L29:
        this.vG.ny.pvs(new AnonymousClass3(this));
        return this.vG.ny.pvs(r10, r12, r7, this.icD);
    L13:
        if ((r2 instanceof so) == false) goto L17;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r13 = this.vG;
        if (r13.BSi == true) goto L17;
        r4 = r13.ny;
        r5 = ((so) r2).gA();
        goto L18
    L7:
        if (r0.pvs() == null) goto L9;
        r1 = this.vG.dX.pvs().getAdShowTime();
        goto L10
    L31:
        yiw r14 = new yiw();
        r14.pvs(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r15 = this.icD;
        if (r15 != null) goto L34;
    L36:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r16 = this.vG;
        IP r17 = r16.ny;
        FrameLayout r18 = r16.gSd.sUS();
    L37:
        r17.pvs(r18, r14);
        com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r19 = new AnonymousClass4(this);
        this.vG.ny.pvs(r19);
        com.bytedance.sdk.openadsdk.core.model.mnm r20 = this.vG.gSd.bNS;
        if (r20 == null) goto L41;
        r20.pvs(r19);
    L41:
        return this.vG.ny.pvs(r10, r12, null, this.icD);
    L34:
        if ((r15 instanceof so) == false) goto L36;
        r17 = this.vG.ny;
        r18 = ((so) r15).gA();
        goto L37
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs
    protected void vG() {
        final View r0 = this.vG.gSd.Wyp();
        if (r0 == null) goto L5;
        View.OnClickListener r1 = new AnonymousClass1(this);
        r0.setOnClickListener(r1);
        r0.setTag(r0.getId(), r1);
    L5:
        this.vG.cRf.pvs(new AnonymousClass2(this, r0));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs, com.bytedance.sdk.openadsdk.activity.sUS
    public void vG(Activity r1) {
        super.vG(r1);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.vG;
        if (r2 != null) goto L6;
        return;
    L6:
        if (icD(r2.icD) == true) goto L8;
        return;
    L8:
        if (pvs(this.vG.icD) == false) goto L11;
        return;
    L11:
        if (this.sUS == false) goto L15;
        this.sUS = false;
        dyT();
        return;
    L15:
        if (this.vG.dx.gA() == false) goto L19;
        dyT();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs
    protected void yiw() {
        CvL();
        if (this.so.pvs() == false) goto L6;
        this.vG.dX.Wyp();
        return;
    }
}
