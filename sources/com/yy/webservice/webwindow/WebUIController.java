package com.yy.webservice.webwindow;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebBackForwardList;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.webservice.IJsTitleBarAction;
import com.yy.webservice.IWebUICallBack;
import com.yy.webservice.WebConfigure;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.webwindow.webview.IWebViewEventListener;
import com.yy.webservice.webwindow.webview.Utils;
import com.yy.webservice.webwindow.webview.WebViewController;
import com.yy.webservice.webwindow.webview.base.WebViewSettings;

/* JADX INFO: loaded from: classes10.dex */
public class WebUIController {
    private static String TAG = "Web_WebUIController";
    private View.OnClickListener finishActivityListener;
    private IWebUi mAbsWebWindow;
    private String mAndroidBackBtnCallBackName;
    private int mAndroidBackBtnId;
    private WebViewController.AbsAppearanceCallback mCallback;
    private View.OnClickListener mCloseBtnListener;
    private boolean mEnableAndroidBackBtn;
    private boolean mHasRetryed;
    private int mInterceptBack;
    private boolean mSinglePageGoBack;
    private StatusLayout mStatusLayout;
    private TitleBar mTitleBar;
    private IWebUICallBack mUICallBack;
    private IJsTitleBarAction mWebActivityJsSupportWebApi;
    private WebEnvSettings mWebEnvSettings;
    private WebViewController mWebViewController;
    private IWebViewEventListener mWebViewEventListener;
    private IWebViewWindow mWebViewWindow;
    private IWebWindowCallBack mWebWindowCallBack;

    static {
    }

    public WebUIController(IWebUi r2, WebEnvSettings r3, WebConfigure r4, IWebUICallBack r5) {
        this.mEnableAndroidBackBtn = true;
        this.mCallback = new AnonymousClass2(this);
        this.mCloseBtnListener = new AnonymousClass3(this);
        this.finishActivityListener = new AnonymousClass4(this);
        this.mWebWindowCallBack = new AnonymousClass5(this);
        this.mWebActivityJsSupportWebApi = new AnonymousClass6(this);
        this.mWebViewEventListener = new AnonymousClass7(this);
        this.mAbsWebWindow = r2;
        this.mTitleBar = r2.getTitleBar();
        this.mWebViewWindow = this.mAbsWebWindow.getWebViewWindow();
        this.mStatusLayout = r2.getStatusLayout();
        this.mWebEnvSettings = r3;
        r2.setWebWindowCallBack(this.mWebWindowCallBack);
        this.mUICallBack = r5;
        this.mAbsWebWindow.setBackListener(this.finishActivityListener);
        WebViewSettings r6 = new WebViewSettings();
        WebEnvSettings r7 = this.mWebEnvSettings;
        r6.webviewFeature = r7.webviewFeature;
        r6.useYYJsInterface = r7.useYYJsInterface;
        r6.renderMode = r7.renderMode;
        r6.forceEnableSwLayer = r7.forceEnableSwLayer;
        WebViewController r8 = new WebViewController(r6, this.mAbsWebWindow.getWebView(), r4, new AnonymousClass1(this));
        this.mWebViewController = r8;
        r8.setAppearanceCallback(this.mCallback);
        this.mWebViewController.setWebViewEventListener(this.mWebViewEventListener);
    }

    static /* synthetic */ WebEnvSettings access$000(WebUIController r0) {
        return r0.mWebEnvSettings;
    }

    static /* synthetic */ IWebUi access$100(WebUIController r0) {
        return r0.mAbsWebWindow;
    }

    static /* synthetic */ void access$1000(WebUIController r0) {
        r0.finish();
    }

    static /* synthetic */ String access$1100() {
        return TAG;
    }

    static /* synthetic */ boolean access$1200(WebUIController r0, int r1) {
        return r0.needInterceptBack(r1);
    }

    static /* synthetic */ WebViewController access$1300(WebUIController r0) {
        return r0.mWebViewController;
    }

    static /* synthetic */ IWebUICallBack access$200(WebUIController r0) {
        return r0.mUICallBack;
    }

    static /* synthetic */ IWebViewWindow access$300(WebUIController r0) {
        return r0.mWebViewWindow;
    }

    static /* synthetic */ boolean access$400(WebUIController r0) {
        return r0.mHasRetryed;
    }

    static /* synthetic */ boolean access$402(WebUIController r0, boolean r1) {
        r0.mHasRetryed = r1;
        return r1;
    }

    static /* synthetic */ StatusLayout access$500(WebUIController r0) {
        return r0.mStatusLayout;
    }

