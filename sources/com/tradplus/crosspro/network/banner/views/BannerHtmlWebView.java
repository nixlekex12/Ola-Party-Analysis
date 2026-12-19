package com.tradplus.crosspro.network.banner.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class BannerHtmlWebView extends BaseWebView {
    private Context context;
    private int mDownX;
    private int mDownY;
    private boolean mIsLoaded;
    private boolean mIsWaitUpEvent;

    class a extends WebViewClient {
        private int a;
        final /* synthetic */ BannerHtmlWebView b;

        a(BannerHtmlWebView r1) {
            this.b = r1;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r1, String r2) {
            int r3 = this.a - 1;
            this.a = r3;
            if (r3 == 0) goto L5;
            return;
        L5:
            if (BannerHtmlWebView.access$000(this.b) == false) goto L7;
            return;
        L7:
            BannerHtmlWebView.access$002(this.b, true);
            BaseWebView.InnerHtmlLoadListener r4 = this.b.loadListener;
            if (r4 == null) goto L12;
            r4.onLoaded();
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
            this.a = Math.max(this.a, 1);
            this.b.setWebViewScaleJS();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r2, String r3) {
            this.a++;
            BaseWebView.InnerHtmlLoadListener r4 = this.b.loadListener;
            if (r4 == null) goto L5;
            r4.onJump(r3);
        L5:
            return true;
        }
    }

    public BannerHtmlWebView(Context r1) {
        super(r1);
        this.context = r1;
        disableScrollingAndZoom();
        initializeWebView();
        setBackgroundColor(0);
        setWebViewClient();
    }

    public BannerHtmlWebView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    static /* synthetic */ boolean access$000(BannerHtmlWebView r0) {
        return r0.mIsLoaded;
    }

    static /* synthetic */ boolean access$002(BannerHtmlWebView r0, boolean r1) {
        r0.mIsLoaded = r1;
        return r1;
    }

    private void disableScrollingAndZoom() {
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        requestFocus();
    }

    private void initializeWebView() {
        WebSettings r0 = getSettings();
        r0.setJavaScriptEnabled(true);
        if (PrivacyDataInfo.getInstance().getOSVersion() >= 33) goto L5;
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
        if (PrivacyDataInfo.getInstance().getOSVersion() < 17) goto L27;
        r0.setMediaPlaybackRequiresUserGesture(false);
    L27:
        if (PrivacyDataInfo.getInstance().getOSVersion() < 16) goto L23;
        r0.setAllowUniversalAccessFromFileURLs(true);     // Catch: Throwable -> L21
    L23:
    L15:
        e = move-exception;
        e.printStackTrace();
    L18:
        if (PrivacyDataInfo.getInstance().getOSVersion() < 11) goto L29;
        Method r3 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", new Class[]{Boolean.TYPE});     // Catch: Exception -> L22
        r3.setAccessible(true);     // Catch: Exception -> L22
        r3.invoke(r0, new Object[]{Boolean.FALSE});     // Catch: Exception -> L22
        return;
    L30:
        return;
    L29:
        return;
    L12:
        if (PrivacyDataInfo.getInstance().getOSVersion() < 21) goto L18;
        r0.setMixedContentMode(0);     // Catch: Exception -> L15
        goto L18
    }

    private void setWebViewClient() {
        setWebViewClient(new a(this));
    }

    @Override // com.tradplus.crosspro.network.banner.views.BaseWebView, android.webkit.WebView
    public void destroy() {
        super.destroy();
        this.loadListener = null;
    }

    @Override // com.tradplus.crosspro.network.banner.views.BaseWebView
    public void loadHtmlResponse(String r8) {
        this.mIsLoaded = false;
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
    protected void onDetachedFromWindow() {
        BaseWebView.InnerHtmlLoadListener r0 = this.loadListener;
        if (r0 == null) goto L5;
        r0.onDestory();
    L5:
        super.onDetachedFromWindow();
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent r6) {
        if (r6.getAction() != 0) goto L6;
        this.mDownX = (int) r6.getX();
        this.mDownY = (int) r6.getY();
        this.mIsWaitUpEvent = true;
    L6:
        if (r6.getAction() != 2) goto L13;
        int r0 = (int) r6.getX();
        int r2 = (int) r6.getY();
        if (Math.abs(r0 - this.mDownX) <= 100) goto L10;
    L11:
        this.mIsWaitUpEvent = false;
        goto L13
    L10:
        if (Math.abs(r2 - this.mDownY) > 100) goto L11;
    L13:
        if (r6.getAction() != 1) goto L20;
        if (this.mIsWaitUpEvent == false) goto L20;
        this.mIsWaitUpEvent = false;
        BaseWebView.InnerHtmlLoadListener r1 = this.loadListener;
        if (r1 == null) goto L20;
        r1.onClicked();
    L20:
        if (r6.getAction() != 3) goto L23;
        this.mIsWaitUpEvent = false;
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
