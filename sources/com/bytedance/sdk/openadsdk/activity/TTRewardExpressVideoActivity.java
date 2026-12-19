package com.bytedance.sdk.openadsdk.activity;

import com.bytedance.sdk.openadsdk.icD.yiw;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TTRewardExpressVideoActivity extends TTRewardVideoActivity {
    public TTRewardExpressVideoActivity() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean cR() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public boolean pvs(long r10, boolean r12) {
        com.bytedance.sdk.openadsdk.component.reward.view.vG r0 = this.icD.dX;
        if (r0 != null) goto L5;
    L7:
        yiw r1 = new yiw();
    L8:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.icD;
        r2.ny.pvs(r2.dX.icD(), r1);
        HashMap r7 = new HashMap();
        com.bytedance.sdk.openadsdk.component.reward.view.vG r3 = this.icD.dX;
        if (r3 == null) goto L19;
        r7.put("dynamic_show_type", Integer.valueOf(r3.Mxy()));
        JSONObject r4 = this.icD.dX.pvs(null);
        if (r4 == null) goto L19;
        Iterator<String> r5 = r4.keys();
    L14:
        if (r5.hasNext() == false) goto L19;
        String r6 = r5.next();
        r7.put(r6, r4.get(r6));     // Catch: JSONException -> L18
    L19:
        this.icD.ny.pvs(new AnonymousClass1(this));
        boolean r11 = this.icD.ny.pvs(r10, r12, r7, this.vG);
        if (r11 == false) goto L23;
        if (r12 == true) goto L23;
        this.qh = (int) (System.currentTimeMillis() / 1000);
    L23:
        return r11;
    L5:
        if (r0.pvs() == null) goto L7;
        r1 = this.icD.dX.pvs().getAdShowTime();
        goto L8
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void vG() {
    }
}
