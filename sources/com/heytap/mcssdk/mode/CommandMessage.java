package com.heytap.mcssdk.mode;

import android.text.TextUtils;
import com.heytap.mcssdk.utils.LogUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class CommandMessage extends Message {
    public static final String TYPE_NULL = null;
    private String mAppKey;
    private String mAppSecret;
    private int mCommand;
    private String mContent;
    private String mParams;
    private String mRegisterID;
    private int mResponseCode;
    private String mSdkVersion;

    static {
    }

    public CommandMessage() {
        this.mResponseCode = -2;
    }

    public static List<String> parseToList(String r5) {
        ArrayList r1 = null;
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return null;
    L5:
        String[] r6 = r5.split(ContainerUtils.FIELD_DELIMITER);
        if (r6.length <= 0) goto L13;
        r1 = new ArrayList();
        int r0 = r6.length;
        int r2 = 0;
    L8:
        if (r2 >= r0) goto L13;
        String r3 = r6[r2];
        if (TextUtils.isEmpty(r3) == true) goto L12;
        r1.add(r3);
    L12:
        r2 = r2 + 1;
    L13:
        return r1;
    }

    public static <T> String parseToString(List<T> r2) {
        StringBuilder r0 = new StringBuilder();
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L7;
        r0.append(r3.next());
        r0.append(ContainerUtils.FIELD_DELIMITER);
        goto L4
    L7:
        return r0.toString();
    }

    public static List<SubscribeResult> parseToSubscribeResultList(String r4, String r5, String r6, String r7) {
        ArrayList r1 = null;
        if (TextUtils.isEmpty(r4) == false) goto L19;
        return null;
    L19:
        JSONArray r8 = new JSONObject(r4).getJSONArray(r5);     // Catch: JSONException -> L13
        ArrayList r9 = new ArrayList();     // Catch: JSONException -> L13
        int r0 = 0;
    L17:
    L11:
        e = e;
        r1 = r9;
    L14:
        e.printStackTrace();
        r9 = r1;
    L15:
        LogUtil.d("parseToSubscribeResultList--" + r9);
        return r9;
    L8:
        if (r0 >= r8.length()) goto L15;
        JSONObject r2 = r8.getJSONObject(r0);     // Catch: JSONException -> L11
        SubscribeResult r3 = new SubscribeResult();     // Catch: JSONException -> L11
        r3.setContent(r2.getString(r7));     // Catch: JSONException -> L11
        r3.setSubscribeId(r2.getString(r6));     // Catch: JSONException -> L11
        r9.add(r3);     // Catch: JSONException -> L11
        r0 = r0 + 1;
    L13:
        e = e;
        goto L14
    }

    public String getAppKey() {
        return this.mAppKey;
    }

    public String getAppSecret() {
        return this.mAppSecret;
    }

    public int getCommand() {
        return this.mCommand;
    }

    public String getContent() {
        return this.mContent;
    }

    public String getParams() {
        return this.mParams;
    }

    public String getRegisterID() {
        return this.mRegisterID;
    }

    public int getResponseCode() {
        return this.mResponseCode;
    }

    public String getSdkVersion() {
        return this.mSdkVersion;
    }

    @Override // com.heytap.mcssdk.mode.Message
    public int getType() {
        return 4105;
    }

    public void setAppKey(String r1) {
        this.mAppKey = r1;
    }

    public void setAppSecret(String r1) {
        this.mAppSecret = r1;
    }

    public void setCommand(int r1) {
        this.mCommand = r1;
    }

    public void setContent(String r1) {
        this.mContent = r1;
    }

    public void setParams(String r1) {
        this.mParams = r1;
    }

    public void setRegisterID(String r1) {
        this.mRegisterID = r1;
    }

    public void setResponseCode(int r1) {
        this.mResponseCode = r1;
    }

    public void setSdkVersion(String r1) {
        this.mSdkVersion = r1;
    }

    public String toString() {
        return "CommandMessage{, mRegisterID='" + this.mRegisterID + "', mSdkVersion='" + this.mSdkVersion + "', mCommand=" + this.mCommand + ", mContent='" + this.mContent + "', mResponseCode=" + this.mResponseCode + '}';
    }
}
