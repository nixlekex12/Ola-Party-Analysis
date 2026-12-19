package com.ycloud.gpuimagefilter.param;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class r extends c {
    public long a;
    public String b;

    public r() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r3) {
        super.assign(r3);
        r r4 = (r) r3;
        this.a = r4.a;
        this.b = r4.b;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r4) {
        super.marshall(r4);     // Catch: Exception -> L4
        r4.put("key_SegmentStartPts", this.a);     // Catch: Exception -> L4
        r4.put("key_SegmentVideoPath", this.b);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PressedMaskVideoFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r3) throws JSONException {
        super.unmarshall(r3);
        this.a = r3.getLong("key_SegmentStartPts");
        this.b = r3.getString("key_SegmentVideoPath");
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r3) {
        super.updateWithConf(r3);
        int r0 = r3.getKey().intValue();
        if (r0 != 32) goto L5;
        this.a = ((Integer) r3.getValue()).intValue();
        return;
    L5:
        if (r0 != 128) goto L11;
        this.b = (String) r3.getValue();
        return;
    }
}
