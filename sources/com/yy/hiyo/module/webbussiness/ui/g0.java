package com.yy.hiyo.module.webbussiness.ui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;

/* JADX INFO: loaded from: classes8.dex */
public class g0 implements JsEvent {
    private i0 a;

    class a implements i0.d {
        final /* synthetic */ IJsEventCallback a;
        final /* synthetic */ IWebBusinessHandler b;
        final /* synthetic */ g0 c;

        a(g0 r1, IJsEventCallback r2, IWebBusinessHandler r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.module.webbussiness.ui.i0.d
        public void onFail(int r2, String r3) {
            IJsEventCallback r0 = this.a;
            if (r0 == null) goto L5;
            r0.callJs(BaseJsParam.errorParam(r2, r3));
        L5:
            this.b.focusWebviewWindow();
        }

        @Override // com.yy.hiyo.module.webbussiness.ui.i0.d
        public void onSuccess(String r3, String r4) {
            BaseJsParam.DataBuilder r0 = BaseJsParam.builder();
            r0.put("thumbnail", r3);
            r0.put("localFileName", r4);
            IJsEventCallback r5 = this.a;
            if (r5 == null) goto L5;
            r5.callJs(r0.build());
        L5:
            this.b.focusWebviewWindow();
        }
    }

    public g0() {
    }

    private i0 a() {
        if (this.a != null) goto L13;
        monitor-enter(g0.class);
        this.a = new i0(null);     // Catch: Throwable -> L9
        monitor-exit(g0.class);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L13:
        return this.a;
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        a().n(r4, new a(this, r5, r3));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.n;
    }
}
