package com.ycloud.gpuimagefilter.param;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a0 extends c {
    public int a;
    public int b;

    public a0() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        a0 r3 = (a0) r2;
        this.a = r3.a;
        this.b = r3.b;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: Exception -> L4
        r3.put("key_VideoWidth", this.a);     // Catch: Exception -> L4
        r3.put("key_VideoHeight", this.b);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PressedMaskVideoFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r2) throws JSONException {
        super.unmarshall(r2);
        this.a = r2.getInt("key_VideoWidth");
        this.b = r2.getInt("key_VideoHeight");
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r1) {
        super.updateWithConf(r1);
        r1.getKey().intValue();
    }
}
