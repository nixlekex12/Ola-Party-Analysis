package com.bytedance.sdk.openadsdk.core;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class gA {
    public static void pvs(WebView r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        r2.setWebChromeClient(null);
        r2.setWebViewClient(null);
        ViewParent r0 = r2.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) r0).removeView(r2);
    L7:
        r2.removeAllViews();
        r2.destroy();
    }
}
