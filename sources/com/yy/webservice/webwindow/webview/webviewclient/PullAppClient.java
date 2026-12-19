package com.yy.webservice.webwindow.webview.webviewclient;

import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes10.dex */
public class PullAppClient extends CommonWebViewClient {
    public PullAppClient() {
    }

    @Override // com.yy.webservice.webwindow.webview.webviewclient.CommonWebViewClient
    public CommonWebViewClient.LoadValue shouldOverrideUrlLoading(WebView r3, String r4) {
        ClientParams r0 = this.mParams;
        if (r0 == null) goto L13;
        if (r4.startsWith(r0.scheme) == false) goto L13;
        Intent r1 = new Intent("android.intent.action.VIEW");
        r1.setData(Uri.parse(r4));
        r3.getContext().startActivity(r1);     // Catch: Exception -> L9
    L11:
        return CommonWebViewClient.LoadValue.TRUE;
    L9:
        m.p();
    L13:
        return super.shouldOverrideUrlLoading(r3, r4);
    }
}
