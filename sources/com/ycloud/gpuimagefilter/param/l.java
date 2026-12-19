package com.ycloud.gpuimagefilter.param;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class l extends c {
    public String a;
    public int b;
    public com.ycloud.gpuimagefilter.filter.p.b c;

    public l() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        l r3 = (l) r2;
        this.a = r3.a;
        this.b = r3.b;
        this.c = r3.c;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: Exception -> L4
        r3.put("key_maskvideo_effectpath", this.a);     // Catch: Exception -> L4
        r3.put("key_seekTimeOffset", this.b);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PressedMaskVideoFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r3) throws JSONException {
        super.unmarshall(r3);
        this.a = r3.getString("key_maskvideo_effectpath");
        if (r3.has("key_seekTimeOffset") == false) goto L5;
        int r4 = r3.getInt("key_seekTimeOffset");
    L6:
        this.b = r4;
        return;
    L5:
        r4 = 0;
        goto L6
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r3) {
        super.updateWithConf(r3);
        int r0 = r3.getKey().intValue();
        if (r0 != 1) goto L5;
        this.a = (String) r3.getValue();
        return;
    L5:
        if (r0 != 64) goto L11;
        this.b = ((Integer) r3.getValue()).intValue();
        return;
    }
}
