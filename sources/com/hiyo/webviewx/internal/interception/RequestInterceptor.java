package com.hiyo.webviewx.internal.interception;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.impl.adview.g0;
import com.applovin.impl.adview.h0;
import com.applovin.mediation.MaxErrorCodes;
import com.hiyo.webviewx.internal.e;
import com.hiyo.webviewx.internal.error.BusinessErrorCode;
import com.hiyo.webviewx.internal.error.ErrorDomain;
import com.hiyo.webviewx.internal.error.HttpErrorCode;
import com.hiyo.webviewx.internal.report.event.PageEvent;
import com.hiyo.webviewx.internal.report.event.ResourceErrorEvent;
import com.hiyo.webviewx.internal.report.event.ResourceRequestEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.o;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RequestInterceptor {

    @Deprecated
    @NotNull
    private static final String A = null;

    @Deprecated
    @NotNull
    private static final String B = null;

    @Deprecated
    @NotNull
    private static final String C = null;

    @Deprecated
    @NotNull
    private static final String D = null;

    @Deprecated
    @NotNull
    private static final String E = null;

    @NotNull
    private static final a w = null;

    @Deprecated
    @NotNull
    private static final String x = null;

    @Deprecated
    @NotNull
    private static final String y = null;

    @Deprecated
    @NotNull
    private static final String z = null;

    @NotNull
    private final com.hiyo.webviewx.b.g a;

    @NotNull
    private final Context b;

    @NotNull
    private final com.hiyo.webviewx.b.i c;
    private final boolean d;

    @NotNull
    private final com.hiyo.webviewx.b.f e;
    private final boolean f;
    private final long g;

    @NotNull
    private final String h;
    private final boolean i;
    private final int j;

    @NotNull
    private final List<String> k;

    @NotNull
    private final List<String> l;
    private final boolean m;
    private final boolean n;
    private final boolean o;

    @NotNull
    private final String p;

    @NotNull
    private final ConcurrentHashMap<String, c> q;

    @NotNull
    private final AtomicInteger r;

    @NotNull
    private final CopyOnWriteArraySet<String> s;

    @NotNull
    private final ConcurrentHashMap<String, Integer> t;

    @Nullable
    private PageEvent u;

    @NotNull
    private final AtomicBoolean v;

    @Metadata
    private static final class HookJavascriptInterface {

        @NotNull
        private final Function2<String, c, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        public HookJavascriptInterface(@NotNull Function2<? super String, ? super c, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "block");
            this.a = r2;
        }

        @JavascriptInterface
        public final void injectAjaxBody(@Nullable String r3, @Nullable String r4, @Nullable String r5) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r4 != null) goto L6;
            return;
        L6:
            if (r5 != null) goto L8;
            return;
        L8:
            this.a.invoke(r4, new c(r3, r5));
        }
    }

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private static final class b {

        @NotNull
        public static final a g = null;

        @NotNull
        private final ErrorDomain a;
        private final int b;

        @NotNull
        private final String c;

        @Nullable
        private final WebResourceResponse d;
        private final boolean e;

        @Nullable
        private final com.hiyo.webviewx.b.g.C0521b f;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            public static /* synthetic */ b b(a r0, ErrorDomain r1, int r2, String r3, int r4, Object r5) {
                if ((r4 & 4) == 0) goto L6;
                r3 = "";
            L6:
                return r0.a(r1, r2, r3);
            }

            public static /* synthetic */ b e(a r0, String r1, WebResourceResponse r2, com.hiyo.webviewx.b.g.C0521b r3, int r4, Object r5) {
                if ((r4 & 4) == 0) goto L6;
                r3 = null;
            L6:
                return r0.d(r1, r2, r3);
            }

            @NotNull
            public final b a(@NotNull ErrorDomain r9, int r10, @NotNull String r11) {
                Intrinsics.checkNotNullParameter(r9, "errorDomain");
                Intrinsics.checkNotNullParameter(r11, HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON);
                return new b(r9, r10, r11, null, false, null);
            }

            @NotNull
            public final b c(int r9, @NotNull String r10, @Nullable com.hiyo.webviewx.b.g.C0521b r11) {
                Intrinsics.checkNotNullParameter(r10, HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON);
                return new b(ErrorDomain.HTTP, r9, r10, null, false, r11);
            }

            @NotNull
            public final b d(@NotNull String r9, @NotNull WebResourceResponse r10, @Nullable com.hiyo.webviewx.b.g.C0521b r11) {
                Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON);
                Intrinsics.checkNotNullParameter(r10, "response");
                return new b(ErrorDomain.SUCCESS, 0, r9, r10, false, r11);
            }
        }

        static {
            g = new a(null);
        }

        public b(@NotNull ErrorDomain r2, int r3, @NotNull String r4, @Nullable WebResourceResponse r5, boolean r6, @Nullable com.hiyo.webviewx.b.g.C0521b r7) {
            Intrinsics.checkNotNullParameter(r2, "errorDomain");
            Intrinsics.checkNotNullParameter(r4, HiAnalyticsConstant.HaKey.BI_KEY_ERRORREASON);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        public final int a() {
            return this.b;
        }

        @NotNull
        public final ErrorDomain b() {
            return this.a;
        }

        @NotNull
        public final String c() {
            return this.c;
        }

        @Nullable
        public final com.hiyo.webviewx.b.g.C0521b d() {
            return this.f;
        }

        public final boolean e() {
            return this.e;
        }

        @Nullable
        public final WebResourceResponse f() {
            return this.d;
        }
    }

    @Metadata
    private static final class c {

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        public c(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r3, "body");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestIDBody(url=" + this.a + ", body=" + this.b + ')';
        }
    }

    static {
        w = new a(null);
        Locale r0 = Locale.ROOT;
        String r1 = "Origin".toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        x = r1;
        String r2 = "Access-Control-Request-Headers".toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        y = r2;
        String r3 = "Access-Control-Request-Method".toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        z = r3;
        String r4 = "Access-Control-Allow-Origin".toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        A = r4;
        String r5 = "Access-Control-Allow-Methods".toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        B = r5;
        String r6 = "Access-Control-Allow-Headers".toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        C = r6;
        String r7 = "Access-Control-Allow-Credentials".toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        D = r7;
        String r8 = "Access-Control-Expose-Headers".toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        E = r8;
    }

    public RequestInterceptor(@NotNull com.hiyo.webviewx.b r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        this.a = r4.g();
        this.b = r4.a();
        com.hiyo.webviewx.b.i r0 = r4.i();
        this.c = r0;
        this.d = r4.b();
        this.e = com.hiyo.webviewx.internal.report.a.a.a(r4.f(), r0);
        this.f = r4.c();
        this.g = r4.k();
        this.h = r4.j();
        this.i = r4.h().d();
        this.j = r4.h().e();
        this.k = r4.h().i();
        this.l = r4.h().a();
        this.m = r4.h().f();
        this.n = r4.d();
        this.o = r4.h().c();
        this.p = "text/html";
        this.q = new ConcurrentHashMap();
        this.r = new AtomicInteger(0);
        this.s = new CopyOnWriteArraySet();
        this.t = new ConcurrentHashMap();
        this.v = new AtomicBoolean(false);
    }

    public static final /* synthetic */ boolean a(RequestInterceptor r0) {
        return r0.d;
    }

    public static final /* synthetic */ AtomicBoolean b(RequestInterceptor r0) {
        return r0.v;
    }

    public static final /* synthetic */ com.hiyo.webviewx.b.i c(RequestInterceptor r0) {
        return r0.c;
    }

    public static final /* synthetic */ ConcurrentHashMap d(RequestInterceptor r0) {
        return r0.q;
    }

    private final boolean e(WebResourceRequest r15) {
        if (r15 == null) goto L81;
        Uri r16 = r15.getUrl();
        if (r16 == null) goto L82;
        String r17 = r16.toString();
        if (r17 != null) goto L10;
        return false;
    L10:
        if ((!this.k.isEmpty()) == false) goto L83;
        Iterator<T> r1 = this.k.iterator();
    L12:
        Object r7 = null;
        if (r1.hasNext() == false) goto L33;
        Object r3 = r1.next();
        String r8 = (String) r3;
        Result.a r9 = Result.Companion;     // Catch: Throwable -> L17
        Object r10 = Result.m826constructorimpl(new Regex(r8));     // Catch: Throwable -> L17
    L19:
        Throwable r11 = Result.m829exceptionOrNullimpl(r10);
        if (r11 == null) goto L23;
        this.c.a("WebViewX.RInterceptor", "parse regex fail: " + r8, r11);
    L23:
        if (Result.m832isFailureimpl(r10) == false) goto L25;
        r10 = null;
    L25:
        Regex r12 = (Regex) r10;
        if (r12 != null) goto L29;
    L27:
        boolean r13 = false;
    L31:
        if (r13 == false) goto L12;
    L34:
        String r4 = (String) r3;
        if (r4 != null) goto L37;
        return false;
    L37:
        Iterator<T> r2 = this.l.iterator();
    L39:
        if (r2.hasNext() == false) goto L59;
        Object r14 = r2.next();
        String r18 = (String) r14;
        Result.a r19 = Result.Companion;     // Catch: Throwable -> L43
        Object r110 = Result.m826constructorimpl(new Regex(r18));     // Catch: Throwable -> L43
    L45:
        Throwable r111 = Result.m829exceptionOrNullimpl(r110);
        if (r111 == null) goto L49;
        this.c.a("WebViewX.RInterceptor", "parse regex fail: " + r18, r111);
    L49:
        if (Result.m832isFailureimpl(r110) == false) goto L51;
        r110 = null;
    L51:
        Regex r112 = (Regex) r110;
        if (r112 != null) goto L55;
    L53:
        boolean r20 = false;
    L57:
        if (r20 == false) goto L39;
        r7 = r14;
        goto L59
    L55:
        if (Regex.find$default(r112, r17, 0, 2, null) == null) goto L53;
        r20 = true;
    L43:
        th = move-exception;
        Result.a r113 = Result.Companion;
        r110 = Result.m826constructorimpl(n.a(th));
    L59:
        String r21 = (String) r7;
        if (this.d == false) goto L62;
        this.c.debug("WebViewX.RInterceptor", "checkNeedIntercept: url = " + r17 + ", hitWhileList = " + r4 + ", hitBlackList = " + r21);
    L62:
        if (r21 != null) goto L64;
    L65:
        return true;
    L64:
        if (r21.length() == 0) goto L65;
        return false;
    L29:
        if (Regex.find$default(r12, r17, 0, 2, null) == null) goto L27;
        r13 = true;
    L17:
        th = move-exception;
        Result.a r114 = Result.Companion;
        r10 = Result.m826constructorimpl(n.a(th));
        goto L19
    L33:
        r3 = null;
        goto L34
    L83:
        return false;
    L82:
        return false;
    L81:
        return false;
    }

    private final String f(WebResourceError r3) {
        if (Build.VERSION.SDK_INT >= 23) goto L7;
        return "unknown error";
    L7:
        return "errorCode = " + g0.a(r3) + ", description = " + h0.a(r3);
    }

    private final String g(WebResourceRequest r5) {
        String r1 = "";
        if (Build.VERSION.SDK_INT >= 24) goto L5;
    L7:
        String r0 = "";
    L8:
        StringBuilder r2 = new StringBuilder();
        if (r5.isForMainFrame() == false) goto L11;
        r1 = "MainFrame ";
    L11:
        r2.append(r1);
        r2.append(r0);
        r2.append(r5.getMethod());
        r2.append(": ");
        r2.append(r5.getUrl());
        return r2.toString();
    L5:
        if (com.hiyo.webviewx.internal.interception.b.a(r5) == false) goto L7;
        r0 = "Redirect ";
        goto L8
    }

    private final String h(WebResourceResponse r3) {
        return r3.getStatusCode() + ": " + r3.getMimeType() + ", " + r3.getEncoding();
    }

    private final Map<String, String> i(WebResourceRequest r11) {
        Map<String, String> r0 = r11.getRequestHeaders();
        String r1 = null;
        if (r0 == null) goto L12;
        LinkedHashMap r2 = new LinkedHashMap(j0.d(r0.size()));
        Iterator<T> r3 = r0.entrySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L13;
        Map.Entry r4 = (Map.Entry) r3.next();
        String r5 = (String) r4.getKey();
        if (r5 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r5, "key");
        String r6 = r5.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
    L11:
        r2.put(r6, r4.getValue());
        goto L6
    L10:
        r6 = null;
    L13:
        if (r2 == null) goto L15;
        String r7 = (String) r2.get(x);
    L17:
        if (r7 != null) goto L19;
    L22:
        boolean r8 = true;
    L24:
        if (r8 == false) goto L26;
        r7 = "*";
    L26:
        if (r2 == null) goto L28;
        String r9 = (String) r2.get(y);
    L29:
        if (r9 != null) goto L31;
    L34:
        boolean r10 = true;
    L35:
        if (r10 == false) goto L38;
        r9 = "*";
    L38:
        if (this.d == false) goto L52;
        com.hiyo.webviewx.b.i r12 = this.c;
        StringBuilder r13 = new StringBuilder();
        r13.append("generateCorsHeaders: ");
        r13.append(g(r11));
        r13.append(" => origin = ");
        if (r2 == null) goto L42;
        String r14 = (String) r2.get(x);
    L43:
        r13.append(r14);
        r13.append(", Request-Headers = ");
        if (r2 == null) goto L46;
        String r15 = (String) r2.get(y);
    L47:
        r13.append(r15);
        r13.append(", Request-Method = ");
        if (r2 == null) goto L50;
        r1 = (String) r2.get(z);
    L50:
        r13.append(r1);
        r12.debug("WebViewX.RInterceptor", r13.toString());
        goto L52
    L46:
        r15 = null;
        goto L47
    L42:
        r14 = null;
    L52:
        return j0.k(new Pair[]{o.a(A, r7), o.a(B, "*"), o.a(C, r9), o.a(E, r9), o.a(D, "true")});
    L31:
        if (r9.length() == 0) goto L34;
        r10 = false;
        goto L35
    L28:
        r9 = null;
        goto L29
    L19:
        if (r7.length() == 0) goto L22;
        r8 = false;
        goto L24
    L15:
        r7 = null;
        goto L17
    L12:
        r2 = null;
        goto L13
    }

    private final void j(WebResourceResponse r7, WebResourceRequest r8) {
        if (this.o == true) goto L5;
        return;
    L5:
        LinkedHashMap r0 = new LinkedHashMap();
        if (r7.getResponseHeaders() == null) goto L22;
        Map<String, String> r1 = r7.getResponseHeaders();
        Intrinsics.checkNotNullExpressionValue(r1, "responseHeaders");
        LinkedHashMap r2 = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> r3 = r1.entrySet().iterator();
    L9:
        if (r3.hasNext() == false) goto L16;
        Map.Entry<String, String> r4 = r3.next();
        if (r4.getKey() == null) goto L13;
        boolean r5 = true;
    L14:
        if (r5 == false) goto L9;
        r2.put(r4.getKey(), r4.getValue());
        goto L9
    L13:
        r5 = false;
        goto L14
    L16:
        LinkedHashMap r6 = new LinkedHashMap(j0.d(r2.size()));
        Iterator r9 = r2.entrySet().iterator();
    L18:
        if (r9.hasNext() == false) goto L20;
        Map.Entry r10 = (Map.Entry) r9.next();
        Object r11 = r10.getKey();
        Intrinsics.checkNotNullExpressionValue(r11, "it.key");
        String r12 = ((String) r11).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        r6.put(r12, r10.getValue());
        goto L18
    L20:
        r0.putAll(r6);
    L22:
        if (this.d == false) goto L24;
        this.c.debug("WebViewX.RInterceptor", "handleCORS: " + g(r8) + " => Allow-Origin = " + r0.get(A) + ", Allow-Methods =" + r0.get(B) + ", Allow-Headers = " + r0.get(C) + ", Allow-Credentials = " + r0.get(D) + ", Expose-Headers = " + r0.get(E));
    L24:
        r0.putAll(i(r8));
        r7.setResponseHeaders(r0);
        r7.setStatusCodeAndReasonPhrase(r7.getStatusCode(), r7.getReasonPhrase());
    }

    private final WebResourceResponse k(WebResourceRequest r10) {
        if (this.o == true) goto L5;
        return null;
    L5:
        String r0 = r10.getMethod();
        if (r0 == null) goto L8;
        String r1 = r0.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
    L10:
        if (Intrinsics.c(r1, "options") == true) goto L13;
        return null;
    L13:
        return new WebResourceResponse("", "utf-8", MaxErrorCodes.NO_FILL, "ok", i(r10), new ByteArrayInputStream(new byte[0]));
    L8:
        r1 = null;
        goto L10
    }

    private final void l(WebView r12, WebResourceRequest r13, WebResourceResponse r14, WebResourceError r15) {
        if (r13 != null) goto L5;
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "handlingError: request is null", null, 4, null);
        return;
    L5:
        Uri r0 = r13.getUrl();
        if (r0 == null) goto L9;
        String r1 = r0.getHost();
        if (r1 == null) goto L9;
    L10:
        Uri r2 = r13.getUrl();
        if (r2 == null) goto L52;
        String r3 = r2.toString();
        if (r3 == null) goto L52;
        if (r14 == null) goto L20;
        Map<String, String> r4 = r14.getResponseHeaders();
        if (r4 != null) goto L19;
        r4 = j0.h();
    L19:
        boolean r5 = r4.containsKey("WebViewX-Version");
    L21:
        e r10 = e.a;
        new ResourceErrorEvent(r10.l(r12), r12, r5, r13, r15, r14).c(this.e);
        if (r5 == true) goto L26;
        this.c.info("WebViewX.RInterceptor", "handlingError: ignore errors for non-intercepting requests");
        return;
    L26:
        if (r13.isForMainFrame() == false) goto L36;
        if (this.r.get() != (-2)) goto L30;
        return;
    L30:
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "handlingError(fatal error): " + g(r13) + " -> main frame", null, 4, null);
        this.r.set(-2);
        if (this.i == false) goto L54;
        if (r12 == null) goto L55;
        r10.g(r12, new RequestInterceptor$handlingError$2(this));
        return;
    L55:
        return;
    L54:
        return;
    L36:
        if (r1.length() != 0) goto L38;
        boolean r16 = true;
    L39:
        if (r16 == false) goto L42;
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "handlingError: ignore requests with empty host", null, 4, null);
        return;
    L42:
        Integer r17 = this.t.get(r1);
        if (r17 != null) goto L45;
        r17 = 0;
    L45:
        int r18 = r17.intValue() + 1;
        this.t.put(r1, Integer.valueOf(r18));
        if (this.r.get() != (-2)) goto L49;
        return;
    L49:
        if (r18 <= this.j) goto L56;
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "handlingError(fatal error): " + g(r13) + " -> host error threshold", null, 4, null);
        this.r.set(-2);
        return;
    L56:
        return;
    L38:
        r16 = false;
        goto L39
    L20:
        r5 = this.s.contains(r3);
    L52:
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "handlingError: request url is null", null, 4, null);
        return;
    L9:
        r1 = "";
        goto L10
    }

    static /* synthetic */ void m(RequestInterceptor r1, WebView r2, WebResourceRequest r3, WebResourceResponse r4, WebResourceError r5, int r6, Object r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = null;
    L8:
        r1.l(r2, r3, r4, r5);
    }

    private final InputStream o(String r6) {
        if (r6.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L25;
        InputStream r1 = this.b.getAssets().open("webviewx_inject.js");
        Intrinsics.checkNotNullExpressionValue(r1, "context.assets.open(\"webviewx_inject.js\")");
        Charset r3 = kotlin.text.b.b;
        String r2 = TextStreamsKt.f(new InputStreamReader(r1, r3));
        if (r2.length() != 0) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == true) goto L23;
        Document r7 = org.jsoup.a.a(r6);
        if (r7.m1() == null) goto L21;
        r7.o1().k(true);
        Elements r5 = r7.z0("head");
        if (r5.size() <= 0) goto L19;
        r5.get(0).R0("<script type=\"text/javascript\">" + r2 + "</script>");
        String r8 = r7.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "doc.toString()");
        byte[] r9 = r8.getBytes(r3);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).getBytes(charset)");
        return new ByteArrayInputStream(r9);
    L19:
        throw new RuntimeException("head element size is zero");
    L21:
        throw new RuntimeException("documentType is null");
    L23:
        throw new RuntimeException("webviewx_inject.js invalid");
    L10:
        r4 = false;
        goto L11
    L25:
        throw new RuntimeException("response body string is empty");
    L5:
        r0 = false;
        goto L6
    }

    private final b p(WebView r23, WebResourceRequest r24) {
        if (e(r24) == true) goto L7;
        return b.a.b(b.g, ErrorDomain.BUSINESS, BusinessErrorCode.NOT_HIT_LIST.getValue(), null, 4, null);
    L7:
        if (this.r.get() == (-2)) goto L9;
        if (r24 == null) goto L12;
        WebResourceResponse r3 = k(r24);
    L13:
        boolean r0 = this.d;
        if (r3 == null) goto L19;
        if (r0 == false) goto L18;
        this.c.debug("WebViewX.RInterceptor", g(r24) + " -> mock preflight");
    L18:
        return b.a.e(b.g, "mock preflight", r3, null, 4, null);
    L19:
        if (r0 == false) goto L21;
        long r1 = System.currentTimeMillis();
    L22:
        long r11 = r1;
        if (r24 == null) goto L25;
        Pair<com.hiyo.webviewx.b.g.a, b> r2 = w(r24);
    L26:
        if (r2 == null) goto L120;
        com.hiyo.webviewx.b.g.a r4 = r2.getFirst();
        if (r4 == null) goto L120;
        Result.a r5 = Result.Companion;     // Catch: Throwable -> L32
        Object r6 = Result.m826constructorimpl(this.a.a(r4));     // Catch: Throwable -> L32
    L35:
        if (Result.m832isFailureimpl(r6) == false) goto L42;
        com.hiyo.webviewx.b.i r7 = this.c;
        StringBuilder r8 = new StringBuilder();
        r8.append("InterceptRequest failure: ");
        r8.append(g(r24));
        r8.append(" -> ");
        Throwable r9 = Result.m829exceptionOrNullimpl(r6);
        if (r9 == null) goto L39;
        String r10 = r9.getMessage();
    L40:
        r8.append(r10);
        r7.a("WebViewX.RInterceptor", r8.toString(), Result.m829exceptionOrNullimpl(r6));
        goto L42
    L39:
        r10 = null;
    L42:
        if (Result.m832isFailureimpl(r6) == false) goto L44;
        Object r12 = null;
    L45:
        com.hiyo.webviewx.b.g.C0521b r15 = (com.hiyo.webviewx.b.g.C0521b) r12;
        String r14 = "";
        if (r15 != null) goto L56;
        b.a r13 = b.g;
        ErrorDomain r16 = ErrorDomain.HTTP;
        int r17 = HttpErrorCode.IO_EXCEPTION.getValue();
        Throwable r18 = Result.m829exceptionOrNullimpl(r6);
        if (r18 == null) goto L54;
        String r19 = r18.getMessage();
        if (r19 == null) goto L54;
        r14 = r19;
    L54:
        return r13.a(r16, r17, r14);
    L56:
        if (r15.f() == true) goto L62;
        com.hiyo.webviewx.b.g.c r20 = r15.a();
        if (r20 == null) goto L60;
        r20.close();
    L60:
        this.c.a("WebViewX.RInterceptor", "InterceptRequest failure: " + g(r24) + " -> request failure: " + r15.b() + ": " + r15.d(), Result.m829exceptionOrNullimpl(r6));
        return b.g.c(r15.b(), r15.d(), r15);
    L62:
        com.hiyo.webviewx.b.g.c r21 = r15.a();
        if (r21 != null) goto L66;
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "InterceptRequest failure: " + g(r24) + " -> response body is null", null, 4, null);
        return b.g.c(r15.b(), "response body is null", r15);
    L66:
        WebResourceResponse r22 = y(this, r15, r24, null, 2, null);
        ErrorDomain r25 = ErrorDomain.SUCCESS;
        if (Intrinsics.c(r21.T(), this.p) == true) goto L69;
    L95:
        String r26 = "";
        int r27 = 0;
        boolean r110 = false;
    L97:
        if (this.d == false) goto L103;
        com.hiyo.webviewx.b.i r28 = this.c;
        StringBuilder r29 = new StringBuilder();
        r29.append("InterceptRequest: ");
        r29.append(g(r24));
        r29.append(" => ");
        if (r22 == null) goto L101;
        String r30 = h(r22);
    L102:
        r29.append(r30);
        r29.append('(');
        r29.append(System.currentTimeMillis() - r11);
        r29.append("ms)");
        r28.debug("WebViewX.RInterceptor", r29.toString());
        goto L103
    L101:
        r30 = null;
    L103:
        if (r22 == null) goto L116;
        Uri r31 = r24.getUrl();
        if (r31 == null) goto L111;
        String r32 = r31.toString();
        if (r32 == null) goto L111;
        r14 = r32;
    L111:
        if (r14.length() <= 0) goto L113;
        boolean r33 = true;
    L114:
        if (r33 == false) goto L116;
        this.s.add(r14);
        goto L116
    L113:
        r33 = false;
    L116:
        if (r22 == null) goto L119;
        j(r22, r24);
    L119:
        return new b(r25, r27, r26, r22, r110, r15);
    L69:
        if (this.m == false) goto L95;
        r22 = x(r15, r24, o(r21.string()));     // Catch: Throwable -> L72
        Object r34 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L72
    L75:
        if (Result.m832isFailureimpl(r34) == false) goto L86;
        com.hiyo.webviewx.b.i r35 = this.c;
        StringBuilder r36 = new StringBuilder();
        r36.append("InjectScript failure: ");
        r36.append(g(r24));
        r36.append(" -> ");
        Throwable r37 = Result.m829exceptionOrNullimpl(r34);
        if (r37 == null) goto L79;
        String r38 = r37.getMessage();
    L80:
        r36.append(r38);
        r35.a("WebViewX.RInterceptor", r36.toString(), Result.m829exceptionOrNullimpl(r34));
        ErrorDomain r39 = ErrorDomain.BUSINESS;
        int r40 = BusinessErrorCode.INJECT_SCRIPT_FAILED.getValue();
        Throwable r41 = Result.m829exceptionOrNullimpl(r34);
        if (r41 == null) goto L84;
        String r42 = r41.getMessage();
        if (r42 == null) goto L84;
    L85:
        r26 = r42;
        ErrorDomain r43 = r39;
        int r44 = r40;
        r22 = null;
    L87:
        boolean r111 = Result.m833isSuccessimpl(r34);
        if (r24.isForMainFrame() == false) goto L94;
        AtomicInteger r45 = this.r;
        if (Result.m833isSuccessimpl(r34) == false) goto L92;
        int r46 = 1;
    L93:
        r45.compareAndSet(0, r46);
        this.c.info("WebViewX.RInterceptor", "InjectScript: result = " + Result.m833isSuccessimpl(r34) + ", " + g(r24));
        goto L94
    L92:
        r46 = -1;
    L94:
        r27 = r44;
        r25 = r43;
        r110 = r111;
    L84:
        r42 = "";
        goto L85
    L79:
        r38 = null;
        goto L80
    L86:
        r43 = r25;
        r26 = "";
        r44 = 0;
    L72:
        th = move-exception;
        Result.a r47 = Result.Companion;
        r34 = Result.m826constructorimpl(n.a(th));
        goto L75
    L44:
        r12 = r6;
    L32:
        th = move-exception;
        Result.a r48 = Result.Companion;
        r6 = Result.m826constructorimpl(n.a(th));
    L120:
        if (r2 == null) goto L124;
        b r49 = r2.getSecond();
        if (r49 == null) goto L124;
        return r49;
    L124:
        return b.a.b(b.g, ErrorDomain.BUSINESS, BusinessErrorCode.PRE_CHECK_FAILED.getValue(), null, 4, null);
    L25:
        r2 = null;
        goto L26
    L21:
        r1 = 0;
        goto L22
    L12:
        r3 = null;
        goto L13
    L9:
        return b.a.b(b.g, ErrorDomain.BUSINESS, BusinessErrorCode.FATAL_ERROR.getValue(), null, 4, null);
    }

    private final Pair<com.hiyo.webviewx.b.g.a, b> w(WebResourceRequest r18) {
        Uri r1 = r18.getUrl();
        if (r1 != null) goto L10;
        if (this.d == false) goto L8;
        this.c.debug("WebViewX.RInterceptor", "InterceptRequest failure: " + g(r18) + " -> request url is null");
    L8:
        return o.a(null, b.g.a(ErrorDomain.BUSINESS, BusinessErrorCode.PRE_CHECK_FAILED.getValue(), "request url is null"));
    L10:
        if (r.Y(r.g(new String[]{"http", "https"}), r1.getScheme()) == false) goto L12;
        ArrayList r2 = r.g(new String[]{"get", "post"});
        String r6 = r18.getMethod();
        Intrinsics.checkNotNullExpressionValue(r6, "method");
        Locale r8 = Locale.ROOT;
        String r7 = r6.toLowerCase(r8);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        boolean r3 = r2.contains(r7);
        boolean r9 = true;
        if (r3 == false) goto L19;
    L27:
        String r4 = r18.getMethod();
        Intrinsics.checkNotNullExpressionValue(r4, "method");
        String r5 = r4.toLowerCase(r8);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (Intrinsics.c(r5, "post") == false) goto L51;
        String r10 = r1.getQueryParameter("WebViewX_RequestID");
        if (r10 != null) goto L32;
    L35:
        boolean r11 = true;
    L36:
        if (r11 == false) goto L39;
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "InterceptRequest failure: " + g(r18) + " -> requestID not exist", null, 4, null);
        return o.a(null, b.g.a(ErrorDomain.BUSINESS, BusinessErrorCode.PRE_CHECK_FAILED.getValue(), "requestID not exist"));
    L39:
        c r12 = this.q.remove(r10);
        if (r12 != null) goto L44;
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "InterceptRequest failure: " + g(r18) + " -> " + r10 + " not found body", null, 4, null);
        return o.a(null, b.g.a(ErrorDomain.BUSINESS, BusinessErrorCode.POST_BODY_INVALID.getValue(), "not found body"));
    L44:
        if (r12.a().length() != 0) goto L46;
        boolean r13 = true;
    L47:
        if (r13 == false) goto L50;
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "InterceptRequest failure: " + g(r18) + " -> " + r10 + " body is empty", null, 4, null);
        return o.a(null, b.g.a(ErrorDomain.BUSINESS, BusinessErrorCode.POST_BODY_INVALID.getValue(), "body is empty"));
    L50:
        r1 = Uri.parse(r12.b());
        Intrinsics.checkNotNullExpressionValue(r1, "parse(requestIDBody.url)");
        String r14 = r12.a();
    L52:
        LinkedHashMap r15 = new LinkedHashMap();
        Map<String, String> r16 = r18.getRequestHeaders();
        Intrinsics.checkNotNullExpressionValue(r16, "requestHeaders");
        LinkedHashMap r17 = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> r19 = r16.entrySet().iterator();
    L54:
        if (r19.hasNext() == false) goto L61;
        Map.Entry<String, String> r20 = r19.next();
        String r110 = r20.getKey();
        Intrinsics.checkNotNullExpressionValue(r110, "it");
        if (r110.length() <= 0) goto L58;
        boolean r111 = true;
    L59:
        if (r111 == false) goto L54;
        r17.put(r20.getKey(), r20.getValue());
        goto L54
    L58:
        r111 = false;
        goto L59
    L61:
        LinkedHashMap r21 = new LinkedHashMap();
        Iterator r22 = r17.entrySet().iterator();
    L63:
        if (r22.hasNext() == false) goto L70;
        Map.Entry r23 = (Map.Entry) r22.next();
        if (((String) r23.getValue()) == null) goto L67;
        boolean r112 = true;
    L68:
        if (r112 == false) goto L63;
        r21.put(r23.getKey(), r23.getValue());
        goto L63
    L67:
        r112 = false;
        goto L68
    L70:
        Iterator r24 = r21.entrySet().iterator();
    L72:
        if (r24.hasNext() == false) goto L74;
        Map.Entry r25 = (Map.Entry) r24.next();
        Object r26 = r25.getKey();
        Intrinsics.checkNotNullExpressionValue(r26, "it.key");
        Object r27 = r25.getValue();
        Intrinsics.checkNotNullExpressionValue(r27, "it.value");
        r15.put(r26, r27);
        goto L72
    L74:
        String r28 = CookieManager.getInstance().getCookie(r1.toString());
        if (r28 != null) goto L77;
    L80:
        if (r9 == true) goto L82;
        Intrinsics.checkNotNullExpressionValue(r28, "cookie");
        r15.put("Cookie", r28);
    L82:
        com.hiyo.webviewx.b.g.a.C0520b r29 = com.hiyo.webviewx.b.g.a.h;
        String r30 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r30, "requestUrl.toString()");
        com.hiyo.webviewx.b.g.a.C0519a r31 = r29.a(r30).c(r15);
        String r32 = r18.getMethod();
        Intrinsics.checkNotNullExpressionValue(r32, "method");
        return o.a(r31.d(r32, r14).b(this.f).e(this.h).f(this.g).a(), null);
    L77:
        if (r28.length() == 0) goto L80;
        r9 = false;
        goto L80
    L46:
        r13 = false;
        goto L47
    L32:
        if (r10.length() == 0) goto L35;
        r11 = false;
        goto L36
    L51:
        r14 = null;
        goto L52
    L19:
        if (this.o == false) goto L23;
        String r33 = r18.getMethod();
        Intrinsics.checkNotNullExpressionValue(r33, "method");
        String r34 = r33.toLowerCase(r8);
        Intrinsics.checkNotNullExpressionValue(r34, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (Intrinsics.c(r34, "options") == false) goto L23;
        boolean r35 = true;
    L24:
        if (r35 == true) goto L27;
        return o.a(null, b.g.a(ErrorDomain.BUSINESS, BusinessErrorCode.PRE_CHECK_FAILED.getValue(), "method not in (get, post)"));
    L23:
        r35 = false;
        goto L24
    L12:
        if (this.d == false) goto L15;
        this.c.debug("WebViewX.RInterceptor", "InterceptRequest failure: " + g(r18) + " -> scheme " + r1.getScheme() + " not in (http, https)");
    L15:
        return o.a(null, b.g.a(ErrorDomain.BUSINESS, BusinessErrorCode.PRE_CHECK_FAILED.getValue(), "scheme not in (http, https)"));
    }

    private final WebResourceResponse x(com.hiyo.webviewx.b.g.C0521b r18, WebResourceRequest r19, InputStream r20) {
        if (r18.a() != null) goto L5;
        return null;
    L5:
        if (r20 != null) goto L7;
        InputStream r10 = r18.a().byteStream();
    L9:
        if (r10 != null) goto L12;
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "InterceptRequest failure: " + g(r19) + " -> bodyStream is null", null, 4, null);
        return null;
    L12:
        String r4 = r19.getMethod();
        if (r4 == null) goto L15;
        String r5 = r4.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
    L16:
        boolean r6 = Intrinsics.c(r5, "options");
        String r7 = r18.a().T();
        if (r6 == false) goto L19;
    L25:
        String r1 = r18.a().encoding();
        LinkedHashMap r9 = new LinkedHashMap();
        if ((!r18.c().isEmpty()) == false) goto L45;
        Map<String, String> r2 = r18.c();
        LinkedHashMap r3 = new LinkedHashMap();
        Iterator<Map.Entry<String, String>> r8 = r2.entrySet().iterator();
    L29:
        if (r8.hasNext() == false) goto L36;
        Map.Entry<String, String> r11 = r8.next();
        if (r11.getKey().length() <= 0) goto L33;
        boolean r12 = true;
    L34:
        if (r12 == false) goto L29;
        r3.put(r11.getKey(), r11.getValue());
        goto L29
    L33:
        r12 = false;
        goto L34
    L36:
        Iterator r13 = r3.entrySet().iterator();
    L38:
        if (r13.hasNext() == false) goto L45;
        Map.Entry r14 = (Map.Entry) r13.next();
        if (((CharSequence) r14.getValue()).length() <= 0) goto L42;
        boolean r15 = true;
    L43:
        if (r15 == false) goto L38;
        r9.put(r14.getKey(), r14.getValue());
        goto L38
    L42:
        r15 = false;
    L45:
        r9.put("WebViewX-Version", "1.0.12");
        return new WebResourceResponse(r7, r1, r18.b(), "ok", r9, r10);
    L19:
        if (r7.length() != 0) goto L21;
        boolean r16 = true;
    L22:
        if (r16 == false) goto L25;
        com.hiyo.webviewx.b.i.a.a(this.c, "WebViewX.RInterceptor", "InterceptRequest failure: " + g(r19) + " -> mimeType is empty", null, 4, null);
        return null;
    L21:
        r16 = false;
        goto L22
    L15:
        r5 = null;
        goto L16
    L7:
        r10 = r20;
        goto L9
    }

    static /* synthetic */ WebResourceResponse y(RequestInterceptor r0, com.hiyo.webviewx.b.g.C0521b r1, WebResourceRequest r2, InputStream r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r3 = null;
    L6:
        return r0.x(r1, r2, r3);
    }

    public final void n(@NotNull WebView r3, @NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        e.a.g(r3, new RequestInterceptor$initialized$1(this, r4));
    }

    @NotNull
    public final WebResourceResponse q(@Nullable WebView r5, @Nullable WebResourceRequest r6, @NotNull WebResourceResponse r7) {
        Intrinsics.checkNotNullParameter(r7, "response");
        if (r6 != null) goto L6;
        return r7;
    L6:
        if (this.r.get() != (-2)) goto L9;
        return r7;
    L9:
        if (Intrinsics.c(r7.getMimeType(), this.p) == true) goto L11;
    L39:
        return r7;
    L11:
        if (this.m == false) goto L39;
        if (e(r6) == true) goto L16;
        return r7;
    L16:
        Map<String, String> r8 = r7.getResponseHeaders();
        if (r8 != null) goto L20;
        r8 = j0.h();
    L20:
        if (r8.containsKey("WebViewX-Version") == false) goto L24;
        com.hiyo.webviewx.b.i r9 = this.c;
        String r10 = "onInterceptRequest: ignore intercepted requests";
    L22:
        r9.info("WebViewX.RInterceptor", r10);
        return r7;
    L24:
        InputStream r11 = r7.getData();
        if (r11 != null) goto L40;
        r9 = this.c;
        r10 = "onInterceptRequest: ignore invalid data requests";
        goto L22
    L40:
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L29
        InputStream r12 = o(TextStreamsKt.f(new InputStreamReader(r11, kotlin.text.b.b)));     // Catch: Throwable -> L29
        r7.getData().close();     // Catch: Throwable -> L29
        r7.setData(r12);     // Catch: Throwable -> L29
        Object r13 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L29
    L32:
        if (Result.m832isFailureimpl(r13) == false) goto L38;
        com.hiyo.webviewx.b.i r2 = this.c;
        StringBuilder r3 = new StringBuilder();
        r3.append("onInterceptRequest failure: ");
        r3.append(g(r6));
        r3.append(" -> ");
        Throwable r14 = Result.m829exceptionOrNullimpl(r13);
        if (r14 == null) goto L36;
        String r15 = r14.getMessage();
    L37:
        r3.append(r15);
        r2.a("WebViewX.RInterceptor", r3.toString(), Result.m829exceptionOrNullimpl(r13));
        goto L39
    L36:
        r15 = null;
        goto L37
    L38:
        this.c.debug("WebViewX.RInterceptor", "onInterceptRequest success: " + g(r6) + " => " + h(r7));
    L29:
        th = move-exception;
        Result.a r4 = Result.Companion;
        r13 = Result.m826constructorimpl(n.a(th));
        goto L32
    }

    public void r(@Nullable WebView r5, @Nullable String r6) {
        this.c.info("WebViewX.RInterceptor", "onPageFinished: " + r6);
        monitor-enter(this);
        PageEvent r7 = this.u;     // Catch: Throwable -> L12
        if (r7 != null) goto L7;
    L10:
        monitor-exit(this);
        return;
    L7:
        if (r7.d() > 0) goto L10;
        r7.f(System.currentTimeMillis());     // Catch: Throwable -> L12
        r7.e(this.e);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public void s(@Nullable WebView r22, @Nullable String r23, @Nullable Bitmap r24) {
        String r0 = r23;
        this.c.info("WebViewX.RInterceptor", "onPageStarted: " + r0);
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.u != null) goto L10;
        String r5 = e.a.l(r22);     // Catch: Throwable -> L13
        if (r0 != null) goto L9;
        r0 = "";
    L9:
        this.u = new PageEvent(r22, r5, r0, true, System.currentTimeMillis(), this.f, this.i, this.g, this.h, this.n, this.o, 0, 2048, null);     // Catch: Throwable -> L13
    L10:
        Unit r1 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    public void t(@Nullable WebView r15, @Nullable WebResourceRequest r16, @Nullable WebResourceError r17) {
        com.hiyo.webviewx.b.i r8 = this.c;
        StringBuilder r0 = new StringBuilder();
        r0.append("onReceivedError: ");
        String r1 = null;
        if (r16 == null) goto L5;
        String r3 = g(r16);
    L6:
        r0.append(r3);
        r0.append(", error = ");
        if (r17 == null) goto L9;
        r1 = f(r17);
    L9:
        r0.append(r1);
        com.hiyo.webviewx.b.i.a.a(r8, "WebViewX.RInterceptor", r0.toString(), null, 4, null);
        m(this, r15, r16, null, r17, 4, null);
        return;
    L5:
        r3 = null;
        goto L6
    }

    public void u(@Nullable WebView r15, @Nullable WebResourceRequest r16, @Nullable WebResourceResponse r17) {
        com.hiyo.webviewx.b.i r8 = this.c;
        StringBuilder r0 = new StringBuilder();
        r0.append("onReceivedHttpError: ");
        String r1 = null;
        if (r16 == null) goto L5;
        String r4 = g(r16);
    L6:
        r0.append(r4);
        r0.append(", errorResponse = ");
        if (r17 == null) goto L9;
        r1 = h(r17);
    L9:
        r0.append(r1);
        com.hiyo.webviewx.b.i.a.a(r8, "WebViewX.RInterceptor", r0.toString(), null, 4, null);
        m(this, r15, r16, r17, null, 8, null);
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Nullable
    public WebResourceResponse v(@Nullable WebView r17, @Nullable WebResourceRequest r18) {
        long r0 = System.currentTimeMillis();
        b r2 = p(r17, r18);
        String r4 = e.a.l(r17);
        if (r2.f() == null) goto L5;
        boolean r7 = true;
    L6:
        new ResourceRequestEvent(r4, r17, r18, r7, System.currentTimeMillis() - r0, r2.e(), r2.d(), r2.b(), r2.a(), r2.c()).c(this.e);
        return r2.f();
    L5:
        r7 = false;
        goto L6
    }
}
