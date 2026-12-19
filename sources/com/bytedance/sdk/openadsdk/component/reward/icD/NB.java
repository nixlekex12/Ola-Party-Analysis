package com.bytedance.sdk.openadsdk.component.reward.icD;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.icD.IP;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.zM;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NB extends icD implements com.bytedance.sdk.openadsdk.Mxy.sUS {
    private final zM bNS;
    private boolean mnm;

    public NB(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1) {
        super(r1);
        this.bNS = (zM) r1.icD;
    }

    public static void pvs(cR r3, boolean r4, String r5) {
        HashMap r0 = new HashMap();
        r0.put("is_backup", Boolean.valueOf(r4));
        com.bytedance.sdk.openadsdk.icD.vG.pvs("choose_ad_start_show", r3, r5, r0);
        JSONObject r6 = new JSONObject();
        r6.put("req_id", r3.Yjw());     // Catch: JSONException -> L6
        r6.put("is_backup", r4);     // Catch: JSONException -> L6
    L4:
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().pvs("choose_ad_start_show", r6);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void CvL() {
        if (this.pvs.od.isFinishing() == false) goto L6;
        return;
    L6:
        if (this.pvs.dX.so() == false) goto L8;
    L15:
        super.CvL();
        if (this.pvs.dX.so() == false) goto L22;
        Gp();
        this.pvs.sP.icD();
        return;
    L22:
        return;
    L8:
        if (this.mnm == true) goto L15;
        FullRewardExpressView r0 = this.pvs.dX.pvs();
        if (r0 == null) goto L19;
        CvL r1 = r0.getJsObject();
        if (r1 == null) goto L20;
        r1.pvs(this);
        return;
    L20:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public boolean NB() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    protected boolean ae() {
        return false;
    }

    public void icD(boolean r4) {
        if (this.mnm == true) goto L6;
        HashMap r0 = new HashMap();
        r0.put("has_focus", Boolean.valueOf(r4));
        com.bytedance.sdk.openadsdk.icD.vG.pvs("choose_ad_focus_changed", this.bNS, this.pvs.NB, r0);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.pvs
    public boolean icD() {
        return this.mnm;
    }

    @Override // com.bytedance.sdk.openadsdk.Mxy.sUS
    public void pvs(int r4, long r5) {
        this.mnm = true;
        int r1 = r4 - 1;
        this.bNS.sq(r1);
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.bNS, this.pvs.NB, r4, r5);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs(this.bNS.wgm(), r1);
        ae.pvs(new AnonymousClass1(this));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void pvs(FrameLayout r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.Mxy.sUS
    public void pvs(IP r2) {
        this.pvs.dX.pvs().icD(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void pvs(RewardFullBaseLayout r3) {
        if (vG.pvs(this.bNS) == false) goto L6;
        vG.pvs(this.bNS, r3, this.pvs);
        return;
    L6:
        super.pvs(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public boolean sUS() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void yiw() {
    }
}
