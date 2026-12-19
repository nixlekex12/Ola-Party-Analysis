package com.huawei.secure.android.common.webview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.internal.ads.j;
import com.google.android.gms.internal.ads.k;
import com.google.android.gms.internal.ads.l;
import com.huawei.secure.android.common.util.LogsUtil;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SafeWebView extends WebView {
    private String a;
    private String[] b;
    private String[] c;
    private String[] d;
    private WebViewLoadCallBack e;

    static /* synthetic */ class a {
    }

    private static class b implements DialogInterface.OnClickListener {
        private final SslErrorHandler a;

        b(SslErrorHandler r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            this.a.cancel();
        }
    }

    private static class c implements DialogInterface.OnClickListener {
        private final SslErrorHandler a;

        c(SslErrorHandler r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            this.a.proceed();
        }
    }

    private final class d extends WebViewClient {
        private WebViewClient a;
        private boolean b;
        final /* synthetic */ SafeWebView c;

        private d(SafeWebView r1, WebViewClient r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        /* synthetic */ d(SafeWebView r1, WebViewClient r2, boolean r3, a r4) {
            this(r1, r2, r3);
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView r2, String r3, boolean r4) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.doUpdateVisitedHistory(r2, r3, r4);
            return;
        L5:
            super.doUpdateVisitedHistory(r2, r3, r4);
        }

        @Override // android.webkit.WebViewClient
        public void onFormResubmission(WebView r2, Message r3, Message r4) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onFormResubmission(r2, r3, r4);
            return;
        L5:
            super.onFormResubmission(r2, r3, r4);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView r2, String r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onLoadResource(r2, r3);
            return;
        L5:
            super.onLoadResource(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public void onPageCommitVisible(WebView r2, String r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            j.a(r0, r2, r3);
            return;
        L5:
            super.onPageCommitVisible(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r2, String r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onPageFinished(r2, r3);
            return;
        L5:
            super.onPageFinished(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r3, String r4, Bitmap r5) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L9;
            if (this.b == true) goto L9;
            r0.onPageStarted(r3, r4, r5);
            return;
        L9:
            if (this.c.isWhiteListUrl(r4) == true) goto L12;
            this.c.onCheckError(r3, r4);
            return;
        L12:
            super.onPageStarted(r3, r4, r5);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public void onReceivedClientCertRequest(WebView r2, ClientCertRequest r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onReceivedClientCertRequest(r2, r3);
            return;
        L5:
            super.onReceivedClientCertRequest(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r2, int r3, String r4, String r5) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onReceivedError(r2, r3, r4, r5);
            return;
        L5:
            super.onReceivedError(r2, r3, r4, r5);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedError(WebView r2, WebResourceRequest r3, WebResourceError r4) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            com.bytedance.sdk.component.widget.b.a(r0, r2, r3, r4);
            return;
        L5:
            super.onReceivedError(r2, r3, r4);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpAuthRequest(WebView r2, HttpAuthHandler r3, String r4, String r5) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onReceivedHttpAuthRequest(r2, r3, r4, r5);
            return;
        L5:
            super.onReceivedHttpAuthRequest(r2, r3, r4, r5);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(23)
        public void onReceivedHttpError(WebView r2, WebResourceRequest r3, WebResourceResponse r4) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            com.bytedance.sdk.component.widget.c.a(r0, r2, r3, r4);
            return;
        L5:
            super.onReceivedHttpError(r2, r3, r4);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(12)
        public void onReceivedLoginRequest(WebView r2, String r3, String r4, String r5) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onReceivedLoginRequest(r2, r3, r4, r5);
            return;
        L5:
            super.onReceivedLoginRequest(r2, r3, r4, r5);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(8)
        public void onReceivedSslError(WebView r2, SslErrorHandler r3, SslError r4) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onReceivedSslError(r2, r3, r4);
            return;
        L5:
            super.onReceivedSslError(r2, r3, r4);
        }

        @Override // android.webkit.WebViewClient
        @SuppressLint({"NewApi"})
        public boolean onRenderProcessGone(WebView r2, RenderProcessGoneDetail r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L7;
            return com.bytedance.sdk.component.widget.a.a(r0, r2, r3);
        L7:
            return super.onRenderProcessGone(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        @SuppressLint({"NewApi"})
        public void onSafeBrowsingHit(WebView r2, WebResourceRequest r3, int r4, SafeBrowsingResponse r5) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            k.a(r0, r2, r3, r4, r5);
            return;
        L5:
            super.onSafeBrowsingHit(r2, r3, r4, r5);
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView r2, float r3, float r4) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onScaleChanged(r2, r3, r4);
            return;
        L5:
            super.onScaleChanged(r2, r3, r4);
        }

        @Override // android.webkit.WebViewClient
        public void onTooManyRedirects(WebView r2, Message r3, Message r4) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onTooManyRedirects(r2, r3, r4);
            return;
        L5:
            super.onTooManyRedirects(r2, r3, r4);
        }

        @Override // android.webkit.WebViewClient
        public void onUnhandledKeyEvent(WebView r2, KeyEvent r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L5;
            r0.onUnhandledKeyEvent(r2, r3);
            return;
        L5:
            super.onUnhandledKeyEvent(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public WebResourceResponse shouldInterceptRequest(WebView r2, WebResourceRequest r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L7;
            return r0.shouldInterceptRequest(r2, r3);
        L7:
            return super.shouldInterceptRequest(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(11)
        public WebResourceResponse shouldInterceptRequest(WebView r2, String r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L7;
            return r0.shouldInterceptRequest(r2, r3);
        L7:
            return super.shouldInterceptRequest(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideKeyEvent(WebView r2, KeyEvent r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L7;
            return r0.shouldOverrideKeyEvent(r2, r3);
        L7:
            return super.shouldOverrideKeyEvent(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(24)
        public boolean shouldOverrideUrlLoading(WebView r2, WebResourceRequest r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L7;
            return l.a(r0, r2, r3);
        L7:
            return super.shouldOverrideUrlLoading(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r2, String r3) {
            WebViewClient r0 = this.a;
            if (r0 == null) goto L7;
            return r0.shouldOverrideUrlLoading(r2, r3);
        L7:
            return super.shouldOverrideUrlLoading(r2, r3);
        }
    }

    public SafeWebView(Context r1) {
        super(r1);
        a();
    }

    public SafeWebView(Context r1, AttributeSet r2) {
        super(r1, r2);
        a();
    }

    public SafeWebView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        a();
    }

    @TargetApi(21)
    public SafeWebView(Context r1, AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
        a();
    }

    private void a() {
        SafeWebSettings.initWebviewAndSettings(this);
        setWebViewClient(null);
    }

    private boolean a(String r1) {
        return URLUtil.isHttpUrl(r1);
    }

    public String getDefaultErrorPage() {
        return this.a;
    }

    public WebViewLoadCallBack getWebViewLoadCallBack() {
        return this.e;
    }

    @TargetApi(9)
    @Deprecated
    public String[] getWhitelist() {
        String[] r0 = this.b;
        if (r0 != null) goto L6;
        return null;
    L6:
        return (String[]) Arrays.copyOf(r0, r0.length);
    }

    public String[] getWhitelistNotMatchSubDomain() {
        String[] r0 = this.c;
        if (r0 != null) goto L6;
        return null;
    L6:
        return (String[]) Arrays.copyOf(r0, r0.length);
    }

    @Deprecated
    public String[] getWhitelistNotMathcSubDomain() {
        String[] r0 = this.c;
        if (r0 != null) goto L6;
        return null;
    L6:
        return (String[]) Arrays.copyOf(r0, r0.length);
    }

    @TargetApi(9)
    public String[] getWhitelistWithPath() {
        String[] r0 = this.d;
        if (r0 != null) goto L6;
        return null;
    L6:
        return (String[]) Arrays.copyOf(r0, r0.length);
    }

    @TargetApi(9)
    public boolean isWhiteListUrl(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L7;
        LogsUtil.e("SafeWebView", "url is null");
        return false;
    L7:
        if (URLUtil.isNetworkUrl(r5) == true) goto L10;
        return true;
    L10:
        String[] r0 = getWhitelistWithPath();
        String[] r1 = getWhitelistNotMatchSubDomain();
        String[] r2 = getWhitelist();
        if (r0 != null) goto L13;
    L16:
        if (r1 == null) goto L22;
        if (r1.length == 0) goto L22;
        return UriUtil.isUrlHostSameWhitelist(r5, r1);
    L22:
        return UriUtil.isUrlHostInWhitelist(r5, r2);
    L13:
        if (r0.length == 0) goto L16;
        return UriUtil.isUrlHostAndPathInWhitelist(r5, r0);
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String r9, String r10, String r11, String r12, String r13) {
        if (a(r9) == false) goto L11;
        Log.e("SafeWebView", "loadDataWithBaseURL: http url , not safe");
        if (TextUtils.isEmpty(this.a) == true) goto L8;
        super.loadDataWithBaseURL(this.a, r10, r11, r12, r13);
        return;
    L8:
        if (getWebViewLoadCallBack() == null) goto L14;
        Log.e("SafeWebView", "WebViewLoadCallBack");
        getWebViewLoadCallBack().onCheckError(r9, WebViewLoadCallBack.ErrorCode.HTTP_URL);
        return;
    L14:
        return;
    L11:
        super.loadDataWithBaseURL(r9, r10, r11, r12, r13);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String r3) {
        if (a(r3) == false) goto L11;
        Log.e("SafeWebView", "loadUrl: http url , not safe");
        if (TextUtils.isEmpty(this.a) == true) goto L8;
        super.loadUrl(this.a);
        return;
    L8:
        if (getWebViewLoadCallBack() == null) goto L14;
        Log.e("SafeWebView", "WebViewLoadCallBack");
        getWebViewLoadCallBack().onCheckError(r3, WebViewLoadCallBack.ErrorCode.HTTP_URL);
        return;
    L14:
        return;
    L11:
        super.loadUrl(r3);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String r3, Map<String, String> r4) {
        if (a(r3) == false) goto L11;
        Log.e("SafeWebView", "loadUrl: http url , not safe");
        if (TextUtils.isEmpty(this.a) == true) goto L8;
        super.loadUrl(this.a, r4);
        return;
    L8:
        if (getWebViewLoadCallBack() == null) goto L14;
        Log.e("SafeWebView", "WebViewLoadCallBack");
        getWebViewLoadCallBack().onCheckError(r3, WebViewLoadCallBack.ErrorCode.HTTP_URL);
        return;
    L14:
        return;
    L11:
        super.loadUrl(r3, r4);
    }

    public final void onCheckError(WebView r4, String r5) {
        LogsUtil.e("SafeWebView", "onCheckError url is not in white list ", r5);
        r4.stopLoading();
        String r1 = getDefaultErrorPage();
        if (TextUtils.isEmpty(r1) == true) goto L6;
        r4.loadUrl(r1);
        return;
    L6:
        if (getWebViewLoadCallBack() == null) goto L10;
        Log.e("SafeWebView", "onPageStarted WebViewLoadCallBack");
        getWebViewLoadCallBack().onCheckError(r5, WebViewLoadCallBack.ErrorCode.URL_NOT_IN_WHITE_LIST);
        return;
    }

    @Override // android.webkit.WebView
    public void postUrl(String r3, byte[] r4) {
        if (a(r3) == false) goto L11;
        Log.e("SafeWebView", "postUrl: http url , not safe");
        if (TextUtils.isEmpty(this.a) == true) goto L8;
        super.postUrl(this.a, r4);
        return;
    L8:
        if (getWebViewLoadCallBack() == null) goto L14;
        Log.e("SafeWebView", "WebViewLoadCallBack");
        getWebViewLoadCallBack().onCheckError(r3, WebViewLoadCallBack.ErrorCode.HTTP_URL);
        return;
    L14:
        return;
    L11:
        super.postUrl(r3, r4);
    }

    public void setDefaultErrorPage(String r1) {
        this.a = r1;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient r4) {
        super.setWebViewClient(new d(this, r4, true, null));
    }

    public void setWebViewClient(WebViewClient r3, boolean r4) {
        super.setWebViewClient(new d(this, r3, r4, null));
    }

    public void setWebViewLoadCallBack(WebViewLoadCallBack r1) {
        this.e = r1;
    }

    @TargetApi(9)
    @Deprecated
    public void setWhitelist(String[] r2) {
        if (r2 != null) goto L4;
        String[] r3 = null;
    L5:
        this.b = r3;
        return;
    L4:
        r3 = (String[]) Arrays.copyOf(r2, r2.length);
        goto L5
    }

    public void setWhitelistNotMatchSubDomain(String[] r2) {
        if (r2 != null) goto L4;
        String[] r3 = null;
    L5:
        this.c = r3;
        return;
    L4:
        r3 = (String[]) Arrays.copyOf(r2, r2.length);
        goto L5
    }

    @Deprecated
    public void setWhitelistNotMathcSubDomain(String[] r2) {
        if (r2 != null) goto L4;
        String[] r3 = null;
    L5:
        this.c = r3;
        return;
    L4:
        r3 = (String[]) Arrays.copyOf(r2, r2.length);
        goto L5
    }

    @TargetApi(9)
    public void setWhitelistWithPath(String[] r2) {
        if (r2 != null) goto L4;
        String[] r3 = null;
    L5:
        this.d = r3;
        return;
    L4:
        r3 = (String[]) Arrays.copyOf(r2, r2.length);
        goto L5
    }

    @Deprecated
    protected final void showNoticeWhenSSLErrorOccurred(String r3, String r4, String r5, String r6, SslErrorHandler r7) {
        AlertDialog.Builder r0 = new AlertDialog.Builder(getContext());
        if (TextUtils.isEmpty(r3) == true) goto L5;
        r0.setTitle(r3);
    L5:
        c r8 = new c(r7);
        b r1 = new b(r7);
        r0.setMessage(r4);
        r0.setPositiveButton(r5, r8);
        r0.setNegativeButton(r6, r1);
        r0.create().show();
    }
}
