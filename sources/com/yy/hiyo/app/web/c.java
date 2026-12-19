package com.yy.hiyo.app.web;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
class c {
    private static ArrayList<C1046c> a;
    private static HashMap<IWebBusinessHandler, WebBusinessHandlerCallback> b;

    class a extends WebBusinessHandlerCallback {
        final /* synthetic */ IWebBusinessHandler a;

        a(IWebBusinessHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onPageFinished(WebView r5, String r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (this.a.getWebEnvSettings().url != null) goto L6;
            return;
        L6:
            if (r6.contains(this.a.getWebEnvSettings().url) == true) goto L8;
            return;
        L8:
            if (com.yy.hiyo.app.web.preload.c.a() == false) goto L10;
            m.l("WEB_StatHelper", "load url finish: %s, cosumeTime:%s", new Object[]{this.a.getWebEnvSettings().url, String.valueOf(System.currentTimeMillis() - this.a.getWebEnvSettings().statParams.startLoadPageTime)});
        L10:
            C1046c r7 = c.a(this.a);
            if (r7 == null) goto L17;
            r7.c();
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
            if (com.yy.hiyo.app.web.preload.c.a() == false) goto L5;
            m.l("WEB_StatHelper", "load url start: %s", new Object[]{this.a.getWebEnvSettings().url});
        L5:
            C1046c r4 = c.a(this.a);
            if (r4 == null) goto L9;
            r4.d();
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onReceivedError(WebView r3, int r4, String r5, String r6) {
            m.l("WEB_StatHelper", "load url error: %s, errorCode: %d, description: %s, failingUrl: %s", new Object[]{this.a.getWebEnvSettings().url, Integer.valueOf(r4), r5, r6});
            C1046c r7 = c.a(this.a);
            if (r7 == null) goto L6;
            r7.b(r4);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
            Object[] r6 = new Object[3];
            r6[0] = this.a.getWebEnvSettings().url;
            if (r4 != null) goto L5;
            Object r7 = "";
        L6:
            r6[1] = r7;
            if (r5 != null) goto L9;
            int r0 = -1;
        L10:
            r6[2] = Integer.valueOf(r0);
            m.l("WEB_StatHelper", "load url httperror: %s, reqUrl: %s, code: %d", r6);
            C1046c r8 = c.a(this.a);
            if (r8 == null) goto L17;
            if (r5 == null) goto L14;
            int r9 = r5.getStatusCode();
        L15:
            r8.b(r9);
            return;
        L14:
            r9 = 400;
            goto L15
        L17:
            return;
        L9:
            r0 = r5.getStatusCode();
            goto L10
        L5:
            r7 = r4.getUrl();
            goto L6
        }
    }

    class b extends u.i {
        final /* synthetic */ C1046c a;

        b(C1046c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            long r0 = SystemClock.uptimeMillis();
            C1046c r2 = this.a;
            long r1 = r0 - r2.b;
            String[] r3 = r2.d.split("\\?", 2);
            int r4 = 0;
            if (r3 != null) goto L5;
        L8:
            String r5 = "";
        L10:
            if (r5.startsWith("http://") == false) goto L14;
            int r6 = 7;
        L12:
            r5 = r5.substring(r6);
        L16:
            HashMap r7 = new HashMap(1);
            if (this.a.f == false) goto L19;
            String r8 = "1";
        L20:
            r7.put("is_from_deeplink", r8);
            if (this.a.e == false) goto L25;
            String r9 = "hyWebviewUseCache/" + r5;
            long r10 = (int) r1;
            int r11 = this.a.c;
            if (r11 == 200) goto L29;
        L28:
            r4 = r11;
        L29:
            com.yy.yylite.commonbase.hiido.i.J(r9, r10, String.valueOf(r4), r7);
            return;
        L25:
            r9 = "hyWebview/" + r5;
            r10 = (int) r1;
            r11 = this.a.c;
            if (r11 != 200) goto L28;
        L19:
            r8 = "0";
            goto L20
        L14:
            if (r5.startsWith("https://") == false) goto L16;
            r6 = 8;
            goto L12
        L5:
            if (r3.length <= 0) goto L8;
            r5 = r3[0];
            goto L10
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.c$c, reason: collision with other inner class name */
    private static class C1046c {
        public WeakReference<IWebBusinessHandler> a;
        public long b;
        public int c;
        public String d;
        public boolean e;
        public boolean f;

        C1046c(IWebBusinessHandler r4) {
            this.c = -1;
            this.d = "";
            this.a = new WeakReference(r4);
            this.b = SystemClock.uptimeMillis();
            if (r4 == null) goto L9;
            String r1 = r4.getWebEnvSettings().url;
            this.d = r1;
            if (r1 != null) goto L7;
            this.d = "";
        L7:
            this.f = r4.getWebEnvSettings().isFromDeepLink;
            return;
        }

        public void a() {
            this.c = 300;
            c.b(this);
        }

        public void b(int r3) {
            if (r3 > 0) goto L4;
        L7:
            this.c = 400;
        L8:
            this.c = r3;
            m.l("WEB_StatHelper", "onError %d", new Object[]{Integer.valueOf(r3)});
            return;
        L4:
            if (r3 == 200) goto L8;
            if (r3 == 300) goto L8;
            goto L7
        }

        public void c() {
            this.c = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
            c.b(this);
        }

        public void d() {
            this.c = 100111;
        }
    }

    static /* synthetic */ C1046c a(IWebBusinessHandler r0) {
        return c(r0);
    }

    static /* synthetic */ void b(C1046c r0) {
        f(r0);
    }

    private static synchronized C1046c c(IWebBusinessHandler r4) {
        monitor-enter(c.class);
        ArrayList<C1046c> r1 = a;     // Catch: Throwable -> L20
        if (r1 == null) goto L18;
        if (r1.size() <= 0) goto L18;
        Iterator<C1046c> r2 = a.iterator();     // Catch: Throwable -> L20
    L10:
        if (r2.hasNext() == false) goto L18;
        C1046c r3 = r2.next();     // Catch: Throwable -> L20
        WeakReference<IWebBusinessHandler> r5 = r3.a;     // Catch: Throwable -> L20
        if (r5 == null) goto L10;
        if (r5.get() != r4) goto L10;
        monitor-exit(c.class);
        return r3;
    L18:
        monitor-exit(c.class);
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    public static synchronized void d(IWebBusinessHandler r6) {
        monitor-enter(c.class);
        if (r6 != null) goto L25;
    L23:
        monitor-exit(c.class);
        return;
    L25:
    L20:
        th = move-exception;
        throw th;
    L6:
        if (r6.getWebEnvSettings() == null) goto L23;
        if (com.yy.hiyo.app.web.preload.c.a() == false) goto L12;
        m.l("WEB_StatHelper", "load url created:%s", new Object[]{r6.getWebEnvSettings().url});     // Catch: Throwable -> L20
    L12:
        if (a != null) goto L15;
        a = new ArrayList(3);     // Catch: Throwable -> L20
    L15:
        if (b != null) goto L17;
        b = new HashMap(3);     // Catch: Throwable -> L20
    L17:
        a r1 = new a(r6);     // Catch: Throwable -> L20
        b.put(r6, r1);     // Catch: Throwable -> L20
        C1046c r2 = new C1046c(r6);     // Catch: Throwable -> L20
        r2.e = r6.isUseCacheWeb();     // Catch: Throwable -> L20
        a.add(r2);     // Catch: Throwable -> L20
        r6.addWebViewListener(r1);     // Catch: Throwable -> L20
        monitor-exit(c.class);
    }

    public static synchronized void e(IWebBusinessHandler r6) {
        monitor-enter(c.class);
        if (r6 != null) goto L32;
    L30:
        monitor-exit(c.class);
        return;
    L32:
    L27:
        th = move-exception;
        throw th;
    L6:
        if (r6.getWebEnvSettings() == null) goto L30;
        if (com.yy.hiyo.app.web.preload.c.a() == false) goto L11;
        m.l("WEB_StatHelper", "load url destroy:%s", new Object[]{r6.getWebEnvSettings().url});     // Catch: Throwable -> L27
    L11:
        HashMap<IWebBusinessHandler, WebBusinessHandlerCallback> r1 = b;     // Catch: Throwable -> L27
        if (r1 != null) goto L14;
    L19:
        C1046c r7 = c(r6);     // Catch: Throwable -> L27
        if (r7 != null) goto L22;
    L25:
        monitor-exit(c.class);
        return;
    L22:
        if (r7.c == 200) goto L24;
        r7.a();     // Catch: Throwable -> L27
    L24:
        a.remove(r7);     // Catch: Throwable -> L27
        goto L25
    L14:
        if (r1.size() <= 0) goto L19;
        WebBusinessHandlerCallback r2 = b.get(r6);     // Catch: Throwable -> L27
        if (r2 == null) goto L18;
        r6.removeWebViewListener(r2);     // Catch: Throwable -> L27
    L18:
        b.remove(r6);     // Catch: Throwable -> L27
        goto L19
    }

    private static void f(C1046c r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (p1.E(r3.d) == false) goto L7;
        return;
    L7:
        if (com.yy.hiyo.app.web.preload.c.a() == false) goto L9;
        m.l("WEB_StatHelper", "report item, url:%s, code:%d, isFromDeepLink:%b", new Object[]{r3.d, Integer.valueOf(r3.c), Boolean.valueOf(r3.f)});
    L9:
        a.remove(r3);
        u.q(new b(r3));
    }
}
