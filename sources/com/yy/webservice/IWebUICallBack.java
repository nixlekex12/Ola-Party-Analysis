package com.yy.webservice;

import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.yy.webservice.event.parqam.IJsParam;
import com.yy.webservice.webwindow.webview.IWebIntentFilter;
import com.yy.webservice.webwindow.webview.IWebViewPermissionCallback;

/* JADX INFO: loaded from: classes10.dex */
public interface IWebUICallBack {
    String allSupportMethod();

    String appInfo();

    IJsParam callAppMethod(String r1, String r2, String r3, String r4, String r5);

    String getDefaultUA();

    @Nullable
    IWebIntentFilter getIntentFilter(String r1);

    String myselfUserInfo();

    boolean nativeGetGameIsInstall(String r1);

    void onInterceptBack(int r1);

    void onLoadResource(WebView r1, String r2);

    void onPageFinished(WebView r1, String r2);

    void onPageStarted(WebView r1, String r2, Bitmap r3);

    void onPermissionRequested(String r1, IWebViewPermissionCallback r2);

    void onReceivedError(WebView r1, int r2, String r3, String r4);

    void onReceivedHttpError(WebView r1, WebResourceRequest r2, WebResourceResponse r3);

    void onReceivedTitle(WebView r1, String r2);

    void requestExit();

    WebResourceResponse shouldInterceptRequest(WebView r1, WebResourceRequest r2);

    void shouldOverrideUrlLoading(WebView r1, String r2);

    String userToken();
}
