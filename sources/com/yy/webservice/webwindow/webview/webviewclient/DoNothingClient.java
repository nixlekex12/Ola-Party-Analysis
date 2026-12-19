package com.yy.webservice.webwindow.webview.webviewclient;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes10.dex */
public class DoNothingClient extends CommonWebViewClient {
    public DoNothingClient() {
    }

    @Override // com.yy.webservice.webwindow.webview.webviewclient.CommonWebViewClient
    public CommonWebViewClient.LoadValue shouldOverrideUrlLoading(WebView r1, String r2) {
        return super.shouldOverrideUrlLoading(r1, r2);
    }
}
