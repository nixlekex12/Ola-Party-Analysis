package com.yy.webservice.webwindow.webview.webviewclient;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.yy.base.logger.m;
import com.yy.base.utils.json.a;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes10.dex */
public class WebClientFilter {
    private String mAppIDFromUrl;
    private boolean mCanDownload;
    private CommonWebViewClient mClient;

    public WebClientFilter(String r2, WebSettings r3) {
        this.mCanDownload = true;
        doWebClientFilter(r2);
        setExtraUAFromUrl(r2, r3);
    }

    private void addWebViewClientFilter(CommonWebViewClient r2) {
        CommonWebViewClient r0 = this.mClient;
        if (r0 == null) goto L6;
        if (r2 == null) goto L6;
        r2.setDecorate(r0);
    L6:
        this.mClient = r2;
    }

    public void addWebViweClientFilterList(ClientParams r6) {
        int[] r0 = r6.filterIdList;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length <= 0) goto L27;
        int r1 = r0.length - 1;
    L7:
        if (r1 < 0) goto L28;
        CommonWebViewClient r2 = null;
        int r3 = r6.filterIdList[r1];
        if (CommonWebViewClient.ClientType.valueOf(r3) != CommonWebViewClient.ClientType.APP) goto L12;
        r2 = new PullAppClient();
    L20:
        if (r2 == null) goto L22;
        r2.setParams(r6);
        addWebViewClientFilter(r2);
    L22:
        r1 = r1 - 1;
        goto L7
    L12:
        if (CommonWebViewClient.ClientType.valueOf(r3) != CommonWebViewClient.ClientType.BROWSER) goto L15;
        r2 = new PullBrowserClient();
        goto L20
    L15:
        if (CommonWebViewClient.ClientType.valueOf(r3) != CommonWebViewClient.ClientType.HOSTNOTHING) goto L18;
        r2 = new DoNothingClient();
        goto L20
    L18:
        if (CommonWebViewClient.ClientType.valueOf(r3) != CommonWebViewClient.ClientType.SCHEMENOTHING) goto L20;
        r2 = new SchemeDoNothingClient();
        goto L20
    L28:
        return;
    }

    public boolean addWebViweClientFilterList(String r3) {
        if (p1.E(r3) == false) goto L5;
        return false;
    L5:
        ClientParams r4 = (ClientParams) a.j(r3, ClientParams.class);
        if (r4 == null) goto L9;
        addWebViweClientFilterList(r4);
        return true;
    L9:
        return false;
    }

    public boolean canDownload() {
        return this.mCanDownload;
    }

    public void doWebClientFilter(String r10) {
        if (p1.E(r10) == false) goto L5;
        return;
    L5:
        Uri r11 = Uri.parse(r10.trim());
        String r0 = r11.getQueryParameter("selfDefFilterIdList");     // Catch: Exception -> L31
        String r1 = r11.getQueryParameter("selfDefFilterScheme");     // Catch: Exception -> L31
        this.mAppIDFromUrl = r11.getQueryParameter("feedappid");     // Catch: Exception -> L31
        if (p1.E(r0) == true) goto L38;
        if (p1.E(r1) == true) goto L40;
        String[] r2 = r0.split(",");
        if (r2 == null) goto L28;
        if (r2.length <= 0) goto L28;
        String[] r3 = r1.split("!");
        if (r2.length <= 0) goto L28;
        if (r3 == null) goto L28;
        if (r3.length <= 0) goto L28;
        int r4 = 0;
    L22:
        if (r4 >= r3.length) goto L28;
        int r5 = r2.length;
        ClientParams r6 = new ClientParams();
        r6.scheme = r3[r4];
        r6.filterIdList = new int[r5];
        int r7 = 0;
    L24:
        if (r7 >= r5) goto L26;
        r6.filterIdList[r7] = p1.V(r2[r7]);
        r7 = r7 + 1;
        goto L24
    L26:
        addWebViweClientFilterList(r6);
        r4 = r4 + 1;
    L28:
        if ("0".equals(r11.getQueryParameter("selfDefDownload")) == false) goto L39;
        this.mCanDownload = false;
        return;
    L39:
        return;
    L40:
        return;
    L38:
        return;
    L31:
        e = move-exception;
        m.e("WebClientFilter", e);
    }

    public String getAppIDFromUrl() {
        return this.mAppIDFromUrl;
    }

    public CommonWebViewClient getBussinessClient() {
        return this.mClient;
    }

    public void setExtraUAFromUrl(String r3, WebSettings r4) {
        if (p1.E(r3) == false) goto L15;
        return;
    L15:
        Uri r5 = Uri.parse(r3);     // Catch: Exception -> L12
        if (r5 == null) goto L17;
        String r6 = r5.getQueryParameter("selfDefUA");     // Catch: Exception -> L12
        if (TextUtils.isEmpty(r6) == true) goto L18;
        if (r4 == null) goto L19;
        r4.setUserAgentString(r4.getUserAgentString() + r6);     // Catch: Exception -> L12
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L12:
        e = move-exception;
        m.e("WebClientFilter", e);
    }

    public CommonWebViewClient.LoadValue shouldOverrideUrlLoading(WebView r2, String r3) {
        CommonWebViewClient r0 = this.mClient;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.shouldOverrideUrlLoading(r2, r3);
    }
}
