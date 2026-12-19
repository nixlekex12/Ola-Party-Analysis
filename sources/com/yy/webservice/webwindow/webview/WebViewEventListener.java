package com.yy.webservice.webwindow.webview;

import android.graphics.Bitmap;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes10.dex */
public class WebViewEventListener implements IWebViewEventListener {
    public WebViewEventListener() {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public boolean onJsAlert(WebView r1, String r2, String r3, JsResult r4) {
        return false;
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public boolean onJsBeforeUnload(WebView r1, String r2, String r3, JsResult r4) {
        return false;
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public boolean onJsConfirm(WebView r1, String r2, String r3, JsResult r4) {
        return false;
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public boolean onJsPrompt(WebView r1, String r2, String r3, String r4, JsPromptResult r5) {
        return false;
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public boolean onJsTimeout() {
        return false;
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public void onLoadResource(WebView r1, String r2) {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public void onPageFinished(WebView r1, String r2) {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public void onPageStarted(WebView r1, String r2, Bitmap r3) {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public void onProgressChanged(WebView r1, int r2) {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public void onReceivedError(WebView r1, int r2, String r3, String r4) {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public void onReceivedHttpError(WebView r1, WebResourceRequest r2, WebResourceResponse r3) {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public void onReceivedIcon(WebView r1, Bitmap r2) {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public void onReceivedTitle(WebView r1, String r2) {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public void onReceivedTouchIconUrl(WebView r1, String r2, boolean r3) {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public void onRequestFocus(WebView r1) {
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public WebResourceResponse shouldInterceptRequest(WebView r1, WebResourceRequest r2) {
        return null;
    }

    @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
    public boolean shouldOverrideUrlLoading(WebView r1, String r2) {
        return false;
    }
}
