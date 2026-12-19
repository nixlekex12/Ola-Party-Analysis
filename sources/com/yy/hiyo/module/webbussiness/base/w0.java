package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.utils.p1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class w0 implements JsEvent {
    public w0() {
    }

    private void a(IJsEventCallback r3, int r4, String r5, String r6, String r7, String r8) {
        if (r3 != null) goto L4;
        return;
    L4:
        String r9 = BaseJsParam.builder().put("phoneNum", r8).put("countryCode", r6).put("phoneCode", r7).jsonData();
        if (TextUtils.isEmpty(r9) == false) goto L7;
        BaseJsParam r10 = BaseJsParam.errorParam(r4, r5);
    L8:
        r3.callJs(r10);
        return;
    L7:
        r10 = BaseJsParam.codeParam(r4, r9);
        goto L8
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r8, @NonNull String r9, @Nullable IJsEventCallback r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.login.account.p r11 = com.yy.hiyo.login.account.m.q().s();
        String r12 = r11.c();
        String r6 = r11.f();
        String r13 = r11.b();
        if (p1.E(r13) == false) goto L7;
        com.yy.appbase.ui.country.a r14 = com.yy.appbase.ui.country.a.a();
        String r15 = r14.a;
        String r5 = r14.b;
        String r4 = r15;
    L8:
        a(r10, 1, "success", r4, r5, r6);
        return;
    L7:
        r4 = r13;
        r5 = r12;
        goto L8
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.v;
    }
}
