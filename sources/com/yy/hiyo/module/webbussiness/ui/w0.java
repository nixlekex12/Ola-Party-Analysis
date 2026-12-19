package com.yy.hiyo.module.webbussiness.ui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public class w0 implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ WebEnvSettings b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ w0 d;

        a(w0 r1, String r2, WebEnvSettings r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.base.utils.json.a.f(this.a).optBoolean("enable", false) == false) goto L6;
            this.b.webWindowReuse = 1;     // Catch: JSONException -> L9
        L7:
            com.yy.base.logger.m.l("WebWindowReuseEvent", "result:%d", new Object[]{Integer.valueOf(this.b.webWindowReuse)});     // Catch: JSONException -> L9
            return;
        L6:
            this.b.webWindowReuse = 0;     // Catch: JSONException -> L9
        L10:
            if (this.c == null) goto L15;
            this.c.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
            return;
        }
    }

    public w0() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        if (r2 == null) goto L4;
        WebEnvSettings r5 = r2.getWebEnvSettings();
    L5:
        if (r5 != null) goto L7;
        return;
    L7:
        com.yy.base.taskexecutor.u.q(new a(this, r3, r5, r4));
        return;
    L4:
        r5 = null;
        goto L5
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.A;
    }
}
