package com.tradplus.ads.base;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tradplus.ads.base.util.PrivacyDataInfo;

/* JADX INFO: loaded from: classes4.dex */
public class PrivacyPolicyView extends RelativeLayout implements View.OnClickListener {
    private static String TAG;
    View mAgreeView;
    View.OnClickListener mClickCallbackListener;
    boolean mIsLoading;
    boolean mIsWebViewloadSuccess;
    LoadingView mLoadingImageView;
    TextView mLoadingTextView;
    LinearLayout mLoadingView;
    ViewGroup mPolicyContentView;
    WebView mPolicyWebView;
    CheckBox mRecommendCheckBox;
    TextView mRejectView;
    String mUrl;
    FrameLayout mWebviewArea;
    private boolean resetOpenUrl;

    static {
        TAG = PrivacyPolicyView.class.getSimpleName();
    }

    public PrivacyPolicyView(Context r1) {
        super(r1);
        this.mIsWebViewloadSuccess = true;
        this.mIsLoading = false;
        init();
    }

    static /* synthetic */ String access$000() {
        return TAG;
    }

    static /* synthetic */ void access$100(PrivacyPolicyView r0) {
        r0.checkAndReloadUrlByClientUrlError();
    }

    static /* synthetic */ void access$200(PrivacyPolicyView r0, Context r1, String r2) {
        r0.openBrowser(r1, r2);
    }

