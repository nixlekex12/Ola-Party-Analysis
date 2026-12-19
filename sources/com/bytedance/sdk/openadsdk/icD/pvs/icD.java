package com.bytedance.sdk.openadsdk.icD.pvs;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    public int Jd;
    public AtomicInteger NB;
    public AtomicInteger icD;
    public AtomicInteger pvs;
    public Map<Integer, Integer> sUS;
    public AtomicLong vG;
    public AtomicBoolean yiw;

    public icD(int r5) {
        this.pvs = new AtomicInteger(0);
        this.icD = new AtomicInteger(0);
        this.vG = new AtomicLong(0);
        this.NB = new AtomicInteger(0);
        this.sUS = new HashMap();
        this.yiw = new AtomicBoolean(false);
        this.Jd = r5;
    }

    JSONObject icD() {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L4
        r0.put("success", this.pvs.get());     // Catch: Exception -> L4
        r0.put("fail", this.icD.get());     // Catch: Exception -> L4
        r0.put("type", this.Jd);     // Catch: Exception -> L4
        r0.put(CrashHianalyticsData.TIME, this.NB.get());     // Catch: Exception -> L4
        return r0;
    L4:
        return null;
    }

    JSONObject pvs() {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L10
        r0.put("success", this.pvs.get());     // Catch: Exception -> L10
        r0.put("fail", this.icD.get());     // Catch: Exception -> L10
        r0.put("type", this.Jd);     // Catch: Exception -> L10
        r0.put("duration", this.vG.get() / ((long) this.pvs.get()));     // Catch: Exception -> L10
        JSONObject r1 = new JSONObject();     // Catch: Exception -> L10
        if (this.sUS.size() <= 0) goto L8;
        Iterator<Map.Entry<Integer, Integer>> r2 = this.sUS.entrySet().iterator();     // Catch: Exception -> L10
    L6:
        if (r2.hasNext() == false) goto L8;
        Map.Entry<Integer, Integer> r3 = r2.next();     // Catch: Exception -> L10
        r1.put(String.valueOf(r3.getKey()), r3.getValue());     // Catch: Exception -> L10
    L8:
        r0.put("fail_error_code", r1);     // Catch: Exception -> L10
        return r0;
    L10:
        return null;
    }
}
