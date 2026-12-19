package com.huawei.hms.common.internal;

import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ResponseWrap {
    private static final String TAG = "ResponseWrap";
    private String body;
    private ResponseHeader responseHeader;

    public ResponseWrap(ResponseHeader r1) {
        this.responseHeader = r1;
    }

    public boolean fromJson(String r3) {
        JSONObject r0 = new JSONObject(r3);     // Catch: JSONException -> L5
        this.responseHeader.setStatusCode(JsonUtil.getIntValue(r0, "status_code"));     // Catch: JSONException -> L5
        this.responseHeader.setErrorCode(JsonUtil.getIntValue(r0, "error_code"));     // Catch: JSONException -> L5
        this.responseHeader.setErrorReason(JsonUtil.getStringValue(r0, "error_reason"));     // Catch: JSONException -> L5
        this.responseHeader.setSrvName(JsonUtil.getStringValue(r0, "srv_name"));     // Catch: JSONException -> L5
        this.responseHeader.setApiName(JsonUtil.getStringValue(r0, "api_name"));     // Catch: JSONException -> L5
        this.responseHeader.setAppID(JsonUtil.getStringValue(r0, HiAnalyticsConstant.BI_KEY_APP_ID));     // Catch: JSONException -> L5
        this.responseHeader.setPkgName(JsonUtil.getStringValue(r0, "pkg_name"));     // Catch: JSONException -> L5
        this.responseHeader.setSessionId(JsonUtil.getStringValue(r0, "session_id"));     // Catch: JSONException -> L5
        this.responseHeader.setTransactionId(JsonUtil.getStringValue(r0, CommonCode.MapKey.TRANSACTION_ID));     // Catch: JSONException -> L5
        this.responseHeader.setResolution(JsonUtil.getStringValue(r0, CommonCode.MapKey.HAS_RESOLUTION));     // Catch: JSONException -> L5
        this.body = JsonUtil.getStringValue(r0, "body");     // Catch: JSONException -> L5
        return true;
    L5:
        e = move-exception;
        HMSLog.e(TAG, "fromJson failed: " + e.getMessage());
        return false;
    }

    public String getBody() {
        if (TextUtils.isEmpty(this.body) == false) goto L6;
        this.body = new JSONObject().toString();
    L6:
        return this.body;
    }

    public ResponseHeader getResponseHeader() {
        return this.responseHeader;
    }

    public void setBody(String r1) {
        this.body = r1;
    }

    public void setResponseHeader(ResponseHeader r1) {
        this.responseHeader = r1;
    }

    public String toJson() {
        JSONObject r0 = new JSONObject();
        r0.put("status_code", this.responseHeader.getStatusCode());     // Catch: JSONException -> L27
        r0.put("error_code", this.responseHeader.getErrorCode());     // Catch: JSONException -> L27
        r0.put("error_reason", this.responseHeader.getErrorReason());     // Catch: JSONException -> L27
        r0.put("srv_name", this.responseHeader.getSrvName());     // Catch: JSONException -> L27
        r0.put("api_name", this.responseHeader.getApiName());     // Catch: JSONException -> L27
        r0.put(HiAnalyticsConstant.BI_KEY_APP_ID, this.responseHeader.getAppID());     // Catch: JSONException -> L27
        r0.put("pkg_name", this.responseHeader.getPkgName());     // Catch: JSONException -> L27
        r0.put(CommonCode.MapKey.TRANSACTION_ID, this.responseHeader.getTransactionId());     // Catch: JSONException -> L27
        r0.put(CommonCode.MapKey.HAS_RESOLUTION, this.responseHeader.getResolution());     // Catch: JSONException -> L27
        String r1 = this.responseHeader.getSessionId();     // Catch: JSONException -> L27
        if (TextUtils.isEmpty(r1) == true) goto L23;
        r0.put("session_id", r1);     // Catch: JSONException -> L27
    L23:
        if (TextUtils.isEmpty(this.body) == true) goto L30;
        r0.put("body", this.body);     // Catch: JSONException -> L27
    L30:
        return r0.toString();
    L27:
        e = move-exception;
        HMSLog.e(TAG, "toJson failed: " + e.getMessage());
        goto L30
    }

    public String toString() {
        return "ResponseWrap{body='" + this.body + "', responseHeader=" + this.responseHeader + '}';
    }
}
