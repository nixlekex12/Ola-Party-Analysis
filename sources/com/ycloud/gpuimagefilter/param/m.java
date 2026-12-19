package com.ycloud.gpuimagefilter.param;

import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class m extends com.ycloud.gpuimagefilter.param.c {
    public String a;
    public List<c> b;
    private String c;

    class a extends com.google.gson.reflect.a<List<c>> {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }
    }

    class b extends com.google.gson.reflect.a<List<c>> {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }
    }

    public static class c {
        public String a;
        public long b;

        public c() {
        }
    }

    public m() {
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(com.ycloud.gpuimagefilter.param.c r2) {
        super.assign(r2);
        m r3 = (m) r2;
        this.a = r3.a;
        this.c = r3.c;
        this.b = r3.b;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: Exception -> L6
        r3.put("key_mergedvideo_effectpath", this.a);     // Catch: Exception -> L6
        String r0 = this.c;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r3.put("key_decodedvideo_info", r0);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] PressedMergedVideoFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r3) throws JSONException {
        super.unmarshall(r3);
        this.a = r3.getString("key_mergedvideo_effectpath");
        if (r3.isNull("key_decodedvideo_info") == true) goto L6;
        this.c = r3.getString("key_decodedvideo_info");
        this.b = (List) new com.google.gson.e().m(this.c, new b(this).getType());
        return;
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
        this.c = (String) r3.getValue();
        this.b = (List) new com.google.gson.e().m(this.c, new a(this).getType());
        return;
    }
}
