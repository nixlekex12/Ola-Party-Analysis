package com.bytedance.adsdk.pvs.icD.icD.pvs;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cR extends vA {
    private static final ThreadLocal<StringBuilder> Jd = null;

    static {
        Jd = new AnonymousClass1();
    }

    public cR() {
        super(com.bytedance.adsdk.pvs.icD.Jd.vG.qh);
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r4) {
        Object r0 = this.pvs.pvs(r4);
        if (r0 != null) goto L5;
        return null;
    L5:
        Object r5 = this.icD.pvs(r4);
        if (r5 != null) goto L9;
        return null;
    L9:
        if ((r0 instanceof String) == false) goto L11;
    L15:
        StringBuilder r1 = Jd.get();
        r1.append(r0);
        r1.append(r5);
        String r6 = r1.toString();
        r1.setLength(0);
        return r6;
    L11:
        if ((r5 instanceof String) == true) goto L15;
        return com.bytedance.adsdk.pvs.icD.NB.pvs.so.pvs((Number) r0, (Number) r5);
    }
}
