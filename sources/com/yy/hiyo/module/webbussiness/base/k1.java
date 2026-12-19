package com.yy.hiyo.module.webbussiness.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
class k1 implements JsEvent {
    k1() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r5, @NonNull String r6, @Nullable IJsEventCallback r7) {
        BaseJsParam.DataBuilder r8 = BaseJsParam.builder();
        r8.put("beginLoad", Long.valueOf(r5.getWebViewBeginTime()));
        r8.put("finishLoad", Long.valueOf(r5.getWebViewFinishTime()));
        r8.put("loadTime", Long.valueOf(Math.abs(r5.getWebViewFinishTime() - r5.getWebViewBeginTime())));
        if (r7 == null) goto L5;
        r7.callJs(r8.build());
        return;
    L5:
        com.yy.base.logger.m.d("WebViewLoadTimeJsEvent", "callback ca", new Object[0]);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.p;
    }
}
