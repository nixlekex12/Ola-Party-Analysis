package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.app.ServiceManager;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class l0 implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;
        final /* synthetic */ IJsEventCallback c;
        final /* synthetic */ l0 d;

        a(l0 r1, IWebBusinessHandler r2, String r3, IJsEventCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.a(this.d, this.a, this.b, this.c);
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ l0 f;

        b(l0 r1, String r2, String r3, String r4, String r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("SetWebIdJsEvent", "notifyOtherWeb fromWebId: %s, toWebId: %s, data: %s", new Object[]{this.a, this.b, this.c});
            ((com.yy.appbase.service.h0) ServiceManager.v().U(com.yy.appbase.service.h0.class)).Ih(this.b, com.yy.appbase.web.h.l, this.d);
        }
    }

    public l0() {
    }

    static /* synthetic */ void a(l0 r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.b(r1, r2, r3);
    }

    private void b(@NonNull IWebBusinessHandler r10, @NonNull String r11, @Nullable IJsEventCallback r12) {
        JSONObject r13 = com.yy.base.utils.json.a.f(r11);     // Catch: Exception -> L5
        String r6 = r13.optString("toWebId", "");     // Catch: Exception -> L5
        String r7 = r13.optString(RemoteMessageConst.DATA, "");     // Catch: Exception -> L5
        String r5 = r10.getWeId();     // Catch: Exception -> L5
        com.yy.base.taskexecutor.u.W(new b(this, r5, r6, r7, com.yy.appbase.data.f.e().f("fromWebId", r5).f(RemoteMessageConst.DATA, r7).a()));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("SetWebIdJsEvent", e);
        if (r12 == null) goto L12;
        r12.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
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
        return com.yy.appbase.web.c.C;
    }
}
