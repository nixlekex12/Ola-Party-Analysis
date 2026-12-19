package com.yy.webservice.webwindow.webview;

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
import com.google.android.gms.internal.ads.j;
import com.google.android.gms.internal.ads.k;
import com.google.android.gms.internal.ads.l;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class RenderProcessGoneCatherWebViewClient extends WebViewClient {

    @Nullable
    private WebViewClient proxyWebViewClient;

    @NotNull
    private final RenderProcessGoneCather renderProcessGoneCather;

    public RenderProcessGoneCatherWebViewClient() {
        this.renderProcessGoneCather = new RenderProcessGoneCather();
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(@Nullable WebView r2, @Nullable String r3, boolean r4) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        r0.doUpdateVisitedHistory(r2, r3, r4);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.doUpdateVisitedHistory(r2, r3, r4);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final WebViewClient getProxyWebViewClient() {
        return this.proxyWebViewClient;
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(@Nullable WebView r2, @Nullable Message r3, @Nullable Message r4) {
        WebViewClient r0 = this.proxyWebViewClient;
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
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        r0.onLoadResource(r2, r3);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onLoadResource(r2, r3);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(@Nullable WebView r2, @Nullable String r3) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        j.a(r0, r2, r3);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onPageCommitVisible(r2, r3);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(@Nullable WebView r2, @Nullable String r3) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        r0.onPageFinished(r2, r3);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onPageFinished(r2, r3);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(@Nullable WebView r2, @Nullable String r3, @Nullable Bitmap r4) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        r0.onPageStarted(r2, r3, r4);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onPageStarted(r2, r3, r4);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(@Nullable WebView r2, @Nullable ClientCertRequest r3) {
        WebViewClient r0 = this.proxyWebViewClient;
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
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        r0.onReceivedError(r2, r3, r4, r5);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onReceivedError(r2, r3, r4, r5);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(@Nullable WebView r2, @Nullable WebResourceRequest r3, @Nullable WebResourceError r4) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        com.bytedance.sdk.component.widget.b.a(r0, r2, r3, r4);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onReceivedError(r2, r3, r4);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(@Nullable WebView r2, @Nullable HttpAuthHandler r3, @Nullable String r4, @Nullable String r5) {
        WebViewClient r0 = this.proxyWebViewClient;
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
    public void onReceivedHttpError(@Nullable WebView r2, @Nullable WebResourceRequest r3, @Nullable WebResourceResponse r4) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        com.bytedance.sdk.component.widget.c.a(r0, r2, r3, r4);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onReceivedHttpError(r2, r3, r4);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(@Nullable WebView r2, @Nullable String r3, @Nullable String r4, @Nullable String r5) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        r0.onReceivedLoginRequest(r2, r3, r4, r5);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onReceivedLoginRequest(r2, r3, r4, r5);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(@Nullable WebView r2, @Nullable SslErrorHandler r3, @Nullable SslError r4) {
        WebViewClient r0 = this.proxyWebViewClient;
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
    public boolean onRenderProcessGone(@NotNull WebView r4, @NotNull RenderProcessGoneDetail r5) {
        Intrinsics.checkNotNullParameter(r4, "view");
        Intrinsics.checkNotNullParameter(r5, "detail");
        boolean r0 = this.renderProcessGoneCather.onRenderProcessGone(r4, r5);
        if (Build.VERSION.SDK_INT < 26) goto L14;
        if (r0 == true) goto L12;
        WebViewClient r1 = this.proxyWebViewClient;
        if (r1 == null) goto L8;
        boolean r6 = com.bytedance.sdk.component.widget.a.a(r1, r4, r5);
    L9:
        if (r6 == true) goto L12;
        return false;
    L8:
        r6 = super.onRenderProcessGone(r4, r5);
    L12:
        return true;
    L14:
        return r0;
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(@Nullable WebView r2, @Nullable WebResourceRequest r3, int r4, @Nullable SafeBrowsingResponse r5) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        k.a(r0, r2, r3, r4, r5);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onSafeBrowsingHit(r2, r3, r4, r5);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(@Nullable WebView r2, float r3, float r4) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L5;
        r0.onScaleChanged(r2, r3, r4);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        super.onScaleChanged(r2, r3, r4);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(@Nullable WebView r2, @Nullable Message r3, @Nullable Message r4) {
        WebViewClient r0 = this.proxyWebViewClient;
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
        WebViewClient r0 = this.proxyWebViewClient;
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

    public final void setProxyWebViewClient(@Nullable WebViewClient r1) {
        this.proxyWebViewClient = r1;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@Nullable WebView r2, @Nullable WebResourceRequest r3) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L7;
        WebResourceResponse r1 = r0.shouldInterceptRequest(r2, r3);
        if (r1 == null) goto L7;
        return r1;
    L7:
        return super.shouldInterceptRequest(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@Nullable WebView r2, @Nullable String r3) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L7;
        WebResourceResponse r1 = r0.shouldInterceptRequest(r2, r3);
        if (r1 == null) goto L7;
        return r1;
    L7:
        return super.shouldInterceptRequest(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(@Nullable WebView r2, @Nullable KeyEvent r3) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L6;
        return r0.shouldOverrideKeyEvent(r2, r3);
    L6:
        return super.shouldOverrideKeyEvent(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView r2, @Nullable WebResourceRequest r3) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L6;
        return l.a(r0, r2, r3);
    L6:
        return super.shouldOverrideUrlLoading(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView r2, @Nullable String r3) {
        WebViewClient r0 = this.proxyWebViewClient;
        if (r0 == null) goto L6;
        return r0.shouldOverrideUrlLoading(r2, r3);
    L6:
        return super.shouldOverrideUrlLoading(r2, r3);
    }
}
