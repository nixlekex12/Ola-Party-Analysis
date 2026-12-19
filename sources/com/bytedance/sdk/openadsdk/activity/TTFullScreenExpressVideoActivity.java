package com.bytedance.sdk.openadsdk.activity;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.icD.so;
import com.bytedance.sdk.openadsdk.component.reward.pvs.IP;
import com.bytedance.sdk.openadsdk.icD.yiw;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    public TTFullScreenExpressVideoActivity() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean cR() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public boolean pvs(long r10, boolean r12) {
        com.bytedance.sdk.openadsdk.component.reward.view.vG r0 = this.icD.dX;
        if (r0 != null) goto L5;
    L7:
        yiw r1 = new yiw();
    L8:
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r2 = this.vG;
        if (r2 != null) goto L11;
    L15:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.icD;
        IP r4 = r3.ny;
        FrameLayout r5 = r3.dX.icD();
    L16:
        r4.pvs(r5, r1);
        HashMap r7 = new HashMap();
        com.bytedance.sdk.openadsdk.component.reward.view.vG r6 = this.icD.dX;
        if (r6 == null) goto L27;
        r7.put("dynamic_show_type", Integer.valueOf(r6.Mxy()));
        JSONObject r8 = this.icD.dX.pvs(null);
        if (r8 == null) goto L27;
        Iterator<String> r9 = r8.keys();
    L22:
        if (r9.hasNext() == false) goto L27;
        String r11 = r9.next();
        r7.put(r11, r8.get(r11));     // Catch: JSONException -> L26
    L27:
        this.icD.ny.pvs(new AnonymousClass1(this));
        return this.icD.ny.pvs(r10, r12, r7, this.vG);
    L11:
        if ((r2 instanceof so) == false) goto L15;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r13 = this.icD;
        if (r13.BSi == true) goto L15;
        r4 = r13.ny;
        r5 = ((so) r2).gA();
        goto L16
    L5:
        if (r0.pvs() == null) goto L7;
        r1 = this.icD.dX.pvs().getAdShowTime();
        goto L8
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void vG() {
    }
}
