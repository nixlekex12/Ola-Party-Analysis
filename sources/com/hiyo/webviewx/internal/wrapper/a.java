package com.hiyo.webviewx.internal.wrapper;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.widget.c;
import com.google.android.gms.internal.ads.j;
import com.google.android.gms.internal.ads.k;
import com.google.android.gms.internal.ads.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a extends WebViewClient {

    @NotNull
    private static final C0528a d = null;

    @NotNull
    private final com.hiyo.webviewx.b.i a;

    @Nullable
    private WebViewClient b;

    @NotNull
    private final List<b> c;

    /* JADX INFO: renamed from: com.hiyo.webviewx.internal.wrapper.a$a, reason: collision with other inner class name */
    @Metadata
    private static final class C0528a {
        private C0528a() {
        }

        public /* synthetic */ C0528a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface b {

        /* JADX INFO: renamed from: com.hiyo.webviewx.internal.wrapper.a$b$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0529a {
            @NotNull
            public static WebResourceResponse a(@NotNull b r0, @Nullable WebView r1, @Nullable WebResourceRequest r2, @NotNull WebResourceResponse r3) {
                Intrinsics.checkNotNullParameter(r3, "response");
                return r3;
            }

            public static void b(@NotNull b r0, @Nullable WebView r1, @Nullable String r2) {
            }

            public static void c(@NotNull b r0, @Nullable WebView r1, @Nullable String r2, @Nullable Bitmap r3) {
            }

            public static void d(@NotNull b r0, @Nullable WebView r1, @Nullable WebResourceRequest r2, @Nullable WebResourceError r3) {
            }

            public static void e(@NotNull b r0, @Nullable WebView r1, @Nullable WebResourceRequest r2, @Nullable WebResourceResponse r3) {
            }

            public static boolean f(@NotNull b r0, @Nullable WebView r1, @Nullable RenderProcessGoneDetail r2) {
                return false;
            }

            @Nullable
            public static WebResourceResponse g(@NotNull b r0, @Nullable WebView r1, @Nullable WebResourceRequest r2) {
                return null;
            }
        }

        boolean a(@Nullable WebView r1, @Nullable RenderProcessGoneDetail r2);

        @NotNull
        WebResourceResponse b(@Nullable WebView r1, @Nullable WebResourceRequest r2, @NotNull WebResourceResponse r3);

        void c(@Nullable WebView r1, @Nullable WebResourceRequest r2, @Nullable WebResourceError r3);

        void onPageFinished(@Nullable WebView r1, @Nullable String r2);

        void onPageStarted(@Nullable WebView r1, @Nullable String r2, @Nullable Bitmap r3);

        void onReceivedHttpError(@Nullable WebView r1, @Nullable WebResourceRequest r2, @Nullable WebResourceResponse r3);

        @Nullable
        WebResourceResponse shouldInterceptRequest(@Nullable WebView r1, @Nullable WebResourceRequest r2);
    }

    static {
        d = new C0528a(null);
    }

    public a(@NotNull com.hiyo.webviewx.b.i r2) {
        Intrinsics.checkNotNullParameter(r2, "logger");
        this.a = r2;
        this.c = new ArrayList();
    }

    public static /* synthetic */ void b(a r0, b r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.a(r1, r2);
    }

    public final void a(@NotNull b r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        List<b> r0 = this.c;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.c.contains(r3) == false) goto L8;
        monitor-exit(r0);
        return;
    L8:
        if (r4 == false) goto L10;
        this.c.add(0, r3);     // Catch: Throwable -> L13
        Unit r5 = Unit.a;     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);
        return;
    L10:
        this.c.add(r3);     // Catch: Throwable -> L13
        goto L11
    }

    public final void c(@NotNull b r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        List<b> r0 = this.c;
        monitor-enter(r0);
        this.c.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void d(@Nullable WebViewClient r1) {
        this.b = r1;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(@Nullable WebView r2, @Nullable String r3, boolean r4) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L6;
        r0.doUpdateVisitedHistory(r2, r3, r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(@Nullable WebView r2, @Nullable Message r3, @Nullable Message r4) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L5;
        r0.onFormResubmission(r2, r3, r4);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onFormResubmission(r2, r3, r4);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(@Nullable WebView r2, @Nullable String r3) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L6;
        r0.onLoadResource(r2, r3);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(@Nullable WebView r3, @Nullable String r4) {
        if (Build.VERSION.SDK_INT >= 23) goto L6;
        super.onPageCommitVisible(r3, r4);
        return;
    L6:
        WebViewClient r0 = this.b;
        if (r0 == null) goto L10;
        j.a(r0, r3, r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(@Nullable WebView r4, @Nullable String r5) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L5;
        r0.onPageFinished(r4, r5);
    L5:
        List<b> r1 = this.c;
        monitor-enter(r1);
        List r2 = r.U0(this.c);     // Catch: Throwable -> L14
        Unit r3 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r1);
        Iterator r6 = r2.iterator();
    L11:
        if (r6.hasNext() == false) goto L13;
        ((b) r6.next()).onPageFinished(r4, r5);
        goto L11
    L13:
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(@Nullable WebView r4, @Nullable String r5, @Nullable Bitmap r6) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L5;
        r0.onPageStarted(r4, r5, r6);
    L5:
        List<b> r1 = this.c;
        monitor-enter(r1);
        List r2 = r.U0(this.c);     // Catch: Throwable -> L14
        Unit r3 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r1);
        Iterator r7 = r2.iterator();
    L11:
        if (r7.hasNext() == false) goto L13;
        ((b) r7.next()).onPageStarted(r4, r5, r6);
        goto L11
    L13:
        return;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(@Nullable WebView r2, @Nullable ClientCertRequest r3) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L5;
        r0.onReceivedClientCertRequest(r2, r3);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onReceivedClientCertRequest(r2, r3);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@Nullable WebView r2, int r3, @Nullable String r4, @Nullable String r5) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L6;
        r0.onReceivedError(r2, r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@Nullable WebView r4, @Nullable WebResourceRequest r5, @Nullable WebResourceError r6) {
        if (Build.VERSION.SDK_INT >= 23) goto L6;
        super.onReceivedError(r4, r5, r6);
        return;
    L6:
        WebViewClient r0 = this.b;
        if (r0 == null) goto L9;
        com.bytedance.sdk.component.widget.b.a(r0, r4, r5, r6);
    L9:
        List<b> r1 = this.c;
        monitor-enter(r1);
        List r2 = r.U0(this.c);     // Catch: Throwable -> L18
        Unit r3 = Unit.a;     // Catch: Throwable -> L18
        monitor-exit(r1);
        Iterator r7 = r2.iterator();
    L15:
        if (r7.hasNext() == false) goto L17;
        ((b) r7.next()).c(r4, r5, r6);
        goto L15
    L17:
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(@Nullable WebView r2, @Nullable HttpAuthHandler r3, @Nullable String r4, @Nullable String r5) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L5;
        r0.onReceivedHttpAuthRequest(r2, r3, r4, r5);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onReceivedHttpAuthRequest(r2, r3, r4, r5);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(@Nullable WebView r4, @Nullable WebResourceRequest r5, @Nullable WebResourceResponse r6) {
        if (Build.VERSION.SDK_INT >= 23) goto L6;
        super.onReceivedHttpError(r4, r5, r6);
        return;
    L6:
        WebViewClient r0 = this.b;
        if (r0 == null) goto L9;
        c.a(r0, r4, r5, r6);
    L9:
        List<b> r1 = this.c;
        monitor-enter(r1);
        List r2 = r.U0(this.c);     // Catch: Throwable -> L18
        Unit r3 = Unit.a;     // Catch: Throwable -> L18
        monitor-exit(r1);
        Iterator r7 = r2.iterator();
    L15:
        if (r7.hasNext() == false) goto L17;
        ((b) r7.next()).onReceivedHttpError(r4, r5, r6);
        goto L15
    L17:
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(@Nullable WebView r2, @Nullable String r3, @Nullable String r4, @Nullable String r5) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L6;
        r0.onReceivedLoginRequest(r2, r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(@Nullable WebView r2, @Nullable SslErrorHandler r3, @Nullable SslError r4) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L5;
        r0.onReceivedSslError(r2, r3, r4);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onReceivedSslError(r2, r3, r4);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(@Nullable WebView r7, @Nullable RenderProcessGoneDetail r8) {
        com.hiyo.webviewx.b.i.a.a(this.a, "WebViewX.WCWrapper", "onRenderProcessGone: view = " + r7, null, 4, null);
        if (Build.VERSION.SDK_INT < 26) goto L5;
        WebViewClient r0 = this.b;
        if (r0 != null) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == false) goto L14;
        return true;
    L14:
        List<b> r2 = this.c;
        monitor-enter(r2);
        List r3 = r.U0(this.c);     // Catch: Throwable -> L25
        Unit r4 = Unit.a;     // Catch: Throwable -> L25
        monitor-exit(r2);
        Iterator r5 = r3.iterator();
    L20:
        if (r5.hasNext() == false) goto L24;
        if (((b) r5.next()).a(r7, r8) == false) goto L20;
        return true;
    L24:
        return false;
    L25:
        th = move-exception;
        throw th;
    L9:
        if (com.bytedance.sdk.component.widget.a.a(r0, r7, r8) != true) goto L11;
        r1 = true;
        goto L12
    L5:
        return super.onRenderProcessGone(r7, r8);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(@Nullable WebView r3, @Nullable WebResourceRequest r4, int r5, @Nullable SafeBrowsingResponse r6) {
        if (Build.VERSION.SDK_INT >= 27) goto L6;
        super.onSafeBrowsingHit(r3, r4, r5, r6);
        return;
    L6:
        WebViewClient r0 = this.b;
        if (r0 == null) goto L9;
        k.a(r0, r3, r4, r5, r6);
        Unit r1 = Unit.a;
    L10:
        if (r1 != null) goto L13;
        super.onSafeBrowsingHit(r3, r4, r5, r6);
        return;
    L13:
        return;
    L9:
        r1 = null;
        goto L10
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(@Nullable WebView r2, float r3, float r4) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L6;
        r0.onScaleChanged(r2, r3, r4);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(@Nullable WebView r2, @Nullable Message r3, @Nullable Message r4) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L5;
        r0.onTooManyRedirects(r2, r3, r4);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onTooManyRedirects(r2, r3, r4);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(@Nullable WebView r2, @Nullable KeyEvent r3) {
        WebViewClient r0 = this.b;
        if (r0 == null) goto L5;
        r0.onUnhandledKeyEvent(r2, r3);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onUnhandledKeyEvent(r2, r3);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@Nullable WebView r8, @Nullable WebResourceRequest r9) {
        List<b> r0 = this.c;
        monitor-enter(r0);
        List r1 = r.U0(this.c);     // Catch: Throwable -> L37
        Unit r2 = Unit.a;     // Catch: Throwable -> L37
        monitor-exit(r0);
        Result.a r3 = Result.Companion;     // Catch: Throwable -> L13
        WebViewClient r4 = this.b;     // Catch: Throwable -> L13
        if (r4 == null) goto L10;
        WebResourceResponse r5 = r4.shouldInterceptRequest(r8, r9);     // Catch: Throwable -> L13
    L11:
        Object r6 = Result.m826constructorimpl(r5);     // Catch: Throwable -> L13
    L15:
        Throwable r7 = Result.m829exceptionOrNullimpl(r6);
        if (r7 == null) goto L19;
        this.a.a("WebViewX.WCWrapper", "shouldInterceptRequest exception", r7);
    L19:
        if (Result.m832isFailureimpl(r6) == false) goto L21;
        r6 = null;
    L21:
        WebResourceResponse r10 = (WebResourceResponse) r6;
        if (r10 != null) goto L28;
        Iterator r11 = r1.iterator();
    L25:
        if (r11.hasNext() == false) goto L28;
        r10 = ((b) r11.next()).shouldInterceptRequest(r8, r9);
        if (r10 == null) goto L25;
    L28:
        if (r10 == null) goto L36;
        Iterator r12 = r1.iterator();
    L31:
        if (r12.hasNext() == false) goto L36;
        b r13 = (b) r12.next();
        if (r10 != null) goto L34;
        r10 = null;
        goto L31
    L34:
        r10 = r13.b(r8, r9, r10);
    L36:
        return r10;
    L10:
        r5 = null;
    L13:
        th = move-exception;
        Result.a r14 = Result.Companion;
        r6 = Result.m826constructorimpl(n.a(th));
    L37:
        th = move-exception;
        throw th;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@Nullable WebView r2, @Nullable String r3) {
        WebViewClient r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.shouldInterceptRequest(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(@Nullable WebView r2, @Nullable KeyEvent r3) {
        WebViewClient r0 = this.b;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.shouldOverrideKeyEvent(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView r3, @Nullable WebResourceRequest r4) {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        WebViewClient r0 = this.b;
        if (r0 != null) goto L11;
        return false;
    L11:
        return l.a(r0, r3, r4);
    L5:
        return super.shouldOverrideUrlLoading(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView r2, @Nullable String r3) {
        WebViewClient r0 = this.b;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.shouldOverrideUrlLoading(r2, r3);
    }
}
