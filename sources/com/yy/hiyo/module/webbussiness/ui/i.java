package com.yy.hiyo.module.webbussiness.ui;

import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public class i implements JsEvent {
    private SparseArray<Boolean> a;

    static /* synthetic */ class a {
    }

    private static class b extends WebBusinessHandlerCallback {
        private IWebBusinessHandler a;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ IWebBusinessHandler a(b r0, IWebBusinessHandler r1) {
            r0.a = r1;
            return r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onInterceptBack(int r5) {
            if (this.a != null) goto L5;
            return;
        L5:
            if (r5 != 1) goto L7;
            int r2 = 1;
        L10:
            com.yy.base.logger.m.l("InterceptBackJsEvent", "onInterceptBack type %d, handler %s", new Object[]{Integer.valueOf(r5), this.a});
            this.a.loadNotifyJs(com.yy.appbase.web.h.i.notifyName(), BaseJsParam.builder().put("type", Integer.valueOf(r2)).build().toJson());
            return;
        L7:
            if (r5 != 2) goto L9;
            r2 = 2;
            goto L10
        L9:
            r2 = r5;
            goto L10
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onWebViewDestroy() {
            com.yy.base.logger.m.l("InterceptBackJsEvent", "onWebViewDestroy %s", new Object[]{this.a});
            this.a = null;
        }
    }

    public i() {
        this.a = new SparseArray();
    }

    public static /* synthetic */ void a(i r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.c(r1, r2, r3);
    }

    private void b(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (com.yy.base.utils.json.a.f(r4).optBoolean("intercept", false) == false) goto L6;
        int r6 = 3;
    L7:
        r3.interceptBack(r6);     // Catch: JSONException -> L9
        return;
    L6:
        r6 = 0;
    L10:
        if (r5 == null) goto L15;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    }

    private /* synthetic */ void c(IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        b(r1, r2, r3);
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull final IWebBusinessHandler r6, @NonNull final String r7, @Nullable final IJsEventCallback r8) {
        if (TextUtils.isEmpty(r7) == false) goto L9;
        com.yy.base.logger.m.d("InterceptBackJsEvent", "param is empty", new Object[0]);
        if (r8 == null) goto L13;
        r8.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L13:
        return;
    L9:
        if (this.a.get(r6.hashCode(), Boolean.FALSE).booleanValue() == true) goto L11;
        com.yy.base.logger.m.l("InterceptBackJsEvent", "add handler %s", new Object[]{r6});
        this.a.put(r6.hashCode(), Boolean.TRUE);
        b r0 = new b(null);
        b.a(r0, r6);
        r6.addWebViewListener(r0);
    L11:
        com.yy.base.taskexecutor.u.q(new h(this, r6, r7, r8));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.j.c;
    }
}
