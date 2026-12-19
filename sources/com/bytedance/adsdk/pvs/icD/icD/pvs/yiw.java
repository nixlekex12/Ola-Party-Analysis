package com.bytedance.adsdk.pvs.icD.icD.pvs;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class yiw implements com.bytedance.adsdk.pvs.icD.icD.pvs {
    private final Object pvs;

    public yiw(String r2) {
        if (r2.equalsIgnoreCase("true") == false) goto L8;
        Boolean r3 = Boolean.TRUE;
    L5:
        this.pvs = r3;
        return;
    L8:
        if (r2.equalsIgnoreCase("false") == false) goto L11;
        r3 = Boolean.FALSE;
        goto L5
    L11:
        if (r2.equalsIgnoreCase("null") == false) goto L14;
        r3 = null;
        goto L5
    L14:
        throw new IllegalArgumentException();
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public String icD() {
        Object r0 = this.pvs;
        if (r0 != null) goto L5;
        return "NULL";
    L5:
        return r0.toString();
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public com.bytedance.adsdk.pvs.icD.Jd.NB pvs() {
        return com.bytedance.adsdk.pvs.icD.Jd.sUS.qh;
    }

    @Override // com.bytedance.adsdk.pvs.icD.icD.pvs
    public Object pvs(Map<String, JSONObject> r1) {
        return this.pvs;
    }

    public String toString() {
        return "KeywordNode [keywordValue=" + this.pvs + "]";
    }
}
