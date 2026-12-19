package com.inmobi.media;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class c4 extends y1 {

    @Nullable
    public z6 f;

    @Nullable
    public x6 g;

    public c4(@Nullable l5 r1) {
        super(r1);
        Intrinsics.o("init constructor ", this);
        this.f = new z6(this);
    }

    public final void a() {
        x6 r0 = this.g;
        if (r0 == null) goto L11;
        z6 r1 = this.f;
        if (r1 != null) goto L8;
        String r2 = null;
    L9:
        r0.a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r0.a(r2))}));
        return;
    L8:
        r2 = r1.b;
        goto L9
    }

    public final void a(int r5) {
        x6 r0 = this.g;
        if (r0 == null) goto L11;
        z6 r1 = this.f;
        if (r1 != null) goto L8;
        String r2 = null;
    L9:
        r0.a("landingsCompleteFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r0.a(r2)), kotlin.o.a("errorCode", Integer.valueOf(r5))}));
        return;
    L8:
        r2 = r1.b;
        goto L9
    }

    public final void a(String r6) {
        z6 r0 = this.f;
        if (r0 != null) goto L6;
    L8:
        boolean r3 = false;
    L9:
        if (r3 == false) goto L22;
        x6 r4 = this.g;
        if (r4 == null) goto L17;
        if (r0 != null) goto L15;
        String r1 = null;
    L16:
        r4.a(r6, kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r4.a(r1))}));
        goto L17
    L15:
        r1 = r0.b;
    L17:
        z6 r7 = this.f;
        if (r7 == null) goto L23;
        r7.f();
        return;
    L23:
        return;
    L22:
        return;
    L6:
        if (r0.e == true) goto L8;
        r3 = true;
        goto L9
    }

    public final boolean a(WebView r7, String r8) {
        b(r7);
        if (this.e.get() == false) goto L5;
        return true;
    L5:
        l5 r0 = this.a;
        if (r0 == null) goto L9;
        r0.c("EmbeddedBrowserViewClient", Intrinsics.o("onShouldOverrideUrlLoading: ", r8));
    L9:
        Integer r2 = null;
        if ((r7 instanceof x1) == false) goto L12;
        x6.b r1 = ((x1) r7).getLandingPageHandler().a("IN_CUSTOM_EXPAND", null, r8, false);
        r2 = r1.b;
        int r3 = r1.a;
    L14:
        if (r3 != 1) goto L16;
        boolean r4 = r7 instanceof d4;
        if (r4 == false) goto L36;
        ViewParent r5 = ((d4) r7).getParent();
        if ((r5 instanceof y3) == false) goto L36;
        ke r6 = ((y3) r5).getUserLeftApplicationListener();
        if (r6 == null) goto L36;
        r6.a();
    L36:
        a(r7);
        if (p2.a.a(r8) == false) goto L39;
    L45:
        z6 r9 = this.f;
        if (r9 == null) goto L57;
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.URL);
        if (r9.e == true) goto L55;
        Intrinsics.o("recordRedirectSuccess url: ", r8);
        r9.b = r8;
        r9.c = 2;
        r9.a.a();
        r9.f();
        return true;
    L55:
        return true;
    L57:
        return true;
    L39:
        if (r7.canGoBack() == false) goto L41;
        r7.goBack();
        goto L45
    L41:
        if (r4 == false) goto L45;
        ViewParent r10 = ((d4) r7).getParent();
        if ((r10 instanceof y3) == false) goto L45;
        ((y3) r10).b();
        goto L45
    L16:
        if (r3 == 2) goto L19;
        if (r3 == 3) goto L19;
        return false;
    L19:
        z6 r11 = this.f;
        if (r11 == null) goto L56;
        if (r2 != null) goto L24;
        int r12 = 10;
    L25:
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.URL);
        if (r11.e == true) goto L53;
        r11.b = r8;
        r11.c = 3;
        r11.d = r12;
        r11.e();
        r11.b();
        return true;
    L53:
        return true;
    L24:
        r12 = r2.intValue();
        goto L25
    L56:
        return true;
    L12:
        r3 = 0;
        goto L14
    }

    public final void b(WebView r3) {
        if (this.g != null) goto L13;
        x6 r1 = null;
        if ((r3 instanceof x1) == false) goto L7;
        x1 r4 = (x1) r3;
    L8:
        if (r4 == null) goto L11;
        r1 = r4.getLandingPageHandler();
    L11:
        this.g = r1;
        return;
    L7:
        r4 = null;
        goto L8
    }

    @Override // com.inmobi.media.y1, android.webkit.WebViewClient
    public void onPageFinished(@Nullable WebView r5, @Nullable String r6) {
        super.onPageFinished(r5, r6);
        if (r6 == null) goto L25;
        z6 r7 = this.f;
        if (r7 == null) goto L29;
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        if (r7.e == false) goto L10;
        return;
    L10:
        if (Intrinsics.c(r6, r7.b) == true) goto L12;
        return;
    L12:
        if (r7.c != 1) goto L28;
        Intrinsics.o("recordFinish: url: ", r6);
        r7.c = 2;
        if (r7.f == true) goto L21;
        r7.f = true;
        r7.c().schedule(new a7(r7), r7.k);     // Catch: Exception -> L18
    L20:
        r7.h = true;
    L18:
        e = move-exception;
        w5.a.a(new g2(e));
    L21:
        r7.b();
        return;
    L28:
        return;
    L29:
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(@Nullable WebView r1, @Nullable String r2, @Nullable Bitmap r3) {
        super.onPageStarted(r1, r2, r3);
        b(r1);
        if (r2 == null) goto L11;
        z6 r4 = this.f;
        if (r4 == null) goto L13;
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        if (r4.e == true) goto L12;
        Intrinsics.o("recordStart: url: ", r2);
        r4.b = r2;
        r4.c = 1;
        return;
    L12:
        return;
    L13:
        return;
    }

    @Override // com.inmobi.media.y1, android.webkit.WebViewClient
    @TargetApi(Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public void onReceivedError(@NotNull WebView r2, int r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r4, "description");
        Intrinsics.checkNotNullParameter(r5, "failingUrl");
        super.onReceivedError(r2, r3, r4, r5);
        z6 r6 = this.f;
        if (r6 == null) goto L6;
        r6.a(r5, r3);
    L6:
        Intrinsics.o("onReceivedError: ", r5);
    }

    @Override // com.inmobi.media.y1, android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(@NotNull WebView r3, @NotNull WebResourceRequest r4, @NotNull WebResourceError r5) {
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "request");
        Intrinsics.checkNotNullParameter(r5, "error");
        super.onReceivedError(r3, r4, r5);
        z6 r6 = this.f;
        if (r6 == null) goto L6;
        String r0 = r4.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(r0, "request.url.toString()");
        r6.a(r0, com.applovin.impl.adview.g0.a(r5));
    L6:
        Intrinsics.o("onReceivedError: ", r4.getUrl());
    }

    @Override // com.inmobi.media.y1, android.webkit.WebViewClient
    public boolean onRenderProcessGone(@NotNull WebView r4, @NotNull RenderProcessGoneDetail r5) {
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, "detail");
        boolean r6 = super.onRenderProcessGone(r4, r5);
        if (Build.VERSION.SDK_INT < 26) goto L5;
        fd.a("WebViewRenderProcessGoneEvent", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("source", "embedded_browser"), kotlin.o.a("isCrashed", Boolean.valueOf(com.applovin.impl.adview.f0.a(r5)))}), null, 4);
    L5:
        return r6;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView r4, @Nullable WebResourceRequest r5) {
        l5 r0 = this.a;
        if (r0 == null) goto L7;
        r0.c("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
    L7:
        if (u3.y() == false) goto L15;
        if (r5 != null) goto L10;
        Uri r6 = null;
    L11:
        String r7 = String.valueOf(r6);
        if (r4 != null) goto L14;
        return false;
    L14:
        return a(r4, r7);
    L10:
        r6 = r5.getUrl();
        goto L11
    L15:
        return false;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView r4, @Nullable String r5) {
        l5 r0 = this.a;
        if (r0 == null) goto L6;
        r0.c("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
    L6:
        if (r4 == null) goto L10;
        if (r5 != null) goto L9;
        return false;
    L9:
        return a(r4, r5);
    L10:
        return false;
    }
}
