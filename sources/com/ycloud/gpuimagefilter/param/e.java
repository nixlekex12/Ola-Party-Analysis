package com.ycloud.gpuimagefilter.param;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class e extends c {
    public String a;
    public float b;

    public e() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        e r3 = (e) r2;
        this.a = r3.a;
        this.b = r3.b;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r1) {
        super.marshall(r1);
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r1) throws JSONException {
        super.unmarshall(r1);
    }
}
