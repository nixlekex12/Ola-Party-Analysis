package com.bytedance.sdk.component.pvs;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class bNS {
    private final Map<String, Object> pvs;

    private bNS() {
        this.pvs = new ConcurrentHashMap();
    }

    public static bNS pvs() {
        return new bNS();
    }

    public String icD() {
        JSONObject r0 = new JSONObject();
        Iterator<Map.Entry<String, Object>> r1 = this.pvs.entrySet().iterator();     // Catch: JSONException -> L9
    L5:
        if (r1.hasNext() == false) goto L7;
        Map.Entry<String, Object> r2 = r1.next();     // Catch: JSONException -> L9
        r0.put(r2.getKey(), r2.getValue());     // Catch: JSONException -> L9
        goto L5
    L7:
        return r0.toString();
    L9:
        return "";
    }

    public bNS pvs(String r2, Object r3) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        if (r3 == null) goto L7;
        this.pvs.put(r2, r3);
    L7:
        return this;
    }
}
