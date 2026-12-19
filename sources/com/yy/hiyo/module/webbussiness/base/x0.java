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
public class x0 implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ x0 b;

        a(x0 r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            x0.a(this.b, this.a);
        }
    }

    public x0() {
    }

    static /* synthetic */ void a(x0 r0, String r1) {
        r0.b(r1);
    }

    private void b(@NonNull String r3) {
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L6
        String r0 = r4.optString("key");     // Catch: JSONException -> L6
        String r5 = r4.optString("value");     // Catch: JSONException -> L6
        if (TextUtils.isEmpty(r0) == true) goto L11;
        j1.d(r0, r5);     // Catch: JSONException -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.e("SetLocalStorageJsEvent", e);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("SetLocalStorageJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new a(this, r4));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.e;
    }
}
