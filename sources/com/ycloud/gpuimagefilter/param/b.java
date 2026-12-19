package com.ycloud.gpuimagefilter.param;

import com.ycloud.gpuimagefilter.filter.h0;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b extends c {
    public String a;
    public h0 b;

    public b() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        b r3 = (b) r2;
        this.a = r3.a;
        this.mOPType = r3.mOPType;
        this.b = r3.b;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: Exception -> L4
        r3.put("key_ARGiftEffectPath", this.a);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PressedEffectFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r2) throws JSONException {
        super.unmarshall(r2);
        this.a = (String) r2.get("key_ARGiftEffectPath");
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void update(c r1) {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r3) {
        super.updateWithConf(r3);
        int r0 = r3.getKey().intValue();
        if (r0 != 1) goto L5;
        this.a = (String) r3.getValue();
        return;
    L5:
        if (r0 == 32) goto L8;
        return;
    L8:
        if ((r3.getValue() instanceof h0) == false) goto L12;
        this.b = (h0) r3.getValue();
        return;
    }
}
