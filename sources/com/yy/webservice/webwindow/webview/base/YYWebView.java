package com.yy.webservice.webwindow.webview.base;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.hiyo.webviewx.a;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.memoryrecycle.views.g;
import com.yy.base.memoryrecycle.views.p;
import com.yy.base.utils.d1;

/* JADX INFO: loaded from: classes10.dex */
public class YYWebView extends WebView implements g, a {
    private static int sWebViewCount = 0;
    private static int sWebViewIndex = 1;
    private p mCallbackHandler;
    private boolean mDestroy;
    private boolean mIsAttachToWindow;
    private boolean mReused;
    private int mWebViewIndex;
    private int reuseTime;

    static {
    }

    public YYWebView(Context r2) {
        super(getFixedContext(r2));
        this.mWebViewIndex = -1;
        this.mDestroy = false;
        this.reuseTime = 0;
        this.mCallbackHandler = new p("YYWebView");
        int r3 = sWebViewIndex;
        this.mWebViewIndex = r3;
        sWebViewIndex = r3 + 1;
        count(true);
    }

    public YYWebView(Context r1, AttributeSet r2) {
        super(getFixedContext(r1), r2);
        this.mWebViewIndex = -1;
        this.mDestroy = false;
        this.reuseTime = 0;
        this.mCallbackHandler = new p("YYWebView");
        int r3 = sWebViewIndex;
        this.mWebViewIndex = r3;
        sWebViewIndex = r3 + 1;
        count(true);
    }

    public YYWebView(Context r1, AttributeSet r2, int r3) {
        super(getFixedContext(r1), r2, r3);
        this.mWebViewIndex = -1;
        this.mDestroy = false;
        this.reuseTime = 0;
        this.mCallbackHandler = new p("YYWebView");
        int r4 = sWebViewIndex;
        this.mWebViewIndex = r4;
        sWebViewIndex = r4 + 1;
        count(true);
    }

    public YYWebView(Context r1, AttributeSet r2, int r3, boolean r4) {
        super(getFixedContext(r1), r2, r3, r4);
        this.mWebViewIndex = -1;
        this.mDestroy = false;
        this.reuseTime = 0;
        this.mCallbackHandler = new p("YYWebView");
        int r5 = sWebViewIndex;
        this.mWebViewIndex = r5;
        sWebViewIndex = r5 + 1;
        count(true);
    }

    private void count(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = sWebViewCount + 1;
    L5:
        sWebViewCount = r2;
        return;
    L4:
        r2 = sWebViewCount - 1;
        goto L5
    }

    private static Context getFixedContext(Context r2) {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        return r2;
    L5:
        if (d1.g("disable_webview_replace_context", false) == false) goto L7;
        return r2;
    L7:
        return r2.createConfigurationContext(new Configuration());
    }

    public static int getWebViewCount() {
        return sWebViewCount;
    }

    public static int getsWebViewIndex() {
        return sWebViewIndex;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void addListener(g.a r2) {
        this.mCallbackHandler.a(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    public boolean canReuse() {
        if (this.reuseTime >= d1.l("webviewreusetime", 15)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return true;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        super.destroy();
        this.mDestroy = true;
        count(false);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public Drawable getBackgroundInner() {
        return super.getBackground();
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public View getTheRealView() {
        return this;
    }

    public int getWebViewIndex() {
        return this.mWebViewIndex;
    }

    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isAttachToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // com.hiyo.webviewx.a
    public boolean isDestroy() {
        return this.mDestroy;
    }

    @Override // com.hiyo.webviewx.a
    public boolean isReused() {
        return this.mReused;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isWindowInVisible() {
        return this.mCallbackHandler.k();
    }

    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        this.mIsAttachToWindow = true;
        super.onAttachedToWindow();
        this.mCallbackHandler.l(this);
        m.l("YYWebView", "onAttachedToWindow url: %s", new Object[]{getUrl()});
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.mIsAttachToWindow = false;
        super.onDetachedFromWindow();
        this.mCallbackHandler.m(this);
        m.l("YYWebView", "onDetachedFromWindow url: %s", new Object[]{getUrl()});
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        this.mCallbackHandler.p(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        this.mCallbackHandler.q(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void removeListener(g.a r2) {
        this.mCallbackHandler.s(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void setBackgroundToNull() {
        super.setBackgroundDrawable(null);
    }

    @Override // android.webkit.WebView, android.view.View
    public void setOverScrollMode(int r2) {
        super.setOverScrollMode(r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("YYWebView", e);
    }

    public void setReused() {
        this.reuseTime++;
        this.mReused = true;
    }

    @Override // com.hiyo.webviewx.a
    public void setWebViewCrashListener(@Nullable a.InterfaceC0517a r1) {
    }
}
