package com.ycloud.gpuimagefilter.param;

import android.graphics.Point;
import android.graphics.RectF;
import android.os.Handler;
import com.ycloud.svplayer.TimeRange;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class s extends c {
    public ArrayList<String> a;
    public ArrayList<RectF> b;
    public String c;
    public String d;
    protected Handler e;
    protected String f;
    public LinkedHashMap<String, TimeRange> g;
    public Point h;

    public s() {
        this.a = new ArrayList();
        this.b = null;
        this.c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }

    public String a() {
        return this.f;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void assign(c r3) {
        super.assign(r3);
        s r4 = (s) r3;
        this.d = r4.d;
        this.c = r4.c;
        this.a = r4.a;
        this.b = r4.b;
        r4.b = null;
        this.h = r4.h;
        e(r4.b());
        r4.e(null);
        d(r4.a());
        this.g = r4.g;
    }

    public Handler b() {
        monitor-enter(this);
        Handler r0 = this.e;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    protected void c(String r2) {
        this.a = com.ycloud.gpuimagefilter.utils.b.i(r2);
        this.b = com.ycloud.gpuimagefilter.utils.b.g(r2);
        this.h = com.ycloud.gpuimagefilter.utils.b.h(r2);
    }

    public void d(String r1) {
        this.f = r1;
    }

    public void e(Handler r1) {
        monitor-enter(this);
        this.e = r1;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void marshall(JSONObject r3) {
        super.marshall(r3);     // Catch: Exception -> L6
        r3.put("key_CompositorSourceJson", this.d);     // Catch: Exception -> L6
        String r0 = this.c;     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        r3.put("key_TimeRangesJson", r0);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[exception] SourceCompositorFilterParameter.marshall: " + e.toString());
        e.printStackTrace();
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void unmarshall(JSONObject r2) throws JSONException {
        super.unmarshall(r2);
        String r0 = r2.optString("key_CompositorSourceJson");
        this.d = r0;
        if (r0 == null) goto L5;
        c(r0);
    L5:
        this.c = r2.optString("key_TimeRangesJson");
    }

    @Override // com.ycloud.gpuimagefilter.param.c
    public void updateWithConf(Map.Entry<Integer, Object> r3) {
        int r0 = r3.getKey().intValue();
        if (r0 != 32) goto L5;
        String r4 = (String) r3.getValue();
        this.d = r4;
        c(r4);
        return;
    L5:
        if (r0 != 64) goto L7;
        e((Handler) r3.getValue());
        return;
    L7:
        if (r0 == 128) goto L10;
        super.updateWithConf(r3);
        return;
    L10:
        d((String) r3.getValue());
    }
}
