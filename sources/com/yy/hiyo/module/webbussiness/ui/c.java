package com.yy.hiyo.module.webbussiness.ui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class c implements JsEvent {
    public c() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r4, @NonNull String r5, @Nullable IJsEventCallback r6) {
        com.yy.base.logger.m.l("GetDressUpPrizeJsEvent", "jsCall param: %s", new Object[]{r5});
        if (com.yy.base.utils.r.e(r5) == false) goto L10;
        return;
    L10:
        JSONObject r7 = com.yy.base.utils.json.a.f(r5);     // Catch: JSONException -> L7
        r7.getInt("fromType");     // Catch: JSONException -> L7
        JSONObject r8 = r7.getJSONObject("prizeInfo");     // Catch: JSONException -> L7
        r8.optString("logo");     // Catch: JSONException -> L7
        r8.optString(RemoteMessageConst.Notification.ICON);     // Catch: JSONException -> L7
        r8.getLong("price");     // Catch: JSONException -> L7
        r8.getInt("type");     // Catch: JSONException -> L7
        r8.optInt("logo_type");     // Catch: JSONException -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.l("GetDressUpPrizeJsEvent", "JSONException ex: %s", new Object[]{e});
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.r;
    }
}
