package com.ycloud.gpuimagefilter.param;

import com.orangefilter.OrangeFilter;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class h extends c {
    public String a;
    public OrangeFilter.OF_FrameData b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;

    public h() {
        this.d = -1;
        this.g = true;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        h r3 = (h) r2;
        this.a = r3.a;
        this.b = r3.b;
        this.c = r3.c;
        this.d = r3.d;
        this.e = r3.e;
        this.f = r3.f;
        this.g = r3.g;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: JSONException -> L4
        r3.put("key_effectParam", this.a);     // Catch: JSONException -> L4
        r3.put("key_supportSeeking", this.c);     // Catch: JSONException -> L4
        r3.put("key_is_playing", this.g);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] EffectFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r4) throws JSONException {
        super.unmarshall(r4);
        if (r4.has("key_effectParam") == false) goto L5;
        String r0 = r4.getString("key_effectParam");
    L6:
        this.a = r0;
        if (r4.has("key_supportSeeking") == false) goto L9;
        this.c = r4.getInt("key_supportSeeking");
    L11:
        if (r4.has("key_seekTimeOffset") == false) goto L13;
        this.e = r4.getInt("key_seekTimeOffset");
    L15:
        if (r4.has("key_is_playing") == false) goto L17;
        boolean r5 = r4.getBoolean("key_is_playing");
    L18:
        this.g = r5;
        return;
    L17:
        r5 = true;
        goto L18
    L13:
        this.e = 0;
        goto L15
    L9:
        this.c = 0;
        goto L11
    L5:
        r0 = "";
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
        if (r0 != 32) goto L7;
        this.c = ((Integer) r3.getValue()).intValue();
        return;
    L7:
        if (r0 != 64) goto L9;
        this.e = ((Integer) r3.getValue()).intValue();
        return;
    L9:
        if (r0 != 128) goto L11;
        this.d = ((Integer) r3.getValue()).intValue();
        return;
    L11:
        if (r0 != 512) goto L13;
        this.f = ((Boolean) r3.getValue()).booleanValue();
        return;
    L13:
        if (r0 != 1024) goto L27;
        this.g = ((Boolean) r3.getValue()).booleanValue();
        return;
    }
}
