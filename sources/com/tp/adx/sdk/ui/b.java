package com.tp.adx.sdk.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.tp.adx.sdk.ui.a {
    public int d;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;

    public class a extends WebViewClient {
        public int a;
        public final /* synthetic */ b b;

        public a(b r1) {
            this.b = r1;
            this.a = 0;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r2, String r3) {
            int r4 = this.a - 1;
            this.a = r4;
            if (r4 != 0) goto L11;
            b r5 = this.b;
            if (r5.h == false) goto L7;
            return;
        L7:
            b.b(r5, true);
            com.tp.adx.sdk.ui.a.InterfaceC0641a r6 = this.b.a;
            if (r6 == null) goto L12;
            r6.a();
            return;
        L12:
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
            this.a = Math.max(this.a, 1);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r2, String r3) {
            this.a++;
            com.tp.adx.sdk.ui.a.InterfaceC0641a r4 = this.b.a;
            if (r4 == null) goto L5;
            r4.a(r3);
        L5:
            return true;
        }
    }

    public b(Context r1, boolean r2) {
        super(r1);
        this.d = 0;
        this.f = 0;
        this.g = false;
        this.h = false;
        this.i = this.i;
        c();
        d();
        setBackgroundColor(0);
        e();
    }

    public static /* synthetic */ boolean b(b r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    public final void c() {
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        requestFocus();
    }

    public final void d() {
        WebSettings r0 = getSettings();
        r0.setJavaScriptEnabled(true);
        if (Build.VERSION.SDK_INT >= 33) goto L5;
        r0.setAppCacheEnabled(true);
        r0.setAppCacheMaxSize(1048576);
        r0.setAppCachePath(getContext().getCacheDir().getAbsolutePath());
    L5:
        r0.setDatabasePath(getContext().getCacheDir().getAbsolutePath());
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
        if (PrivacyDataInfo.getInstance().getOSVersion() < 17) goto L29;
        r0.setMediaPlaybackRequiresUserGesture(false);
    L29:
    L12:
        th = move-exception;
        th.printStackTrace();
    L25:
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
        if (PrivacyDataInfo.getInstance().getOSVersion() < 16) goto L25;
        r0.setAllowUniversalAccessFromFileURLs(true);     // Catch: Throwable -> L12
        goto L25
    }

    @Override // com.tp.adx.sdk.ui.a, android.webkit.WebView
    public void destroy() {
        super.destroy();
        this.a = null;
    }

    public final void e() {
        setWebViewClient(new a(this));
    }

    @Override // com.tp.adx.sdk.ui.a
    public void loadHtmlResponse(String r8) {
        this.h = false;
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
        this.d = (int) r6.getX();
        this.f = (int) r6.getY();
        this.g = true;
    L6:
        if (r6.getAction() != 2) goto L13;
        int r0 = (int) r6.getX();
        int r2 = (int) r6.getY();
        if (Math.abs(r0 - this.d) <= 100) goto L10;
    L11:
        this.g = false;
        goto L13
    L10:
        if (Math.abs(r2 - this.f) > 100) goto L11;
    L13:
        if (r6.getAction() != 1) goto L20;
        if (this.g == false) goto L20;
        this.g = false;
        com.tp.adx.sdk.ui.a.InterfaceC0641a r1 = this.a;
        if (r1 == null) goto L20;
        r1.b();
    L20:
        if (r6.getAction() != 3) goto L23;
        this.g = false;
    L23:
        return super.onTouchEvent(r6);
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
