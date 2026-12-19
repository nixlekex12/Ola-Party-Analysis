package com.yy.hiyo.app.web.request;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.h0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.t1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.app.web.request.prerequest.c;
import com.yy.hiyo.app.web.request.proxy.f;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.preload.ILoadInterceptorCallBack;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends k implements com.yy.hiyo.app.web.b, com.yy.hiyo.app.web.request.base.b {

    @NotNull
    private static final a d = null;

    @Nullable
    private HashMap<IWebBusinessHandler, WebBusinessHandlerCallback> a;

    @Nullable
    private c b;

    @Nullable
    private f c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.request.b$b, reason: collision with other inner class name */
    public static final class C1062b extends WebBusinessHandlerCallback {
        final /* synthetic */ b a;
        final /* synthetic */ IWebBusinessHandler b;

        C1062b(b r1, IWebBusinessHandler r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onPageStarted(@Nullable WebView r2, @Nullable String r3, @Nullable Bitmap r4) {
            c r5 = b.uO(this.a);
            if (r5 == null) goto L6;
            r5.p(this.b, r2, r3);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        @RequiresApi
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@NotNull WebView r2, @NotNull WebResourceRequest r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "request");
            return null;
        }
    }

    static {
        d = new a(null);
    }

    public b(@NotNull m r4) {
        Intrinsics.checkNotNullParameter(r4, "env");
        super(r4);
        if (d1.g("webrequest_proxy_switch_on", true) == false) goto L8;
        c r5 = new c(this);
        this.b = r5;
        Intrinsics.e(r5);
        r5.m();
        this.c = new f(this);
        h0 r6 = (h0) getServiceManager().U(h0.class);
        if (r6 == null) goto L7;
        r6.Ze(this);
    L7:
        com.yy.base.logger.m.l("WebRequest_WebRequestService", "init", new Object[0]);
        return;
    L8:
        com.yy.base.logger.m.l("WebRequest_WebRequestService", "init switch is off", new Object[0]);
    }

    public static /* synthetic */ void tO(b r0, String r1, WebEnvSettings r2) {
        vO(r0, r1, r2);
    }

    public static final /* synthetic */ c uO(b r0) {
        return r0.b;
    }

    private static final void vO(b r1, String r2, WebEnvSettings r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        c r4 = r1.b;
        if (r4 == null) goto L6;
        r4.i(r2, r3);
        return;
    }

    private final WebBusinessHandlerCallback wO(IWebBusinessHandler r2) {
        return new C1062b(this, r2);
    }

    @Override // com.yy.hiyo.app.web.b
    public boolean onLoadInterceptor(@Nullable String r1, @Nullable WebEnvSettings r2, @Nullable ILoadInterceptorCallBack r3) {
        return false;
    }

    @Override // com.yy.webservice.client.IWebBusinessCallBack
    public void onWebBusinessCreated(@Nullable IWebBusinessHandler r6) {
        if (r6 == null) goto L26;
        WebBusinessHandlerCallback r0 = wO(r6);
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L6:
        if (this.a != null) goto L8;
        this.a = new HashMap(3);     // Catch: Throwable -> L23
    L8:
        HashMap<IWebBusinessHandler, WebBusinessHandlerCallback> r1 = this.a;     // Catch: Throwable -> L23
        if (r1 == null) goto L11;
        WebBusinessHandlerCallback r2 = r1.put(r6, r0);     // Catch: Throwable -> L23
    L11:
        monitor-exit(this);
        r6.addWebViewListener(r0);
        f r3 = this.c;
        if (r3 == null) goto L15;
        r3.s(r6);
    L15:
        c r4 = this.b;
        if (r4 == null) goto L18;
        r4.q(r6);
    L18:
        Object[] r5 = new Object[1];
        if (r6.getWebEnvSettings() == null) goto L21;
        String r7 = r6.getWebEnvSettings().url;
    L22:
        r5[0] = r7;
        com.yy.base.logger.m.l("WebRequest_WebRequestService", "onWebBusinessCreated url %s!", r5);
        return;
    L21:
        r7 = "";
        goto L22
    }

    @Override // com.yy.webservice.client.IWebBusinessCallBack
    public void onWebBusinessDestroyed(@Nullable IWebBusinessHandler r6) {
        if (r6 == null) goto L26;
        WebBusinessHandlerCallback r0 = null;
        monitor-enter(this);
        HashMap<IWebBusinessHandler, WebBusinessHandlerCallback> r1 = this.a;     // Catch: Throwable -> L23
        if (r1 == null) goto L8;
        Intrinsics.e(r1);     // Catch: Throwable -> L23
        r0 = r1.get(r6);     // Catch: Throwable -> L23
        HashMap<IWebBusinessHandler, WebBusinessHandlerCallback> r2 = this.a;     // Catch: Throwable -> L23
        Intrinsics.e(r2);     // Catch: Throwable -> L23
        r2.remove(r6);     // Catch: Throwable -> L23
    L8:
        Unit r3 = Unit.a;     // Catch: Throwable -> L23
        monitor-exit(this);
        if (r0 == null) goto L12;
        r6.removeWebViewListener(r0);
    L12:
        f r4 = this.c;
        if (r4 == null) goto L15;
        r4.t(r6);
    L15:
        c r5 = this.b;
        if (r5 == null) goto L18;
        r5.r(r6);
    L18:
        Object[] r7 = new Object[1];
        if (r6.getWebEnvSettings() == null) goto L21;
        String r8 = r6.getWebEnvSettings().url;
    L22:
        r7[0] = r8;
        com.yy.base.logger.m.l("WebRequest_WebRequestService", "onWebBusinessDestroyed url %s!", r7);
        return;
    L21:
        r8 = "";
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.app.web.request.base.b
    @Nullable
    public IWebBusinessHandler qe(@NotNull String r4, @NotNull WebEnvSettings r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "settings");
        monitor-enter(this);
        HashMap<IWebBusinessHandler, WebBusinessHandlerCallback> r0 = this.a;     // Catch: Throwable -> L20
        if (r0 == null) goto L16;
        Intrinsics.e(r0);     // Catch: Throwable -> L20
        Set<IWebBusinessHandler> r1 = r0.keySet();     // Catch: Throwable -> L20
        Intrinsics.checkNotNullExpressionValue(r1, "mWebCallBacks!!.keys");     // Catch: Throwable -> L20
        Iterator<IWebBusinessHandler> r2 = r1.iterator();     // Catch: Throwable -> L20
    L8:
        if (r2.hasNext() == false) goto L16;
        IWebBusinessHandler r3 = r2.next();     // Catch: Throwable -> L20
        if (r3.getWebEnvSettings() == null) goto L8;
        if (Intrinsics.c(r3.getWebEnvSettings(), r5) == false) goto L8;
        monitor-exit(this);
        return r3;
    L16:
        Unit r6 = Unit.a;     // Catch: Throwable -> L20
        monitor-exit(this);
        com.yy.base.logger.m.l("WebRequest_WebRequestService", "getWebBusinessHandler fail, url %s!", new Object[]{r4});
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.app.web.b
    public void rx(@Nullable final String r5, @Nullable final WebEnvSettings r6) {
        if (r5 != null) goto L5;
    L10:
        com.yy.base.logger.m.l("WebRequest_WebRequestService", "afterLoadInterceptor is not our url:%s", new Object[]{r5});
        return;
    L5:
        if (t1.i(r5) == false) goto L10;
        if (r6 == null) goto L10;
        com.yy.base.logger.m.l("WebRequest_WebRequestService", "afterLoadInterceptor url:%s", new Object[]{r5});
        u.r(new com.yy.hiyo.app.web.request.a(this, r5, r6), 0);
    }
}
