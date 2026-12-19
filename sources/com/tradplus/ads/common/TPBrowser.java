package com.tradplus.ads.common;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieSyncManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.util.WebViews;
import com.tradplus.ads.common.util.Drawables;

/* JADX INFO: loaded from: classes4.dex */
public class TPBrowser extends Activity {
    private DoubleTimeTracker dwellTimeTracker;
    private ImageButton mBackButton;
    private ImageButton mCloseButton;
    private String mDspCreativeId;
    private ImageButton mForwardButton;
    private ImageButton mRefreshButton;
    private WebView mWebView;

    public TPBrowser() {
    }

    static /* synthetic */ WebView access$000(TPBrowser r0) {
        return r0.mWebView;
    }

    private void enableCookies() {
        CookieSyncManager.createInstance(this);
        CookieSyncManager.getInstance().startSync();
    }

    private ImageButton getButton(Drawable r5) {
        ImageButton r0 = new ImageButton(this);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-2, -2, 1.0f);
        r1.gravity = 16;
        r0.setLayoutParams(r1);
        r0.setImageDrawable(r5);
        return r0;
    }

    private View getTPBrowserView() {
        LinearLayout r0 = new LinearLayout(this);
        r0.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        r0.setOrientation(1);
        RelativeLayout r3 = new RelativeLayout(this);
        r3.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        r0.addView(r3);
        LinearLayout r4 = new LinearLayout(this);
        r4.setId(1);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -2);
        r6.addRule(12);
        r4.setLayoutParams(r6);
        r4.setBackgroundDrawable(Drawables.BACKGROUND.createDrawable(this));
        r3.addView(r4);
        this.mBackButton = getButton(Drawables.LEFT_ARROW.createDrawable(this));
        this.mForwardButton = getButton(Drawables.RIGHT_ARROW.createDrawable(this));
        this.mRefreshButton = getButton(Drawables.REFRESH.createDrawable(this));
        this.mCloseButton = getButton(Drawables.CLOSE.createDrawable(this));
        r4.addView(this.mBackButton);
        r4.addView(this.mForwardButton);
        r4.addView(this.mRefreshButton);
        r4.addView(this.mCloseButton);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-1, -1);
        r5.addRule(2, 1);
        this.mWebView.setLayoutParams(r5);
        r3.addView(this.mWebView);
        return r0;
    }

    private void initializeButtons() {
        this.mBackButton.setBackgroundColor(0);
        this.mBackButton.setOnClickListener(new AnonymousClass2(this));
        this.mForwardButton.setBackgroundColor(0);
        this.mForwardButton.setOnClickListener(new AnonymousClass3(this));
        this.mRefreshButton.setBackgroundColor(0);
        this.mRefreshButton.setOnClickListener(new AnonymousClass4(this));
        this.mCloseButton.setBackgroundColor(0);
        this.mCloseButton.setOnClickListener(new AnonymousClass5(this));
    }

    private void initializeWebView() {
        WebSettings r0 = this.mWebView.getSettings();
        r0.setJavaScriptEnabled(true);
        r0.setSavePassword(false);
        r0.setSupportZoom(true);
        r0.setBuiltInZoomControls(true);
        r0.setUseWideViewPort(true);
        r0.setAllowFileAccessFromFileURLs(false);
        r0.setAllowFileAccess(false);
        r0.setSavePassword(false);
        this.mDspCreativeId = getIntent().getStringExtra("tp-dsp-creative-id");
        this.mWebView.removeJavascriptInterface("searchBoxJavaBridge_");
        this.mWebView.removeJavascriptInterface("accessibility");
        this.mWebView.removeJavascriptInterface("accessibilityTraversal");
        this.mWebView.loadUrl(getIntent().getStringExtra("URL"));
        this.mWebView.setWebViewClient(new BrowserWebViewClient(this));
        this.mWebView.setWebChromeClient(new AnonymousClass1(this));
    }

    @Override // android.app.Activity
    public void finish() {
        ((ViewGroup) getWindow().getDecorView()).removeAllViews();
        super.finish();
    }

    public ImageButton getBackButton() {
        return this.mBackButton;
    }

    public ImageButton getCloseButton() {
        return this.mCloseButton;
    }

    public ImageButton getForwardButton() {
        return this.mForwardButton;
    }

    public ImageButton getRefreshButton() {
        return this.mRefreshButton;
    }

    public WebView getWebView() {
        return this.mWebView;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle r3) {
        super.onCreate(r3);
        setResult(-1);
        getWindow().requestFeature(2);
        getWindow().setFeatureInt(2, -1);
        this.dwellTimeTracker = new DoubleTimeTracker();
        initializeWebView();
        initializeButtons();
        enableCookies();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mWebView.destroy();
        this.mWebView = null;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        CookieSyncManager.getInstance().stopSync();
        WebViews.onPause(this.mWebView, isFinishing());
        this.dwellTimeTracker.pause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        CookieSyncManager.getInstance().startSync();
        WebViews.onResume(this.mWebView);
        this.dwellTimeTracker.start();
    }

    @Deprecated
    void setWebView(WebView r1) {
        this.mWebView = r1;
    }
}
