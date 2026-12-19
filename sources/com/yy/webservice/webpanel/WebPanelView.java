package com.yy.webservice.webpanel;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.webwindow.IWebUi;
import com.yy.webservice.webwindow.IWebViewWindow;
import com.yy.webservice.webwindow.IWebWindowCallBack;
import com.yy.webservice.webwindow.OnRefreshListener;
import com.yy.webservice.webwindow.StatusLayout;
import com.yy.webservice.webwindow.TitleBar;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class WebPanelView extends YYFrameLayout implements IWebViewWindow, IWebUi {

    @NotNull
    private final j _statusLayout$delegate;

    @NotNull
    private final j bottomBanner$delegate;

    @NotNull
    private final j hideProgressTask$delegate;

    @NotNull
    private final j progressBar$delegate;

    @NotNull
    private final j progressContainer$delegate;

    @NotNull
    private final j progressLabel$delegate;

    @NotNull
    private final j refreshLayout$delegate;

    @Nullable
    private OnRefreshListener refreshListener;

    @NotNull
    private final j textAreaView$delegate;

    @NotNull
    private final j topBanner$delegate;

    @NotNull
    private final WebEnvSettings webSettings;

    @NotNull
    private final j webview$delegate;

    public WebPanelView(@NotNull final Context r2, @NotNull WebEnvSettings r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "webSettings");
        super(r2);
        this.webSettings = r3;
        this.refreshLayout$delegate = k.b(new WebPanelView$refreshLayout$2(this));
        this.progressContainer$delegate = k.b(new WebPanelView$progressContainer$2(this));
        this.progressBar$delegate = k.b(new WebPanelView$progressBar$2(this));
        this.progressLabel$delegate = k.b(new WebPanelView$progressLabel$2(this));
        this._statusLayout$delegate = k.b(new WebPanelView$_statusLayout$2(this));
        this.hideProgressTask$delegate = k.b(new WebPanelView$hideProgressTask$2(this));
        this.textAreaView$delegate = k.b(WebPanelView$textAreaView$2.INSTANCE);
        this.webview$delegate = k.b(new WebPanelView$webview$2(r2, this));
        this.topBanner$delegate = k.b(new WebPanelView$topBanner$2(r2, this));
        this.bottomBanner$delegate = k.b(new WebPanelView$bottomBanner$2(r2, this));
        LayoutInflater.from(r2).inflate(R.layout.layout_web_panel_view, this);
        initView();
        showLoading();
    }

    private final void addRefreshListener() {
        if (this.refreshListener == null) goto L6;
        getRefreshLayout().T(new c(this));
        return;
    }

    private static final void addRefreshListener$lambda$3(WebPanelView r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        OnRefreshListener r3 = r1.refreshListener;
        if (r3 == null) goto L6;
        r3.onPullDownToRefresh();
        return;
    }

    public static /* synthetic */ void gc(WebPanelView r0, i r1) {
        addRefreshListener$lambda$3(r0, r1);
    }

    private final FrameLayout getBottomBanner() {
        return (FrameLayout) this.bottomBanner$delegate.getValue();
    }

    private final Runnable getHideProgressTask() {
        return (Runnable) this.hideProgressTask$delegate.getValue();
    }

    private final ProgressBar getProgressBar() {
        return (ProgressBar) this.progressBar$delegate.getValue();
    }

    private final YYLinearLayout getProgressContainer() {
        return (YYLinearLayout) this.progressContainer$delegate.getValue();
    }

    private final TextView getProgressLabel() {
        return (TextView) this.progressLabel$delegate.getValue();
    }

    private final SmartRefreshLayout getRefreshLayout() {
        return (SmartRefreshLayout) this.refreshLayout$delegate.getValue();
    }

    private final List<View> getTextAreaView() {
        return (List) this.textAreaView$delegate.getValue();
    }

    private final FrameLayout getTopBanner() {
        return (FrameLayout) this.topBanner$delegate.getValue();
    }

    private final WebView getWebview() {
        return (WebView) this.webview$delegate.getValue();
    }

    private final StatusLayout get_statusLayout() {
        return (StatusLayout) this._statusLayout$delegate.getValue();
    }

    public static /* synthetic */ void hc(boolean r0, WebPanelView r1, View r2) {
        showProgressDialog$lambda$2(r0, r1, r2);
    }

    private final void initView() {
        setPullRefreshEnable(!this.webSettings.disablePullRefresh);
        getWebview().setBackgroundColor(this.webSettings.webViewBackgroundColor);
        getRootView().setBackgroundColor(this.webSettings.webViewBackgroundColor);
    }

    private static final void showProgressDialog$lambda$2(boolean r0, WebPanelView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r0 == false) goto L6;
        r1.hideProgress();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void checkHideNavBar(boolean r1) {
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public boolean disableOpenUrlWhenExit() {
        return IWebUi.DefaultImpls.disableOpenUrlWhenExit(this);
    }

    public final void finishStatus() {
        get_statusLayout().hideStatusView();
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @Nullable
    public FrameLayout getBanner(int r2) {
        if (r2 != 0) goto L6;
        return getBottomBanner();
    L6:
        if (r2 == 1) goto L8;
        return null;
    L8:
        return getTopBanner();
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @NotNull
    public StatusLayout getStatusLayout() {
        return get_statusLayout();
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @Nullable
    public TitleBar getTitleBar() {
        return IWebUi.DefaultImpls.getTitleBar(this);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @NotNull
    public WebEnvSettings getWebEnvSettings() {
        return this.webSettings;
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow, com.yy.webservice.webwindow.IWebUi
    @NotNull
    public WebView getWebView() {
        return getWebview();
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    @Nullable
    public IWebViewWindow getWebViewWindow() {
        return IWebUi.DefaultImpls.getWebViewWindow(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void hideProgress() {
        u.Y(getHideProgressTask());
        YYLinearLayout r0 = getProgressContainer();
        Intrinsics.checkNotNullExpressionValue(r0, "progressContainer");
        if (r0.getVisibility() == 8) goto L6;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void initBottomAction(@NotNull String r1) {
        IWebViewWindow.DefaultImpls.initBottomAction(this, r1);
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public boolean interceptorClose() {
        return IWebUi.DefaultImpls.interceptorClose(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void onRefreshComplete() {
        getRefreshLayout().w();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    public final void refresh() {
        getRefreshLayout().p();
    }

    public final void safetyLoadJs(@Nullable String r1) {
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void setBackListener(@NotNull View.OnClickListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void setPllOnRefreshListener(@Nullable OnRefreshListener r1) {
        this.refreshListener = r1;
        addRefreshListener();
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public boolean setPullRefreshEnable(boolean r2) {
        getRefreshLayout().L(r2);
        return true;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void setWebWindowCallBack(@NotNull IWebWindowCallBack r1) {
        IWebUi.DefaultImpls.setWebWindowCallBack(this, r1);
    }

    public final void showDebugTouchAreaView(@Nullable List<Rect> r5, boolean r6) {
        if (g.f == false) goto L25;
        Iterator<T> r0 = getTextAreaView().iterator();
    L6:
        if (r0.hasNext() == false) goto L18;
        View r1 = (View) r0.next();
        if (r1.getParent() == null) goto L6;
        if ((r1.getParent() instanceof ViewGroup) == false) goto L6;
        ViewParent r2 = r1.getParent();     // Catch: Exception -> L13
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L13
        ((ViewGroup) r2).removeView(r1);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L6;
        throw e;
    L18:
        getTextAreaView().clear();
        if (r6 == false) goto L37;
        if (r5 == null) goto L38;
        Iterator<T> r7 = r5.iterator();
    L23:
        if (r7.hasNext() == false) goto L39;
        Rect r8 = (Rect) r7.next();
        View r3 = new View(getContext());
        r3.setBackgroundColor(com.yy.base.utils.i.e("#9900ff00"));
        ViewGroup.MarginLayoutParams r4 = new ViewGroup.MarginLayoutParams(r8.width(), r8.height());
        r4.setMarginStart(r8.left);
        r4.topMargin = r8.top;
        addView(r3, r4);
        getTextAreaView().add(r3);
        goto L23
    L39:
        return;
    L38:
        return;
    L37:
        return;
    }

    public final void showError() {
        get_statusLayout().showNetError();
    }

    public final void showLoading() {
        get_statusLayout().showLoading();
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void showProgressDialog(@NotNull String r2, final boolean r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "label");
        u.Y(getHideProgressTask());
        getProgressLabel().setText(r2);
        getProgressContainer().setOnClickListener(new b(r3, this));
        if (r4 < 0) goto L5;
        u.X(getHideProgressTask(), r4);
    L5:
        YYLinearLayout r5 = getProgressContainer();
        Intrinsics.checkNotNullExpressionValue(r5, "progressContainer");
        if (r5.getVisibility() == 0) goto L9;
        r5.setVisibility(0);
        return;
    }

    @Override // com.yy.webservice.webwindow.IWebUi
    public void showTitleBar(boolean r1) {
        IWebUi.DefaultImpls.showTitleBar(this, r1);
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void updateLayout(boolean r1) {
        IWebViewWindow.DefaultImpls.updateLayout(this, r1);
    }
}