    static /* synthetic */ TitleBar access$600(WebUIController r0) {
        return r0.mTitleBar;
    }

    static /* synthetic */ View.OnClickListener access$700(WebUIController r0) {
        return r0.finishActivityListener;
    }

    static /* synthetic */ boolean access$802(WebUIController r0, boolean r1) {
        r0.mEnableAndroidBackBtn = r1;
        return r1;
    }

    static /* synthetic */ int access$902(WebUIController r0, int r1) {
        r0.mAndroidBackBtnId = r1;
        return r1;
    }

    private void backWebView() {
        WebEnvSettings r0 = this.mWebEnvSettings;
        if (r0 != null) goto L5;
    L18:
        finish();
        return;
    L5:
        if (r0.backStyle != 2) goto L18;
        WebViewController r1 = this.mWebViewController;
        if (r1 == null) goto L18;
        if (r1.canGoBack() == false) goto L18;
        WebBackForwardList r2 = this.mWebViewController.copyBackForwardList();
        if (r2 == null) goto L15;
        if (r2.getCurrentIndex() < 1) goto L15;
    L16:
        this.mWebViewController.goBack();
        return;
    L15:
        if (this.mSinglePageGoBack == false) goto L18;
        goto L16
    }

    private void finish() {
        IWebUICallBack r0 = this.mUICallBack;
        if (r0 == null) goto L6;
        r0.requestExit();
        return;
    }

    private boolean needInterceptBack(int r2) {
        if ((this.mInterceptBack & r2) != r2) goto L5;
    L14:
        return true;
    L5:
        if (r2 != 2) goto L13;
        WebEnvSettings r3 = this.mWebEnvSettings;
        if (r3 == null) goto L13;
        WebDialogStyleParam r4 = r3.dialogStyle;
        if (r4 == null) goto L13;
        if (r4.getCloseByBack() == false) goto L14;
    L13:
        return false;
    }

    private void setWebTitle(boolean r2, int r3, int r4) {
        IWebViewWindow r0 = this.mWebViewWindow;
        if (r0 == null) goto L5;
        r0.updateLayout(r2);
    L5:
        TitleBar r1 = this.mTitleBar;
        if (r1 == null) goto L9;
        r1.setTitle(r2, r3, r4);
        return;
    }

    public boolean addWebViweClientFilterList(String r2) {
        WebViewController r0 = this.mWebViewController;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.addWebViweClientFilterList(r2);
    }

    public void appendUserAgentString(String r2) {
        if (p1.E(r2) == true) goto L8;
        WebViewController r0 = this.mWebViewController;
        if (r0 == null) goto L9;
        r0.appendUserAgentString(r2);
        return;
    L9:
        return;
    }

    public boolean canGoBack() {
        WebViewController r0 = this.mWebViewController;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.canGoBack();
    }

    public void checkExit(boolean r2) {
        boolean r0 = true;
        if (r2 == false) goto L10;
        WebEnvSettings r3 = this.mWebEnvSettings;
        if (r3 != null) goto L7;
    L9:
        r0 = false;
        goto L10
    L7:
        if (r3.autoFinish == false) goto L9;
    L10:
        if (r0 == false) goto L15;
        IWebUICallBack r4 = this.mUICallBack;
        if (r4 == null) goto L16;
        r4.requestExit();
        return;
    L16:
        return;
    }

    public void enableCloseBtn(boolean r3) {
        TitleBar r0 = this.mTitleBar;
        if (r0 == null) goto L9;
        if (r3 == false) goto L6;
        View.OnClickListener r1 = this.mCloseBtnListener;
    L7:
        r0.enableCloseBtn(r3, r1);
        return;
    L6:
        r1 = null;
        goto L7
    }

    public boolean enablePushRefresh(boolean r2) {
        IWebViewWindow r0 = this.mWebViewWindow;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.setPullRefreshEnable(r2);
    }

    public IJsTitleBarAction getJsChangeTitleBarAction() {
        return this.mWebActivityJsSupportWebApi;
    }

    public String getUrl() {
        return this.mWebViewController.getWebCurrentUrl();
    }

    public void hideProgress() {
        IWebViewWindow r0 = this.mWebViewWindow;
        if (r0 == null) goto L6;
        r0.hideProgress();
        return;
    }

    public void interceptBack(int r1) {
        this.mInterceptBack = r1;
    }

    public void loadOriginUrl(String r5) {
        m.l(TAG, "loadOriginUrl : %s", new Object[]{r5});
        if (p1.E(r5) == true) goto L5;
        this.mWebViewController.loadOriginUrl(r5, true);
    L5:
        IWebViewWindow r0 = this.mWebViewWindow;
        if (r0 == null) goto L9;
        r0.initBottomAction(r5);
        return;
    }

