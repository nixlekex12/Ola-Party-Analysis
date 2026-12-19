package com.bytedance.sdk.open.tiktok.authorize.ui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.open.tiktok.authorize.WebViewHelper;
import com.bytedance.sdk.open.tiktok.authorize.model.Authorization;
import com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler;
import com.bytedance.sdk.open.tiktok.common.model.BaseReq;
import com.bytedance.sdk.open.tiktok.common.model.BaseResp;
import com.bytedance.sdk.open.tiktok.utils.AppUtil;
import com.bytedance.sdk.open.tiktok.utils.OpenUtils;
import com.live.party.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseWebAuthorizeActivity extends Activity implements IApiEventHandler {
    int OP_ERROR_CONNECT_TIMEOUT;
    int OP_ERROR_NETWORK_ERROR;
    int OP_ERROR_NO_CONNECTION;
    protected boolean isShowNetworkError;
    protected Authorization.Request mAuthRequest;
    protected AlertDialog mBaseErrorDialog;
    protected ImageView mCancelImg;
    protected RelativeLayout mContainer;
    protected WebView mContentWebView;
    private Context mContext;
    protected boolean mHasExecutingRequest;
    protected RelativeLayout mHeaderView;
    private int mLastErrorCode;
    protected FrameLayout mLoadingLayout;
    protected boolean mStatusDestroyed;

    public class AuthWebViewClient extends WebViewClient {
        final /* synthetic */ BaseWebAuthorizeActivity this$0;

        public AuthWebViewClient(BaseWebAuthorizeActivity r1) {
            this.this$0 = r1;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r2, String r3) {
            BaseWebAuthorizeActivity r4 = this.this$0;
            r4.mHasExecutingRequest = false;
            WebView r5 = r4.mContentWebView;
            if (r5 != null) goto L5;
            return;
        L5:
            if (r5.getProgress() != 100) goto L13;
            this.this$0.stopLoading();
            if (BaseWebAuthorizeActivity.access$100(this.this$0) != 0) goto L14;
            BaseWebAuthorizeActivity r6 = this.this$0;
            if (r6.isShowNetworkError == true) goto L15;
            OpenUtils.setViewVisibility(r6.mContentWebView, 0);
            return;
        L15:
            return;
        L14:
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
            BaseWebAuthorizeActivity r4 = this.this$0;
            if (r4.mHasExecutingRequest == false) goto L5;
            return;
        L5:
            BaseWebAuthorizeActivity.access$102(r4, 0);
            BaseWebAuthorizeActivity r5 = this.this$0;
            r5.mHasExecutingRequest = true;
            r5.startLoading();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r1, int r2, String r3, String r4) {
            BaseWebAuthorizeActivity.access$102(this.this$0, r2);
            BaseWebAuthorizeActivity r5 = this.this$0;
            r5.showNetworkErrorDialog(r5.OP_ERROR_NETWORK_ERROR);
            this.this$0.isShowNetworkError = true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView r1, SslErrorHandler r2, SslError r3) {
            this.this$0.showSslErrorDialog(r2, r3);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r2, String r3) {
            if (this.this$0.isNetworkAvailable() == true) goto L5;
            BaseWebAuthorizeActivity r4 = this.this$0;
            r4.showNetworkErrorDialog(r4.OP_ERROR_NO_CONNECTION);
        L9:
            return true;
        L5:
            if (BaseWebAuthorizeActivity.access$000(this.this$0, r3) == false) goto L7;
            return true;
        L7:
            this.this$0.mContentWebView.loadUrl(r3);
            goto L9
        }
    }

    public BaseWebAuthorizeActivity() {
        this.OP_ERROR_NO_CONNECTION = -12;
        this.OP_ERROR_CONNECT_TIMEOUT = -13;
        this.OP_ERROR_NETWORK_ERROR = -15;
    }

    static /* synthetic */ boolean access$000(BaseWebAuthorizeActivity r0, String r1) {
        return r0.handleRedirect(r1);
    }

    static /* synthetic */ int access$100(BaseWebAuthorizeActivity r0) {
        return r0.mLastErrorCode;
    }

    static /* synthetic */ int access$102(BaseWebAuthorizeActivity r0, int r1) {
        r0.mLastErrorCode = r1;
        return r1;
    }

    private boolean handleRedirect(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return false;
    L5:
        Authorization.Request r0 = this.mAuthRequest;
        if (r0 == null) goto L24;
        String r1 = r0.redirectUri;
        if (r1 == null) goto L24;
        if (r6.startsWith(r1) == false) goto L24;
        Uri r7 = Uri.parse(r6);
        String r2 = r7.getQueryParameter("code");
        String r3 = r7.getQueryParameter("state");
        String r4 = r7.getQueryParameter("scopes");
        if (TextUtils.isEmpty(r2) == false) goto L22;
        String r8 = r7.getQueryParameter("errCode");
        int r5 = -1;
        if (TextUtils.isEmpty(r8) == false) goto L25;
    L20:
        redirectToClientApp("", r5);
        return false;
    L25:
        r5 = Integer.parseInt(r8);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        e.printStackTrace();
        goto L20
    L22:
        redirectToClientApp(r2, r3, r4, 0);
        return true;
    L24:
        return false;
    }

    private void initView() {
        this.mContainer = (RelativeLayout) findViewById(R.id.open_rl_container);
        this.mHeaderView = (RelativeLayout) findViewById(R.id.open_header_view);
        ImageView r1 = (ImageView) findViewById(R.id.cancel);
        this.mCancelImg = r1;
        r1.setOnClickListener(new AnonymousClass1(this));
        setContainerViewBgColor();
        FrameLayout r2 = (FrameLayout) findViewById(R.id.open_loading_group);
        this.mLoadingLayout = r2;
        View r3 = getLoadingView(r2);
        if (r3 == null) goto L5;
        this.mLoadingLayout.removeAllViews();
        this.mLoadingLayout.addView(r3);
    L5:
        initWebView(this);
        if (this.mContentWebView.getParent() == null) goto L8;
        ((ViewGroup) this.mContentWebView.getParent()).removeView(this.mContentWebView);
    L8:
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) this.mContentWebView.getLayoutParams();
        r4.addRule(3, R.id.open_header_view);
        this.mContentWebView.setLayoutParams(r4);
        this.mContentWebView.setVisibility(4);
        this.mContainer.addView(this.mContentWebView);
    }

    private void redirectToClientApp(String r2, int r3) {
        redirectToClientApp(r2, null, r3);
    }

    private void redirectToClientApp(String r2, String r3, int r4) {
        Authorization.Response r0 = new Authorization.Response();
        r0.authCode = r2;
        r0.errorCode = r4;
        r0.state = r3;
        sendInnerResponse(this.mAuthRequest, r0);
        finish();
    }

    private void redirectToClientApp(String r2, String r3, String r4, int r5) {
        Authorization.Response r0 = new Authorization.Response();
        r0.authCode = r2;
        r0.errorCode = r5;
        r0.state = r3;
        r0.grantedPermissions = r4;
        sendInnerResponse(this.mAuthRequest, r0);
        finish();
    }

    protected void cancelLoad(SslErrorHandler r1) {
        if (r1 == null) goto L4;
        r1.cancel();
    L4:
        showNetworkErrorDialog(this.OP_ERROR_NETWORK_ERROR);
        this.isShowNetworkError = true;
    }

    protected void configWebView() {
        this.mContentWebView.setWebViewClient(new AuthWebViewClient(this));
    }

    protected abstract String errorCode2Message(int r1);

    protected abstract String getAuthPath();

    protected abstract String getDomain();

    protected abstract String getHost();

    protected View getLoadingView(ViewGroup r4) {
        return LayoutInflater.from(this).inflate(R.layout.layout_open_loading_view, r4, false);
    }

    protected abstract boolean handleIntent(Intent r1, IApiEventHandler r2);

    public final void handleRequestIntent() {
        Authorization.Request r0 = this.mAuthRequest;
        if (r0 != null) goto L7;
        finish();
        return;
    L7:
        if (isNetworkAvailable() == true) goto L9;
        this.isShowNetworkError = true;
        showNetworkErrorDialog(this.OP_ERROR_NO_CONNECTION);
        return;
    L9:
        startLoading();
        configWebView();
        this.mContentWebView.loadUrl(WebViewHelper.getLoadUrl(this, r0, getHost(), getAuthPath()));
    }

    protected void initActions() {
    }

    public void initWebView(Context r3) {
        this.mContentWebView = new WebView(r3);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -1);
        this.mContentWebView.setLayoutParams(r4);
        WebSettings r5 = this.mContentWebView.getSettings();
        r5.setJavaScriptEnabled(true);
        r5.setDomStorageEnabled(true);
        r5.setCacheMode(-1);
    }

    @Override // android.app.Activity
    public boolean isDestroyed() {
        return super.isDestroyed();
    L5:
        return this.mStatusDestroyed;
    }

    protected abstract boolean isNetworkAvailable();

    @Override // android.app.Activity
    public void onBackPressed() {
        redirectToClientApp("", -2);
    }

    protected void onCancel(int r2) {
        redirectToClientApp("", r2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r1) {
        super.onCreate(r1);
        this.mContext = this;
        handleIntent(getIntent(), this);
        setContentView(R.layout.layout_open_web_authorize);
        initView();
        initActions();
        handleRequestIntent();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mStatusDestroyed = true;
        WebView r0 = this.mContentWebView;
        if (r0 == null) goto L9;
        ViewParent r1 = r0.getParent();
        if (r1 == null) goto L7;
        ((ViewGroup) r1).removeView(this.mContentWebView);
    L7:
        this.mContentWebView.stopLoading();
        this.mContentWebView.setWebViewClient(null);
        return;
    }

    @Override // com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler
    public void onErrorIntent(Intent r1) {
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        AlertDialog r0 = this.mBaseErrorDialog;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        this.mBaseErrorDialog.dismiss();
        return;
    }

    @Override // com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler
    public void onReq(BaseReq r3) {
        if ((r3 instanceof Authorization.Request) == false) goto L6;
        Authorization.Request r4 = (Authorization.Request) r3;
        this.mAuthRequest = r4;
        r4.redirectUri = "https://" + getDomain() + "/oauth/authorize/callback/";
        setRequestedOrientation(-1);
        return;
    }

    @Override // com.bytedance.sdk.open.tiktok.common.handler.IApiEventHandler
    public void onResp(BaseResp r1) {
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    protected abstract void sendInnerResponse(Authorization.Request r1, BaseResp r2);

    public boolean sendInnerResponse(String r4, Authorization.Request r5, BaseResp r6) {
        if (r6 != null) goto L5;
    L18:
        return false;
    L5:
        if (this.mContext == null) goto L18;
        if (r6.checkArgs() == true) goto L10;
        return false;
    L10:
        Bundle r1 = new Bundle();
        r6.toBundle(r1);
        String r7 = this.mContext.getPackageName();
        if (TextUtils.isEmpty(r5.callerLocalEntry) == false) goto L13;
        String r8 = AppUtil.buildComponentClassName(r7, r4);
    L14:
        Intent r9 = new Intent();
        r9.setComponent(new ComponentName(r7, r8));
        r9.putExtras(r1);
        r9.addFlags(67108864);
        r9.addFlags(536870912);
        this.mContext.startActivity(r9);     // Catch: Exception -> L19
        return true;
    L13:
        r8 = r5.callerLocalEntry;
        goto L14
    }

    protected void setContainerViewBgColor() {
        RelativeLayout r0 = this.mContainer;
        if (r0 == null) goto L6;
        r0.setBackgroundColor(Color.parseColor("#ffffff"));
        return;
    }

    protected void showNetworkErrorDialog(final int r5) {
        AlertDialog r0 = this.mBaseErrorDialog;
        if (r0 == null) goto L8;
        if (r0.isShowing() == false) goto L8;
        return;
    L8:
        if (this.mBaseErrorDialog != null) goto L10;
        View r1 = LayoutInflater.from(this).inflate(R.layout.layout_open_network_error_dialog, null, false);
        r1.findViewById(R.id.tv_confirm).setOnClickListener(new AnonymousClass4(this, r5));
        this.mBaseErrorDialog = new AlertDialog.Builder(new ContextThemeWrapper(this, android.R.style.Theme.Holo)).setView(r1).setCancelable(false).create();
    L10:
        this.mBaseErrorDialog.show();
    }

    protected void showSslErrorDialog(final SslErrorHandler r4, SslError r5) {
        AlertDialog r0 = new AlertDialog.Builder(this.mContext).create();     // Catch: Exception -> L17
        String r1 = this.mContext.getString(R.string.aweme_open_ssl_error);     // Catch: Exception -> L17
        int r6 = r5.getPrimaryError();     // Catch: Exception -> L17
        if (r6 != 0) goto L5;
        r1 = this.mContext.getString(R.string.aweme_open_ssl_notyetvalid);     // Catch: Exception -> L17
    L15:
        String r7 = r1 + this.mContext.getString(R.string.aweme_open_ssl_continue);     // Catch: Exception -> L17
        r0.setTitle(R.string.aweme_open_ssl_warning);     // Catch: Exception -> L17
        r0.setTitle(r7);     // Catch: Exception -> L17
        r0.setButton(-1, this.mContext.getString(R.string.aweme_open_ssl_ok), new AnonymousClass2(this, r4));     // Catch: Exception -> L17
        r0.setButton(-2, this.mContext.getString(R.string.aweme_open_ssl_cancel), new AnonymousClass3(this, r4));     // Catch: Exception -> L17
        r0.setCanceledOnTouchOutside(false);     // Catch: Exception -> L17
        r0.show();     // Catch: Exception -> L17
        return;
    L5:
        if (r6 != 1) goto L7;
        r1 = this.mContext.getString(R.string.aweme_open_ssl_expired);     // Catch: Exception -> L17
        goto L15
    L7:
        if (r6 != 2) goto L9;
        r1 = this.mContext.getString(R.string.aweme_open_ssl_mismatched);     // Catch: Exception -> L17
        goto L15
    L9:
        if (r6 != 3) goto L15;
        r1 = this.mContext.getString(R.string.aweme_open_ssl_untrusted);     // Catch: Exception -> L17
    L17:
        cancelLoad(r4);
    }

    protected void startLoading() {
        OpenUtils.setViewVisibility(this.mLoadingLayout, 0);
    }

    protected void stopLoading() {
        OpenUtils.setViewVisibility(this.mLoadingLayout, 8);
    }
}
