package com.bytedance.adsdk.pvs.icD.icD.pvs;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OT implements com.bytedance.adsdk.pvs.icD.icD.pvs {
    private final String pvs;

    public OT(String r1) {
        this.pvs = r1;
    }

    private Object pvs(String[] r6, int r7, JSONObject r8) {
        if (r6 != null) goto L5;
    L35:
        return null;
    L5:
        if (r6.length <= 0) goto L35;
        if (r7 >= r6.length) goto L35;
        if (r8 == null) goto L35;
        String r1 = r6[r7];
        int r2 = r1.indexOf("[");
        int r3 = r1.indexOf("]");
        if (r2 < 0) goto L22;
        if (r3 < 0) goto L22;
        if (r2 > r3) goto L22;
        String r4 = r1.substring(0, r2);
        int r5 = Integer.parseInt(r1.substring(r2 + 1, r3));     // Catch: NumberFormatException -> L21
        Object r9 = r8.opt(r4);
        if ((r9 instanceof JSONArray) == false) goto L20;
        Object r10 = ((JSONArray) r9).opt(r5);
    L24:
        if (r7 != (r6.length - 1)) goto L27;
        return r10;
    L27:
        if ((r10 instanceof String) == false) goto L32;
        return pvs(r6, r7 + 1, new JSONObject((String) r10));
    L30:
        return r10;
    L32:
        if ((r10 instanceof JSONObject) == false) goto L35;
        return pvs(r6, r7 + 1, (JSONObject) r10);
    L20:
        r10 = null;
    L21:
        return null;
    L22:
        r10 = r8.opt(r1);
        goto L24
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public String icD() {
        return this.pvs;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public com.bytedance.adsdk.pvs.icD.Jd.NB pvs() {
        return com.bytedance.adsdk.pvs.icD.Jd.sUS.vG;
    }

    public Object pvs(String r2, JSONObject r3) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return null;
    L7:
        return pvs(r2.split("\\."), 0, r3);
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r4) {
        if (r4 != null) goto L5;
    L11:
        return null;
    L5:
        if (r4.size() <= 0) goto L11;
        Object r5 = pvs(this.pvs, r4.get("default_key"));
        if (r5 != JSONObject.NULL) goto L10;
        return null;
    L10:
        return r5;
    }

    public String toString() {
        return "VariableNode [literals=" + this.pvs + "]";
    }
}
