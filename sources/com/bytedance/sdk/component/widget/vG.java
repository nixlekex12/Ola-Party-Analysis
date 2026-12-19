package com.bytedance.sdk.component.widget;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.component.sdk.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class vG extends WebViewClient {
    private final pvs.InterfaceC0222pvs icD;
    private final WebViewClient pvs;
    private final List<String> vG;

    public vG(pvs.InterfaceC0222pvs r1, WebViewClient r2, List<String> r3) {
        this.icD = r1;
        this.pvs = r2;
        this.vG = r3;
    }

    private int pvs(WebView r2) {
        WebBackForwardList r3 = r2.copyBackForwardList();     // Catch: Throwable -> L8
        if (r3 == null) goto L11;
        return r3.getCurrentIndex() + 1;
    L11:
        return -1;
    L12:
        return -1;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView r2, String r3) {
        this.pvs.onPageFinished(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView r3, String r4, Bitmap r5) {
        pvs.InterfaceC0222pvs r0 = this.icD;
        if (r0 == null) goto L5;
        r0.pvs(pvs(r3));
    L5:
        this.pvs.onPageStarted(r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r2, int r3, String r4, String r5) {
        this.pvs.onReceivedError(r2, r3, r4, r5);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView r3, WebResourceRequest r4, WebResourceError r5) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        b.a(this.pvs, r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        c.a(this.pvs, r3, r4, r5);
        return;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView r2, SslErrorHandler r3, SslError r4) {
        this.pvs.onReceivedSslError(r2, r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView r3, RenderProcessGoneDetail r4) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return a.a(this.pvs, r3, r4);
    L7:
        return super.onRenderProcessGone(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView r3, WebResourceRequest r4) {
        String r0 = r4.getUrl().toString();
        if (icD.pvs(this.vG, r0) == false) goto L8;
        pvs.InterfaceC0222pvs r1 = this.icD;
        if (r1 == null) goto L8;
        r1.pvs();
    L8:
        return this.pvs.shouldInterceptRequest(r3, r4);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView r2, String r3) {
        return this.pvs.shouldInterceptRequest(r2, r3);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView r2, String r3) {
        pvs.InterfaceC0222pvs r0 = this.icD;
        if (r0 == null) goto L6;
        r0.pvs();
    L6:
        return this.pvs.shouldOverrideUrlLoading(r2, r3);
    }
}
