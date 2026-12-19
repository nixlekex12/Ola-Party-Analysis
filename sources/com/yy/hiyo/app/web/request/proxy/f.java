package com.yy.hiyo.app.web.request.proxy;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.util.i;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.hiyo.app.web.request.base.NativeResponse;
import com.yy.hiyo.app.web.request.base.Request;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends com.yy.hiyo.app.web.request.base.a {

    @NotNull
    public static final a e = null;

    @Nullable
    private com.yy.hiyo.app.web.request.base.b c;

    @Nullable
    private JsEvent d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.app.web.request.base.a.b {
        final /* synthetic */ f a;
        final /* synthetic */ Ref$ObjectRef<Request> b;
        final /* synthetic */ IJsEventCallback c;

        b(f r1, Ref$ObjectRef<Request> r2, IJsEventCallback r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.app.web.request.base.a.b
        public void a(@NotNull String r8, @NotNull WebEnvSettings r9, @NotNull NativeResponse r10, int r11) {
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r9, "settings");
            Intrinsics.checkNotNullParameter(r10, "response");
            m.d("WebRequest_WebRequestProxyService", "fetchRequest request onFail, url:%s!", new Object[]{r8});
            f.j(this.a, this.b.element.getUrl(), this.c, r10, true, r11);
        }

        @Override // com.yy.hiyo.app.web.request.base.a.b
        public void b(@NotNull String r7, @NotNull WebEnvSettings r8, @NotNull NativeResponse r9, int r10) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r8, "settings");
            Intrinsics.checkNotNullParameter(r9, "response");
            f.j(this.a, this.b.element.getUrl(), this.c, r9, false, r10);
        }
    }

    public static final class c implements JsEvent {
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.event.JsEvent
        public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
            Intrinsics.checkNotNullParameter(r4, "webHandler");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
            m.l("WebRequest_WebRequestProxyService", "js event call!", new Object[0]);
            f.k(this.a, r4, r5, r6);
        }

        @Override // com.yy.webservice.event.JsEvent
        @NotNull
        public JsMethod method() {
            JsMethod r0 = com.yy.appbase.web.c.u;
            Intrinsics.checkNotNullExpressionValue(r0, "webNativeFetch");
            return r0;
        }
    }

    static {
        e = new a(null);
    }

    public f(@NotNull com.yy.hiyo.app.web.request.base.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        super(r2);
        this.c = r2;
    }

    public static /* synthetic */ void e(IJsEventCallback r0, String r1) {
        q(r0, r1);
    }

    public static /* synthetic */ String f(String r0) {
        return r(r0);
    }

    public static /* synthetic */ void g(IJsEventCallback r0, BaseJsParam r1) {
        n(r0, r1);
    }

    public static /* synthetic */ void h(f r0, IJsEventCallback r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void i(NativeResponse r0, boolean r1, String r2, int r3, f r4, IJsEventCallback r5) {
        m(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void j(f r0, String r1, IJsEventCallback r2, NativeResponse r3, boolean r4, int r5) {
        r0.l(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void k(f r0, IWebBusinessHandler r1, String r2, IJsEventCallback r3) {
        r0.o(r1, r2, r3);
    }

    private final void l(final String r9, final IJsEventCallback r10, final NativeResponse r11, final boolean r12, final int r13) {
        u.s(new com.yy.hiyo.app.web.request.proxy.c(r11, r12, r9, r13, this, r10), 0, u.a);
    }

    private static final void m(NativeResponse r8, boolean r9, String r10, int r11, f r12, final IJsEventCallback r13) {
        Intrinsics.checkNotNullParameter(r8, "$response");
        Intrinsics.checkNotNullParameter(r10, "$url");
        Intrinsics.checkNotNullParameter(r12, "this$0");
        String r0 = r8.toJsonStr();
        if (r9 == false) goto L5;
        final BaseJsParam r1 = BaseJsParam.errorParam(r8.getStatus(), r8.getNativeStatus().getMessage());
    L6:
        r1.data = r0;
        if (g.e() == false) goto L9;
        m.l("WebRequest_WebRequestProxyService", "fetchRequest request response:%s, url:%s, comsumeTime：%d!", new Object[]{r0, r10, Integer.valueOf(r11)});
    L10:
        u.W(new e(r13, r1));
        r12.d("hyWebviewProxyRequest", "hyWebviewProxyRequest", r8, r9, r11);
        return;
    L9:
        m.l("WebRequest_WebRequestProxyService", "fetchRequest request response length:%s, url:%s, comsumeTime：%d!", new Object[]{Integer.valueOf(r0.length()), r10, Integer.valueOf(r11)});
        goto L10
    L5:
        r1 = BaseJsParam.successParam("success");
        goto L6
    }

    private static final void n(IJsEventCallback r0, BaseJsParam r1) {
        if (r0 == null) goto L4;
        r0.callJs(r1);
    L4:
        i.a("WebProxyRequest");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, java.lang.Object] */
    private final void o(IWebBusinessHandler r7, String r8, final IJsEventCallback r9) {
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        if (p1.E(r8) == true) goto L5;
        r0.element = com.yy.base.utils.json.a.j(r8, Request.class);
    L5:
        T r1 = r0.element;
        if (r1 != 0) goto L8;
    L16:
        m.d("WebRequest_WebRequestProxyService", "fetchRequest request is Null, param:%s!", new Object[]{r8});
        u.s(new com.yy.hiyo.app.web.request.proxy.a(this, r9), 0, u.a);
        return;
    L8:
        if (((Request) r1).isRequestValid() == false) goto L16;
        T r2 = r0.element;
        ((Request) r2).setUrl(a(((Request) r2).getUrl()));
        if (g.e() == false) goto L13;
        m.l("WebRequest_WebRequestProxyService", "fetchRequest request param:%s, url:%s!", new Object[]{r8, ((Request) r0.element).getUrl()});
    L14:
        WebEnvSettings r10 = r7.getWebEnvSettings();
        Intrinsics.checkNotNullExpressionValue(r10, "webHandler.webEnvSettings");
        super.b(r10, (Request) r0.element, new b(this, r0, r9));
        return;
    L13:
        m.l("WebRequest_WebRequestProxyService", "fetchRequest request url:%s!", new Object[]{r8, ((Request) r0.element).getUrl()});
        goto L14
    }

    private static final void p(f r2, final IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        final String r4 = super.c("param is error", null).toJsonStr();
        u.W(new com.yy.hiyo.app.web.request.proxy.b(r3, r4));
    }

    private static final void q(IJsEventCallback r1, final String r2) {
        Intrinsics.checkNotNullParameter(r2, "$nativeResponseStr");
        if (r1 == null) goto L6;
        r1.callJs(new d(r2));
        return;
    }

    private static final String r(String r1) {
        Intrinsics.checkNotNullParameter(r1, "$nativeResponseStr");
        return r1;
    }

    public final void s(@Nullable IWebBusinessHandler r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (t1.i(r2.getWebEnvSettings().url) == true) goto L6;
        return;
    L6:
        if (this.d != null) goto L8;
        this.d = new c(this);
    L8:
        JsEvent r0 = this.d;
        Intrinsics.e(r0);
        r2.addJsEvent(r0);
    }

    public final void t(@Nullable IWebBusinessHandler r2) {
        if (r2 == null) goto L7;
        JsEvent r0 = this.d;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        r2.removeJsEvent(r0);
        return;
    L8:
        return;
    }
}
