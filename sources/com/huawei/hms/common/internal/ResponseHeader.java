package com.huawei.hms.common.internal;

import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ResponseHeader implements IMessageEntity, ResponseErrorCode {
    private static final String TAG = "ResponseHeader";

    @Packed
    private String api_name;

    @Packed
    private String app_id;

    @Packed
    private int error_code;

    @Packed
    private String error_reason;
    private Parcelable parcelable;

    @Packed
    private String pkg_name;

    @Packed
    private String resolution;

    @Packed
    private String session_id;

    @Packed
    private String srv_name;

    @Packed
    private int status_code;

    @Packed
    private String transaction_id;

    public ResponseHeader() {
        this.app_id = "";
    }

    public ResponseHeader(int r2, int r3, String r4) {
        this.app_id = "";
        this.status_code = r2;
        this.error_code = r3;
        this.error_reason = r4;
    }

    public boolean fromJson(String r3) {
        JSONObject r0 = new JSONObject(r3);     // Catch: JSONException -> L5
        this.status_code = JsonUtil.getIntValue(r0, "status_code");     // Catch: JSONException -> L5
        this.error_code = JsonUtil.getIntValue(r0, "error_code");     // Catch: JSONException -> L5
        this.error_reason = JsonUtil.getStringValue(r0, "error_reason");     // Catch: JSONException -> L5
        this.srv_name = JsonUtil.getStringValue(r0, "srv_name");     // Catch: JSONException -> L5
        this.api_name = JsonUtil.getStringValue(r0, "api_name");     // Catch: JSONException -> L5
        this.app_id = JsonUtil.getStringValue(r0, HiAnalyticsConstant.BI_KEY_APP_ID);     // Catch: JSONException -> L5
        this.pkg_name = JsonUtil.getStringValue(r0, "pkg_name");     // Catch: JSONException -> L5
        this.session_id = JsonUtil.getStringValue(r0, "session_id");     // Catch: JSONException -> L5
        this.transaction_id = JsonUtil.getStringValue(r0, CommonCode.MapKey.TRANSACTION_ID);     // Catch: JSONException -> L5
        this.resolution = JsonUtil.getStringValue(r0, CommonCode.MapKey.HAS_RESOLUTION);     // Catch: JSONException -> L5
        return true;
    L5:
        e = move-exception;
        HMSLog.e(TAG, "fromJson failed: " + e.getMessage());
        return false;
    }

    public String getActualAppID() {
        if (TextUtils.isEmpty(this.app_id) == false) goto L5;
        return "";
    L5:
        String[] r0 = this.app_id.split("\\|");
        if (r0.length != 0) goto L9;
        return "";
    L9:
        if (r0.length != 1) goto L13;
        return r0[0];
    L13:
        return r0[1];
    }

    public String getApiName() {
        return this.api_name;
    }

    public String getAppID() {
        return this.app_id;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public int getErrorCode() {
        return this.error_code;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public String getErrorReason() {
        return this.error_reason;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public Parcelable getParcelable() {
        return this.parcelable;
    }

    public String getPkgName() {
        return this.pkg_name;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public String getResolution() {
        return this.resolution;
    }

    public String getSessionId() {
        return this.session_id;
    }

    public String getSrvName() {
        return this.srv_name;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public int getStatusCode() {
        return this.status_code;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public String getTransactionId() {
        return this.transaction_id;
    }

    @Override // com.huawei.hms.common.internal.ResponseErrorCode
    public boolean hasResolution() {
        if (this.parcelable == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isSuccess() {
        if (this.status_code != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void setApiName(String r1) {
        this.api_name = r1;
    }

    public void setAppID(String r1) {
        this.app_id = r1;
    }

    public void setErrorCode(int r1) {
        this.error_code = r1;
    }

    public void setErrorReason(String r1) {
        this.error_reason = r1;
    }

    public void setParcelable(Parcelable r1) {
        this.parcelable = r1;
    }

    public void setPkgName(String r1) {
        this.pkg_name = r1;
    }

    public void setResolution(String r1) {
        this.resolution = r1;
    }

    public void setSessionId(String r1) {
        this.session_id = r1;
    }

    public void setSrvName(String r1) {
        this.srv_name = r1;
    }

    public void setStatusCode(int r1) {
        this.status_code = r1;
    }

    public void setTransactionId(String r1) {
        this.transaction_id = r1;
    }

    public String toJson() {
        JSONObject r0 = new JSONObject();
        r0.put("status_code", this.status_code);     // Catch: JSONException -> L24
        r0.put("error_code", this.error_code);     // Catch: JSONException -> L24
        r0.put("error_reason", this.error_reason);     // Catch: JSONException -> L24
        r0.put("srv_name", this.srv_name);     // Catch: JSONException -> L24
        r0.put("api_name", this.api_name);     // Catch: JSONException -> L24
        r0.put(HiAnalyticsConstant.BI_KEY_APP_ID, this.app_id);     // Catch: JSONException -> L24
        r0.put("pkg_name", this.pkg_name);     // Catch: JSONException -> L24
        if (TextUtils.isEmpty(this.session_id) == true) goto L20;
        r0.put("session_id", this.session_id);     // Catch: JSONException -> L24
    L20:
        r0.put(CommonCode.MapKey.TRANSACTION_ID, this.transaction_id);     // Catch: JSONException -> L24
        r0.put(CommonCode.MapKey.HAS_RESOLUTION, this.resolution);     // Catch: JSONException -> L24
    L27:
        return r0.toString();
    L24:
        e = move-exception;
        HMSLog.e(TAG, "toJson failed: " + e.getMessage());
        goto L27
    }

    public String toString() {
        return "status_code:" + this.status_code + ", error_code:" + this.error_code + ", api_name:" + this.api_name + ", app_id:" + this.app_id + ", pkg_name:" + this.pkg_name + ", session_id:*, transaction_id:" + this.transaction_id + ", resolution:" + this.resolution;
    }
}
