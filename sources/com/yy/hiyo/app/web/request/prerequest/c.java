package com.yy.hiyo.app.web.request.prerequest;

import android.webkit.WebView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.util.i;
import com.yy.appbase.web.h;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import com.yy.hiyo.app.web.request.base.NativeResponse;
import com.yy.hiyo.app.web.request.base.Request;
import com.yy.hiyo.app.web.request.base.RequestEx;
import com.yy.hiyo.app.web.request.prerequest.config.PreFetchItem;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.JsEventUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends com.yy.hiyo.app.web.request.base.a {

    @NotNull
    public static final a f = null;

    @Nullable
    private com.yy.hiyo.app.web.request.prerequest.config.a c;

    @Nullable
    private com.yy.hiyo.app.web.request.base.b d;

    @Nullable
    private ArrayList<b> e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @NotNull
        private String a;
        public WebEnvSettings b;
        public String c;

        public b() {
            this.a = "";
        }

        @NotNull
        public final String a() {
            String r0 = this.c;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("response");
            return null;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        @NotNull
        public final WebEnvSettings c() {
            WebEnvSettings r0 = this.b;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("webEnvSettings");
            return null;
        }

        public final void d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.c = r2;
        }

        public final void e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.a = r2;
        }

        public final void f(@NotNull WebEnvSettings r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.request.prerequest.c$c, reason: collision with other inner class name */
    public static final class C1065c implements com.yy.hiyo.app.web.request.base.a.b {
        final /* synthetic */ c a;
        final /* synthetic */ String b;
        final /* synthetic */ RequestEx c;

        C1065c(c r1, String r2, RequestEx r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.app.web.request.base.a.b
        public void a(@NotNull String r9, @NotNull WebEnvSettings r10, @NotNull NativeResponse r11, int r12) {
            Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r10, "settings");
            Intrinsics.checkNotNullParameter(r11, "response");
            m.l("WebRequest_WebPreRequestService", "fetchRequest onFail, webUrl:%s, requestUrl:%s", new Object[]{this.b, this.c.getUrl()});
            c.g(this.a, this.b, r10, r11, true, r12);
        }

        @Override // com.yy.hiyo.app.web.request.base.a.b
        public void b(@NotNull String r7, @NotNull WebEnvSettings r8, @NotNull NativeResponse r9, int r10) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r8, "settings");
            Intrinsics.checkNotNullParameter(r9, "response");
            c.g(this.a, this.b, r8, r9, false, r10);
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull com.yy.hiyo.app.web.request.base.b r2) {
        Intrinsics.checkNotNullParameter(r2, "myCallback");
        super(r2);
        this.d = r2;
        this.c = new com.yy.hiyo.app.web.request.prerequest.config.a();
    }

    public static /* synthetic */ void e(c r0, String r1, WebEnvSettings r2, String r3, boolean r4, NativeResponse r5, int r6) {
        l(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void f(NativeResponse r0, c r1, boolean r2, int r3, String r4, WebEnvSettings r5) {
        k(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void g(c r0, String r1, WebEnvSettings r2, NativeResponse r3, boolean r4, int r5) {
        r0.j(r1, r2, r3, r4, r5);
    }

    private final synchronized void h(String r5, WebEnvSettings r6, String r7) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.e != null) goto L6;
        this.e = new ArrayList();     // Catch: Throwable -> L15
    L6:
        b r0 = new b();     // Catch: Throwable -> L15
        r0.d(r7);     // Catch: Throwable -> L15
        r0.e(r5);     // Catch: Throwable -> L15
        r0.f(r6);     // Catch: Throwable -> L15
        ArrayList<b> r8 = this.e;     // Catch: Throwable -> L15
        if (r8 == null) goto L10;
        r8.add(r0);     // Catch: Throwable -> L15
    L10:
        if (g.e() == false) goto L12;
        m.l("WebRequest_WebPreRequestService", "add ResponseToNotify:%s, response:%s", new Object[]{r5, r7});     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L12:
        m.l("WebRequest_WebPreRequestService", "add ResponseToNotify:%s", new Object[]{r5});     // Catch: Throwable -> L15
        goto L13
    }

    private final void j(final String r9, final WebEnvSettings r10, final NativeResponse r11, final boolean r12, final int r13) {
        u.s(new com.yy.hiyo.app.web.request.prerequest.a(r11, this, r12, r13, r9, r10), 0, u.a);
    }

    private static final void k(final NativeResponse r11, final c r12, final boolean r13, final int r14, final String r15, final WebEnvSettings r16) {
        Intrinsics.checkNotNullParameter(r11, "$response");
        Intrinsics.checkNotNullParameter(r12, "this$0");
        Intrinsics.checkNotNullParameter(r15, "$webUrl");
        Intrinsics.checkNotNullParameter(r16, "$settings");
        final String r5 = r11.toJsonStr();
        u.W(new com.yy.hiyo.app.web.request.prerequest.b(r12, r15, r16, r5, r13, r11, r14));
        r12.d("hyWebviewPreRequest", "hyWebviewPreRequest", r11, r13, r14);
    }

    private static final void l(c r16, String r17, WebEnvSettings r18, String r19, boolean r20, NativeResponse r21, int r22) {
        Intrinsics.checkNotNullParameter(r16, "this$0");
        Intrinsics.checkNotNullParameter(r17, "$webUrl");
        Intrinsics.checkNotNullParameter(r18, "$settings");
        Intrinsics.checkNotNullParameter(r19, "$nativeResponseStr");
        Intrinsics.checkNotNullParameter(r21, "$response");
        com.yy.hiyo.app.web.request.base.b r4 = r16.d;
        String r6 = null;
        if (r4 == null) goto L5;
        IWebBusinessHandler r5 = r4.qe(r17, r18);
    L7:
        if (r5 == null) goto L27;
        if (r5.getWebEnvSettings() == null) goto L27;
        if (((Boolean) r5.getWebEnvSettings().getBussinessTag("WEB_PAGE_STARTED_FLAG", Boolean.FALSE)).booleanValue() == false) goto L27;
        if (g.e() == false) goto L19;
        Object[] r0 = new Object[4];
        r0[0] = r19;
        r0[1] = r17;
        Request r1 = r21.getRequest();
        if (r1 == null) goto L18;
        r6 = r1.getUrl();
    L18:
        r0[2] = r6;
        r0[3] = Integer.valueOf(r22);
        m.l("WebRequest_WebPreRequestService", "fetchRequest response:%s, webUrl:%s, requestUrl:%s, comsumeTime：%d!", r0);
    L23:
        if (r20 == true) goto L25;
        r5.loadPureJs(JsEventUtils.formatPreRequestResJs(r19));
        r5.loadNotifyJs(h.r.notifyName(), r19);
        i.a("WebPreRequest");
        return;
    L25:
        r5.loadNotifyJs(h.s.notifyName(), r19);
        return;
    L19:
        Object[] r2 = new Object[4];
        r2[0] = Integer.valueOf(r19.length());
        r2[1] = r17;
        Request r3 = r21.getRequest();
        if (r3 == null) goto L22;
        r6 = r3.getUrl();
    L22:
        r2[2] = r6;
        r2[3] = Integer.valueOf(r22);
        m.l("WebRequest_WebPreRequestService", "fetchRequest response length:%s, webUrl:%s, requestUrl:%s, comsumeTime：%d!", r2);
    L27:
        if (p1.G(r19) == false) goto L31;
        if (r20 == true) goto L31;
        r16.h(r17, r18, r19);
        return;
    L31:
        if (g.e() == false) goto L36;
        Object[] r7 = new Object[4];
        r7[0] = r19;
        r7[1] = r17;
        Request r8 = r21.getRequest();
        if (r8 == null) goto L35;
        r6 = r8.getUrl();
    L35:
        r7[2] = r6;
        r7[3] = Integer.valueOf(r22);
        m.l("WebRequest_WebPreRequestService", "fetchRequest response fail and webHandler null, response:%s, webUrl:%s, requestUrl:%s, comsumeTime：%d!", r7);
        return;
    L36:
        Object[] r9 = new Object[4];
        r9[0] = Integer.valueOf(r19.length());
        r9[1] = r17;
        Request r10 = r21.getRequest();
        if (r10 == null) goto L39;
        r6 = r10.getUrl();
    L39:
        r9[2] = r6;
        r9[3] = Integer.valueOf(r22);
        m.l("WebRequest_WebPreRequestService", "fetchRequest response fail, and webHandler null, response length:%s, webUrl:%s, requestUrl:%s, comsumeTime：%d!", r9);
        return;
    L5:
        r5 = null;
        goto L7
    }

    private final void n(String r4, WebEnvSettings r5, PreFetchItem r6) {
        RequestEx r0 = new RequestEx();
        r0.setUrl(a(r6.getUrl()));
        r0.setKey(r6.getKey());
        r0.setRetry(r6.getRetry());
        if (p1.G(r6.getBody()) == false) goto L6;
        String r1 = r6.getBody();
        Intrinsics.e(r1);
        r0.setBody(r1);
    L6:
        if (r6.getHeaders() == null) goto L8;
        r0.setHeaders(new HashMap());
        HashMap<String, String> r2 = r0.getHeaders();
        Map<String, String> r3 = r6.getHeaders();
        Intrinsics.e(r3);
        r2.putAll(r3);
    L8:
        r0.setMethod(r6.getMethod());
        r0.setPath(r6.getPath());
        m.l("WebRequest_WebPreRequestService", "fetchRequest webUrl:%s, requestUrl:%s", new Object[]{r4, r0.getUrl()});
        super.b(r5, r0, new C1065c(this, r4, r0));
    }

    private final synchronized ArrayList<b> o(IWebBusinessHandler r6) {
        monitor-enter(this);
        ArrayList<b> r0 = null;
        ArrayList<b> r1 = this.e;     // Catch: Throwable -> L20
        if (r1 == null) goto L18;
        Intrinsics.e(r1);     // Catch: Throwable -> L20
        if (r1.size() <= 0) goto L18;
        if (r6 == null) goto L18;
        ArrayList<b> r2 = this.e;     // Catch: Throwable -> L20
        Intrinsics.e(r2);     // Catch: Throwable -> L20
        Iterator<b> r3 = r2.iterator();     // Catch: Throwable -> L20
    L10:
        if (r3.hasNext() == false) goto L18;
        b r4 = r3.next();     // Catch: Throwable -> L20
        if (Intrinsics.c(r4.c(), r6.getWebEnvSettings()) == false) goto L10;
        if (r0 != null) goto L16;
        r0 = new ArrayList();     // Catch: Throwable -> L20
    L16:
        r0.add(r4);     // Catch: Throwable -> L20
    L18:
        monitor-exit(this);
        return r0;
    L20:
        th = move-exception;
        throw th;
    }

    private final synchronized void s(ArrayList<b> r2) {
        monitor-enter(this);
        ArrayList<b> r0 = this.e;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.removeAll(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void i(@NotNull String r8, @NotNull WebEnvSettings r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r9, "settings");
        com.yy.hiyo.app.web.request.prerequest.config.a r0 = this.c;
        Integer r1 = null;
        if (r0 == null) goto L5;
        List<PreFetchItem> r2 = r0.e(r8);
    L7:
        if (g.e() == false) goto L10;
        if (r2 == null) goto L10;
        m.l("WebRequest_WebPreRequestService", "preFetchItems webUrl:%s, fetchItems:%s", new Object[]{r8, r2});
    L14:
        if (r2 != null) goto L16;
        return;
    L16:
        if ((!r2.isEmpty()) == false) goto L23;
        Iterator<PreFetchItem> r3 = r2.iterator();
    L19:
        if (r3.hasNext() == false) goto L24;
        n(r8, r9, r3.next());
        goto L19
    L24:
        return;
    L23:
        return;
    L10:
        Object[] r4 = new Object[2];
        r4[0] = r8;
        if (r2 == null) goto L13;
        r1 = Integer.valueOf(r2.size());
    L13:
        r4[1] = r1;
        m.l("WebRequest_WebPreRequestService", "preFetchItems webUrl:%s, size:%d", r4);
        goto L14
    L5:
        r2 = null;
        goto L7
    }

    public final void m() {
        com.yy.hiyo.app.web.request.prerequest.config.a r0 = this.c;
        if (r0 == null) goto L5;
        r0.d(0);
    L5:
        m.l("WebRequest_WebPreRequestService", "fetchConfig", new Object[0]);
    }

    public final synchronized void p(@Nullable IWebBusinessHandler r7, @Nullable WebView r8, @Nullable String r9) {
        monitor-enter(this);
        Object[] r1 = new Object[1];     // Catch: Throwable -> L29
        ArrayList<b> r2 = this.e;     // Catch: Throwable -> L29
        if (r2 == null) goto L6;
        Integer r3 = Integer.valueOf(r2.size());     // Catch: Throwable -> L29
    L7:
        r1[0] = r3;     // Catch: Throwable -> L29
        m.l("WebRequest_WebPreRequestService", "onPageStarted toNotifyResponses size:%d", r1);     // Catch: Throwable -> L29
        if (r7 == null) goto L12;
        WebEnvSettings r10 = r7.getWebEnvSettings();     // Catch: Throwable -> L29
        if (r10 == null) goto L12;
        r10.setBussinessTag("WEB_PAGE_STARTED_FLAG", Boolean.TRUE);     // Catch: Throwable -> L29
    L12:
        ArrayList<b> r11 = o(r7);     // Catch: Throwable -> L29
        if (r11 == null) goto L27;
        s(r11);     // Catch: Throwable -> L29
        Iterator<b> r12 = r11.iterator();     // Catch: Throwable -> L29
    L15:
        if (r12.hasNext() == false) goto L27;
        b r13 = r12.next();     // Catch: Throwable -> L29
        if (r7 == null) goto L20;
        r7.loadPureJs(JsEventUtils.formatPreRequestResJs(r13.a()));     // Catch: Throwable -> L29
    L20:
        if (r7 == null) goto L22;
        r7.loadNotifyJs(h.r.notifyName(), r13.a());     // Catch: Throwable -> L29
    L22:
        i.a("WebPreRequest");     // Catch: Throwable -> L29
        if (g.e() == true) goto L24;
        m.l("WebRequest_WebPreRequestService", "onPageStarted notify:%s", new Object[]{r13.b()});     // Catch: Throwable -> L29
        goto L15
    L24:
        m.l("WebRequest_WebPreRequestService", "onPageStarted notify:%s, response:%s", new Object[]{r13.b(), r13.a()});     // Catch: Throwable -> L29
    L27:
        monitor-exit(this);
        return;
    L6:
        r3 = null;
    L29:
        th = move-exception;
        throw th;
    }

    public final synchronized void q(@Nullable IWebBusinessHandler r6) {
        monitor-enter(this);
        Object[] r2 = new Object[1];     // Catch: Throwable -> L14
        ArrayList<b> r4 = this.e;     // Catch: Throwable -> L14
        if (r4 == null) goto L6;
        Integer r5 = Integer.valueOf(r4.size());     // Catch: Throwable -> L14
    L7:
        r2[0] = r5;     // Catch: Throwable -> L14
        m.l("WebRequest_WebPreRequestService", "onWebBusinessCreated toNotifyResponses size:%d", r2);     // Catch: Throwable -> L14
        if (r6 == null) goto L12;
        WebEnvSettings r7 = r6.getWebEnvSettings();     // Catch: Throwable -> L14
        if (r7 == null) goto L12;
        r7.removeBussinessTag("WEB_PAGE_STARTED_FLAG");     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return;
    L6:
        r5 = null;
    L14:
        th = move-exception;
        throw th;
    }

    public final void r(@Nullable IWebBusinessHandler r3) {
        ArrayList<b> r4 = o(r3);
        if (r4 == null) goto L5;
        s(r4);
    L5:
        Object[] r5 = new Object[1];
        ArrayList<b> r1 = this.e;
        if (r1 == null) goto L8;
        Integer r2 = Integer.valueOf(r1.size());
    L9:
        r5[0] = r2;
        m.l("WebRequest_WebPreRequestService", "onWebBusinessDestoryed toNotifyResponses size:%d", r5);
        return;
    L8:
        r2 = null;
        goto L9
    }
}
