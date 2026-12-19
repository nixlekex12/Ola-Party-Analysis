package com.ycloud.gpuimagefilter.param;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class i extends c {
    public float a;

    public i() {
        this.a = 0.5f;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        this.a = ((i) r2).a;
        com.ycloud.toolbox.log.c.j(this, "FadeBlendFilterParameter assgine, mTweenFactor:" + this.a);
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r4) {
        super.marshall(r4);     // Catch: JSONException -> L4
        r4.put("mTweenFactor", this.a);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] FadeBlendFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r3) throws JSONException {
        super.unmarshall(r3);
        this.a = (float) r3.getDouble("mBeautyFaceParam");
    }
}
