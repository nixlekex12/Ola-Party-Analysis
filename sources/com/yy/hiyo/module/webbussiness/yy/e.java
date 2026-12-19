package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.IJsTitleBarAction;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes8.dex */
public class e implements JsEvent {
    public e() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        com.yy.base.featurelog.d.b("FTCustomerServiceBase", "Js hideBackBtn and param: %s", new Object[]{r4});
        IJsTitleBarAction r6 = r3.getJsChangeTitleBarAction();
        if (r6 == null) goto L6;
        r6.showBackBtn(false);
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.m.g;
    }
}
