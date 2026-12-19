package com.inmobi.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class vb extends y1 {

    @Nullable
    public final ac f;
    public boolean g;

    @NotNull
    public String h;

    public vb(@Nullable ac r1, @Nullable l5 r2) {
        super(r2);
        this.f = r1;
        this.h = "redirect";
    }

    public final void a(ub r4) {
        if (this.g == false) goto L5;
        return;
    L5:
        if (r4.e == true) goto L14;
        this.g = true;
        l5 r0 = this.a;
        if (r0 == null) goto L11;
        r0.c("RenderViewClient", "Injecting MRAID javascript for two piece creatives.");
    L11:
        r4.b(r4.getMraidJsString());
        return;
    }

    public final boolean a(WebView r12, String r13) {
        l5 r0 = this.a;
        if (r0 == null) goto L6;
        r0.c("RenderViewClient", Intrinsics.o("onShouldOverrideUrlLoading  - url - ", r13));
    L6:
        boolean r3 = false;
        if ((r12 instanceof ub) == false) goto L33;
        ub r1 = (ub) r12;
        r1.getLandingPageHandler().a("clickStartCalled", new HashMap());
        if (r1.v == false) goto L14;
        r12.loadUrl(r13);
        x6 r14 = ((ub) r12).getLandingPageHandler();
        Map<String, Object> r15 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", 10)});
    L11:
        r14.a("landingsStartFailed", r15);
        return true;
    L14:
        if (r1.n() == true) goto L16;
        r1.a(this.h);
        r14 = r1.getLandingPageHandler();
        r15 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", 8)});
        goto L11
    L16:
        l5 r16 = this.a;
        if (r16 == null) goto L20;
        r16.c("RenderViewClient", "Placement type:  " + r1.getPlacementType() + "  url:" + r13);
    L20:
        l5 r17 = this.a;
        if (r17 == null) goto L24;
        r17.c("RenderViewClient", Intrinsics.o("Override URL loading :", r13));
    L24:
        r1.l();
        x6.b r18 = x6.a(r1.getLandingPageHandler(), this.h, null, r13, false, 8);
        l5 r4 = this.a;
        if (r4 == null) goto L28;
        r4.c("RenderViewClient", "Current Index :" + r1.copyBackForwardList().getCurrentIndex() + " Original Url :" + r1.getOriginalUrl() + " URL: " + r13);
    L28:
        l5 r2 = this.a;
        if (r2 == null) goto L32;
        r2.a("RenderViewClient", Intrinsics.o("landingPage process result - ", Integer.valueOf(r18.a)));
    L32:
        r3 = true;
    L33:
        l5 r19 = this.a;
        if (r19 == null) goto L37;
        r19.c("RenderViewClient", "Override URL loading :" + r13 + " returned " + r3);
    L37:
        return r3;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(@Nullable WebView r5, @Nullable String r6) {
        l5 r0 = this.a;
        if (r0 == null) goto L7;
        r0.c("RenderViewClient", Intrinsics.o("Resource loading:", r6));
    L7:
        if ((r5 instanceof ub) == false) goto L15;
        ub r7 = (ub) r5;
        String r1 = r7.getUrl();
        if (r6 == null) goto L16;
        if (r1 != null) goto L12;
        return;
    L12:
        if (kotlin.text.h.P(r1, "file:", false, 2, null) == true) goto L18;
        a(r7);
        return;
    L18:
        return;
    L16:
        return;
    }

    @Override // com.inmobi.media.y1, android.webkit.WebViewClient
    public void onPageFinished(@Nullable WebView r7, @Nullable String r8) {
        ac r0 = this.f;
        if (r0 == null) goto L6;
        Map<String, Object> r1 = r0.a();
        long r2 = r0.b;
        ScheduledExecutorService r3 = me.a;
        r1.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r2));
        fd.a("WebViewLoadFinished", r1, null, 4);
    L6:
        l5 r4 = this.a;
        if (r4 == null) goto L11;
        r4.c("RenderViewClient", Intrinsics.o("Page load finished:", r8));
    L11:
        if ((r7 instanceof ub) == false) goto L22;
        ub r9 = (ub) r7;
        a(r9);
        if (Intrinsics.c("Loading", r9.getViewState()) == false) goto L22;
        r9.getListener().g(r9);
        r9.b("window.imaiview.broadcastEvent('ready');");
        r9.b("window.mraidview.broadcastEvent('ready');");
        if (r9.getImpressionType() != 2) goto L18;
        r9.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        r9.layout(0, 0, r9.getMeasuredWidth(), r9.getMeasuredHeight());
        r9.setDrawingCacheEnabled(true);
        r9.buildDrawingCache();
    L18:
        if (r9.getOriginalRenderView() != null) goto L20;
        String r10 = "Default";
    L21:
        r9.setAndUpdateViewState(r10);
        goto L22
    L20:
        r10 = "Expanded";
    L22:
        l5 r11 = this.a;
        if (r11 == null) goto L26;
        r11.c("RenderViewClient", "==== CHECKPOINT REACHED - PAGE FINISHED ====");
    L26:
        l5 r12 = this.a;
        if (r12 == null) goto L31;
        r12.b();
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(@Nullable WebView r6, @Nullable String r7, @Nullable Bitmap r8) {
        ac r9 = this.f;
        if (r9 == null) goto L6;
        Map<String, Object> r0 = r9.a();
        long r1 = r9.b;
        ScheduledExecutorService r10 = me.a;
        r0.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r1));
        fd.a("PageStarted", r0, null, 4);
    L6:
        l5 r11 = this.a;
        if (r11 == null) goto L11;
        r11.c("RenderViewClient", Intrinsics.o("Page load started:", r7));
    L11:
        if ((r6 instanceof ub) == false) goto L17;
        l5 r12 = this.a;
        if (r12 == null) goto L16;
        r12.c("RenderViewClient", Intrinsics.o("Page load started renderview: ", ((ub) r6).getMarkupType()));
    L16:
        ub r13 = (ub) r6;
        a(r13);
        r13.setAndUpdateViewState("Loading");
    L17:
        l5 r14 = this.a;
        if (r14 == null) goto L21;
        r14.c("RenderViewClient", "==== CHECKPOINT REACHED - PAGE STARTED ====");
    L21:
        l5 r15 = this.a;
        if (r15 == null) goto L26;
        r15.b();
        return;
    }

    @Override // com.inmobi.media.y1, android.webkit.WebViewClient
    public void onReceivedError(@NotNull WebView r4, int r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r6, "description");
        Intrinsics.checkNotNullParameter(r7, "failingUrl");
        l5 r0 = this.a;
        if (r0 == null) goto L6;
        r0.b("RenderViewClient", "OnReceivedError - errorCode - " + r5 + ", description - " + r6 + ", url - " + r7);
    L6:
        super.onReceivedError(r4, r5, r6, r7);
    }

    @Override // com.inmobi.media.y1, android.webkit.WebViewClient
    public void onReceivedError(@NotNull WebView r4, @NotNull WebResourceRequest r5, @NotNull WebResourceError r6) {
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, "request");
        Intrinsics.checkNotNullParameter(r6, "error");
        super.onReceivedError(r4, r5, r6);
        if (Build.VERSION.SDK_INT < 24) goto L8;
        l5 r7 = this.a;
        if (r7 == null) goto L14;
        String r8 = "OnReceivedError - errorCode - " + com.applovin.impl.adview.g0.a(r6) + ", description - " + com.applovin.impl.adview.h0.a(r6) + ", url - " + r5.getUrl() + ", method - " + r5.getMethod() + ", isMainFrame - " + r5.isForMainFrame();
    L12:
        r7.b("RenderViewClient", r8);
        return;
    L14:
        return;
    L8:
        r7 = this.a;
        if (r7 == null) goto L15;
        r8 = "OnReceivedError ";
        goto L12
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(@Nullable WebView r4, @Nullable WebResourceRequest r5, @Nullable WebResourceResponse r6) {
        super.onReceivedHttpError(r4, r5, r6);
        l5 r7 = this.a;
        if (r7 == null) goto L23;
        StringBuilder r0 = new StringBuilder();
        r0.append("ReceivedHttpError - error - ");
        Boolean r1 = null;
        if (r6 != null) goto L8;
        String r2 = null;
    L9:
        r0.append(r2);
        r0.append(", statusCode - ");
        if (r6 != null) goto L12;
        Integer r8 = null;
    L13:
        r0.append(r8);
        r0.append(" url - ");
        if (r5 != null) goto L16;
        Uri r9 = null;
    L17:
        r0.append(r9);
        r0.append(" isMainFrame - ");
        if (r5 == null) goto L21;
        r1 = Boolean.valueOf(r5.isForMainFrame());
    L21:
        r0.append(r1);
        r7.b("RenderViewClient", r0.toString());
        return;
    L16:
        r9 = r5.getUrl();
        goto L17
    L12:
        r8 = Integer.valueOf(r6.getStatusCode());
        goto L13
    L8:
        r2 = r6.getReasonPhrase();
        goto L9
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(@Nullable WebView r3, @Nullable SslErrorHandler r4, @Nullable SslError r5) {
        super.onReceivedSslError(r3, r4, r5);
        l5 r6 = this.a;
        if (r6 == null) goto L15;
        StringBuilder r7 = new StringBuilder();
        r7.append("onReceivedSSLError - error - ");
        String r0 = null;
        if (r5 != null) goto L8;
        Integer r1 = null;
    L9:
        r7.append(r1);
        r7.append(" - url - ");
        if (r5 == null) goto L13;
        r0 = r5.getUrl();
    L13:
        r7.append(r0);
        r6.b("RenderViewClient", r7.toString());
        return;
    L8:
        r1 = Integer.valueOf(r5.getPrimaryError());
        goto L9
    }

    @Override // com.inmobi.media.y1, android.webkit.WebViewClient
    public boolean onRenderProcessGone(@NotNull WebView r5, @NotNull RenderProcessGoneDetail r6) {
        Intrinsics.checkNotNullParameter(r5, "view");
        Intrinsics.checkNotNullParameter(r6, "detail");
        if (Build.VERSION.SDK_INT < 26) goto L12;
        l5 r0 = this.a;
        if (r0 == null) goto L8;
        r0.a("RenderViewClient", "onRenderProcessGone detail did crash- " + com.applovin.impl.adview.f0.a(r6) + " priority - " + com.applovin.impl.sdk.d2.a(r6));
    L8:
        ac r1 = this.f;
        if (r1 == null) goto L17;
        fd.a("WebViewRenderProcessGoneEvent", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("source", Intrinsics.o("render_view_", r1.a.a.b())), kotlin.o.a("isCrashed", Boolean.valueOf(com.applovin.impl.adview.f0.a(r6)))}), null, 4);
    L17:
        return super.onRenderProcessGone(r5, r6);
    L12:
        l5 r2 = this.a;
        if (r2 == null) goto L17;
        r2.a("RenderViewClient", "onRenderProcessGone");
        goto L17
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@NotNull WebView r4, @NotNull WebResourceRequest r5) {
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, "request");
        l5 r0 = this.a;
        if (r0 == null) goto L7;
        r0.c("RenderViewClient", "shouldOverrideUrlLoading Called");
    L7:
        if (u3.y() == false) goto L9;
        String r6 = r5.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(r6, "request.url.toString()");
        return a(r4, r6);
    L9:
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@NotNull WebView r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        l5 r0 = this.a;
        if (r0 == null) goto L7;
        r0.c("RenderViewClient", Intrinsics.o("shouldOverrideUrlLoading Called ", r5));
    L7:
        return a(r4, r5);
    }
}
