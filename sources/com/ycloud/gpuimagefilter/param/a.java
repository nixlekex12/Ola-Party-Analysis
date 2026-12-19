package com.ycloud.gpuimagefilter.param;

import com.orangefilter.OrangeFilter;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a extends c {
    public OrangeFilter.OF_FrameData a;

    public a() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        a r3 = (a) r2;
        this.a = r3.a;
        this.mParameterID = r3.mParameterID;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PressedEffectFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r1) throws JSONException {
        super.unmarshall(r1);
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void update(c r1) {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r1) {
        super.updateWithConf(r1);
        r1.getKey().intValue();
    }
}
