package com.yy.webservice.webwindow.webviewx;

import android.content.Context;
import android.webkit.WebView;
import com.yy.webservice.webwindow.webview.base.WebViewReuse;
import com.yy.webservice.webwindow.webview.base.YYWebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class OriginalWebViewXReuse implements WebViewXReuseApi {
    public OriginalWebViewXReuse() {
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public boolean loadUrlBeforeWindowShownSwitchOn() {
        return WebViewReuse.loadUrlBeforeWindowShownSwitchOn();
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    @NotNull
    public WebView obtainWebView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        YYWebView r3 = WebViewReuse.obtainWebView(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtainWebView(context)");
        return r3;
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public boolean preCreateWebView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return WebViewReuse.precreateWebView(r2);
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public boolean recycle(@Nullable WebView r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return WebViewReuse.recycle(r1);
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public void releaseOldestWebView(int r1) {
        WebViewReuse.releaseCachedWebs(r1);
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public void setCallBack(@NotNull final WebViewXReuseProxy.WebViewReuseCallBack r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        WebViewReuse.setCallBack(new AnonymousClass1(r2));
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public void setMaxCount(int r1) {
        WebViewReuse.setMaxCount(r1);
    }

    @NotNull
    public String toString() {
        return "Original";
    }
}
