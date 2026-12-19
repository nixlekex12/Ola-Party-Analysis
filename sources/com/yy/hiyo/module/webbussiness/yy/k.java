package com.yy.hiyo.module.webbussiness.yy;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.module.webbussiness.ui.g0;
import com.yy.hiyo.module.webbussiness.ui.i0;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.event.parqam.IJsParam;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class k implements JsEvent {
    private i0 a;
    private com.yy.framework.core.ui.dialog.frame.h b;

    class a implements i0.d {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ k b;

        /* JADX INFO: renamed from: com.yy.hiyo.module.webbussiness.yy.k$a$a, reason: collision with other inner class name */
        class C2171a implements IJsParam {
            final /* synthetic */ JSONArray a;
            final /* synthetic */ a b;

            C2171a(a r1, JSONArray r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.webservice.event.parqam.IJsParam
            public String toJson() {
                return this.a.toString();
            }
        }

        a(k r1, IJsEventCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.module.webbussiness.ui.i0.d
        public void onFail(int r2, String r3) {
            IJsEventCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.callJs(BaseJsParam.errorParam(r2, r3));
            return;
        }

        @Override // com.yy.hiyo.module.webbussiness.ui.i0.d
        public void onSuccess(String r4, String r5) {
            BaseJsParam.builder();
            JSONArray r0 = new JSONArray();
            JSONObject r1 = com.yy.base.utils.json.a.e();
            r0.put(r1);
            r1.put("thumbnail", r4);     // Catch: JSONException -> L7
            r1.put("localFileName", r5);     // Catch: JSONException -> L7
            IJsEventCallback r6 = this.a;     // Catch: JSONException -> L7
            if (r6 == null) goto L12;
            r6.callJs(new C2171a(this, r0));     // Catch: JSONException -> L7
            return;
        L12:
            return;
        L7:
            e = move-exception;
            com.yy.base.logger.m.e("FTCustomerServiceBase", e);
        }
    }

    public k(com.yy.framework.core.ui.dialog.frame.h r1) {
        this.b = r1;
    }

    private i0 a() {
        if (this.a != null) goto L13;
        monitor-enter(g0.class);
        this.a = new i0(this.b);     // Catch: Throwable -> L9
        monitor-exit(g0.class);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L13:
        return this.a;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r2, @NonNull String r3, @Nullable IJsEventCallback r4) {
        a().n(r3, new a(this, r4));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.m.c;
    }
}
