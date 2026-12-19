package com.hiyo.webviewx;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebViewClient;
import androidx.webkit.WebViewFeature;
import com.hiyo.webviewx.internal.NullableWebView;
import com.hiyo.webviewx.internal.reuse.WebViewReuseManager;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class WebViewX extends NullableWebView implements com.hiyo.webviewx.a {

    @NotNull
    public static final a k = null;

    @SuppressLint({"StaticFieldLeak"})
    private static com.hiyo.webviewx.b l;

    @SuppressLint({"StaticFieldLeak"})
    private static WebViewReuseManager m;

    @NotNull
    private static com.hiyo.webviewx.b.i n;
    private static int o;

    @NotNull
    private final com.hiyo.webviewx.b.i a;

    @Nullable
    private com.hiyo.webviewx.internal.interception.a b;

    @Nullable
    private com.hiyo.webviewx.a.InterfaceC0517a c;

    @Nullable
    private b d;

    @Nullable
    private WebViewClient f;

    @NotNull
    private final com.hiyo.webviewx.internal.wrapper.a g;

    @NotNull
    private final AtomicBoolean h;

    @NotNull
    private final AtomicInteger i;

    @NotNull
    private String j;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean a(a r0) {
            return r0.c();
        }

        private final boolean c() {
            if (WebViewX.d() == null) goto L5;
            return true;
        L5:
            return false;
        }

        @JvmStatic
        public final synchronized int b() {
            monitor-enter(this);
        L15:
            th = move-exception;
            throw th;
        L4:
            if (c() == true) goto L9;
            com.hiyo.webviewx.b.i.a.a(WebViewX.b(), "WebViewX", "cacheWebViewCount: uninitialized", null, 4, null);     // Catch: Throwable -> L15
            monitor-exit(this);
            return 0;
        L9:
            WebViewReuseManager r0 = WebViewX.c();     // Catch: Throwable -> L15
            if (r0 != null) goto L12;
            Intrinsics.x("reuseManager");     // Catch: Throwable -> L15
            r0 = null;
        L12:
            int r1 = r0.a();     // Catch: Throwable -> L15
            monitor-exit(this);
            return r1;
        }

        @JvmStatic
        public final synchronized int d() {
            monitor-enter(this);
            int r0 = WebViewX.e();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        @JvmStatic
        public final synchronized void e(@NotNull com.hiyo.webviewx.b r8) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r8, "config");     // Catch: Throwable -> L11
            if (c() == false) goto L8;
            com.hiyo.webviewx.b.i.a.a(WebViewX.b(), "WebViewX", "Cannot be initialized repeatedly.", null, 4, null);     // Catch: Throwable -> L11
            monitor-exit(this);
            return;
        L8:
            WebViewX.i(r8);     // Catch: Throwable -> L11
            WebViewX.h(new WebViewReuseManager(r8));     // Catch: Throwable -> L11
            WebViewX.g(r8.i());     // Catch: Throwable -> L11
            monitor-exit(this);
            return;
        L11:
            th = move-exception;
            throw th;
        }

        @JvmStatic
        @Nullable
        public final synchronized WebViewX f() {
            monitor-enter(this);
            WebViewReuseManager r1 = null;
            if (c() == true) goto L8;
            com.hiyo.webviewx.b.i.a.a(WebViewX.b(), "WebViewX", "obtainWebView: uninitialized", null, 4, null);     // Catch: Throwable -> L15
            monitor-exit(this);
            return null;
        L8:
            WebViewReuseManager r0 = WebViewX.c();     // Catch: Throwable -> L15
            if (r0 != null) goto L11;
            Intrinsics.x("reuseManager");     // Catch: Throwable -> L15
        L12:
            WebViewX r2 = r1.c();     // Catch: Throwable -> L15
            monitor-exit(this);
            return r2;
        L11:
            r1 = r0;
        L15:
            th = move-exception;
            throw th;
        }

        @JvmStatic
        public final synchronized void g(int r8) {
            monitor-enter(this);
        L14:
            th = move-exception;
            throw th;
        L4:
            if (c() == true) goto L8;
            com.hiyo.webviewx.b.i.a.a(WebViewX.b(), "WebViewX", "purgeCacheWebView: uninitialized", null, 4, null);     // Catch: Throwable -> L14
            monitor-exit(this);
            return;
        L8:
            WebViewReuseManager r0 = WebViewX.c();     // Catch: Throwable -> L14
            if (r0 != null) goto L11;
            Intrinsics.x("reuseManager");     // Catch: Throwable -> L14
            r0 = null;
        L11:
            r0.d(r8);     // Catch: Throwable -> L14
            monitor-exit(this);
        }

        @JvmStatic
        public final synchronized void h(int r8) {
            monitor-enter(this);
        L14:
            th = move-exception;
            throw th;
        L4:
            if (c() == true) goto L8;
            com.hiyo.webviewx.b.i.a.a(WebViewX.b(), "WebViewX", "updateReuseMaxCount: uninitialized", null, 4, null);     // Catch: Throwable -> L14
            monitor-exit(this);
            return;
        L8:
            WebViewReuseManager r0 = WebViewX.c();     // Catch: Throwable -> L14
            if (r0 != null) goto L11;
            Intrinsics.x("reuseManager");     // Catch: Throwable -> L14
            r0 = null;
        L11:
            r0.f(r8);     // Catch: Throwable -> L14
            monitor-exit(this);
        }
    }

    @Metadata
    public interface b {
        void onStartIntercepting();
    }

    @Metadata
    public static final class c implements b {
        final /* synthetic */ WebViewX a;

        c(WebViewX r1) {
            this.a = r1;
        }

        @Override // com.hiyo.webviewx.WebViewX.b
        public void onStartIntercepting() {
            b r0 = WebViewX.a(this.a);
            if (r0 == null) goto L6;
            r0.onStartIntercepting();
            return;
        }
    }

    static {
        k = new a(null);
        n = new com.hiyo.webviewx.b.e();
    }

    @JvmOverloads
    public WebViewX(@NotNull Context r7, @Nullable AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8);
        a r9 = k;
        com.hiyo.webviewx.b r1 = null;
        if (a.a(r9) == false) goto L8;
        com.hiyo.webviewx.b r10 = l;
        if (r10 != null) goto L7;
        Intrinsics.x("useConfig");
        r10 = null;
    L7:
        com.hiyo.webviewx.b.i r11 = r10.i();
    L9:
        this.a = r11;
        com.hiyo.webviewx.internal.wrapper.a r2 = new com.hiyo.webviewx.internal.wrapper.a(r11);
        super.setWebViewClient(r2);
        this.g = r2;
        this.h = new AtomicBoolean(false);
        this.i = new AtomicInteger(0);
        o++;
        if (a.a(r9) == false) goto L29;
        com.hiyo.webviewx.b r3 = l;
        if (r3 != null) goto L14;
        Intrinsics.x("useConfig");
        r3 = null;
    L14:
        com.hiyo.webviewx.internal.wrapper.a.b(r2, new com.hiyo.webviewx.internal.robust.a(r3, new AnonymousClass1(this)), false, 2, null);
        com.hiyo.webviewx.b r12 = l;
        if (r12 != null) goto L18;
        Intrinsics.x("useConfig");
        r12 = null;
    L18:
        if (r12.e() == false) goto L29;
    L27:
        e = move-exception;
        e.printStackTrace();
        goto L29
    L20:
        if (WebViewFeature.a("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE") == false) goto L29;
        r11.info("WebViewX", "setWebViewRenderProcessClient");     // Catch: Exception -> L27
        com.hiyo.webviewx.b r13 = l;     // Catch: Exception -> L27
        if (r13 != null) goto L24;
        Intrinsics.x("useConfig");     // Catch: Exception -> L27
    L25:
        androidx.webkit.c.j(this, new com.hiyo.webviewx.internal.report.c(r1));     // Catch: Exception -> L27
        goto L29
    L24:
        r1 = r13;
    L29:
        String r14 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r14, "randomUUID().toString()");
        this.j = r14;
        return;
    L8:
        r11 = new com.hiyo.webviewx.b.e();
        goto L9
    }

    public /* synthetic */ WebViewX(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ b a(WebViewX r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.hiyo.webviewx.b.i b() {
        return n;
    }

    public static final /* synthetic */ WebViewReuseManager c() {
        return m;
    }

    public static final /* synthetic */ com.hiyo.webviewx.b d() {
        return l;
    }

    public static final /* synthetic */ int e() {
        return o;
    }

    public static final /* synthetic */ com.hiyo.webviewx.a.InterfaceC0517a f(WebViewX r0) {
        return r0.c;
    }

    public static final /* synthetic */ void g(com.hiyo.webviewx.b.i r0) {
        n = r0;
    }

    @JvmStatic
    public static final synchronized int getWebViewCount() {
        monitor-enter(WebViewX.class);
        int r1 = k.d();     // Catch: Throwable -> L7
        monitor-exit(WebViewX.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static final /* synthetic */ void h(WebViewReuseManager r0) {
        m = r0;
    }

    public static final /* synthetic */ void i(com.hiyo.webviewx.b r0) {
        l = r0;
    }

    private final synchronized void j(String r8) {
        monitor-enter(this);
        this.a.info("WebViewX", "beforeLoadUrl: url = " + r8);     // Catch: Throwable -> L21
        if (r8 != null) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (a.a(k) == true) goto L12;
        com.hiyo.webviewx.b.i.a.a(this.a, "WebViewX", "beforeLoadUrl: uninitialized", null, 4, null);     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L12:
        com.hiyo.webviewx.internal.interception.a r0 = this.b;     // Catch: Throwable -> L21
        if (r0 == null) goto L15;
        this.g.c(r0);     // Catch: Throwable -> L21
    L15:
        com.hiyo.webviewx.b r1 = l;     // Catch: Throwable -> L21
        if (r1 != null) goto L18;
        Intrinsics.x("useConfig");     // Catch: Throwable -> L21
        r1 = null;
    L18:
        com.hiyo.webviewx.internal.interception.a r2 = new com.hiyo.webviewx.internal.interception.a(this, r8, r1, new c(this));     // Catch: Throwable -> L21
        this.b = r2;     // Catch: Throwable -> L21
        com.hiyo.webviewx.internal.wrapper.a.b(this.g, r2, false, 2, null);     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L21:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        super.destroy();
        o--;
        if (this.h.compareAndSet(false, true) == false) goto L6;
        this.a.info("WebViewX", "The WebView has been destroyed");
        return;
    }

    @NotNull
    public final String getInternalUUID$library_release() {
        return this.j;
    }

    @Override // com.hiyo.webviewx.a
    public boolean isDestroy() {
        return this.h.get();
    }

    @Override // com.hiyo.webviewx.a
    public boolean isReused() {
        if (this.i.get() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void k() {
        this.g.d(null);
        this.f = null;
    }

    public final int l() {
        return this.i.incrementAndGet();
    }

    @Override // com.hiyo.webviewx.internal.NullableWebView, android.webkit.WebView
    public void loadUrl(@Nullable String r1) {
        j(r1);
        super.loadUrl(r1);
    }

    @Override // com.hiyo.webviewx.internal.NullableWebView, android.webkit.WebView
    public void loadUrl(@Nullable String r1, @Nullable Map<String, String> r2) {
        j(r1);
        super.loadUrl(r1, r2);
    }

    public final boolean m() {
        if (a.a(k) == true) goto L6;
        com.hiyo.webviewx.b.i.a.a(this.a, "WebViewX", "recycle: uninitialized", null, 4, null);
        return false;
    L6:
        WebViewReuseManager r0 = m;
        if (r0 != null) goto L10;
        Intrinsics.x("reuseManager");
        r0 = null;
    L10:
        return r0.e(this);
    }

    public final int n() {
        return this.i.get();
    }

    public final void o() {
        String r0 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r0, "randomUUID().toString()");
        this.j = r0;
    }

    public final synchronized void setInterceptionListener(@NotNull b r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "listener");     // Catch: Throwable -> L6
        this.d = r2;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void setInternalUUID$library_release(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    @Override // com.hiyo.webviewx.internal.NullableWebView, android.webkit.WebView
    public void setWebViewClient(@Nullable WebViewClient r2) {
        if (Intrinsics.c(this.f, r2) == false) goto L5;
        return;
    L5:
        this.f = r2;
        if (r2 == null) goto L9;
        this.g.d(r2);
        return;
    }

    @Override // com.hiyo.webviewx.a
    public synchronized void setWebViewCrashListener(@Nullable com.hiyo.webviewx.a.InterfaceC0517a r1) {
        monitor-enter(this);
        this.c = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View
    @NotNull
    public String toString() {
        String r0 = super.toString();
        Intrinsics.checkNotNullExpressionValue(r0, "super.toString()");
        return r0;
    }
}
