package com.bytedance.sdk.openadsdk.so.pvs;

import com.bytedance.sdk.component.pvs.vA;
import com.bytedance.sdk.openadsdk.core.CvL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Mxy extends com.bytedance.sdk.component.pvs.NB<JSONObject, JSONObject> {
    private final CvL pvs;

    public Mxy(CvL r1) {
        this.pvs = r1;
    }

    public static void pvs(vA r1, CvL r2) {
        r1.pvs("commonConvert", new Mxy(r2));
    }

    @Override // com.bytedance.sdk.component.pvs.NB
    public /* bridge */ /* synthetic */ JSONObject pvs(JSONObject r1, com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        return pvs2(r1, r2);
    }

    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    public JSONObject pvs2(JSONObject r1, com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        this.pvs.Jd(r1);
        return null;
    }
}
