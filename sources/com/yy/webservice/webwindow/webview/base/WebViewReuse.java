package com.yy.webservice.webwindow.webview.base;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class WebViewReuse {
    private static int maxCount = 1;
    private static IWebViewReuseCallBack sCallBack;
    private static ArrayList<YYWebView> sRecycledWeb;

    public interface IWebViewReuseCallBack {
        boolean canCacheNow();

        boolean isSwitchOn();

        void onWebReused();
    }

    static {
    }

    public WebViewReuse() {
    }

    public static void destroy(WebView r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L6;
        ((ViewGroup) r1.getParent()).removeView(r1);
    L6:
        r1.destroy();
    }

    public static boolean loadUrlBeforeWindowShownSwitchOn() {
        if (3 == g.a()) goto L5;
    L7:
        IWebViewReuseCallBack r0 = sCallBack;
        if (r0 != null) goto L10;
        return false;
    L10:
        return r0.isSwitchOn();
    L5:
        if (d1.g("webviewstartloadopt", true) == false) goto L7;
        return true;
    }

    @NonNull
    public static YYWebView obtainWebView(Context r4) {
        m.l("WebViewReuse", "obtainWebView", new Object[0]);
        IWebViewReuseCallBack r1 = sCallBack;
        if (r1 == null) goto L17;
        if (r1.isSwitchOn() == false) goto L17;
        ArrayList<YYWebView> r2 = sRecycledWeb;
        if (r2 == null) goto L15;
        if (r2.size() <= 0) goto L15;
        YYWebView r5 = sRecycledWeb.remove(0);
        m.l("WebViewReuse", "obtainWebView use cache, web index:%d!", new Object[]{Integer.valueOf(r5.getWebViewIndex())});
        return r5;
    L15:
        return new YYWebView(r4);
    L17:
        return new YYWebView(r4);
    }

    public static boolean precreateWebView(Context r5) {
        m.l("WebViewReuse", "precreateWebView!", new Object[0]);
        ArrayList<YYWebView> r1 = sRecycledWeb;     // Catch: Exception -> L21
        if (r1 != null) goto L6;
    L10:
        IWebViewReuseCallBack r2 = sCallBack;     // Catch: Exception -> L21
        if (r2 != null) goto L13;
    L20:
        return false;
    L13:
        if (r2.canCacheNow() == false) goto L20;
        YYWebView r3 = new YYWebView(r5);     // Catch: Exception -> L21
        if (sRecycledWeb != null) goto L18;
        sRecycledWeb = new ArrayList(2);     // Catch: Exception -> L21
    L18:
        r3.loadUrl("about:blank");     // Catch: Exception -> L21
        sRecycledWeb.add(r3);     // Catch: Exception -> L21
        r3.setReused();     // Catch: Exception -> L21
        m.l("WebViewReuse", "precreateWebView, web index:%d!", new Object[]{Integer.valueOf(r3.getWebViewIndex())});     // Catch: Exception -> L21
        return true;
    L6:
        if (r1.size() <= 0) goto L10;
        if (g.e != 1) goto L10;
        return false;
    L21:
        e = move-exception;
        m.c("WebViewReuse", "precreateWebView", e, new Object[0]);
        return false;
    }

    public static boolean recycle(WebView r5) {
        m.l("WebViewReuse", "recycle!", new Object[0]);
        IWebViewReuseCallBack r1 = sCallBack;
        if (r1 != null) goto L5;
    L41:
        return false;
    L5:
        if (r1.isSwitchOn() == false) goto L41;
        if (sCallBack.canCacheNow() == false) goto L41;
        if ((r5 instanceof YYWebView) == true) goto L12;
        return false;
    L12:
        YYWebView r6 = (YYWebView) r5;
        if (r6 == null) goto L41;
        ArrayList<YYWebView> r2 = sRecycledWeb;
        if (r2 == null) goto L20;
        if (r2.size() >= maxCount) goto L41;
    L20:
        if (r6.canReuse() == true) goto L24;
        m.l("WebViewReuse", r6 + " must be release!", new Object[0]);
        return false;
    L24:
        if (sRecycledWeb != null) goto L26;
        sRecycledWeb = new ArrayList(2);
    L35:
        if ((r6.getParent() instanceof ViewGroup) == false) goto L37;
        ((ViewGroup) r6.getParent()).removeView(r6);
    L37:
        m.l("WebViewReuse", "recycled web index:%d!", new Object[]{Integer.valueOf(r6.getWebViewIndex())});
        r6.setReused();
        sRecycledWeb.add(r6);
        IWebViewReuseCallBack r7 = sCallBack;
        if (r7 == null) goto L40;
        r7.onWebReused();
    L40:
        return true;
    L26:
        int r3 = 0;
    L28:
        if (r3 >= sRecycledWeb.size()) goto L35;
        if (r6 == sRecycledWeb.get(r3)) goto L31;
        r3 = r3 + 1;
        goto L28
    L31:
        m.l("WebViewReuse", "has recycled!", new Object[0]);
        return false;
    }

    public static void releaseCachedWebs(int r5) {
        m.l("WebViewReuse", "releaseCacheBy:%d", new Object[]{Integer.valueOf(r5)});
        ArrayList<YYWebView> r1 = sRecycledWeb;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.size() <= 0) goto L13;
        YYWebView r2 = sRecycledWeb.get(0);
        sRecycledWeb.remove(0);
        if (r2 == null) goto L12;
        m.l("WebViewReuse", "releaseCacheBy:%d, web index:%d!", new Object[]{Integer.valueOf(r5), Integer.valueOf(r2.getWebViewIndex())});
        destroy(r2);
        return;
    L12:
        return;
    }

    public static void setCallBack(IWebViewReuseCallBack r0) {
        sCallBack = r0;
    }

    public static void setMaxCount(int r3) {
        m.l("WebViewReuse", "setMaxCount " + r3, new Object[0]);
        maxCount = r3;
    }
}
