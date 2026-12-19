package com.bytedance.sdk.openadsdk.component.reward.icD;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.model.zM;

/* JADX INFO: loaded from: classes2.dex */
public class sUS {
    @NonNull
    public static icD pvs(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2) {
        cR r0 = r2.icD;
        if ((r0 instanceof zM) == false) goto L9;
        if (((zM) r0).aSt() == false) goto L9;
        return new NB(r2);
    L9:
        if (rCZ.qh(r0) == false) goto L13;
        return new Mxy(r2);
    L13:
        if (yiw.vG(r0) == false) goto L17;
        return new yiw(r2);
    L17:
        if (so.pvs(r0) == false) goto L21;
        return new so(r2);
    L21:
        if (Mxy.pvs(r0) == false) goto L25;
        return new Mxy(r2);
    L25:
        if (vG.pvs(r0) == false) goto L29;
        return new vG(r2);
    L29:
        return new Jd(r2);
    }
}
