package com.yy.webservice.event;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.json.a;
import com.yy.base.utils.p1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.event.parqam.IJsParam;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class JsEventCallback implements IJsEventCallback {
    private final String mCallbackName;
    private String mContext;
    private final IWebBusinessHandler mWebHandler;

    JsEventCallback(@NonNull IWebBusinessHandler r1, @Nullable String r2, @NonNull String r3) {
        this.mWebHandler = r1;
        this.mContext = r2;
        this.mCallbackName = r3;
    }

    static /* synthetic */ void access$000(JsEventCallback r0, IJsParam r1) {
        r0.callJsAsync(r1);
    }

    private void callJsAsync(IJsParam r4) {
        if (r4 != null) goto L5;
        String r5 = "";
    L6:
        if (r5 != null) goto L8;
        r5 = "";
    L8:
        m.o();
        if ("oldMethodContext".equals(this.mContext) == false) goto L20;
        if ("onLoadPrivateUserData".equals(this.mCallbackName) == false) goto L14;
        onLoadPrivateUserData(r5);
        return;
    L14:
        if ("onShareSuccess".equals(this.mCallbackName) == false) goto L17;
        this.mWebHandler.loadPureJs("callWebviewMethod('onShareSuccess')");
        return;
    L17:
        if ("onActivityShareSuccess".equals(this.mCallbackName) == false) goto L26;
        this.mWebHandler.loadNotifyJs(this.mCallbackName, "");
        return;
    L26:
        return;
    L20:
        if ("yy_js_interface_context".equals(this.mContext) == false) goto L22;
        this.mWebHandler.loadPureJs(JsEventUtils.formatYYJs(this.mCallbackName, r5));
        return;
    L22:
        this.mWebHandler.loadCallbackJs(this.mCallbackName, this.mContext, r5);
        return;
    L5:
        r5 = r4.toJson();
        goto L6
    }

    private void onLoadPrivateUserData(String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L17;
        return;
    L17:
        BaseJsParam r8 = BaseJsParam.parse(r7);     // Catch: JSONException -> L14
        if (r8 != null) goto L9;
    L12:
        m.d("JsEventCallback", "onLoadPrivateUserData data is empty", new Object[0]);     // Catch: JSONException -> L14
        return;
    L9:
        if (TextUtils.isEmpty(r8.data) == true) goto L12;
        JSONObject r9 = a.f(r8.data);     // Catch: JSONException -> L14
        String r2 = r9.optString("key");     // Catch: JSONException -> L14
        String r10 = r9.optString("value");     // Catch: JSONException -> L14
        this.mWebHandler.loadPureJs(p1.p("onLoadPrivateUserData('%s', '%s')", new Object[]{r2, r10}));     // Catch: JSONException -> L14
        return;
    L14:
        e = move-exception;
        m.c("JsEventCallback", "onLoadPrivateUserData", e, new Object[0]);
    }

    @Override // com.yy.webservice.event.IJsEventCallback
    public void callJs(final IJsParam r2) {
        if (u.O() == false) goto L5;
        u.q(new AnonymousClass1(this, r2));
        return;
    L5:
        callJsAsync(r2);
    }
}
