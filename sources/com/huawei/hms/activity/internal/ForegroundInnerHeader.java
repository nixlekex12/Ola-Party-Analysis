package com.huawei.hms.activity.internal;

import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ForegroundInnerHeader {
    private static final String TAG = "ForegroundInnerHeader";
    private String action;
    private int apkVersion;
    private String responseCallbackKey;

    public ForegroundInnerHeader() {
    }

    public void fromJson(String r3) {
        JSONObject r0 = new JSONObject(r3);     // Catch: JSONException -> L4
        this.apkVersion = JsonUtil.getIntValue(r0, "apkVersion");     // Catch: JSONException -> L4
        this.action = JsonUtil.getStringValue(r0, "action");     // Catch: JSONException -> L4
        this.responseCallbackKey = JsonUtil.getStringValue(r0, "responseCallbackKey");     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        HMSLog.e(TAG, "fromJson failed: " + e.getMessage());
    }

    public String getAction() {
        return this.action;
    }

    public int getApkVersion() {
        return this.apkVersion;
    }

    public String getResponseCallbackKey() {
        return this.responseCallbackKey;
    }

    public void setAction(String r1) {
        this.action = r1;
    }

    public void setApkVersion(int r1) {
        this.apkVersion = r1;
    }

    public void setResponseCallbackKey(String r1) {
        this.responseCallbackKey = r1;
    }

    public String toJson() {
        JSONObject r0 = new JSONObject();
        r0.put("apkVersion", this.apkVersion);     // Catch: JSONException -> L9
        r0.put("action", this.action);     // Catch: JSONException -> L9
        r0.put("responseCallbackKey", this.responseCallbackKey);     // Catch: JSONException -> L9
    L12:
        return r0.toString();
    L9:
        e = move-exception;
        HMSLog.e(TAG, "ForegroundInnerHeader toJson failed: " + e.getMessage());
        goto L12
    }

    public String toString() {
        return "apkVersion:" + this.apkVersion + ", action:" + this.action + ", responseCallbackKey:" + this.responseCallbackKey;
    }
}
