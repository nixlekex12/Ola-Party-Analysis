package com.yy.hiyo.module.webbussiness.ui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class b implements JsEvent {
    public b() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r4, @NonNull String r5, @Nullable IJsEventCallback r6) {
        r4.getWebEnvSettings().setBussinessTag("disable_open_url_when_exit", Boolean.valueOf(new JSONObject(r5).optBoolean("disable_open_url_when_exit", false)));     // Catch: Exception -> L5
    L7:
        r4.exit();
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("ExitWebViewJsEvent", "jsCall, param %s," + r5, e, new Object[]{r5});
        goto L7
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.d;
    }
}
