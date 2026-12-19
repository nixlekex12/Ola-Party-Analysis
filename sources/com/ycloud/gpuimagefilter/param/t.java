package com.ycloud.gpuimagefilter.param;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class t extends d {
    public String b;
    public float c;

    public t() {
    }

    @Override // com.ycloud.gpuimagefilter.param.d, com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        t r3 = (t) r2;
        this.b = r3.b;
        this.c = r3.c;
    }

    @Override // com.ycloud.gpuimagefilter.param.d, com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r4) {
        super.marshall(r4);
        r4.put("key_stretch_level", this.c);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] StretchFilterParameter.marshall: " + e.toString());
    }

    @Override // com.ycloud.gpuimagefilter.param.d, com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r3) throws JSONException {
        super.unmarshall(r3);
        this.c = (float) r3.getDouble("key_stretch_level");
    }
}
