package com.yy.hiyo.module.webbussiness.ui;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class o0 implements JsEvent {
    public o0() {
    }

    private void a(@NonNull IWebBusinessHandler r7, @NonNull String r8, @Nullable IJsEventCallback r9) {
        JSONObject r10 = com.yy.base.utils.json.a.f(r8);     // Catch: JSONException -> L12
        boolean r4 = true;
        boolean r3 = r10.optBoolean("isShow", true);     // Catch: JSONException -> L12
        if (r10.has("isExpandTopNotch") == false) goto L6;
        boolean r1 = r10.optBoolean("isExpandTopNotch", false);     // Catch: JSONException -> L12
    L8:
        if (r10.has("isShowNavigationBar") == false) goto L10;
        r4 = r10.optBoolean("isShowNavigationBar", true);     // Catch: JSONException -> L12
    L10:
        r7.showStatusBar(r3, r1, r4);     // Catch: JSONException -> L12
        return;
    L6:
        r1 = false;
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("ShowBackBtnJsEvent", e);
        if (r9 == null) goto L19;
        r9.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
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
        return com.yy.appbase.web.j.i;
    }
}
