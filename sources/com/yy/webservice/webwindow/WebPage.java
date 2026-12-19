package com.yy.webservice.webwindow;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.framework.core.ui.e;
import com.yy.webservice.WebEnvSettings;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class WebPage extends YYRelativeLayout implements IWebUi {

    @Nullable
    private FrameLayout bottomBanner;

    @NotNull
    private final OnRefreshListener mRefreshListener;

    @Nullable
    private StatusLayout mStatusLayout;

    @Nullable
    private TitleBar mTitleBar;

    @NotNull
    private final WebEnvSettings mWebEnvSettings;

    @NotNull
    private final j mWebViewWindow$delegate;

    @Nullable
    private IWebWindowCallBack mWebWindowCallBack;

    @Nullable
    private final e mWindowInfo;

    @Nullable
    private FrameLayout topBanner;

    public WebPage(@NotNull final Context r11, @NotNull WebEnvSettings r12, @Nullable e r13) {
        Intrinsics.checkNotNullParameter(r11, "context");
        Intrinsics.checkNotNullParameter(r12, "mWebEnvSettings");
        super(r11);
        this.mWebEnvSettings = r12;
        this.mWindowInfo = r13;
        this.mWebViewWindow$delegate = k.b(new WebPage$mWebViewWindow$2(r11, this));
        WebPage$mRefreshListener$1 r14 = new WebPage$mRefreshListener$1(this);
        this.mRefreshListener = r14;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        getMWebViewWindow().setPullRefreshEnable(!r12.disablePullRefresh);
        if (r12.mWebViewWeak == null) goto L5;
        getMWebViewWindow().setWebView(r12.mWebViewWeak);
    L5:
        this.mStatusLayout = new StatusLayout(getMWebViewWindow().getStatusLayout());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(10);
        if (r12.hideTitleBar == true) goto L13;
        TitleBar r1 = new TitleBar(r11);
        this.mTitleBar = r1;
        Intrinsics.e(r1);
        r1.setId(R.id.wa_title_bar_id);
        TitleBar r2 = this.mTitleBar;
        Intrinsics.e(r2);
        r2.setLayoutParams(r0);
        TitleBar r4 = this.mTitleBar;
        Intrinsics.e(r4);
        r4.initWebTitle(r12.isShowBackBtn, r12.isFullScreen, r12.title, -13421773, r12.backBtnResId);
        if (r12.backStyle != 1) goto L11;
        TitleBar r3 = this.mTitleBar;
        Intrinsics.e(r3);
        r3.setCloseIcon();
    L11:
        if (r12.rightButton == null) goto L13;
        TitleBar r5 = this.mTitleBar;
        Intrinsics.e(r5);
        r5.addRightBtn(r12.rightButton);
    L13:
        getMWebViewWindow().setPllOnRefreshListener(r14);
        addView(getMWebViewWindow().getView());
        if (r12.hideTitleBar == true) goto L16;
        addView(this.mTitleBar);
    L16:
        addBanner(r11);
        getMWebViewWindow().updateLayout(r12.isFullScreen);
        StatusLayout r15 = this.mStatusLayout;
        Intrinsics.e(r15);
        r15.setRefreshListener(new c(this));
        setBackgroundColor(r12.webViewBackgroundColor);
    }

    public static /* synthetic */ void S(WebPage r0, View r1) {
        _init_$lambda$0(r0, r1);
    }

    private static final void _init_$lambda$0(WebPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.refresh();
    }

    public static final /* synthetic */ WebViewWindow access$getMWebViewWindow(WebPage r0) {
        return r0.getMWebViewWindow();
    }

    public static final /* synthetic */ IWebWindowCallBack access$getMWebWindowCallBack$p(WebPage r0) {
        return r0.mWebWindowCallBack;
    }

    private final void addBanner(Context r5) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, com.scwang.smartrefresh.layout.util.b.b(50.0f));
        r0.addRule(10);
        FrameLayout r2 = new FrameLayout(r5);
        this.topBanner = r2;
        r2.setLayoutParams(r0);
        addView(this.topBanner);
        FrameLayout r1 = this.topBanner;
        if (r1 == null) goto L6;
        r1.setVisibility(8);
    L6:
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, com.scwang.smartrefresh.layout.util.b.b(50.0f));
        r3.addRule(12);
        FrameLayout r4 = new FrameLayout(r5);
        this.bottomBanner = r4;
        r4.setLayoutParams(r3);
        addView(this.bottomBanner);
        FrameLayout r6 = this.bottomBanner;
        if (r6 == null) goto L11;
        r6.setVisibility(8);
        return;
    }

    private final WebViewWindow getMWebViewWindow() {
        return (WebViewWindow) this.mWebViewWindow$delegate.getValue();
    }

    private final void refresh() {
        if (this.mWebWindowCallBack == null) goto L11;
        StatusLayout r0 = this.mStatusLayout;
        if (r0 == null) goto L7;
        r0.showLoading();
    L7:
        IWebWindowCallBack r1 = this.mWebWindowCallBack;
        if (r1 == null) goto L12;
        r1.refresh();
        return;
    L12:
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return com.yy.base.memoryrecycle.views.e.a(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void checkHideNavBar(boolean r2) {
        e r3 = this.mWindowInfo;
        if (r3 == null) goto L6;
        r3.Z(false);
        return;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public boolean disableOpenUrlWhenExit() {
        Object r0 = this.mWebEnvSettings.getBussinessTag("disable_open_url_when_exit", Boolean.FALSE);
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) r0).booleanValue();
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @Nullable
    public FrameLayout getBanner(int r2) {
        if (r2 != 0) goto L6;
        return this.bottomBanner;
    L6:
        if (r2 == 1) goto L10;
        return null;
    L10:
        return this.topBanner;
    }

    @NotNull
    public final WebEnvSettings getMWebEnvSettings() {
        return this.mWebEnvSettings;
    }

    @Nullable
    public final e getMWindowInfo() {
        return this.mWindowInfo;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @NotNull
    public StatusLayout getStatusLayout() {
        StatusLayout r0 = this.mStatusLayout;
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @Nullable
    public TitleBar getTitleBar() {
        return this.mTitleBar;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @NotNull
    public WebEnvSettings getWebEnvSettings() {
        return this.mWebEnvSettings;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @NotNull
    public WebView getWebView() {
        WebView r0 = getMWebViewWindow().getWebView();
        Intrinsics.checkNotNullExpressionValue(r0, "mWebViewWindow.getWebView()");
        return r0;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @Nullable
    public IWebViewWindow getWebViewWindow() {
        return getMWebViewWindow();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public boolean interceptorClose() {
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        com.yy.base.memoryrecycle.views.e.c(this);
    }

    public final void onShown() {
        WebView r0 = getMWebViewWindow().getWebView();
        Intrinsics.checkNotNullExpressionValue(r0, "mWebViewWindow.getWebView()");
        r0.setFocusable(true);
        r0.requestFocus();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return com.yy.base.memoryrecycle.views.e.d(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void setBackListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        TitleBar r0 = this.mTitleBar;
        if (r0 == null) goto L6;
        r0.setBackListener(r2);
        return;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void setWebWindowCallBack(@NotNull IWebWindowCallBack r2) {
        Intrinsics.checkNotNullParameter(r2, "callBack");
        this.mWebWindowCallBack = r2;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void showTitleBar(boolean r2) {
        TitleBar r0 = this.mTitleBar;
        if (r0 == null) goto L6;
        r0.showTitleBar(r2);
        return;
    }
}
