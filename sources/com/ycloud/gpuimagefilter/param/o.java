package com.ycloud.gpuimagefilter.param;

import com.orangefilter.OrangeFilter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class o extends c {
    public String a;
    public String b;
    public int c;
    public com.ycloud.gpuimagefilter.filter.z.b d;
    public OrangeFilter.OF_FrameData e;

    public o() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        o r3 = (o) r2;
        this.a = r3.a;
        this.e = r3.e;
        this.c = r3.c;
        this.d = r3.d;
        this.b = r3.b;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: JSONException -> L4
        r3.put("key_gamepath_param", this.a);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] OFBasketBallGameParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r2) throws JSONException {
        super.unmarshall(r2);
        this.a = r2.getString("key_gamepath_param");
    }
}
