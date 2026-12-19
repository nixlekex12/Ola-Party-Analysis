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

/* JADX INFO: loaded from: classes8.dex */
public class q0 implements JsEvent {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ IWebBusinessHandler c;
        final /* synthetic */ q0 d;

        /* JADX INFO: renamed from: com.yy.hiyo.module.webbussiness.ui.q0$a$a, reason: collision with other inner class name */
        class RunnableC2167a implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ a b;

            RunnableC2167a(a r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.c.simulateAppBack(this.a);
                IJsEventCallback r0 = this.b.b;
                if (r0 == null) goto L6;
                r0.callJs(BaseJsParam.successParam("simulate app back successfully"));
                return;
            }
        }

        a(q0 r1, String r2, IJsEventCallback r3, IWebBusinessHandler r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r2 = com.yy.base.utils.json.a.f(this.a).optInt("type", 0);     // Catch: JSONException -> L11
            if (r2 == 0) goto L6;
            com.yy.base.taskexecutor.u.W(new RunnableC2167a(this, r2));     // Catch: JSONException -> L11
            return;
        L6:
            if (this.b == null) goto L17;
            BaseJsParam r3 = BaseJsParam.errorParam(0, "paramJson is illegal");     // Catch: JSONException -> L11
            this.b.callJs(r3);     // Catch: JSONException -> L11
            return;
        L17:
            return;
        L11:
            e = move-exception;
            com.yy.base.logger.m.e("SimulateAppBackJsEvent", e);
            if (this.b == null) goto L18;
            BaseJsParam r0 = BaseJsParam.errorParam(0, "paramJson is illegal");
            this.b.callJs(r0);
            return;
        }
    }

    public q0() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        com.yy.base.logger.m.d("SimulateAppBackJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new a(this, r4, r5, r3));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.e;
    }
}
