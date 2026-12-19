package com.ycloud.gpuimagefilter.param;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class g extends c {
    public String a;
    public String b;
    public float c;
    public boolean d;

    public g() {
        this.d = true;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r2) {
        super.assign(r2);
        g r3 = (g) r2;
        this.a = r3.a;
        this.b = r3.b;
        this.c = r3.c;
        this.d = r3.d;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r4) {
        super.marshall(r4);     // Catch: JSONException -> L4
        r4.put("key_color_table_param1", this.a);     // Catch: JSONException -> L4
        r4.put("key_color_table_param2", this.b);     // Catch: JSONException -> L4
        r4.put("key_ratio", this.c);     // Catch: JSONException -> L4
        r4.put("key_isvertical", this.d);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] DoubleColorTableFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r3) throws JSONException {
        super.unmarshall(r3);
        if (r3.isNull("key_color_table_param1") == true) goto L6;
        this.a = r3.getString("key_color_table_param1");
    L6:
        if (r3.isNull("key_color_table_param2") == true) goto L8;
        this.b = r3.getString("key_color_table_param2");
    L8:
        this.c = (float) r3.getDouble("key_ratio");
        this.d = r3.getBoolean("key_isvertical");
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r3) {
        super.updateWithConf(r3);
        int r0 = r3.getKey().intValue();
        if (r0 != 1) goto L5;
        String[] r4 = (String[]) r3.getValue();
        this.a = r4[0];
        this.b = r4[1];
        return;
    L5:
        if (r0 != 32) goto L7;
        this.c = ((Float) r3.getValue()).floatValue();
        return;
    L7:
        if (r0 != 64) goto L15;
        this.d = ((Boolean) r3.getValue()).booleanValue();
        return;
    }
}
