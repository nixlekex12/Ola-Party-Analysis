package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.net.http.SslError;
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
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbmk extends WebViewClient {
    public zzbmk() {
    }

    @Override // android.webkit.WebViewClient
    public final void doUpdateVisitedHistory(WebView r2, String r3, boolean r4) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.doUpdateVisitedHistory(r2, r3, r4);
    }

    @Nullable
    protected abstract WebViewClient getDelegate();

    @Override // android.webkit.WebViewClient
    public final void onFormResubmission(WebView r2, Message r3, Message r4) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onFormResubmission(r2, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView r2, String r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onLoadResource(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public final void onPageCommitVisible(WebView r2, String r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        j.a(r0, r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView r2, String r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onPageFinished(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView r2, String r3, Bitmap r4) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onPageStarted(r2, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedClientCertRequest(WebView r2, ClientCertRequest r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onReceivedClientCertRequest(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView r2, int r3, String r4, String r5) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onReceivedError(r2, r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public final void onReceivedError(WebView r2, WebResourceRequest r3, WebResourceError r4) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        com.bytedance.sdk.component.widget.b.a(r0, r2, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpAuthRequest(WebView r2, HttpAuthHandler r3, String r4, String r5) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onReceivedHttpAuthRequest(r2, r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public final void onReceivedHttpError(WebView r2, WebResourceRequest r3, WebResourceResponse r4) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        com.bytedance.sdk.component.widget.c.a(r0, r2, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedLoginRequest(WebView r2, String r3, @Nullable String r4, String r5) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onReceivedLoginRequest(r2, r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView r2, SslErrorHandler r3, SslError r4) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onReceivedSslError(r2, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public final boolean onRenderProcessGone(WebView r2, RenderProcessGoneDetail r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L7;
        return false;
    L7:
        return com.bytedance.sdk.component.widget.a.a(r0, r2, r3);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public final void onSafeBrowsingHit(WebView r2, WebResourceRequest r3, int r4, SafeBrowsingResponse r5) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        k.a(r0, r2, r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public final void onScaleChanged(WebView r2, float r3, float r4) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onScaleChanged(r2, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onTooManyRedirects(WebView r2, Message r3, Message r4) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onTooManyRedirects(r2, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public final void onUnhandledKeyEvent(WebView r2, KeyEvent r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.onUnhandledKeyEvent(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView r2, WebResourceRequest r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.shouldInterceptRequest(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView r2, String r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.shouldInterceptRequest(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView r2, KeyEvent r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.shouldOverrideKeyEvent(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi
    public boolean shouldOverrideUrlLoading(WebView r2, WebResourceRequest r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L7;
        return false;
    L7:
        return l.a(r0, r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r2, String r3) {
        WebViewClient r0 = getDelegate();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.shouldOverrideUrlLoading(r2, r3);
    }
}
