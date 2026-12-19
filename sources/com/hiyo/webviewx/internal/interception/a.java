package com.hiyo.webviewx.internal.interception;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.hiyo.webviewx.WebViewX;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a implements com.hiyo.webviewx.internal.wrapper.a.b {

    @NotNull
    private static final C0525a h = null;
    private volatile boolean a;

    @NotNull
    private final com.hiyo.webviewx.b.i b;
    private final boolean c;

    @NotNull
    private final List<String> d;

    @NotNull
    private final List<String> e;

    @NotNull
    private final com.hiyo.webviewx.internal.report.b f;

    @NotNull
    private final RequestInterceptor g;

    /* JADX INFO: renamed from: com.hiyo.webviewx.internal.interception.a$a, reason: collision with other inner class name */
    @Metadata
    private static final class C0525a {
        private C0525a() {
        }

        public /* synthetic */ C0525a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new C0525a(null);
    }

    public a(@NotNull WebView r4, @NotNull String r5, @NotNull com.hiyo.webviewx.b r6, @NotNull WebViewX.b r7) {
        Intrinsics.checkNotNullParameter(r4, "webView");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r6, "config");
        Intrinsics.checkNotNullParameter(r7, "interceptionListener");
        this.a = r6.h().b();
        com.hiyo.webviewx.b.i r0 = r6.i();
        this.b = r0;
        this.c = r6.b();
        this.d = r6.h().h();
        this.e = r6.h().g();
        this.f = new com.hiyo.webviewx.internal.report.b(r6);
        RequestInterceptor r1 = new RequestInterceptor(r6);
        this.g = r1;
        if (this.a == false) goto L5;
        this.a = d(r5);
    L5:
        r0.info("WebViewX.IChecker", "checkEnableInterception: url = " + r5 + ", enableInterception = " + this.a);
        if (this.a == false) goto L9;
        r1.n(r4, r5);
        r7.onStartIntercepting();
        return;
    }

    private final boolean d(String r15) {
        if (r15.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return false;
    L8:
        Uri r1 = Uri.parse(r15);
        if (Intrinsics.c(r1.getScheme(), "http") == true) goto L14;
        if (Intrinsics.c(r1.getScheme(), "https") == true) goto L14;
        return false;
    L14:
        if ((!this.d.isEmpty()) == false) goto L72;
        Iterator<T> r2 = this.d.iterator();
    L16:
        Object r7 = null;
        if (r2.hasNext() == false) goto L37;
        Object r3 = r2.next();
        String r8 = (String) r3;
        Result.a r9 = Result.Companion;     // Catch: Throwable -> L21
        Object r10 = Result.m826constructorimpl(new Regex(r8));     // Catch: Throwable -> L21
    L23:
        Throwable r11 = Result.m829exceptionOrNullimpl(r10);
        if (r11 == null) goto L27;
        this.b.a("WebViewX.IChecker", "parse regex fail: " + r8, r11);
    L27:
        if (Result.m832isFailureimpl(r10) == false) goto L29;
        r10 = null;
    L29:
        Regex r12 = (Regex) r10;
        if (r12 != null) goto L33;
    L31:
        boolean r13 = false;
    L35:
        if (r13 == false) goto L16;
    L38:
        String r4 = (String) r3;
        if (r4 != null) goto L41;
        return false;
    L41:
        Iterator<T> r5 = this.e.iterator();
    L43:
        if (r5.hasNext() == false) goto L63;
        Object r14 = r5.next();
        String r16 = (String) r14;
        Result.a r17 = Result.Companion;     // Catch: Throwable -> L47
        Object r18 = Result.m826constructorimpl(new Regex(r16));     // Catch: Throwable -> L47
    L49:
        Throwable r19 = Result.m829exceptionOrNullimpl(r18);
        if (r19 == null) goto L53;
        this.b.a("WebViewX.IChecker", "parse regex fail: " + r16, r19);
    L53:
        if (Result.m832isFailureimpl(r18) == false) goto L55;
        r18 = null;
    L55:
        Regex r110 = (Regex) r18;
        if (r110 != null) goto L59;
    L57:
        boolean r20 = false;
    L61:
        if (r20 == false) goto L43;
        r7 = r14;
        goto L63
    L59:
        if (Regex.find$default(r110, r15, 0, 2, null) == null) goto L57;
        r20 = true;
    L47:
        th = move-exception;
        Result.a r111 = Result.Companion;
        r18 = Result.m826constructorimpl(n.a(th));
    L63:
        String r21 = (String) r7;
        if (this.c == false) goto L66;
        this.b.debug("WebViewX.IChecker", "checkEnableInterception: url = " + r15 + ", hitWhileList = " + r4 + ", hitBlackList = " + r21);
    L66:
        if (r21 != null) goto L68;
        return true;
    L68:
        if (r21.length() == 0) goto L88;
        return false;
    L88:
        return true;
    L33:
        if (Regex.find$default(r12, r15, 0, 2, null) == null) goto L31;
        r13 = true;
    L21:
        th = move-exception;
        Result.a r112 = Result.Companion;
        r10 = Result.m826constructorimpl(n.a(th));
        goto L23
    L37:
        r3 = null;
        goto L38
    L72:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    public boolean a(@Nullable WebView r1, @Nullable RenderProcessGoneDetail r2) {
        return com.hiyo.webviewx.internal.wrapper.a.b.C0529a.f(this, r1, r2);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    @NotNull
    public WebResourceResponse b(@Nullable WebView r2, @Nullable WebResourceRequest r3, @NotNull WebResourceResponse r4) {
        Intrinsics.checkNotNullParameter(r4, "response");
        if (this.a == true) goto L5;
        return r4;
    L5:
        return this.g.q(r2, r3, r4);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    public void c(@Nullable WebView r2, @Nullable WebResourceRequest r3, @Nullable WebResourceError r4) {
        if (this.a == true) goto L6;
        this.f.c(r2, r3, r4);
        return;
    L6:
        this.g.t(r2, r3, r4);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    public void onPageFinished(@Nullable WebView r2, @Nullable String r3) {
        if (this.a == true) goto L6;
        this.f.a(r2, r3);
        return;
    L6:
        this.g.r(r2, r3);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    public void onPageStarted(@Nullable WebView r2, @Nullable String r3, @Nullable Bitmap r4) {
        if (this.a == true) goto L6;
        this.f.b(r2, r3, r4);
        return;
    L6:
        this.g.s(r2, r3, r4);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    public void onReceivedHttpError(@Nullable WebView r2, @Nullable WebResourceRequest r3, @Nullable WebResourceResponse r4) {
        if (this.a == true) goto L6;
        this.f.d(r2, r3, r4);
        return;
    L6:
        this.g.u(r2, r3, r4);
    }

    @Override // com.hiyo.webviewx.internal.wrapper.a.b
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@Nullable WebView r2, @Nullable WebResourceRequest r3) {
        if (this.a == true) goto L7;
        return this.f.e(r2, r3);
    L7:
        return this.g.v(r2, r3);
    }
}
