package com.yy.webservice.webwindow;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshWebView;
import com.live.party.R;
import com.yy.appbase.growth.f;
import com.yy.appbase.growth.l;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.framework.core.v;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;
import com.yy.weight.YYPlaceHolderView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class WebViewWindow implements IWebViewWindow {
    private static int sWebViewIndex = 1;
    private Runnable hideProgressTask;
    private YYPlaceHolderView mBottomPlaceholder;
    private ViewGroup mContainer;
    private Context mContext;
    private Handler mHandler;
    private ProgressBar mProgressBar;
    private YYLinearLayout mProgressBarContainer;
    private YYTextView mProgressBarLabel;
    private PullToRefreshWebView mPullWebView;
    private YYFrameLayout mStatusLayout;
    private WebView mWebView;
    private int mWebViewIndex;
    private WeakReference<View> webViewWeak;

    static {
    }

    public WebViewWindow(Context r3, boolean r4) {
        this.mWebViewIndex = -1;
        this.mHandler = new Handler(Looper.getMainLooper());
        this.hideProgressTask = new AnonymousClass3(this);
        this.mContext = r3;
        initViews(r4);
        int r5 = sWebViewIndex;
        this.mWebViewIndex = r5;
        sWebViewIndex = r5 + 1;
        View r6 = this.mPullWebView;
        if (r6 == null) goto L5;
    L4:
        r6.setId(r5);
        return;
    L5:
        r6 = this.mWebView;
        if (r6 != null) goto L4;
    }

    private Context getContext() {
        if (d1.g("disable_webview_inflater_context", false) == false) goto L7;
        return this.mContext;
    L7:
        return this.mContext.getApplicationContext();
    }

    private void initViews(boolean r8) {
        LayoutInflater r0 = LayoutInflater.from(getContext());
        if (r8 == true) goto L5;
        ViewGroup r9 = (ViewGroup) r0.inflate(R.layout.webactivity_webview, null);
        this.mContainer = r9;
        this.mPullWebView = (PullToRefreshWebView) r9.findViewById(R.id.ptr_webview);
        this.mProgressBarContainer = (YYLinearLayout) this.mContainer.findViewById(R.id.progress);
        this.mProgressBar = (ProgressBar) this.mContainer.findViewById(R.id.progress_bar);
        this.mProgressBarLabel = (YYTextView) this.mContainer.findViewById(R.id.progress_label);
        this.mStatusLayout = (YYFrameLayout) this.mContainer.findViewById(R.id.status_layout);
        this.mBottomPlaceholder = (YYPlaceHolderView) this.mContainer.findViewById(R.id.pvBottomOther);
    L12:
        setWebViewBackgroundTransparent();
        return;
    L5:
        ViewGroup r10 = (ViewGroup) r0.inflate(R.layout.webactivity_webview_two, null);
        this.mContainer = r10;
        YYPlaceHolderView r11 = (YYPlaceHolderView) r10.findViewById(R.id.pvWebView);
        this.mProgressBarContainer = (YYLinearLayout) this.mContainer.findViewById(R.id.progress);
        this.mProgressBar = (ProgressBar) this.mContainer.findViewById(R.id.progress_bar);
        this.mProgressBarLabel = (YYTextView) this.mContainer.findViewById(R.id.progress_label);
        this.mStatusLayout = (YYFrameLayout) this.mContainer.findViewById(R.id.status_layout);
        this.mBottomPlaceholder = (YYPlaceHolderView) this.mContainer.findViewById(R.id.pvBottomOther);
        WeakReference<View> r1 = this.webViewWeak;
        if (r1 != null) goto L8;
    L10:
        WebView r2 = WebViewXReuseProxy.obtainWebView(this.mContext);
        r2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.mWebView = r2;
        View r3 = r2;
    L11:
        r11.c(r3);
        goto L12
    L8:
        if (r1.get() == null) goto L10;
        r3 = this.webViewWeak.get();
        goto L11
    }

    private void showProgressDialog() {
        YYLinearLayout r0 = this.mProgressBarContainer;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        return;
    }

    public ViewGroup getStatusLayout() {
        return this.mStatusLayout;
    }

    public ViewGroup getView() {
        return this.mContainer;
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow, com.yy.webservice.webwindow.IWebUi
    public WebView getWebView() {
        PullToRefreshWebView r0 = this.mPullWebView;
        if (r0 == null) goto L7;
        return r0.getRefreshableView();
    L7:
        return this.mWebView;
    }

    public int getWebViewId() {
        return this.mWebViewIndex;
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void hideProgress() {
        this.mHandler.removeCallbacks(this.hideProgressTask);
        YYLinearLayout r0 = this.mProgressBarContainer;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void initBottomAction(String r4) {
        f r0 = new f();
        r0.c(new Pair(this.mBottomPlaceholder, r4));
        v.r().e(l.M, r0);
    }

    public boolean isPullRefreshEnabled() {
        PullToRefreshWebView r0 = this.mPullWebView;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getMode() == PullToRefreshBase.Mode.DISABLED) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void onRefreshComplete() {
        PullToRefreshWebView r0 = this.mPullWebView;
        if (r0 == null) goto L6;
        r0.b0();
        return;
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void setPllOnRefreshListener(final OnRefreshListener r3) {
        PullToRefreshWebView r0 = this.mPullWebView;
        if (r0 == null) goto L6;
        r0.setOnRefreshListener(new AnonymousClass1(this, r3));
        return;
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public boolean setPullRefreshEnable(boolean r2) {
        PullToRefreshWebView r0 = this.mPullWebView;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        PullToRefreshBase.Mode r3 = PullToRefreshBase.Mode.MANUAL_REFRESH_ONLY;
    L7:
        r0.setMode(r3);
        return true;
    L6:
        r3 = PullToRefreshBase.Mode.DISABLED;
        goto L7
    L9:
        return false;
    }

    public void setWebView(WeakReference<View> r1) {
        this.webViewWeak = r1;
    }

    public void setWebViewBackgroundColor(int r2) {
        PullToRefreshWebView r0 = this.mPullWebView;
        if (r0 == null) goto L6;
        WebView r1 = r0.getRefreshableView();
    L5:
        r1.setBackgroundColor(r2);
        return;
    L6:
        r1 = this.mWebView;
        if (r1 != null) goto L5;
    }

    public void setWebViewBackgroundTransparent() {
        setWebViewBackgroundColor(0);
        PullToRefreshWebView r1 = this.mPullWebView;
        if (r1 != null) goto L5;
    L8:
        WebView r2 = this.mWebView;
        if (r2 != null) goto L11;
        return;
    L11:
        if (r2.getBackground() == null) goto L15;
        WebView r3 = this.mWebView;
    L7:
        r3.getBackground().setAlpha(0);
        return;
    L15:
        return;
    L5:
        if (r1.getRefreshableView().getBackground() == null) goto L8;
        r3 = this.mPullWebView.getRefreshableView();
        goto L7
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void showProgressDialog(String r3, final boolean r4, int r5) {
        if (this.mProgressBarContainer == null) goto L10;
        this.mHandler.removeCallbacks(this.hideProgressTask);
        YYTextView r0 = this.mProgressBarLabel;
        if (r0 == null) goto L7;
        r0.setText(r3);
    L7:
        this.mProgressBarContainer.setOnClickListener(new AnonymousClass2(this, r4));
        if (r5 < 0) goto L10;
        this.mHandler.postDelayed(this.hideProgressTask, r5);
    L10:
        showProgressDialog();
    }

    @Override // com.yy.webservice.webwindow.IWebViewWindow
    public void updateLayout(boolean r3) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        if (r3 == true) goto L5;
        r0.addRule(3, R.id.wa_title_bar_id);
    L5:
        ViewGroup r4 = this.mContainer;
        if (r4 == null) goto L9;
        r4.setLayoutParams(r0);
        return;
    }
}
