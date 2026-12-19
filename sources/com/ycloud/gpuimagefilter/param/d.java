package com.ycloud.gpuimagefilter.param;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d extends c {
    public float a;

    public d() {
        this.a = -1.0f;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        this.a = ((d) r2).a;
        com.ycloud.toolbox.log.c.b(this, "BeautyFaceFilterParameter assgine, mBeautyFaceParam:" + this.a);
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r4) {
        super.marshall(r4);     // Catch: JSONException -> L4
        r4.put(com.ycloud.gpuimagefilter.utils.p.A, this.a);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] BeautyFaceFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r3) throws JSONException {
        super.unmarshall(r3);
        this.a = (float) r3.getDouble(com.ycloud.gpuimagefilter.utils.p.A);
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r3) {
        super.updateWithConf(r3);
        if (r3.getKey().intValue() != 32) goto L7;
        this.a = ((Float) r3.getValue()).floatValue();
        return;
    }
}
