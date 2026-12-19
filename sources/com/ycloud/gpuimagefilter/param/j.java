package com.ycloud.gpuimagefilter.param;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class j extends s {
    public List<z> i;
    public String j;
    public String k;

    public j() {
        this.i = new ArrayList();
        this.j = new String();
        this.k = new String();
    }

    @Override // com.ycloud.gpuimagefilter.param.s, com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        j r3 = (j) r2;
        this.j = r3.j;
        this.i = r3.i;
        this.k = r3.k;
    }

    @Override // com.ycloud.gpuimagefilter.param.s
    protected void c(String r1) {
        super.c(r1);
        this.i = z.b(r1);
    }

    @Override // com.ycloud.gpuimagefilter.param.s, com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);
        r3.put("key_TransitionFuncsJson", this.j);     // Catch: JSONException -> L5
        r3.put("key_OFEffectFuncsJson", this.k);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.s, com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r2) throws JSONException {
        super.unmarshall(r2);
        this.j = r2.optString("key_TransitionFuncsJson");
        this.k = r2.optString("key_OFEffectFuncsJson");
    }

    @Override // com.ycloud.gpuimagefilter.param.s, com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r3) {
        if ((r3.getKey().intValue() & 512) != 512) goto L7;
        this.j = (String) r3.getValue();
        return;
    L7:
        if ((r3.getKey().intValue() & 256) != 256) goto L10;
        this.k = (String) r3.getValue();
        return;
    L10:
        super.updateWithConf(r3);
    }
}
