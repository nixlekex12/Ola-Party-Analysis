package com.yy.hiyo.module.webbussiness.base;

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
public class t implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ t c;

        a(t r1, String r2, IJsEventCallback r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.a(this.c, this.a, this.b);
        }
    }

    public t() {
    }

    static /* synthetic */ void a(t r0, String r1, IJsEventCallback r2) {
        r0.b(r1, r2);
    }

    private void b(@NonNull String r5, IJsEventCallback r6) {
        JSONObject r7 = com.yy.base.utils.json.a.f(r5);     // Catch: JSONException -> L9
        String r2 = r7.optString("key");     // Catch: JSONException -> L9
        String r8 = r7.optString("defaultValue");     // Catch: JSONException -> L9
        if (TextUtils.isEmpty(r2) == false) goto L7;
        r6.callJs(BaseJsParam.errorParam(0, "key is empty"));     // Catch: JSONException -> L9
        return;
    L7:
        String r9 = j1.b(r2, r8);     // Catch: JSONException -> L9
        BaseJsParam.DataBuilder r3 = BaseJsParam.builder();     // Catch: JSONException -> L9
        r3.put("key", r2).put("value", r9);     // Catch: JSONException -> L9
        r6.callJs(r3.build());     // Catch: JSONException -> L9
        return;
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("GetLocalStorageJsEvent", e);
        r6.callJs(BaseJsParam.errorParam(0, "param is illegal"));
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r4, @NonNull String r5, @Nullable IJsEventCallback r6) {
        com.yy.base.logger.m.d("GetLocalStorageJsEvent", "param is empty", new Object[0]);
        if (r6 != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r5) == false) goto L9;
        com.yy.base.logger.m.d("GetLocalStorageJsEvent", "param is empty", new Object[0]);
        r6.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L9:
        com.yy.base.taskexecutor.u.q(new a(this, r5, r6));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.f;
    }
}
