package com.yy.hiyo.channel.base.js;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.t1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.hiyo.bbs.h1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import com.yy.webservice.webwindow.WebWindow;
import com.yy.webservice.webwindow.WebWindowNew;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b implements JsEvent {
    private final com.yy.appbase.web.b a;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ IWebBusinessHandler c;
        final /* synthetic */ b d;

        a(b r1, String r2, IJsEventCallback r3, IWebBusinessHandler r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.a(this.d, this.a, this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.js.b$b, reason: collision with other inner class name */
    class RunnableC1211b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ IWebBusinessHandler b;
        final /* synthetic */ String c;
        final /* synthetic */ Object d;
        final /* synthetic */ String f;
        final /* synthetic */ IJsEventCallback g;
        final /* synthetic */ b h;

        RunnableC1211b(b r1, int r2, IWebBusinessHandler r3, String r4, Object r5, String r6, IJsEventCallback r7) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != 1) goto L6;
            this.b.exit();
        L6:
            if (r.e(this.c) == true) goto L8;
            b.b(this.h, this.c);
        L8:
            this.h.d(this.d, this.f, this.b);
            IJsEventCallback r0 = this.g;
            if (r0 == null) goto L12;
            r0.callJs(BaseJsParam.successParam("jump uri successfully"));
            return;
        }
    }

    class c implements DefaultWindow.a {
        private DefaultWindow a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;

        c(b r1, String r2) {
            this.c = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(c r0) {
            r0.g();
        }

        private /* synthetic */ void g() {
            DefaultWindow.removeGlobalMonitor(this);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(DefaultWindow r2) {
            q.i(this, r2);
            if (this.a != null) goto L6;
            this.a = r2;
            return;
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void n(DefaultWindow r2) {
            q.d(this, r2);
            if (r2 != this.a) goto L14;
            u.W(new com.yy.hiyo.channel.base.js.c(this));
            if ((r2 instanceof WebWindow) == false) goto L9;
            if (((WebWindow) r2).disableOpenUrlWhenExit() == false) goto L9;
            return;
        L9:
            if ((r2 instanceof WebWindowNew) == true) goto L11;
        L12:
            ((i0) ServiceManagerProxy.getService(i0.class)).nO(this.b);
            return;
        L11:
            if (((WebWindowNew) r2).getWebUi().disableOpenUrlWhenExit() == false) goto L12;
            return;
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    public b(com.yy.appbase.web.b r1) {
        this.a = r1;
    }

    static /* synthetic */ void a(b r0, String r1, IJsEventCallback r2, IWebBusinessHandler r3) {
        r0.c(r1, r2, r3);
    }

    static /* synthetic */ void b(b r0, String r1) {
        r0.e(r1);
    }

    private void c(@NonNull String r12, @Nullable IJsEventCallback r13, IWebBusinessHandler r14) {
        JSONObject r15 = com.yy.base.utils.json.a.f(r12);     // Catch: JSONException -> L14
        String r9 = r15.optString("uri");     // Catch: JSONException -> L14
        int r5 = r15.optInt("exit");     // Catch: JSONException -> L14
        boolean r2 = r15.optBoolean("callback", false);     // Catch: JSONException -> L14
        String r7 = r15.optString("open_url_when_exit", "");     // Catch: JSONException -> L14
        Function1<h1, Unit> r16 = null;
        if (TextUtils.isEmpty(r9) == false) goto L8;
        if (r13 == null) goto L20;
        r13.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));     // Catch: JSONException -> L14
        return;
    L20:
        return;
    L8:
        if (r2 == true) goto L10;
    L12:
        u.W(new RunnableC1211b(this, r5, r14, r7, r16, r9, r13));     // Catch: JSONException -> L14
        return;
    L10:
        if (((i0) this.a.getService().U(i0.class)).py(r9) != com.yy.appbase.yyuri.a.y0) goto L12;
        r16 = WebPostCallbackFactory.a.b(r14);     // Catch: JSONException -> L14
    L14:
        e = move-exception;
        m.e("JumpUriJsEvent", e);
        if (r13 == null) goto L21;
        r13.callJs(BaseJsParam.errorParam(0, "paramJson is illegal"));
        return;
    }

    private void e(@NonNull String r2) {
        DefaultWindow.addGlobalMonitor(new c(this, r2));
    }

    public void d(Object r5, String r6, IWebBusinessHandler r7) {
        if (r7.getWebEnvSettings() == null) goto L5;
        String r1 = r7.getWebEnvSettings().url;
    L7:
        if (com.yy.base.env.a.b(r6) == false) goto L11;
        String r2 = t1.a(r6, "fromH5", "true");
        if (TextUtils.isEmpty(r1) == true) goto L12;
        r2 = t1.a(r2, "dl_param_2", r7.getWebEnvSettings().url);
    L12:
        if (r6 != null) goto L14;
    L17:
        if (r5 == null) goto L19;
        ((i0) this.a.getService().U(i0.class)).oe(r2, r5);
        return;
    L19:
        ((i0) this.a.getService().U(i0.class)).nO(r2);
        return;
    L14:
        if (r6.contains("login/changeBind") == false) goto L17;
        ((com.yy.hiyo.login.security.route.a) ServiceManagerProxy.getService(com.yy.hiyo.login.security.route.a.class)).Kg();
        return;
    L11:
        r2 = r6;
        goto L12
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NonNull IWebBusinessHandler r3, @NonNull String r4, @Nullable IJsEventCallback r5) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        m.d("JumpUriJsEvent", "param is empty", new Object[0]);
        if (r5 == null) goto L10;
        r5.callJs(BaseJsParam.errorParam(0, "paramJson is null"));
        return;
    L10:
        return;
    L8:
        u.q(new a(this, r4, r5, r3));
    }

    @Override // com.yy.webservice.event.JsEvent
    @NonNull
    public JsMethod method() {
        return com.yy.appbase.web.c.m;
    }
}
