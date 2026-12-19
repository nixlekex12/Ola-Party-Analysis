package com.yy.hiyo.app.web.filter;

import android.net.Uri;
import android.webkit.WebView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.config.SingleFilter;
import com.yy.appbase.unifyconfig.config.UrlFilter;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.framework.core.x;
import com.yy.webservice.webwindow.webview.IWebIntentFilter;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class WebIntentFilter implements IWebIntentFilter {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final j<com.yy.hiyo.app.web.filter.a> c = null;

    @NotNull
    private static final j<com.yy.hiyo.app.web.filter.a> d = null;

    @Nullable
    private final UrlFilter a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ com.yy.hiyo.app.web.filter.a a(a r0) {
            return r0.c();
        }

        public static final /* synthetic */ com.yy.hiyo.app.web.filter.a b(a r0) {
            return r0.d();
        }

        private final com.yy.hiyo.app.web.filter.a c() {
            return (com.yy.hiyo.app.web.filter.a) WebIntentFilter.b().getValue();
        }

        private final com.yy.hiyo.app.web.filter.a d() {
            return (com.yy.hiyo.app.web.filter.a) WebIntentFilter.c().getValue();
        }
    }

    static {
        b = new a(null);
        c = k.b(WebIntentFilter$Companion$defaultFilterConfig$2.INSTANCE);
        d = k.b(WebIntentFilter$Companion$internalFilterConfig$2.INSTANCE);
    }

    public WebIntentFilter(@Nullable UrlFilter r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a(WebView r0, String r1) {
        e(r0, r1);
    }

    public static final /* synthetic */ j b() {
        return c;
    }

    public static final /* synthetic */ j c() {
        return d;
    }

    private final IWebIntentFilter.Result d(final WebView r7, String r8, UrlFilter r9) {
        List<SingleFilter> r0 = r9.getBlack();
        if (r0 == null) goto L13;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L13;
        SingleFilter r4 = (SingleFilter) r1.next();
        if (r.e(r4.getUrl()) == true) goto L6;
        String r5 = r4.getUrl();
        Intrinsics.e(r5);
        if (h.P(r8, r5, false, 2, null) == false) goto L6;
        f(r7, r4.getFallback());
        return IWebIntentFilter.Result.TRUE;
    L13:
        List<SingleFilter> r10 = r9.getWhite();
        if (r10 == null) goto L32;
        Iterator<T> r11 = r10.iterator();
    L17:
        if (r11.hasNext() == false) goto L32;
        SingleFilter r2 = (SingleFilter) r11.next();
        if (r.e(r2.getUrl()) == true) goto L17;
        String r6 = r2.getUrl();
        Intrinsics.e(r6);
        if (h.P(r8, r6, false, 2, null) == false) goto L17;
        if (r7 == null) goto L30;
        if (x.g(new b(r7), r7.getContext(), r8) == true) goto L28;
        if (f(r7, r2.getFallback()) == false) goto L17;
    L28:
        return IWebIntentFilter.Result.TRUE;
    L30:
        return IWebIntentFilter.Result.NO;
    L32:
        return IWebIntentFilter.Result.NO;
    }

    private static final void e(WebView r0, String r1) {
        r0.loadUrl(r1);
    }

    private final boolean f(WebView r4, String r5) {
        if (r4 != null) goto L5;
    L13:
        return false;
    L5:
        if (r.e(r5) == true) goto L13;
        if (r5 != null) goto L14;
        return true;
    L14:
        r4.loadUrl(r5);     // Catch: Exception -> L9
        return true;
    L9:
        e = move-exception;
        m.c("WebIntentFilter", "checkFallback", e, new Object[0]);
        goto L13
    }

    private final IWebIntentFilter.Result g(WebView r9, String r10, UrlFilter r11) {
        List<SingleFilter> r12 = r11.getWhite();
        if (r12 == null) goto L33;
        Iterator<T> r13 = r12.iterator();
    L6:
        if (r13.hasNext() == false) goto L33;
        SingleFilter r0 = (SingleFilter) r13.next();
        String r1 = r0.getUrl();
        if (r1 != null) goto L10;
        r1 = "";
    L10:
        boolean r3 = true;
        if ((!h.C(r1)) == false) goto L6;
        if (h.P(r10, "http://", false, 2, null) == true) goto L17;
        if (h.P(r10, "https://", false, 2, null) == true) goto L17;
    L22:
        if (h.P(r10, r1, false, 2, null) == false) goto L6;
        if (((i0) ServiceManagerProxy.getService(i0.class)).nO(r10) >= 1) goto L27;
        r3 = false;
    L27:
        if (r3 == true) goto L31;
        if (f(r9, r0.getFallback()) == false) goto L6;
    L31:
        return IWebIntentFilter.Result.TRUE;
    L17:
        if (Intrinsics.c(Uri.parse(r10).getQueryParameter(r1), "open") == false) goto L22;
        if (r9 == null) goto L22;
        x.d(r9.getContext(), r10);
        return IWebIntentFilter.Result.TRUE;
    L33:
        return IWebIntentFilter.Result.NO;
    }

    @Override // com.yy.webservice.webwindow.webview.IWebIntentFilter
    @NotNull
    public IWebIntentFilter.Result shouldOverrideUrlLoading(@Nullable WebView r3, @Nullable String r4) {
        IWebIntentFilter.Result r0 = IWebIntentFilter.Result.NO;
        if (r4 != null) goto L5;
        return r0;
    L5:
        UrlFilter r1 = this.a;
        if (r1 == null) goto L8;
        IWebIntentFilter.Result r2 = d(r3, r4, r1);
    L9:
        if (r2 != r0) goto L11;
        r2 = d(r3, r4, a.a(b));
    L11:
        if (r2 == r0) goto L13;
        return r2;
    L13:
        return g(r3, r4, a.b(b));
    L8:
        r2 = r0;
        goto L9
    }
}
