package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class i1 implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ i1 d;

        a(i1 r1, IWebBusinessHandler r2, String r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            i1.a(this.d, this.a, this.b, this.c);
        }
    }

    public i1() {
    }

    static /* synthetic */ void a(i1 r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.b(r1, r2, r3);
    }

    private void b(@NonNull IWebBusinessHandler r6, @NonNull String r7, @Nullable IJsEventCallback r8) {
    L9:
        e = move-exception;
        com.yy.base.logger.m.e("SetWebIdJsEvent", e);
        if (r8 == null) goto L18;
        r8.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    L18:
        return;
    L4:
        if (r6.unregisterNotify(com.yy.base.utils.json.a.f(r7).optString("notify", "")) == true) goto L16;
        com.yy.base.logger.m.d("SetWebIdJsEvent", "unregister notify fail", new Object[0]);     // Catch: Exception -> L9
        if (r8 == null) goto L17;
        r8.callJs(BaseJsParam.errorParam(0, "unregister notify fail"));     // Catch: Exception -> L9
        return;
    L17:
        return;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("SetWebIdJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new a(this, r3, r4, r5));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.E;
    }
}
