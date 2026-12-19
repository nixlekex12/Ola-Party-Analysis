package com.huawei.hms.framework.common.hianalytics;

import com.huawei.hms.framework.common.Logger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HianalyticsBaseData {
    public static final String EVENT_ID = "url_request";
    public static final String SDK_NAME = "sdk_name";
    public static final String SDK_TYPE = "sdk_type";
    public static final String SDK_VERSION = "sdk_version";
    private static final String TAG = "HianalyticsBaseData";
    private LinkedHashMap<String, String> data;

    public HianalyticsBaseData() {
        LinkedHashMap<String, String> r0 = new LinkedHashMap();
        this.data = r0;
        r0.put(SDK_TYPE, "UxPP");
        this.data.put(SDK_NAME, "networkkit");
    }

    public LinkedHashMap<String, String> get() {
        return this.data;
    }

    public HianalyticsBaseData put(String r4, long r5) {
        if (r4 != null) goto L4;
        Logger.v(TAG, "key = null : value = " + r5);
    L5:
        return this;
    L4:
        this.data.put(r4, "" + r5);
        goto L5
    }

    public HianalyticsBaseData put(String r3, String r4) {
        if (r3 == null) goto L6;
        if (r4 == null) goto L6;
        this.data.put(r3, r4);
    L7:
        return this;
    L6:
        Logger.v(TAG, "key = " + r3 + " : value = " + r4);
        goto L7
    }

    public HianalyticsBaseData put(LinkedHashMap<String, String> r2) {
        if (r2 != null) goto L4;
    L7:
        Logger.v(TAG, "data is null");
    L8:
        return this;
    L4:
        if (r2.isEmpty() == true) goto L7;
        this.data.putAll(r2);
        goto L8
    }

    public HianalyticsBaseData putIfNotDefault(String r2, long r3, long r5) {
        if (r3 != r5) goto L6;
        return this;
    L6:
        return put(r2, r3);
    }

    public String toString() {
        JSONObject r0 = new JSONObject();
        Iterator<Map.Entry<String, String>> r1 = get().entrySet().iterator();     // Catch: JSONException -> L8
    L5:
        if (r1.hasNext() == false) goto L11;
        Map.Entry<String, String> r2 = r1.next();     // Catch: JSONException -> L8
        r0.put(r2.getKey(), r2.getValue());     // Catch: JSONException -> L8
    L11:
        return r0.toString();
    L8:
        e = move-exception;
        Logger.w(TAG, "catch JSONException", e);
        goto L11
    }
}
