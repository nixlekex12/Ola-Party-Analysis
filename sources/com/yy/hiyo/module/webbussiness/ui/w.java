package com.yy.hiyo.module.webbussiness.ui;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class w implements JsEvent {
    private com.yy.appbase.web.b a;

    public w(com.yy.appbase.web.b r1) {
        this.a = r1;
    }

    private void a(@NonNull IWebBusinessHandler r6, @NonNull String r7, @Nullable IJsEventCallback r8) {
        JSONObject r9 = com.yy.base.utils.json.a.f(r7);     // Catch: Exception -> L7
        String r0 = r9.optString(RemoteMessageConst.Notification.URL, "");     // Catch: Exception -> L7
        int r10 = (Color.parseColor(r9.optString("backgroundColor", "#ffffff")) & 16777215) | (((int) (((r9.optInt("backgroundAlpha", 100) / 100.0f) * 255.0f) + 0.5f)) << 24);     // Catch: Exception -> L7
        com.yy.base.logger.m.l("OpenFullScreenWebViewJsEvent", " color: %s, url: %s", new Object[]{Integer.toHexString(r10), r0});     // Catch: Exception -> L7
        WebEnvSettings r1 = new WebEnvSettings();     // Catch: Exception -> L7
        r1.url = r0;     // Catch: Exception -> L7
        r1.isShowBackBtn = true;     // Catch: Exception -> L7
        r1.isFullScreen = true;     // Catch: Exception -> L7
        r1.disablePullRefresh = true;     // Catch: Exception -> L7
        r1.usePageTitle = false;     // Catch: Exception -> L7
        r1.webViewBackgroundColor = r10;     // Catch: Exception -> L7
        r1.webWindowAnimator = false;     // Catch: Exception -> L7
        r1.hideLastWindow = false;     // Catch: Exception -> L7
        ((com.yy.appbase.service.h0) this.a.getService().U(com.yy.appbase.service.h0.class)).loadUrl(r1);     // Catch: Exception -> L7
        if (r8 == null) goto L14;
        r8.callJs(BaseJsParam.successParam("open full screen web view successfully"));     // Catch: Exception -> L7
        return;
    L14:
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("ShowBackBtnJsEvent", e);
        if (r8 == null) goto L15;
        r8.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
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
        return com.yy.appbase.web.j.j;
    }
}
