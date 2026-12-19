package com.yy.webservice.webwindow.webview;

import android.os.Build;
import android.webkit.WebView;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.webservice.webwindow.webview.base.YYWebView;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class WebViewProtecter {
    private static ArrayList<WebView> sCacheWebViews;
    private static ArrayList<WebView> sNeedDestryWebViews;

    public WebViewProtecter() {
    }

    public static void destroy(WebView r3) {
        if (r3 != null) goto L4;
    L27:
        destroyReal(r3);
        return;
    L4:
        if (isSwitchOn() == false) goto L27;
        ArrayList<WebView> r0 = sCacheWebViews;
        if (r0 != null) goto L9;
    L25:
        destroyReal(r3);
        return;
    L9:
        if (r0.size() <= 0) goto L25;
        ArrayList<WebView> r1 = sCacheWebViews;
        if (r1.get(r1.size() - 1) != r3) goto L22;
        ArrayList<WebView> r2 = sNeedDestryWebViews;
        if (r2 == null) goto L25;
        if (r2.size() <= 0) goto L25;
        Iterator r4 = new ArrayList(sNeedDestryWebViews).iterator();
    L18:
        if (r4.hasNext() == false) goto L20;
        destroyReal((WebView) r4.next());
        goto L18
    L20:
        sNeedDestryWebViews.clear();
        goto L25
    L22:
        if (sNeedDestryWebViews != null) goto L24;
        sNeedDestryWebViews = new ArrayList(5);
    L24:
        m.l("Web_WebViewProtecter", "delay destroy webview " + r3, new Object[0]);
        sNeedDestryWebViews.remove(r3);
        sNeedDestryWebViews.add(r3);
    }

    private static void destroyReal(WebView r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (l.E() == false) goto L7;
        m.l("Web_WebViewProtecter", "webView destroy:%s, url:%s", new Object[]{r5.toString(), r5.getUrl()});
    L8:
        WebViewXReuseProxy.destroy(r5);
        ArrayList<WebView> r0 = sNeedDestryWebViews;
        if (r0 == null) goto L11;
        r0.remove(r5);
    L11:
        ArrayList<WebView> r1 = sCacheWebViews;
        if (r1 == null) goto L15;
        r1.remove(r5);
        return;
    L15:
        return;
    L7:
        m.l("Web_WebViewProtecter", "webView destroy:%s", new Object[]{r5.toString()});
        goto L8
    }

    private static boolean isSwitchOn() {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        return true;
    L5:
        return false;
    }

    public static void onWebInit(WebView r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        m.l("Web_WebViewProtecter", "webView init,current instance:%d", new Object[]{Integer.valueOf(YYWebView.getWebViewCount())});
        if (isSwitchOn() == true) goto L8;
        return;
    L8:
        if (sCacheWebViews != null) goto L10;
        sCacheWebViews = new ArrayList(5);
    L10:
        ArrayList<WebView> r1 = sNeedDestryWebViews;
        if (r1 == null) goto L13;
        r1.remove(r5);
    L13:
        sCacheWebViews.remove(r5);
        sCacheWebViews.add(r5);
        if (l.E() == false) goto L17;
        m.l("Web_WebViewProtecter", "webView init:%s", new Object[]{r5.toString()});
        return;
    }

    public static void onWebRecycled(WebView r1) {
        ArrayList<WebView> r0 = sNeedDestryWebViews;
        if (r0 == null) goto L5;
        r0.remove(r1);
    L5:
        ArrayList<WebView> r2 = sCacheWebViews;
        if (r2 == null) goto L9;
        r2.remove(r1);
        return;
    }
}
