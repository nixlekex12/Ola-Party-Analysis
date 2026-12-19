package com.metabolt.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.metabolt.log.MetaBoltLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MTBResponse {
    public String data;
    public int errorCode;

    public MTBResponse() {
    }

    public MTBResponse(String r4) {
        JSONObject r0 = new JSONObject(r4);     // Catch: JSONException -> L5
        this.errorCode = r0.optInt("errorCode");     // Catch: JSONException -> L5
        this.data = r0.optString(RemoteMessageConst.DATA);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        MetaBoltLog.error("MTBResponse", "MTBResponse data=" + r4, new Object[]{e});
    }
}
