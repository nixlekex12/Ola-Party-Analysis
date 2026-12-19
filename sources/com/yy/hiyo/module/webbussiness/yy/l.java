package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes8.dex */
public class l implements JsEvent {
    public l() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js popViewController and param: %s", new Object[]{r3});
        r2.exit();
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.m.e;
    }
}
