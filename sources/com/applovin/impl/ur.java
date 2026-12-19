package com.applovin.impl;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.CollectionUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class ur {
    public static void a(WebView r2) {
        ViewParent r0 = r2.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L5;
        ((ViewGroup) r0).removeView(r2);
    L5:
        r2.loadUrl("about:blank");
        r2.onPause();
    }

    public static void a(WebView r3, String r4, String r5, com.applovin.impl.sdk.k r6) {
        if (r3 != null) goto L15;
        return;
    L15:
        r6.L();     // Catch: Throwable -> L9
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        r6.L().a(r5, "Forwarding \"" + r4 + "\" to WebView");     // Catch: Throwable -> L9
    L7:
        r3.loadUrl(r4);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        r6.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        r6.L().a(r5, "Unable to forward to WebView", th);
    L13:
        r6.B().a(r5, th, CollectionUtils.hashMap("operation", r4));
    }

    public static void b(WebView r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        a(r0);
        r0.removeAllViews();
        r0.destroyDrawingCache();
        r0.destroy();
    }
}
