package com.yy.hiyo.module.webbussiness.ui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes8.dex */
public class s implements JsEvent {
    public s() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r1, @NonNull String r2, @Nullable IJsEventCallback r3) {
        com.yy.base.logger.m.l("OpenDressUpPageJsEvent", "jsCall params: %s", new Object[]{r2});
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.s;
    }
}
