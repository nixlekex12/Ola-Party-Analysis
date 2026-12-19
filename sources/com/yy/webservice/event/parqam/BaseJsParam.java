package com.yy.webservice.event.parqam;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.utils.json.a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class BaseJsParam implements IJsParam {
    public int code;
    public String data;
    private JSONObject jsonObject;
    private String jsonString;
    public String msg;

    public static class DataBuilder {
        private JSONObject jsonObject;

        DataBuilder() {
        }

        public BaseJsParam build() {
            BaseJsParam r0 = new BaseJsParam();
            r0.data = jsonData();
            return r0;
        }

        public synchronized String jsonData() {
            monitor-enter(this);
            JSONObject r0 = this.jsonObject;     // Catch: Throwable -> L11
            if (r0 == null) goto L9;
            String r1 = r0.toString();     // Catch: Throwable -> L11
            monitor-exit(this);
            return r1;
        L9:
            monitor-exit(this);
            return "";
        L11:
            th = move-exception;
            throw th;
        }

        public synchronized DataBuilder put(String r6, Object r7) {
            monitor-enter(this);
        L18:
            th = move-exception;
            throw th;
        L4:
            if (TextUtils.isEmpty(r6) == true) goto L16;
            if (r7 == null) goto L16;
            if (this.jsonObject != null) goto L21;
            this.jsonObject = a.e();     // Catch: Throwable -> L18
        L21:
            this.jsonObject.put(r6, r7);     // Catch: JSONException -> L12 Throwable -> L18
        L14:
            monitor-exit(this);
            return this;
        L12:
            e = move-exception;
            m.c("BaseJsParam", "put json error key: %s, value: %s", e, new Object[]{r6, r7});     // Catch: Throwable -> L18
        L16:
            monitor-exit(this);
            return this;
        }
    }

    public BaseJsParam() {
        this.code = 1;
        this.msg = "";
        this.data = "";
    }

    public static DataBuilder builder() {
        return new DataBuilder();
    }

    public static BaseJsParam codeParam(int r1, String r2) {
        BaseJsParam r0 = new BaseJsParam();
        r0.code = r1;
        r0.data = r2;
        return r0;
    }

    public static BaseJsParam dataParam(String r1) {
        BaseJsParam r0 = new BaseJsParam();
        r0.data = r1;
        return r0;
    }

    public static BaseJsParam errorParam(int r1, String r2) {
        BaseJsParam r0 = new BaseJsParam();
        r0.code = r1;
        r0.msg = r2;
        return r0;
    }

    public static BaseJsParam parse(String r4) {
        BaseJsParam r1 = new BaseJsParam();
        if (TextUtils.isEmpty(r4) == true) goto L9;
        r1.jsonString = r4;
        JSONObject r5 = a.f(r4);     // Catch: JSONException -> L7
        r1.jsonObject = r5;     // Catch: JSONException -> L7
        r1.code = r5.optInt("code", 0);     // Catch: JSONException -> L7
        r1.msg = r1.jsonObject.optString(RemoteMessageConst.MessageBody.MSG, "");     // Catch: JSONException -> L7
        r1.data = r1.jsonObject.optString(RemoteMessageConst.DATA, "");     // Catch: JSONException -> L7
    L7:
        e = move-exception;
        m.e("BaseJsParam", e);
    L9:
        return r1;
    }

    public static BaseJsParam successParam(String r2) {
        BaseJsParam r0 = new BaseJsParam();
        r0.code = 1;
        r0.msg = r2;
        return r0;
    }

    @Override // com.yy.webservice.event.parqam.IJsParam
    public synchronized String toJson() {
        monitor-enter(this);
        String r0 = this.jsonString;     // Catch: Throwable -> L18
        if (r0 == null) goto L8;
        monitor-exit(this);
        return r0;
    L8:
        if (this.jsonObject != null) goto L15;
        JSONObject r1 = a.e();     // Catch: Throwable -> L18
        this.jsonObject = r1;     // Catch: Throwable -> L18
        r1.put("code", this.code);     // Catch: JSONException -> L12 Throwable -> L18
        this.jsonObject.put(RemoteMessageConst.MessageBody.MSG, this.msg);     // Catch: JSONException -> L12 Throwable -> L18
        this.jsonObject.put(RemoteMessageConst.DATA, this.data);     // Catch: JSONException -> L12 Throwable -> L18
    L14:
        this.jsonString = this.jsonObject.toString();     // Catch: Throwable -> L18
        goto L15
    L12:
        e = move-exception;
        m.e("BaseJsParam", e);     // Catch: Throwable -> L18
    L15:
        String r2 = this.jsonString;     // Catch: Throwable -> L18
        monitor-exit(this);
        return r2;
    L18:
        th = move-exception;
        throw th;
    }

    public String toString() {
        return toJson();
    }
}
