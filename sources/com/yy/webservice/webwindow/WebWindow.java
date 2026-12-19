package com.yy.webservice.webwindow;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.b0;
import com.yy.framework.core.ui.g0;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.WebViewStyle;
import com.yy.webservice.webwindow.titlebar.WebTitleButton;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class WebWindow extends DefaultWindow implements IWebUi, b0 {
    private FrameLayout bottomBanner;
    RelativeLayout container;
    private OnRefreshListener mRefreshListener;
    private StatusLayout mStatusLayout;
    private TitleBar mTitleBar;
    private WebEnvSettings mWebEnvSettings;
    private WebViewWindow mWebViewWindow;
    private IWebWindowCallBack mWebWindowCallBack;
    private FrameLayout topBanner;

    public WebWindow(Context r3, g0 r4, WebEnvSettings r5) {
        super(r3, r4, "Web");
        this.mRefreshListener = new AnonymousClass2(this);
        this.mWebEnvSettings = r5;
        setScreenOrientationType(r5.orientation);
        if (r5.hideLastWindow == true) goto L5;
        setTransparent(true);
        setSingleTop(false);
    L5:
        WebEnvSettings r6 = this.mWebEnvSettings;
        WebViewStyle r0 = r6.webViewStyle;
        WebViewStyle r1 = WebViewStyle.FULL_WINDOW;
        if (r0 == r1) goto L9;
        r6.webViewStyle = r1;
    L9:
        if (r6.isShowNavigationBar == true) goto L11;
        setNeedFullScreen(true);
    L11:
        initView(r3, this.mWebEnvSettings.isFullScreen);
    }

    static /* synthetic */ void access$000(WebWindow r0) {
        r0.refresh();
    }

    static /* synthetic */ WebViewWindow access$100(WebWindow r0) {
        return r0.mWebViewWindow;
    }

    static /* synthetic */ IWebWindowCallBack access$200(WebWindow r0) {
        return r0.mWebWindowCallBack;
    }

    private void addBanner(Context r5) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, com.scwang.smartrefresh.layout.util.b.b(50.0f));
        r0.addRule(10);
        FrameLayout r2 = new FrameLayout(r5);
        this.topBanner = r2;
        r2.setLayoutParams(r0);
        this.container.addView(this.topBanner);
        this.topBanner.setVisibility(8);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, com.scwang.smartrefresh.layout.util.b.b(50.0f));
        r1.addRule(12);
        FrameLayout r3 = new FrameLayout(r5);
        this.bottomBanner = r3;
        r3.setLayoutParams(r1);
        this.container.addView(this.bottomBanner);
        this.bottomBanner.setVisibility(8);
    }

    private void initView(Context r11, boolean r12) {
        YYRelativeLayout r0 = new YYRelativeLayout(r11);
        this.container = r0;
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WebViewWindow r1 = new WebViewWindow(r11, this.mWebEnvSettings.disablePullRefresh);
        this.mWebViewWindow = r1;
        r1.setPullRefreshEnable(!this.mWebEnvSettings.disablePullRefresh);
        WeakReference<View> r2 = this.mWebEnvSettings.mWebViewWeak;
        if (r2 == null) goto L5;
        this.mWebViewWindow.setWebView(r2);
    L5:
        this.mStatusLayout = new StatusLayout(this.mWebViewWindow.getStatusLayout());
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -2);
        r3.addRule(10);
        if (this.mWebEnvSettings.hideTitleBar == true) goto L13;
        TitleBar r4 = new TitleBar(r11);
        this.mTitleBar = r4;
        r4.setId(R.id.wa_title_bar_id);
        this.mTitleBar.setLayoutParams(r3);
        TitleBar r5 = this.mTitleBar;
        WebEnvSettings r6 = this.mWebEnvSettings;
        r5.initWebTitle(r6.isShowBackBtn, r6.isFullScreen, r6.title, -13421773, r6.backBtnResId);
        if (this.mWebEnvSettings.backStyle != 1) goto L10;
        this.mTitleBar.setCloseIcon();
    L10:
        WebTitleButton r7 = this.mWebEnvSettings.rightButton;
        if (r7 == null) goto L13;
        this.mTitleBar.addRightBtn(r7);
    L13:
        this.mWebViewWindow.setPllOnRefreshListener(this.mRefreshListener);
        this.container.addView(this.mWebViewWindow.getView());
        if (this.mWebEnvSettings.hideTitleBar == true) goto L16;
        this.container.addView(this.mTitleBar);
    L16:
        addBanner(r11);
        this.mWebViewWindow.updateLayout(r12);
        getBaseLayer().addView(this.container);
        this.mStatusLayout.setRefreshListener(new AnonymousClass1(this));
        this.container.setBackgroundColor(this.mWebEnvSettings.webViewBackgroundColor);
        if (isTransParentBackground() == true) goto L20;
        StatusBarManager.INSTANCE.addTopPadding((Activity) getContext(), this.container, this);
        return;
    }

    private boolean isTransParentBackground() {
        WebEnvSettings r0 = this.mWebEnvSettings;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.hideLastWindow == false) goto L7;
        return false;
    L7:
        if (Color.alpha(r0.webViewBackgroundColor) < 255) goto L9;
        return false;
    L9:
        return true;
    }

    private void refresh() {
        if (this.mWebWindowCallBack == null) goto L6;
        this.mStatusLayout.showLoading();
        this.mWebWindowCallBack.refresh();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void checkHideNavBar(boolean r2) {
        this.mWindowInfo.Z(false);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public boolean disableOpenUrlWhenExit() {
        return ((Boolean) getWebEnvSettings().getBussinessTag("disable_open_url_when_exit", Boolean.FALSE)).booleanValue();
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @Nullable
    public FrameLayout getBanner(int r2) {
        if (r2 != 0) goto L6;
        return this.bottomBanner;
    L6:
        if (r2 == 1) goto L8;
        return null;
    L8:
        return this.topBanner;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public StatusLayout getStatusLayout() {
        return this.mStatusLayout;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public TitleBar getTitleBar() {
        return this.mTitleBar;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public WebEnvSettings getWebEnvSettings() {
        return this.mWebEnvSettings;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public WebView getWebView() {
        return this.mWebViewWindow.getWebView();
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @org.jetbrains.annotations.Nullable
    public IWebViewWindow getWebViewWindow() {
        return this.mWebViewWindow;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public boolean interceptorClose() {
        return false;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return isTranslucentBar();
    }

    @Override // com.yy.framework.core.ui.b0
    public boolean isHidePushToast() {
        WebEnvSettings r0 = this.mWebEnvSettings;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.hidePushToast;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        WebEnvSettings r0 = this.mWebEnvSettings;
        if (r0 != null) goto L6;
        return true;
    L6:
        return r0.enableTranslucent;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public boolean isTransparent() {
        return isTransParentBackground();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        setSoftInputMode(16);
        WebView r0 = this.mWebViewWindow.getWebView();
        r0.setFocusable(true);
        r0.requestFocus();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void setBackListener(@NotNull View.OnClickListener r2) {
        TitleBar r0 = this.mTitleBar;
        if (r0 == null) goto L6;
        r0.setBackListener(r2);
        return;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void setWebWindowCallBack(IWebWindowCallBack r1) {
        this.mWebWindowCallBack = r1;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void showTitleBar(boolean r2) {
        TitleBar r0 = this.mTitleBar;
        if (r0 == null) goto L6;
        r0.showTitleBar(r2);
        return;
    }
}
