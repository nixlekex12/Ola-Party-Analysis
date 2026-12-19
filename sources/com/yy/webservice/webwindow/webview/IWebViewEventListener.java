package com.yy.webservice.webwindow.webview;

import android.graphics.Bitmap;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes10.dex */
public interface IWebViewEventListener {
    boolean onJsAlert(WebView r1, String r2, String r3, JsResult r4);

    boolean onJsBeforeUnload(WebView r1, String r2, String r3, JsResult r4);

    boolean onJsConfirm(WebView r1, String r2, String r3, JsResult r4);

    boolean onJsPrompt(WebView r1, String r2, String r3, String r4, JsPromptResult r5);

    boolean onJsTimeout();

    void onLoadResource(WebView r1, String r2);

    void onPageFinished(WebView r1, String r2);

    void onPageStarted(WebView r1, String r2, Bitmap r3);

    void onProgressChanged(WebView r1, int r2);

    void onReceivedError(WebView r1, int r2, String r3, String r4);

    void onReceivedHttpError(WebView r1, WebResourceRequest r2, WebResourceResponse r3);

    void onReceivedIcon(WebView r1, Bitmap r2);

    void onReceivedTitle(WebView r1, String r2);

    void onReceivedTouchIconUrl(WebView r1, String r2, boolean r3);

    void onRequestFocus(WebView r1);

    WebResourceResponse shouldInterceptRequest(WebView r1, WebResourceRequest r2);

    boolean shouldOverrideUrlLoading(WebView r1, String r2);
}
