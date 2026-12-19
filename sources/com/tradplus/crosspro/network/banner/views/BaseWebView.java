package com.tradplus.crosspro.network.banner.views;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.WindowManager;
import android.webkit.WebView;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.base.util.WebViews;
import com.tradplus.ads.common.util.Views;

/* JADX INFO: loaded from: classes4.dex */
public class BaseWebView extends WebView {
    private static boolean sDeadlockCleared;
    private final Handler handler;
    InnerHtmlLoadListener loadListener;
    protected boolean mIsDestroyed;

    public interface InnerHtmlLoadListener {
        void onClicked();

        void onDestory();

        void onJump(String r1);

        void onLoaded();
    }

    static {
    }

    public BaseWebView(Context r2) {
        super(r2.getApplicationContext());
        this.handler = new Handler(Looper.getMainLooper());
        restrictDeviceContentAccess();
        WebViews.setDisableJSChromeClient(this);
        if (sDeadlockCleared == true) goto L6;
        clearWebViewDeadlock(getContext());
        sDeadlockCleared = true;
        return;
    }

    public BaseWebView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.handler = new Handler(Looper.getMainLooper());
        restrictDeviceContentAccess();
        WebViews.setDisableJSChromeClient(this);
        if (sDeadlockCleared == true) goto L6;
        clearWebViewDeadlock(getContext());
        sDeadlockCleared = true;
        return;
    }

    private void clearWebViewDeadlock(Context r9) {
        if (PrivacyDataInfo.getInstance().getOSVersion() != 19) goto L6;
        WebView r0 = new WebView(r9.getApplicationContext());
        r0.setBackgroundColor(0);
        r0.loadDataWithBaseURL(null, "", "text/html", "UTF-8", null);
        WindowManager.LayoutParams r1 = new WindowManager.LayoutParams();
        r1.width = 1;
        r1.height = 1;
        r1.type = 2005;
        r1.flags = 16777240;
        r1.format = -2;
        r1.gravity = 8388659;
        ((WindowManager) r9.getSystemService("window")).addView(r0, r1);
        return;
    }

    private void delayedDestroy() {
        super.destroy();
    }

    private void restrictDeviceContentAccess() {
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
        getSettings().setSavePassword(false);
        removeJavascriptInterface("searchBoxJavaBridge_");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.mIsDestroyed == false) goto L5;
        return;
    L5:
        this.mIsDestroyed = true;
        Views.removeFromParent(this);
        removeAllViews();
        super.destroy();
    }

    public void loadHtmlResponse(String r1) {
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        WebViews.manageThirdPartyCookies(this);
    }

    @Deprecated
    void setIsDestroyed(boolean r1) {
        this.mIsDestroyed = r1;
    }

    public void setLoadListener(InnerHtmlLoadListener r1) {
        this.loadListener = r1;
    }

    protected void setWebViewScaleJS() {
        loadUrl("javascript:var meta = document.querySelector('meta[name=viewport]');if (!meta){meta = document.createElement('meta');meta.name = 'viewport'; meta.content = 'width=device-width,user-scalable=no,initial-scale=1,maximum-scale=1';document.getElementsByTagName('head')[0].appendChild(meta);}");
    }
}
