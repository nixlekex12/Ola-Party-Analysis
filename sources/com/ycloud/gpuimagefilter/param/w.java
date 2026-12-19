package com.ycloud.gpuimagefilter.param;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class w extends c {
    private static final Integer[] b = null;
    public Map<Integer, Float> a;

    static {
        b = new Integer[]{18, 1, 6, 12, 9, 26, 23, 32, 37};
    }

    public w() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r1) {
        super.assign(r1);
        this.a = ((w) r1).a;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r4) {
        super.marshall(r4);
        Map<Integer, Float> r0 = this.a;     // Catch: JSONException -> L14
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.isEmpty() == true) goto L21;
        Iterator<Map.Entry<Integer, Float>> r1 = this.a.entrySet().iterator();     // Catch: JSONException -> L14
    L10:
        if (r1.hasNext() == false) goto L22;
        Map.Entry<Integer, Float> r2 = r1.next();     // Catch: JSONException -> L14
        r4.put(String.valueOf(r2.getKey()), r2.getValue());     // Catch: JSONException -> L14
        goto L10
    L22:
        return;
    L21:
        return;
    L14:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] ThinFaceFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r6) throws JSONException {
        super.unmarshall(r6);
        if (this.a != null) goto L5;
        this.a = new HashMap();
    L5:
        this.a.clear();
        int r0 = 0;
    L6:
        Integer[] r1 = b;
        if (r0 >= r1.length) goto L9;
        float r2 = (float) r6.optDouble(String.valueOf(r1[r0]), 0.0d);
        this.a.put(r1[r0], Float.valueOf(r2));
        r0 = r0 + 1;
        goto L6
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r3) {
        super.updateWithConf(r3);
        if (r3.getKey().intValue() != 32) goto L7;
        this.a = (Map) r3.getValue();
        return;
    }
}
