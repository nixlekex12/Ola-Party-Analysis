package com.yy.pushsvc.report.optimize;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class TokenInfo {
    private boolean hasUploaded;
    private long timeMills;
    private String token;
    private String type;

    public TokenInfo() {
    }

    public static List<TokenInfo> fromJson(String r6) {
        ArrayList r1 = new ArrayList();
        new JSONArray(r6);     // Catch: Throwable -> L5
        TokenInfo r2 = new TokenInfo();     // Catch: Throwable -> L5
        JSONObject r3 = new JSONObject(r6);     // Catch: Throwable -> L5
        r2.setType(r3.optString("type", ""));     // Catch: Throwable -> L5
        r2.setToken(r3.optString("token", ""));     // Catch: Throwable -> L5
        r2.setHasUploaded(r3.optBoolean("hasUploaded", false));     // Catch: Throwable -> L5
        r2.setTimeMills(r3.optLong("timeMills", 0));     // Catch: Throwable -> L5
    L4:
        return r1;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L17:
        return false;
    L8:
        if (getClass() != r4.getClass()) goto L17;
        TokenInfo r5 = (TokenInfo) r4;
        if (TextUtils.isEmpty(this.token) == true) goto L17;
        if (TextUtils.isEmpty(r5.token) == true) goto L17;
        return this.token.equals(r5.token);
    }

    public long getTimeMills() {
        return this.timeMills;
    }

    public String getToken() {
        return this.token;
    }

    public String getType() {
        return this.type;
    }

    public boolean isHasUploaded() {
        return this.hasUploaded;
    }

    public void setHasUploaded(boolean r1) {
        this.hasUploaded = r1;
    }

    public void setTimeMills(long r1) {
        this.timeMills = r1;
    }

    public void setToken(String r1) {
        this.token = r1;
    }

    public void setType(String r1) {
        this.type = r1;
    }

    public String toJson() {
        JSONArray r1 = new JSONArray();     // Catch: Throwable -> L5
        JSONObject r2 = new JSONObject();     // Catch: Throwable -> L5
        r1.put(r2);     // Catch: Throwable -> L5
        r2.putOpt("type", this.type + "");     // Catch: Throwable -> L5
        r2.put("token", this.token + "");     // Catch: Throwable -> L5
        r2.put("hasUploaded", this.hasUploaded);     // Catch: Throwable -> L5
        r2.put("timeMills", this.timeMills);     // Catch: Throwable -> L5
        return r1.toString();
    L8:
        return "";
    }
}
