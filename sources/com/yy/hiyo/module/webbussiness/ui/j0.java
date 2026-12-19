package com.yy.hiyo.module.webbussiness.ui;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.IJsTitleBarAction;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public class j0 implements JsEvent {
    public j0() {
    }

    private void a(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        boolean r6 = com.yy.base.utils.json.a.f(r4).optBoolean("isShow", true);     // Catch: JSONException -> L8
        IJsTitleBarAction r7 = r3.getJsChangeTitleBarAction();     // Catch: JSONException -> L8
        if (r7 == null) goto L15;
        r7.showBackBtn(r6);     // Catch: JSONException -> L8
        if (r5 == null) goto L16;
        r5.callJs(BaseJsParam.successParam("show back btn successfully"));     // Catch: JSONException -> L8
        return;
    L16:
        return;
    L15:
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("ShowBackBtnJsEvent", e);
        if (r5 == null) goto L17;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        if (r4 == null) goto L9;
        r4.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L9:
        return;
    L7:
        a(r2, r3, r4);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.g;
    }
}