    public void loadUrl(String r5) {
        m.l(TAG, "loadUrl : %s", new Object[]{r5});
        if (p1.E(r5) == true) goto L6;
        this.mWebViewController.loadUrl(r5, true);
        return;
    }

    public void onBackBtnBack() {
        backWebView();
    }

    public void onDestroy() {
        IWebViewWindow r0 = this.mWebViewWindow;
        if (r0 == null) goto L5;
        r0.setPllOnRefreshListener(null);
        this.mWebViewWindow = null;
    L5:
        WebViewController r1 = this.mWebViewController;
        if (r1 == null) goto L8;
        r1.destroy();
        this.mWebViewController = null;
    L8:
        this.mInterceptBack = 0;
    }

    public boolean onKeyBack() {
        backWebView();
        return true;
    }

    public boolean onKeyEvent(int r3, KeyEvent r4) {
        if (r3 == 4) goto L5;
    L18:
        m.l(TAG, "on intercept back", new Object[0]);
        return false;
    L5:
        if (r4.getRepeatCount() != 0) goto L18;
        if (r4.getAction() != 1) goto L18;
        if (needInterceptBack(2) == false) goto L15;
        IWebUICallBack r1 = this.mUICallBack;
        if (r1 == null) goto L15;
        r1.onInterceptBack(2);
        m.l(TAG, "mUICallBack InterceptBack", new Object[0]);
        return true;
    L15:
        if (onKeyBack() == false) goto L18;
        m.d(TAG, "onKeyBack", new Object[0]);
        return true;
    }

    public void onSetPageBackMode(String r3, String r4) {
        WebViewController r0 = this.mWebViewController;
        if (r0 == null) goto L12;
        TitleBar r1 = this.mTitleBar;
        if (r1 == null) goto L13;
        r1.onSetPageBackMode(r3, r4, r0.getWebCurrentUrl());
        if (p1.m(this.mWebViewController.getWebCurrentUrl(), r4) == true) goto L9;
        return;
    L9:
        if (p1.m(r3, "goback") == false) goto L15;
        this.mSinglePageGoBack = true;
        return;
    L15:
        return;
    L13:
        return;
    }

    public void refreshWebView() {
        WebViewController r0 = this.mWebViewController;
        if (r0 == null) goto L6;
        r0.refresh();
        return;
    }

    public void setTitleImage(int r2) {
        if (r2 <= 0) goto L7;
        TitleBar r0 = this.mTitleBar;
        if (r0 == null) goto L8;
        r0.setTitleImage(r2);
        return;
    L8:
        return;
    }

    public void showAlertDialog(String r11, String r12, String r13, String r14, String r15, boolean r16, Utils.IAlertDialogCallBack r17) {
        if ((this.mAbsWebWindow.getContext() instanceof Activity) == false) goto L6;
        Utils.showAlertDialog((Activity) this.mAbsWebWindow.getContext(), r11, r12, r13, r14, r15, r16, r17);
        return;
    }

    public void showProgressDialog(String r2, boolean r3, int r4) {
        IWebViewWindow r0 = this.mWebViewWindow;
        if (r0 == null) goto L8;
        if (r4 > 0) goto L6;
        r4 = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    L6:
        r0.showProgressDialog(r2, r3, r4);
        return;
    }

    public void updateRenderMode(int r2) {
        WebViewController r0 = this.mWebViewController;
        if (r0 == null) goto L6;
        r0.updateRenderMode(r2);
        return;
    }

    public void updateTitleMsgStatus(int r2, String r3) {
        TitleBar r0 = this.mTitleBar;
        if (r0 == null) goto L6;
        r0.updateMsgStatus(r2, r3);
        return;
    }

    public void updateUserAgentString(String r2) {
        if (p1.E(r2) == true) goto L8;
        WebViewController r0 = this.mWebViewController;
        if (r0 == null) goto L9;
        r0.setUserAgentString(r2);
        return;
    L9:
        return;
    }

    public void updateWebViewHeight(int r2) {
        WebViewController.AbsAppearanceCallback r0 = this.mCallback;
        if (r0 == null) goto L6;
        r0.changeHeight(r2);
        return;
    }

    public void webViewSafeLoadJs(String r2) {
        WebViewController r0 = this.mWebViewController;
        if (r0 == null) goto L6;
        r0.safetyLoadJs(r2);
        return;
    }
}
