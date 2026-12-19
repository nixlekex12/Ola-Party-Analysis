package com.yy.appbase.service.web;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.yy.webservice.WebViewStyle;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.webwindow.webview.IWebViewEventListener;
import com.yy.webservice.webwindow.webview.WebViewController;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    IWebBusinessHandler a();

    @NonNull
    List<Rect> b();

    void c(IWebViewEventListener r1);

    void d(WebViewController.AbsAppearanceCallback r1);

    void destroy();

    void e(WebViewStyle r1);

    void loadUrl(String r1);

    void onPause();

    void onResume();
}
