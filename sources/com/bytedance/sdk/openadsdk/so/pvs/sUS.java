package com.bytedance.sdk.openadsdk.so.pvs;

import com.bytedance.sdk.component.pvs.vA;
import com.bytedance.sdk.openadsdk.core.CvL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sUS extends com.bytedance.sdk.component.pvs.NB<JSONObject, JSONObject> {
    private final String icD;
    private final CvL pvs;

    public sUS(CvL r1, String r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public static void pvs(vA r2, CvL r3) {
        r2.pvs("endcardDynamicCreatives", new sUS(r3, "endcardDynamicCreatives"));
        r2.pvs("multiOpenCovert", new sUS(r3, "multiOpenCovert"));
    }

    @Override // com.bytedance.sdk.component.pvs.NB
    public /* bridge */ /* synthetic */ JSONObject pvs(JSONObject r1, com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        return pvs2(r1, r2);
    }

    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    public JSONObject pvs2(JSONObject r2, com.bytedance.sdk.component.pvs.sUS r3) throws Exception {
        if ("endcardDynamicCreatives".equals(this.icD) == false) goto L7;
        return this.pvs.NB(r2);
    L7:
        if ("multiOpenCovert".equals(this.icD) == false) goto L11;
        this.pvs.sUS(r2);
        return null;
    L11:
        return null;
    }
}
