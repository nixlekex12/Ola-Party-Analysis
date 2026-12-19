package com.huawei.hms.common.internal;

import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class RequestHeader implements IMessageEntity {
    private static final String TAG = "RequestHeader";

    @Packed
    private int apiLevel;

    @Packed
    private String api_name;

    @Packed
    private String app_id;

    @Packed
    private int kitSdkVersion;
    private Parcelable parcelable;

    @Packed
    private String pkg_name;

    @Packed
    private int sdk_version;

    @Packed
    private String session_id;

    @Packed
    private String srv_name;

    @Packed
    private String transaction_id;

    @Packed
    private String version;

    public RequestHeader() {
        this.app_id = "";
        this.version = "4.0";
        this.sdk_version = 60500300;
    }

    public boolean fromJson(String r3) {
        JSONObject r0 = new JSONObject(r3);     // Catch: JSONException -> L5
        this.version = JsonUtil.getStringValue(r0, "version");     // Catch: JSONException -> L5
        this.srv_name = JsonUtil.getStringValue(r0, "srv_name");     // Catch: JSONException -> L5
        this.api_name = JsonUtil.getStringValue(r0, "api_name");     // Catch: JSONException -> L5
        this.app_id = JsonUtil.getStringValue(r0, HiAnalyticsConstant.BI_KEY_APP_ID);     // Catch: JSONException -> L5
        this.pkg_name = JsonUtil.getStringValue(r0, "pkg_name");     // Catch: JSONException -> L5
        this.sdk_version = JsonUtil.getIntValue(r0, HianalyticsBaseData.SDK_VERSION);     // Catch: JSONException -> L5
        this.kitSdkVersion = JsonUtil.getIntValue(r0, "kitSdkVersion");     // Catch: JSONException -> L5
        this.apiLevel = JsonUtil.getIntValue(r0, "apiLevel");     // Catch: JSONException -> L5
        this.session_id = JsonUtil.getStringValue(r0, "session_id");     // Catch: JSONException -> L5
        this.transaction_id = JsonUtil.getStringValue(r0, CommonCode.MapKey.TRANSACTION_ID);     // Catch: JSONException -> L5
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

    public int getApiLevel() {
        return this.apiLevel;
    }

    public String getApiName() {
        return this.api_name;
    }

    public String getAppID() {
        return this.app_id;
    }

    public int getKitSdkVersion() {
        return this.kitSdkVersion;
    }

    public Parcelable getParcelable() {
        return this.parcelable;
    }

    public String getPkgName() {
        return this.pkg_name;
    }

    public int getSdkVersion() {
        return this.sdk_version;
    }

    public String getSessionId() {
        return this.session_id;
    }

    public String getSrvName() {
        return this.srv_name;
    }

    public String getTransactionId() {
        return this.transaction_id;
    }

    public String getVersion() {
        return this.version;
    }

    public void setApiLevel(int r1) {
        this.apiLevel = r1;
    }

    public void setApiName(String r1) {
        this.api_name = r1;
    }

    public void setAppID(String r1) {
        this.app_id = r1;
    }

    public void setKitSdkVersion(int r1) {
        this.kitSdkVersion = r1;
    }

    public void setParcelable(Parcelable r1) {
        this.parcelable = r1;
    }

    public void setPkgName(String r1) {
        this.pkg_name = r1;
    }

    public void setSdkVersion(int r1) {
        this.sdk_version = r1;
    }

    public void setSessionId(String r1) {
        this.session_id = r1;
    }

    public void setSrvName(String r1) {
        this.srv_name = r1;
    }

    public void setTransactionId(String r1) {
        this.transaction_id = r1;
    }

    public void setVersion(String r1) {
        this.version = r1;
    }

    public String toJson() {
        JSONObject r0 = new JSONObject();
        r0.put("version", this.version);     // Catch: JSONException -> L24
        r0.put("srv_name", this.srv_name);     // Catch: JSONException -> L24
        r0.put("api_name", this.api_name);     // Catch: JSONException -> L24
        r0.put(HiAnalyticsConstant.BI_KEY_APP_ID, this.app_id);     // Catch: JSONException -> L24
        r0.put("pkg_name", this.pkg_name);     // Catch: JSONException -> L24
        r0.put(HianalyticsBaseData.SDK_VERSION, this.sdk_version);     // Catch: JSONException -> L24
        r0.put("kitSdkVersion", this.kitSdkVersion);     // Catch: JSONException -> L24
        r0.put("apiLevel", this.apiLevel);     // Catch: JSONException -> L24
        if (TextUtils.isEmpty(this.session_id) == true) goto L22;
        r0.put("session_id", this.session_id);     // Catch: JSONException -> L24
    L22:
        r0.put(CommonCode.MapKey.TRANSACTION_ID, this.transaction_id);     // Catch: JSONException -> L24
    L27:
        return r0.toString();
    L24:
        e = move-exception;
        HMSLog.e(TAG, "toJson failed: " + e.getMessage());
        goto L27
    }

    public String toString() {
        return "api_name:" + this.api_name + ", app_id:" + this.app_id + ", pkg_name:" + this.pkg_name + ", sdk_version:" + this.sdk_version + ", session_id:*, transaction_id:" + this.transaction_id + ", kitSdkVersion:" + this.kitSdkVersion + ", apiLevel:" + this.apiLevel;
    }
}
