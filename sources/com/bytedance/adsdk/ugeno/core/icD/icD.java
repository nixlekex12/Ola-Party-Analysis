package com.bytedance.adsdk.ugeno.core.icD;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.core.Ju;
import com.bytedance.adsdk.ugeno.core.qh;
import com.bytedance.adsdk.ugeno.core.so;
import com.bytedance.adsdk.ugeno.icD.Mxy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class icD implements Mxy.pvs {
    private qh Jd;
    private com.bytedance.adsdk.ugeno.component.icD NB;
    private Ju icD;
    private int pvs;
    private Handler sUS;
    private Context vG;

    public icD(Context r3, qh r4, com.bytedance.adsdk.ugeno.component.icD r5) {
        this.sUS = new Mxy(Looper.getMainLooper(), this);
        this.vG = r3;
        this.Jd = r4;
        this.NB = r5;
    }

    public void pvs() {
        qh r0 = this.Jd;
        if (r0 != null) goto L9;
        return;
    L9:
        int r1 = Integer.parseInt(com.bytedance.adsdk.ugeno.pvs.vG.pvs(r0.vG().optString("delay"), this.NB.Wyp()));     // Catch: NumberFormatException -> L8
        this.pvs = r1;     // Catch: NumberFormatException -> L8
        this.sUS.sendEmptyMessageDelayed(1001, r1);     // Catch: NumberFormatException -> L8
        return;
    }

    @Override // com.bytedance.adsdk.ugeno.icD.Mxy.pvs
    public void pvs(Message r4) {
        if (r4.what != 1001) goto L13;
        JSONObject r5 = this.Jd.vG();
        if (TextUtils.equals(r5.optString("type"), "onAnimation") == false) goto L8;
        String r1 = r5.optString("nodeId");
        com.bytedance.adsdk.ugeno.component.icD r2 = this.NB;
        com.bytedance.adsdk.ugeno.component.icD r3 = r2.icD(r2).icD(r1);
        com.bytedance.adsdk.ugeno.core.pvs r6 = com.bytedance.adsdk.ugeno.core.pvs.pvs(r5.optJSONObject("animatorSet"), r3);
        new so(r3.Mxy(), r6).pvs();
    L11:
        this.sUS.removeMessages(1001);
        return;
    L8:
        Ju r7 = this.icD;
        if (r7 == null) goto L11;
        qh r8 = this.Jd;
        com.bytedance.adsdk.ugeno.component.icD r9 = this.NB;
        r7.pvs(r8, r9, r9);
        goto L11
    }

    public void pvs(Ju r1) {
        this.icD = r1;
    }
}
