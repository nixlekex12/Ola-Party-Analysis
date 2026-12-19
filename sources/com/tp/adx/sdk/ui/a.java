package com.tp.adx.sdk.ui;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.WindowManager;
import android.webkit.WebView;
import com.tp.adx.sdk.util.Views;
import com.tp.adx.sdk.util.WebViews;
import com.tradplus.ads.base.util.PrivacyDataInfo;

/* JADX INFO: loaded from: classes4.dex */
public class a extends WebView {
    public static boolean b;
    public InterfaceC0641a a;
    public boolean mIsDestroyed;

    /* JADX INFO: renamed from: com.tp.adx.sdk.ui.a$a, reason: collision with other inner class name */
    public interface InterfaceC0641a {
        void a();

        void a(String r1);

        void a(boolean r1);

        void b();

        void c();
    }

    public a(Context r2) {
        super(r2.getApplicationContext());
        new Handler(Looper.getMainLooper());
        a();
        WebViews.setDisableJSChromeClient(this);
        if (b == true) goto L6;
        a(getContext());
        b = true;
        return;
    }

    public a(Context r1, AttributeSet r2) {
        super(r1, r2);
        new Handler(Looper.getMainLooper());
        a();
        WebViews.setDisableJSChromeClient(this);
        if (b == true) goto L6;
        a(getContext());
        b = true;
        return;
    }

    public final void a() {
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
        getSettings().setSavePassword(false);
        removeJavascriptInterface("searchBoxJavaBridge_");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
    }

    public final void a(Context r9) {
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
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        WebViews.manageThirdPartyCookies(this);
    }

    @Deprecated
    public void setIsDestroyed(boolean r1) {
        this.mIsDestroyed = r1;
    }

    public void setLoadListener(InterfaceC0641a r1) {
        this.a = r1;
    }

    public void setWebViewScaleJS() {
        loadUrl("javascript:var meta = document.querySelector('meta[name=viewport]');if (!meta){meta = document.createElement('meta');meta.name = 'viewport'; meta.content = 'width=device-width,user-scalable=no,initial-scale=1,maximum-scale=1';document.getElementsByTagName('head')[0].appendChild(meta);}");
    }
}
