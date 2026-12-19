package com.ycloud.gpuimagefilter.param;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class f extends c {
    public String a;

    public f() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r1) {
        super.assign(r1);
        this.a = ((f) r1).a;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: JSONException -> L4
        r3.put(com.ycloud.gpuimagefilter.utils.p.B, this.a);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] ColorTableFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r2) throws JSONException {
        super.unmarshall(r2);
        this.a = r2.getString(com.ycloud.gpuimagefilter.utils.p.B);
    }
}
