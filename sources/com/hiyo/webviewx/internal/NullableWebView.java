package com.hiyo.webviewx.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class NullableWebView extends WebView {
    public NullableWebView(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    @Override // android.webkit.WebView
    public void loadUrl(@Nullable String r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        super.loadUrl(r1);
    }

    @Override // android.webkit.WebView
    public void loadUrl(@Nullable String r1, @Nullable Map<String, String> r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r2 != null) goto L6;
        r2 = Collections.emptyMap();
    L6:
        super.loadUrl(r1, r2);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(@Nullable WebViewClient r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        super.setWebViewClient(r1);
    }
}