    private void checkAndReloadUrlByClientUrlError() {
        if (this.resetOpenUrl == false) goto L5;
        return;
    L5:
        if (this.mIsWebViewloadSuccess == true) goto L9;
        this.mIsLoading = false;
        this.resetOpenUrl = true;
        loadPolicyUrl("file:////android_asset/privacy_policy_setting");
        return;
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(CommonUtil.getResId(getContext(), "tp_privace_policy_layout", "layout"), this);     // Catch: Exception -> L5
        this.mPolicyContentView = (ViewGroup) findViewById(CommonUtil.getResId(getContext(), "tp_policy_content_view", "id"));     // Catch: Exception -> L5
        this.mLoadingView = (LinearLayout) findViewById(CommonUtil.getResId(getContext(), "tp_policy_loading_view", "id"));     // Catch: Exception -> L5
        this.mLoadingImageView = new LoadingView(getContext());     // Catch: Exception -> L5
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(CommonUtil.dip2px(getContext(), 30.0f), CommonUtil.dip2px(getContext(), 30.0f));     // Catch: Exception -> L5
        r1.gravity = 1;     // Catch: Exception -> L5
        this.mLoadingImageView.setLayoutParams(r1);     // Catch: Exception -> L5
        this.mLoadingTextView = new TextView(getContext());     // Catch: Exception -> L5
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-2, -2);     // Catch: Exception -> L5
        r2.gravity = 1;     // Catch: Exception -> L5
        r2.topMargin = CommonUtil.dip2px(getContext(), 5.0f);     // Catch: Exception -> L5
        this.mLoadingTextView.setLayoutParams(r2);     // Catch: Exception -> L5
        this.mLoadingTextView.setText("Page failed to load, please try again later.");     // Catch: Exception -> L5
        this.mLoadingTextView.setTextColor(-8947849);     // Catch: Exception -> L5
        this.mLoadingTextView.setTextSize(1, 12.0f);     // Catch: Exception -> L5
        this.mLoadingView.addView(this.mLoadingImageView);     // Catch: Exception -> L5
        this.mLoadingView.addView(this.mLoadingTextView);     // Catch: Exception -> L5
        this.mLoadingView.setOnClickListener(new AnonymousClass1(this));     // Catch: Exception -> L5
        this.mWebviewArea = (FrameLayout) findViewById(CommonUtil.getResId(getContext(), "tp_policy_webview_area", "id"));     // Catch: Exception -> L5
        WebView r3 = new WebView(getContext());     // Catch: Exception -> L5
        this.mPolicyWebView = r3;     // Catch: Exception -> L5
        r3.removeJavascriptInterface("searchBoxJavaBridge_");     // Catch: Exception -> L5
        this.mPolicyWebView.removeJavascriptInterface("accessibility");     // Catch: Exception -> L5
        this.mPolicyWebView.removeJavascriptInterface("accessibilityTraversal");     // Catch: Exception -> L5
        this.mWebviewArea.addView(this.mPolicyWebView, new FrameLayout.LayoutParams(-1, -1));     // Catch: Exception -> L5
        initPolicyWebView();     // Catch: Exception -> L5
        this.mRecommendCheckBox = (CheckBox) findViewById(CommonUtil.getResId(getContext(), "tp_policy_check_box", "id"));     // Catch: Exception -> L5
        this.mAgreeView = findViewById(CommonUtil.getResId(getContext(), "tp_policy_agree_view", "id"));     // Catch: Exception -> L5
        this.mRejectView = (TextView) findViewById(CommonUtil.getResId(getContext(), "tp_policy_reject_view", "id"));     // Catch: Exception -> L5
        this.mAgreeView.setOnClickListener(this);     // Catch: Exception -> L5
        this.mRejectView.setOnClickListener(this);     // Catch: Exception -> L5
        int r0 = CommonUtil.dip2px(getContext(), 20.0f);     // Catch: Exception -> L5
        GradientDrawable r4 = new GradientDrawable();     // Catch: Exception -> L5
        r4.setColor(-13472268);     // Catch: Exception -> L5
        r4.setCornerRadius(r0);     // Catch: Exception -> L5
        this.mAgreeView.setBackgroundDrawable(r4);     // Catch: Exception -> L5
        this.mRejectView.setText(Html.fromHtml("<u>No,Thanks</u>"));     // Catch: Exception -> L5
        return;
    }

    private void initPolicyWebView() {
        WebSettings r0 = this.mPolicyWebView.getSettings();
        if (r0 == null) goto L8;
        r0.setJavaScriptEnabled(false);
        if (PrivacyDataInfo.getInstance().getOSVersion() >= 33) goto L7;
        r0.setAppCacheEnabled(true);
        r0.setAppCacheMaxSize(1048576);
    L7:
        r0.setBuiltInZoomControls(true);
        r0.setJavaScriptCanOpenWindowsAutomatically(true);
        r0.setDomStorageEnabled(true);
        r0.setSupportZoom(false);
        r0.setSavePassword(false);
        r0.setDatabaseEnabled(false);
        r0.setAllowFileAccessFromFileURLs(false);
        r0.setAllowFileAccess(false);
        r0.setRenderPriority(WebSettings.RenderPriority.HIGH);
        r0.setPluginState(WebSettings.PluginState.ON);
        r0.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        r0.setLoadWithOverviewMode(true);
        r0.setUseWideViewPort(true);
    L8:
        this.mPolicyWebView.setWebViewClient(new AnonymousClass2(this));
        this.mPolicyWebView.setWebChromeClient(new AnonymousClass3(this));
    }

    private void openBrowser(Context r3, String r4) {
        Intent r0 = new Intent("android.intent.action.VIEW", Uri.parse(r4));
        r0.addCategory("android.intent.category.BROWSABLE");
        r3.startActivity(r0);
    }

    public void destory() {
        removeAllViews();     // Catch: Throwable -> L12
        ViewGroup r0 = this.mPolicyContentView;     // Catch: Throwable -> L12
        if (r0 == null) goto L5;
        r0.removeAllViews();     // Catch: Throwable -> L12
    L5:
        FrameLayout r1 = this.mWebviewArea;     // Catch: Throwable -> L12
        if (r1 == null) goto L8;
        r1.removeView(this.mPolicyWebView);     // Catch: Throwable -> L12
        this.mPolicyWebView.removeAllViews();     // Catch: Throwable -> L12
    L8:
        WebView r2 = this.mPolicyWebView;     // Catch: Throwable -> L12
        if (r2 == null) goto L15;
        r2.clearHistory();     // Catch: Throwable -> L12
        this.mPolicyWebView.clearCache(true);     // Catch: Throwable -> L12
        this.mPolicyWebView.destroy();     // Catch: Throwable -> L12
        this.mPolicyWebView = null;     // Catch: Throwable -> L12
        return;
    L15:
        return;
    }

    public void loadPolicyUrl(String r4) {
        Log.i(TAG, "loadPolicyUrl test: " + r4);
        if (this.mIsLoading == false) goto L5;
        return;
    L5:
        this.mUrl = r4;
        Log.i(TAG, "loadPolicyUrl: " + this.mUrl);
        this.mIsWebViewloadSuccess = true;
        this.mLoadingView.setVisibility(0);
        this.mLoadingImageView.clearAnimation();
        this.mLoadingImageView.startAnimation();
        this.mLoadingTextView.setVisibility(8);
        this.mIsLoading = true;
        if (this.mUrl.equals(this.mPolicyWebView.getUrl()) == false) goto L8;
        this.mPolicyWebView.reload();
        return;
    L8:
        this.mPolicyWebView.loadUrl(this.mUrl);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3 != this.mAgreeView) goto L7;
        Context r0 = getContext();
        int r1 = 0;
    L5:
        TradPlus.setGDPRDataCollection(r0, r1);
        r3.setTag(Integer.valueOf(r1));
    L9:
        this.mClickCallbackListener.onClick(r3);
        return;
    L7:
        if (r3 != this.mRejectView) goto L9;
        r0 = getContext();
        r1 = 1;
        goto L5
    }

    public void setClickCallbackListener(View.OnClickListener r1) {
        this.mClickCallbackListener = r1;
    }
}
