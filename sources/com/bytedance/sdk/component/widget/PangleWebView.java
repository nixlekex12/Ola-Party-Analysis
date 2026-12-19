package com.bytedance.sdk.component.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.Ju;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class PangleWebView extends WebView {
    private boolean Jd;
    private boolean NB;
    private final HashSet<String> icD;
    public long pvs;
    private pvs sUS;
    private boolean vG;

    public PangleWebView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.icD = new HashSet();
        this.pvs = System.currentTimeMillis();
        pvs();
    }

    public PangleWebView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.icD = new HashSet();
        this.pvs = System.currentTimeMillis();
        pvs();
    }

    private void icD() {
        if (this.vG == false) goto L5;
        return;
    L5:
        ViewParent r0 = getParent();
        if ((r0 instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r0).removeView(this);
    L8:
        setOnClickListener(null);
        setOnTouchListener(null);
        Iterator<String> r1 = this.icD.iterator();
    L10:
        if (r1.hasNext() == false) goto L12;
        super.removeJavascriptInterface(r1.next());
        goto L10
    }

    private void pvs() {
        WebSettings r0 = getSettings();
        r0.setSupportZoom(false);
        r0.setDisplayZoomControls(false);
        r0.setBuiltInZoomControls(false);
        r0.setSupportMultipleWindows(false);
        r0.setAllowFileAccess(false);
        r0.setSavePassword(false);
        setWebViewClient(new SSWebView.pvs());
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object r2, String r3) {
        toString();
        if (this.vG == false) goto L5;
    L8:
        Ju.pvs("TTAD.PangleWebView", "addJavascriptInterface: has destroyed or has recycler");
        return;
    L5:
        if (this.NB == true) goto L8;
        super.addJavascriptInterface(r2, r3);
        this.icD.add(r3);
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean r2) {
        if (this.vG == false) goto L5;
    L8:
        Ju.pvs("TTAD.PangleWebView", "clearCache: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L8;
        super.clearCache(r2);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        toString();
        if (this.vG == false) goto L5;
        return;
    L5:
        this.vG = true;
        icD();
        super.destroy();
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String r2, ValueCallback<String> r3) {
        if (this.vG == false) goto L5;
    L8:
        if (r3 == null) goto L11;
        Ju.pvs("TTAD.PangleWebView", "evaluateJavascript: has destroyed or recycler, ".concat(String.valueOf(r2)));
        r3.onReceiveValue("");
        return;
    L11:
        return;
    L5:
        if (this.NB == true) goto L8;
        super.evaluateJavascript(r2, r3);
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (this.vG == false) goto L5;
    L8:
        Ju.pvs("TTAD.PangleWebView", "goBack: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L8;
        super.goBack();
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int r2) {
        if (this.vG == false) goto L5;
    L8:
        Ju.pvs("TTAD.PangleWebView", "goBackOrForward: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L8;
        super.goBackOrForward(r2);
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (this.vG == false) goto L5;
    L8:
        Ju.pvs("TTAD.PangleWebView", "goForward: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L8;
        super.goForward();
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String r2, String r3, String r4, String r5, String r6) {
        if (this.vG == false) goto L5;
    L8:
        Ju.pvs("TTAD.PangleWebView", "loadDataWithBaseURL: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L8;
        super.loadDataWithBaseURL(r2, r3, r4, r5, r6);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String r3) {
        if (this.vG == false) goto L5;
    L15:
        Ju.pvs("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L15;
        super.loadUrl(r3);     // Catch: Exception -> L8 Throwable -> L10 NoClassDefFoundError -> L12
        return;
    L10:
        e = move-exception;
        Ju.pvs("TTAD.PangleWebView", "loadUrl: ", e);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String r3, Map<String, String> r4) {
        if (this.vG == false) goto L5;
    L15:
        Ju.pvs("TTAD.PangleWebView", "loadUrl: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L15;
        super.loadUrl(r3, r4);     // Catch: Exception -> L8 Throwable -> L10 NoClassDefFoundError -> L12
        return;
    L10:
        e = move-exception;
        Ju.pvs("TTAD.PangleWebView", "loadUrl: ", e);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        toString();
        if (this.Jd == false) goto L6;
        destroy();
        return;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onDraw(Canvas r2) {
        if (this.vG == false) goto L5;
        return;
    L5:
        if (this.NB == true) goto L9;
        super.onDraw(r2);
        return;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        if (this.vG == false) goto L5;
    L9:
        setMeasuredDimension(0, 0);
        return;
    L5:
        if (this.NB == true) goto L9;
        super.onMeasure(r2, r3);
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (this.vG == false) goto L5;
    L11:
        Ju.pvs("TTAD.PangleWebView", "onPause: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L11;
        super.onPause();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        Ju.pvs("TTAD.PangleWebView", "onPause: ", e);
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (this.vG == false) goto L5;
    L11:
        Ju.pvs("TTAD.PangleWebView", "onResume: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L11;
        super.onResume();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        Ju.pvs("TTAD.PangleWebView", "onResume: ", e);
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        if (this.vG == false) goto L5;
        return;
    L5:
        if (this.NB == true) goto L9;
        super.pauseTimers();
        return;
    }

    @Override // android.webkit.WebView
    public void reload() {
        if (this.vG == false) goto L5;
    L8:
        Ju.pvs("TTAD.PangleWebView", "reload: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L8;
        super.reload();
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String r2) {
        if (this.vG == false) goto L5;
        return;
    L5:
        if (this.NB == true) goto L9;
        super.removeJavascriptInterface(r2);
        this.icD.remove(r2);
        return;
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        if (this.vG == false) goto L5;
        return;
    L5:
        if (this.NB == true) goto L9;
        super.resumeTimers();
        return;
    }

    public void setArbitrageTouchListener(pvs r1) {
        this.sUS = r1;
    }

    public void setDestroyOnDetached(boolean r1) {
        this.Jd = r1;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener r2) {
        pvs r0 = this.sUS;
        if (r0 != null) goto L6;
        super.setOnTouchListener(r2);
        return;
    L6:
        r0.pvs(r2);
        super.setOnTouchListener(this.sUS);
    }

    public void setRecycler(boolean r1) {
        this.NB = r1;
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (this.vG == false) goto L5;
    L11:
        Ju.pvs("TTAD.PangleWebView", "stopLoading: has destroyed or recycler");
        return;
    L5:
        if (this.NB == true) goto L11;
        super.stopLoading();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        Ju.pvs("TTAD.PangleWebView", "stopLoading: ", e);
    }
}
