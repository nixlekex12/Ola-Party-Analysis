package com.yy.hiyo.module.webbussiness.ui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.IJsTitleBarAction;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;

/* JADX INFO: loaded from: classes8.dex */
public class f implements JsEvent {
    public f() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r1, @NonNull String r2, @Nullable IJsEventCallback r3) {
        IJsTitleBarAction r4 = r1.getJsChangeTitleBarAction();
        if (r4 == null) goto L6;
        r4.showBackBtn(false);
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.l;
    }
}
