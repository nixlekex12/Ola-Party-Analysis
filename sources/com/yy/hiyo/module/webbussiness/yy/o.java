package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.IJsTitleBarAction;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes8.dex */
public class o implements JsEvent {
    public o() {
    }

    private void a(@NonNull IWebBusinessHandler r1, @NonNull String r2, @Nullable IJsEventCallback r3) {
        IJsTitleBarAction r4 = r1.getJsChangeTitleBarAction();
        if (r4 == null) goto L6;
        r4.showBackBtn(true);
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r4, @NonNull String r5, @Nullable IJsEventCallback r6) {
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js showBackBtn and param: %s", new Object[]{r5});
        a(r4, r5, r6);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.m.f;
    }
}
