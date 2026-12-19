package com.yy.webservice.webwindow.webview.webviewclient;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes10.dex */
public class SchemeDoNothingClient extends CommonWebViewClient {
    public SchemeDoNothingClient() {
    }

    @Override // com.yy.webservice.webwindow.webview.webviewclient.CommonWebViewClient
    public CommonWebViewClient.LoadValue shouldOverrideUrlLoading(WebView r2, String r3) {
        ClientParams r0 = this.mParams;
        if (r0 == null) goto L9;
        if (r3.startsWith(r0.scheme) == false) goto L9;
        return CommonWebViewClient.LoadValue.TRUE;
    L9:
        return super.shouldOverrideUrlLoading(r2, r3);
    }
}
