package com.yy.webservice.webwindow.webviewx;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.yy.base.logger.m;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class WebViewXReuseProxy {

    @NotNull
    public static final WebViewXReuseProxy INSTANCE = null;

    @NotNull
    private static final j impl$delegate = null;

    public interface WebViewReuseCallBack {
        boolean canCacheNow();

        boolean isSwitchOn();

        void onWebReused();
    }

    static {
        INSTANCE = new WebViewXReuseProxy();
        impl$delegate = k.b(WebViewXReuseProxy$impl$2.INSTANCE);
    }

    private WebViewXReuseProxy() {
    }

    @JvmStatic
    public static final void destroy(@Nullable WebView r3) {
        m.l("WebViewXReuseProxy", "destroy: view = " + r3 + ", impl = " + INSTANCE.getImpl(), new Object[0]);
        if (r3 != null) goto L5;
        return;
    L5:
        ViewParent r0 = r3.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r0).removeView(r3);
    L8:
        r3.destroy();
    }

    private final WebViewXReuseApi getImpl() {
        return (WebViewXReuseApi) impl$delegate.getValue();
    }

    @JvmStatic
    public static final boolean loadUrlBeforeWindowShownSwitchOn() {
        WebViewXReuseProxy r0 = INSTANCE;
        boolean r1 = r0.getImpl().loadUrlBeforeWindowShownSwitchOn();
        m.l("WebViewXReuseProxy", "loadUrlBeforeWindowShownSwitchOn: impl = " + r0.getImpl() + ", result = " + r1, new Object[0]);
        return r1;
    }

    @JvmStatic
    @NotNull
    public static final WebView obtainWebView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        WebViewXReuseProxy r0 = INSTANCE;
        WebView r4 = r0.getImpl().obtainWebView(r3);
        m.l("WebViewXReuseProxy", "obtainWebView: impl = " + r0.getImpl() + ", result = " + r4, new Object[0]);
        return r4;
    }

    @JvmStatic
    public static final boolean preCreateWebView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        WebViewXReuseProxy r0 = INSTANCE;
        boolean r4 = r0.getImpl().preCreateWebView(r3);
        m.l("WebViewXReuseProxy", "preCreateWebView: impl = " + r0.getImpl() + ", result = " + r4, new Object[0]);
        return r4;
    }

    @JvmStatic
    public static final boolean recycle(@Nullable WebView r4) {
        WebViewXReuseProxy r0 = INSTANCE;
        boolean r1 = r0.getImpl().recycle(r4);
        m.l("WebViewXReuseProxy", "recycle: view = " + r4 + ", impl = " + r0.getImpl() + ", result = " + r1, new Object[0]);
        return r1;
    }

    @JvmStatic
    public static final void releaseCachedWebs(int r1) {
        INSTANCE.getImpl().releaseOldestWebView(r1);
    }

    @JvmStatic
    public static final void setCallBack(@NotNull WebViewReuseCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        StringBuilder r0 = new StringBuilder();
        r0.append("setCallBack: impl = ");
        WebViewXReuseProxy r1 = INSTANCE;
        r0.append(r1.getImpl());
        m.l("WebViewXReuseProxy", r0.toString(), new Object[0]);
        r1.getImpl().setCallBack(r4);
    }

    @JvmStatic
    public static final void setMaxCount(int r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setMaxCount: value = ");
        r0.append(r4);
        r0.append(", impl = ");
        WebViewXReuseProxy r1 = INSTANCE;
        r0.append(r1.getImpl());
        m.l("WebViewXReuseProxy", r0.toString(), new Object[0]);
        r1.getImpl().setMaxCount(r4);
    }
}
