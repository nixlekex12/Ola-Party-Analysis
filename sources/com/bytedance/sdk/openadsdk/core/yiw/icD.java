package com.bytedance.sdk.openadsdk.core.yiw;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends vG {
    private long Wyp;
    private long qh;

    public icD(int r11, int r12, long r13, long r15, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.EnumC0253pvs r17, com.bytedance.sdk.openadsdk.core.yiw.vG.pvs.icD r18, String r19, List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r20, List<com.bytedance.sdk.openadsdk.core.yiw.icD.vG> r21, String r22) {
        super(r11, r12, r17, r18, r19, r20, r21, r22);
        this.Wyp = r13;
        this.qh = r15;
        this.Mxy = "icon_click";
    }

    public static icD pvs(JSONObject r18) {
        vG r1 = vG.icD(r18);
        if (r1 != null) goto L6;
        return null;
    L6:
        long r8 = r18.optLong("offset", -1);
        long r10 = r18.optLong("duration", -1);
        return new icD(r1.pvs, r1.icD, r8, r10, r1.vG, r1.Jd, r1.NB, r1.sUS, r1.yiw, r1.so);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yiw.vG
    public JSONObject pvs() throws JSONException {
        JSONObject r0 = super.pvs();
        if (r0 == null) goto L5;
        r0.put("offset", this.Wyp);
        r0.put("duration", this.qh);
    L5:
        return r0;
    }
}
