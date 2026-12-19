package com.vk.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class WebView extends android.webkit.WebView {
    public WebView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public WebView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View r0 = this;
    L4:
        if ((r0.getParent() instanceof View) == false) goto L6;
        r0 = (View) r0.getParent();
        r0.setBackgroundColor(0);
        goto L4
    }
}
