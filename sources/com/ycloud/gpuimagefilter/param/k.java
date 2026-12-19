package com.ycloud.gpuimagefilter.param;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class k extends c {
    public float a;
    public String b;

    public k() {
        this.a = -1.0f;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        k r3 = (k) r2;
        this.a = r3.a;
        this.b = r3.b;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r4) {
        super.marshall(r4);
        r4.put("key_lookup_intensity", this.a);     // Catch: JSONException -> L5
        r4.put("key_lookup_path", this.b);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] LookupTableFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r3) throws JSONException {
        super.unmarshall(r3);
        this.a = (float) r3.getDouble("key_lookup_intensity");
        this.b = r3.getString("key_lookup_path");
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r3) {
        super.updateWithConf(r3);
        if (r3.getKey().intValue() != 32) goto L7;
        this.a = ((Float) r3.getValue()).floatValue();
        return;
    }
}
