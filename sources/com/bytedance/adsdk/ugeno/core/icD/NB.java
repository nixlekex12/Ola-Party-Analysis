package com.bytedance.adsdk.ugeno.core.icD;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.adsdk.ugeno.core.Ju;
import com.bytedance.adsdk.ugeno.core.qh;
import com.bytedance.adsdk.ugeno.icD.Mxy;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NB implements Mxy.pvs {
    private Context Jd;
    private qh NB;
    private int icD;
    private boolean pvs;
    private com.bytedance.adsdk.ugeno.component.icD sUS;
    private Ju vG;
    private Handler yiw;

    public NB(Context r3, qh r4, com.bytedance.adsdk.ugeno.component.icD r5) {
        this.yiw = new Mxy(Looper.getMainLooper(), this);
        this.Jd = r3;
        this.NB = r4;
        this.sUS = r5;
    }

    public void pvs() {
        qh r0 = this.NB;
        if (r0 != null) goto L5;
        return;
    L5:
        JSONObject r1 = r0.vG();
        this.icD = Integer.parseInt(com.bytedance.adsdk.ugeno.pvs.vG.pvs(r1.optString("interval", "8000"), this.sUS.Wyp()));     // Catch: NumberFormatException -> L8
        this.pvs = r1.optBoolean("repeat");     // Catch: NumberFormatException -> L8
        this.yiw.sendEmptyMessageDelayed(1001, this.icD);     // Catch: NumberFormatException -> L8
        return;
    }

    @Override // com.bytedance.adsdk.ugeno.icD.Mxy.pvs
    public void pvs(Message r4) {
        if (r4.what != 1001) goto L14;
        Ju r5 = this.vG;
        if (r5 == null) goto L9;
        qh r1 = this.NB;
        com.bytedance.adsdk.ugeno.component.icD r2 = this.sUS;
        r5.pvs(r1, r2, r2);
    L9:
        if (this.pvs == false) goto L12;
        this.yiw.sendEmptyMessageDelayed(1001, this.icD);
        return;
    L12:
        this.yiw.removeMessages(1001);
        return;
    }

    public void pvs(Ju r1) {
        this.vG = r1;
    }
}
