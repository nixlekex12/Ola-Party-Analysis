package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public class m implements JsEvent {
    public m() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        r2.enablePushRefresh(com.yy.base.utils.json.a.f(r3).optBoolean("isRefresh", true));     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("YYPullRefreshEnableJsEvent", e);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.m.h;
    }
}
