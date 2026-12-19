package com.yy.webservice.webwindow.webviewx;

import android.content.Context;
import android.webkit.WebView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface WebViewXReuseApi {
    boolean loadUrlBeforeWindowShownSwitchOn();

    @NotNull
    WebView obtainWebView(@NotNull Context r1);

    boolean preCreateWebView(@NotNull Context r1);

    boolean recycle(@Nullable WebView r1);

    void releaseOldestWebView(int r1);

    void setCallBack(@NotNull WebViewXReuseProxy.WebViewReuseCallBack r1);

    void setMaxCount(int r1);
}
