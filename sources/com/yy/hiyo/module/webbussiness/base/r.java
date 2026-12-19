package com.yy.hiyo.module.webbussiness.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.webwindow.webview.RenderProcessGoneCather;

/* JADX INFO: loaded from: classes8.dex */
class r implements JsEvent {
    r() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        RenderProcessGoneCather.callGetHiIdJsEvent(r2.getUrl());
        r4.callJs(BaseJsParam.builder().put("hdid", com.yy.yylite.commonbase.hiido.l.a()).build());
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.b;
    }
}
