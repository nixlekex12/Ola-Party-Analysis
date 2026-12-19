package com.tp.adx.sdk.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JsResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tp.adx.sdk.util.InnerLog;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.tp.adx.sdk.ui.a {
    public static final String k = null;
    public boolean d;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;

    public class a extends WebViewClient {
        public int a;
        public final /* synthetic */ c b;

        public a(c r1) {
            this.b = r1;
            this.a = 0;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r2, String r3) {
            Log.i("InnerSDK", "InnerMraidWebView onPageFinished 页面加载完成: ");
            int r4 = this.a - 1;
            this.a = r4;
            if (r4 != 0) goto L11;
            c r5 = this.b;
            if (r5.i == false) goto L7;
            return;
        L7:
            c.d(r5, true);
            com.tp.adx.sdk.ui.a.InterfaceC0641a r6 = this.b.a;
            if (r6 == null) goto L12;
            r6.a();
            return;
        L12:
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
            Log.i("InnerSDK", "InnerMraidWebView onPageStarted 页面加载开始: ");
            this.a = Math.max(this.a, 1);
            this.b.setWebViewScaleJS();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r3, WebResourceRequest r4, WebResourceError r5) {
            StringBuilder r0 = com.tp.ads.b.a("onReceivedError:");
            r0.append(r5.toString());
            InnerLog.v(r0.toString());
            super.onReceivedError(r3, r4, r5);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
            StringBuilder r0 = com.tp.ads.b.a("onReceivedHttpError:");
            r0.append(r5.toString());
            InnerLog.v(r0.toString());
            super.onReceivedHttpError(r3, r4, r5);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView r3, SslErrorHandler r4, SslError r5) {
            StringBuilder r0 = com.tp.ads.b.a("onReceivedSslError:");
            r0.append(r5.toString());
            InnerLog.v("InnerSDK", r0.toString());
            super.onReceivedSslError(r3, r4, r5);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView r3, WebResourceRequest r4) {
            if (PrivacyDataInfo.getInstance().getOSVersion() < 21) goto L11;
            if (r4.getUrl().toString().equals("mraid.js") == false) goto L9;
            return c.b(this.b);
        L9:
            return super.shouldInterceptRequest(r3, r4);
        L11:
            return super.shouldInterceptRequest(r3, r4);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView r3, String r4) {
            this.b.getClass();
            if ("mraid.js".equals(Uri.parse(r4.toLowerCase(Locale.US)).getLastPathSegment()) == false) goto L7;
            return c.b(this.b);
        L7:
            return super.shouldInterceptRequest(r3, r4);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r2, String r3) {
            InnerLog.v("shouldOverrideUrlLoading:" + r3);
            this.a = this.a + 1;
            com.tp.adx.sdk.ui.a.InterfaceC0641a r4 = this.b.a;
            if (r4 == null) goto L5;
            r4.a(r3);
        L5:
            return true;
        }
    }

    public class b extends WebChromeClient {
        public b(c r1) {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView r1, String r2, String r3, JsResult r4) {
            r4.confirm();
            return true;
        }
    }

    static {
        StringBuilder r0 = com.tp.ads.b.a("javascript:");
        r0.append(com.tp.ads.c.a);
        k = r0.toString();
    }

    public c(Context r3) {
        super(r3);
        this.f = 0;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.j = this.j;
        if (PrivacyDataInfo.getInstance().getOSVersion() <= 22) goto L5;
    L9:
        e();
        f();
        setBackgroundColor(0);
        g();
        return;
    L5:
        if (getVisibility() != 0) goto L7;
        boolean r0 = true;
    L8:
        this.d = r0;
        goto L9
    L7:
        r0 = false;
        goto L8
    }

    public static WebResourceResponse b(c r3) {
        r3.getClass();
        ByteArrayInputStream r4 = new ByteArrayInputStream(k.getBytes());
        InnerLog.v("createMraidInjectionResponse");
        return new WebResourceResponse("text/javascript", "UTF-8", r4);
    }

    public static /* synthetic */ boolean d(c r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    private void setMraidViewable(boolean r2) {
        if (this.d != r2) goto L5;
        return;
    L5:
        this.d = r2;
        com.tp.adx.sdk.ui.a.InterfaceC0641a r0 = this.a;
        if (r0 == null) goto L9;
        r0.a(r2);
        return;
    }

    public void c(String r3) {
        InnerLog.i("injectJavaScript: " + r3);
        loadUrl("javascript:" + r3);
    }

    @Override // com.tp.adx.sdk.ui.a, android.webkit.WebView
    public void destroy() {
        super.destroy();
        this.a = null;
    }

    public final void e() {
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        requestFocus();
    }

    public final void f() {
        WebSettings r0 = getSettings();
        r0.setJavaScriptEnabled(true);
        if (PrivacyDataInfo.getInstance().getOSVersion() >= 33) goto L5;
        r0.setAppCacheEnabled(true);
        r0.setAppCacheMaxSize(1048576);
        r0.setAppCachePath(getContext().getCacheDir().getAbsolutePath());
    L5:
        r0.setAllowFileAccess(true);
        r0.setBuiltInZoomControls(true);
        r0.setJavaScriptCanOpenWindowsAutomatically(true);
        r0.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        r0.setDomStorageEnabled(true);
        r0.setSupportZoom(false);
        r0.setSavePassword(false);
        r0.setDatabaseEnabled(true);
        r0.setUseWideViewPort(true);
        r0.setLoadWithOverviewMode(true);
        r0.setRenderPriority(WebSettings.RenderPriority.HIGH);
        if (PrivacyDataInfo.getInstance().getOSVersion() < 17) goto L27;
        r0.setMediaPlaybackRequiresUserGesture(false);
    L27:
    L12:
        th = move-exception;
        th.printStackTrace();
    L29:
    L18:
        e = move-exception;
        e.printStackTrace();
    L21:
        if (PrivacyDataInfo.getInstance().getOSVersion() < 11) goto L31;
        Method r3 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", new Class[]{Boolean.TYPE});     // Catch: Exception -> L24
        r3.setAccessible(true);     // Catch: Exception -> L24
        r3.invoke(r0, new Object[]{Boolean.FALSE});     // Catch: Exception -> L24
        return;
    L32:
        return;
    L31:
        return;
    L15:
        if (PrivacyDataInfo.getInstance().getOSVersion() < 21) goto L21;
        r0.setMixedContentMode(0);     // Catch: Exception -> L18
        goto L21
    L9:
        if (PrivacyDataInfo.getInstance().getOSVersion() < 16) goto L29;
        r0.setAllowUniversalAccessFromFileURLs(true);     // Catch: Throwable -> L12
        goto L29
    }

    public final void g() {
        setWebViewClient(new a(this));
        setWebChromeClient(new b(this));
    }

    @Override // com.tp.adx.sdk.ui.a
    public void loadHtmlResponse(String r8) {
        this.i = false;
        loadDataWithBaseURL(null, r8, "text/html", "utf-8", null);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        super.loadUrl(r1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.tp.adx.sdk.ui.a.InterfaceC0641a r0 = this.a;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        super.onDetachedFromWindow();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent r6) {
        if (r6.getAction() != 0) goto L6;
        this.f = (int) r6.getX();
        this.g = (int) r6.getY();
        this.h = true;
    L6:
        if (r6.getAction() != 2) goto L13;
        int r0 = (int) r6.getX();
        int r2 = (int) r6.getY();
        if (Math.abs(r0 - this.f) <= 100) goto L10;
    L11:
        this.h = false;
        goto L13
    L10:
        if (Math.abs(r2 - this.g) > 100) goto L11;
    L13:
        if (r6.getAction() != 1) goto L20;
        if (this.h == false) goto L20;
        this.h = false;
        com.tp.adx.sdk.ui.a.InterfaceC0641a r1 = this.a;
        if (r1 == null) goto L20;
        r1.b();
    L20:
        if (r6.getAction() != 3) goto L23;
        this.h = false;
    L23:
        return super.onTouchEvent(r6);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (r2 != 0) goto L5;
        boolean r3 = true;
    L6:
        setMraidViewable(r3);
        return;
    L5:
        r3 = false;
        goto L6
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (this.mIsDestroyed == false) goto L5;
        return;
    L5:
        WebSettings r0 = getSettings();
        if (r0 != null) goto L8;
        return;
    L8:
        r0.setJavaScriptEnabled(false);
        super.stopLoading();
        r0.setJavaScriptEnabled(true);
    }
}
