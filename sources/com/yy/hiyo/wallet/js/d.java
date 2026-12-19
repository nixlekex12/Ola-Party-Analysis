package com.yy.hiyo.wallet.js;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.framework.core.v;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes9.dex */
public class d implements JsEvent {
    public d() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r1, @NonNull String r2, @Nullable IJsEventCallback r3) {
        v.r().a(com.yy.appbase.a.h);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.i.b;
    }
}
