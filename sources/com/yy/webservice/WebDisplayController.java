package com.yy.webservice;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.annotation.Nullable;
import com.yy.base.env.k;
import com.yy.base.env.l;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.framework.core.a0;
import com.yy.framework.core.b;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.f;
import com.yy.framework.core.ui.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.JsEventDispatch;
import com.yy.webservice.event.JsEventUtils;
import com.yy.webservice.webwindow.IWebUi;
import com.yy.webservice.webwindow.WebDialogStyleWindow;
import com.yy.webservice.webwindow.WebUIController;
import com.yy.webservice.webwindow.WebWindow;
import com.yy.webservice.webwindow.WebWindowNew;
import com.yy.webservice.webwindow.webview.IWebIntentFilter;
import com.yy.webservice.webwindow.webview.IWebViewPermissionCallback;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class WebDisplayController extends b implements IWebDisplayController {
    public boolean isDelayShowWindow;
    private boolean isNewWebWindow;
    private boolean isShowWeb;
    public boolean loadUrlAfterWindowShown;
    private ICallBack mCallBack;
    private long mFinishLoadTime;
    private int mIndex;
    private JsEventDispatch mJsEventDispatch;
    private final List<String> mNotifyList;
    private long mOBeginLoadTime;
    private IWebBusinessHandler mWebBusinessHandler;
    private final List<WebBusinessHandlerCallback> mWebBusinessHandlerCallbacks;
    private WebConfigure mWebConfigure;
    private WebEnvSettings mWebEnvSettings;
    private String mWebId;
    private IWebUICallBack mWebUICallBack;
    protected IWebUi mWebUi;
    private WebUIController mWebUiController;
    protected AbstractWindow mWindow;
    private boolean windowDettach;

    public interface ICallBack {
        String appInfo();

        void cachedWhenWindowDetach(IWebDisplayController r1);

        void exited(IWebDisplayController r1, boolean r2, boolean r3);

        @Nullable
        IWebIntentFilter getIntentFilter(String r1);

        String myselfUserInfo();

        boolean nativeGetGameIsInstall(String r1);

        void onPermissionRequested(String r1, IWebViewPermissionCallback r2);

        void onWebBusinessCreated(IWebBusinessHandler r1);

        void onWebBusinessDestroyed(IWebBusinessHandler r1);

        void onWebHidden(IWebBusinessHandler r1);

        void onWebShown(IWebBusinessHandler r1, boolean r2);

        String userToken();
    }

    public WebDisplayController(m r3, WebEnvSettings r4, WebConfigure r5, ICallBack r6, int r7) {
        super(r3);
        this.mWebBusinessHandlerCallbacks = new CopyOnWriteArrayList();
        this.isDelayShowWindow = false;
        this.loadUrlAfterWindowShown = true;
        this.mNotifyList = new CopyOnWriteArrayList();
        this.windowDettach = false;
        this.isNewWebWindow = false;
        this.mWebEnvSettings = r4;
        this.mCallBack = r6;
        this.mIndex = r7;
        this.mWebConfigure = r5;
        this.loadUrlAfterWindowShown = !WebViewXReuseProxy.loadUrlBeforeWindowShownSwitchOn();
        this.isNewWebWindow = d1.g("key_web_new_window", true);
    }

    static /* synthetic */ ICallBack access$000(WebDisplayController r0) {
        return r0.mCallBack;
    }

    static /* synthetic */ boolean access$100(WebDisplayController r0) {
        return r0.isShowWeb;
    }

    static /* synthetic */ void access$1000(WebDisplayController r0, String r1) {
        r0.loadPureJs(r1);
    }

    static /* synthetic */ boolean access$102(WebDisplayController r0, boolean r1) {
        r0.isShowWeb = r1;
        return r1;
    }

    static /* synthetic */ void access$1100(WebDisplayController r0, String r1, String r2, String r3) {
        r0.loadCallbackJs(r1, r2, r3);
    }

    static /* synthetic */ void access$1200(WebDisplayController r0, String r1, String r2) {
        r0.loadNotifyJs(r1, r2);
    }

    static /* synthetic */ WebEnvSettings access$1300(WebDisplayController r0) {
        return r0.mWebEnvSettings;
    }

    static /* synthetic */ WebUIController access$1400(WebDisplayController r0) {
        return r0.mWebUiController;
    }

    static /* synthetic */ t access$1500(WebDisplayController r0) {
        return r0.mDeviceMgr;
    }

    static /* synthetic */ t access$1600(WebDisplayController r0) {
        return r0.mDeviceMgr;
    }

    static /* synthetic */ m access$1700(WebDisplayController r0) {
        return r0.mEnvironment;
    }

    static /* synthetic */ t access$1800(WebDisplayController r0) {
        return r0.mDeviceMgr;
    }

    static /* synthetic */ long access$1900(WebDisplayController r2) {
        return r2.mOBeginLoadTime;
    }

    static /* synthetic */ List access$200(WebDisplayController r0) {
        return r0.mWebBusinessHandlerCallbacks;
    }

    static /* synthetic */ Context access$2000(WebDisplayController r0) {
        return r0.mContext;
    }

    static /* synthetic */ String access$2100(WebDisplayController r0) {
        return r0.mWebId;
    }

    static /* synthetic */ String access$2102(WebDisplayController r0, String r1) {
        r0.mWebId = r1;
        return r1;
    }

    static /* synthetic */ List access$2200(WebDisplayController r0) {
        return r0.mNotifyList;
    }

    static /* synthetic */ long access$300(WebDisplayController r2) {
        return r2.mFinishLoadTime;
    }

    static /* synthetic */ long access$302(WebDisplayController r0, long r1) {
        r0.mFinishLoadTime = r1;
        return r1;
    }

    static /* synthetic */ JsEventDispatch access$400(WebDisplayController r0) {
        return r0.mJsEventDispatch;
    }

    static /* synthetic */ IWebBusinessHandler access$500(WebDisplayController r0) {
        return r0.getWebBussinessHandler();
    }

    static /* synthetic */ void access$600(WebDisplayController r0) {
        r0.exitInMain();
    }

    static /* synthetic */ AbstractWindow access$700(WebDisplayController r0) {
        return r0.getWebWindow();
    }

    static /* synthetic */ f access$800(WebDisplayController r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ int access$900(WebDisplayController r0) {
        return r0.mIndex;
    }

    private void checkHideNavBar() {
        AbstractWindow r0 = this.mWindowMgr.f();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.equals(r0.getName(), "ChannelWindow") == false) goto L9;
        this.mWebUi.checkHideNavBar(r0.isNeedHideNavigationBar());
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void createWebUi() {
        if (this.mWebUi != null) goto L11;
        DefaultWindow r0 = createWindow();
        this.mWindow = r0;
        if ((r0 instanceof IWebUi) == false) goto L9;
        IWebUi r1 = (IWebUi) r0;
    L7:
        this.mWebUi = r1;
        return;
    L9:
        if ((r0 instanceof WebWindowNew) == false) goto L13;
        r1 = ((WebWindowNew) r0).getWebUi();
        goto L7
    L13:
        return;
    }

    private DefaultWindow createWindow() {
        if (this.mWebEnvSettings.dialogStyle == null) goto L7;
        return new WebDialogStyleWindow(this.mContext, this, this.mWebEnvSettings, new AnonymousClass1(this));
    L7:
        if (this.isNewWebWindow == false) goto L11;
        return new WebWindowNew(this.mContext, this, this.mWebEnvSettings);
    L11:
        return new WebWindow(this.mContext, this, this.mWebEnvSettings);
    }

    private void exitInMain() {
        IWebUi r0 = this.mWebUi;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.interceptorClose() == true) goto L9;
        realExit();
        return;
    }

    private synchronized IWebBusinessHandler getWebBussinessHandler() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.mWebBusinessHandler != null) goto L6;
        this.mWebBusinessHandler = new AnonymousClass5(this);     // Catch: Throwable -> L9
    L6:
        IWebBusinessHandler r0 = this.mWebBusinessHandler;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    private AbstractWindow getWebWindow() {
        return this.mWindow;
    }

    private void initWebUICallBack() {
        if (this.mWebUICallBack != null) goto L6;
        this.mWebUICallBack = new AnonymousClass2(this);
        return;
    }

    private boolean isDelayHideAnimator() {
        WebEnvSettings r0 = this.mWebEnvSettings;
        if (r0 != null) goto L7;
        return true;
    L7:
        return r0.currentCloseIsNoAnimateAndDelayPop;
    }

    private void loadCallbackJs(String r2, String r3, String r4) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        loadJsString(JsEventUtils.formatLoadJs(r2, r3, r4));
    }

    private void loadJsString(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        WebUIController r0 = this.mWebUiController;
        if (r0 == null) goto L9;
        r0.webViewSafeLoadJs(r2);
        return;
    }

    private void loadNotifyJs(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        loadJsString(JsEventUtils.formatLoadJs(r2, "notify", r3));
    }

    private void loadPureJs(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        loadJsString(JsEventUtils.formatPureLoadJs(r2));
    }

    private boolean webViewWindowAboveChannelWindow() {
        AbstractWindow r0 = getEnvironment().k2().h(getWebWindow());
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.getName().equals("ChannelWindow");
    }

    private boolean webWindowAnimator() {
        WebEnvSettings r0 = this.mWebEnvSettings;
        if (r0 != null) goto L6;
        return true;
    L6:
        return r0.webWindowAnimator;
    }

    protected boolean canCacheWeb() {
        int r0 = k.a;
        if (r0 != 1) goto L5;
    L7:
        WebEnvSettings r3 = this.mWebEnvSettings;
        if (r3 != null) goto L10;
        return false;
    L10:
        if (r0 != 1) goto L16;
        if (r3 != null) goto L13;
        return false;
    L13:
        if (r3.webWindowReuse != 1) goto L18;
        return true;
    L18:
        return false;
    L16:
        return true;
    L5:
        if (r0 == 2) goto L7;
        return false;
    }

    protected void closeWeb() {
        this.mWindowMgr.r(getWebWindow(), webWindowAnimator());
    }

    @Override // com.yy.webservice.IWebDisplayController
    public void closeWindow(boolean r3) {
        if (this.mWebUi != null) goto L6;
        return;
    L6:
        if (this.mWindowMgr.f() != getWebWindow()) goto L8;
        this.mWindowMgr.p(r3, getWebWindow());
        return;
    L8:
        this.mWindowMgr.u(getWebWindow(), true);
    }

    @Override // com.yy.webservice.IWebDisplayController
    public void delayShowWebWindow() {
        this.isDelayShowWindow = true;
        fillStartLoadTime();
        createWebUi();
        loadOriginUrl();
    }

    public void exitWebView() {
        if (u.O() == false) goto L5;
        exitInMain();
        return;
    L5:
        u.W(new AnonymousClass3(this));
    }

    protected void fillStartLoadTime() {
        WebEnvSettings r0 = this.mWebEnvSettings;
        if (r0 == null) goto L8;
        long r1 = r0.statParams.startLoadPageTime;
        if (r1 > 0) goto L9;
        long r2 = System.currentTimeMillis();
        this.mOBeginLoadTime = r2;
        this.mWebEnvSettings.statParams.startLoadPageTime = r2;
        return;
    L9:
        this.mOBeginLoadTime = r1;
        return;
    L8:
        r1 = System.currentTimeMillis();
        goto L9
    }

    @Override // com.yy.webservice.IWebDisplayController
    public WebEnvSettings getWebEnvSettings() {
        return this.mWebEnvSettings;
    }

    @Override // com.yy.webservice.IWebDisplayController
    public void handleRefresh(boolean r1, boolean r2) {
        if (r1 == false) goto L6;
        WebUIController r3 = this.mWebUiController;
        if (r3 == null) goto L11;
        r3.refreshWebView();
        return;
    L11:
        return;
    L6:
        if (r2 == false) goto L13;
        WebUIController r4 = this.mWebUiController;
        if (r4 == null) goto L14;
        r4.webViewSafeLoadJs("javascript:reshPart()");
        return;
    L14:
        return;
    }

    protected void loadOriginUrl() {
        if (this.mWebUiController != null) goto L17;
        com.yy.base.logger.m.l("Web_WebDisplayController", "init mWebViewBussiness", new Object[0]);
        initWebUICallBack();
        this.mWebUiController = new WebUIController(this.mWebUi, this.mWebEnvSettings, this.mWebConfigure, this.mWebUICallBack);
        this.mJsEventDispatch = new JsEventDispatch();
        ICallBack r0 = this.mCallBack;
        if (r0 == null) goto L7;
        r0.onWebBusinessCreated(getWebBussinessHandler());
    L7:
        List<WebBusinessHandlerCallback> r1 = this.mWebBusinessHandlerCallbacks;
        if (r1 != null) goto L10;
    L15:
        this.mWebUiController.loadOriginUrl(this.mWebEnvSettings.url);
        goto L17
    L10:
        if (r1.size() <= 0) goto L15;
        Iterator<WebBusinessHandlerCallback> r2 = this.mWebBusinessHandlerCallbacks.iterator();
    L13:
        if (r2.hasNext() == false) goto L15;
        r2.next().beforeLoadUrl(this.mWebEnvSettings.url);
    L17:
        if (this.mWebEnvSettings.isShowStatusBar == true) goto L19;
        this.mDeviceMgr.q();
        return;
    L19:
        this.mDeviceMgr.D();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        if (r3 == this.mWindow) goto L6;
        return;
    L6:
        if (canCacheWeb() == true) goto L8;
    L16:
        releaseWeb();
        return;
    L8:
        if (g.e() == false) goto L10;
    L11:
        y r4 = y.a(a0.P);
        r4.b = this.mWebEnvSettings;
        z.i().l(r4);
        ICallBack r5 = this.mCallBack;
        if (r5 == null) goto L14;
        r5.cachedWhenWindowDetach(this);
    L14:
        this.windowDettach = true;
        com.yy.base.logger.m.l("Web_WebDisplayController", "cache mWebViewBussiness", new Object[0]);
        return;
    L10:
        if (l.t0 == true) goto L16;
        goto L11
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r2) {
        ICallBack r3 = this.mCallBack;
        if (r3 == null) goto L6;
        r3.onWebHidden(getWebBussinessHandler());
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r2, KeyEvent r3) {
        if (AbstractWindow.isHaveKeyDownEvent() == false) goto L11;
        WebUIController r0 = this.mWebUiController;
        if (r0 == null) goto L11;
        if (r0.onKeyEvent(r2, r3) == false) goto L11;
        return true;
    L11:
        return super.onWindowKeyEvent(r2, r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r3) {
        if (this.isDelayShowWindow == false) goto L5;
    L7:
        ICallBack r4 = this.mCallBack;
        if (r4 == null) goto L10;
        r4.onWebShown(getWebBussinessHandler(), this.windowDettach);
    L10:
        this.windowDettach = false;
        return;
    L5:
        if (this.loadUrlAfterWindowShown == false) goto L7;
        loadOriginUrl();
        goto L7
    }

    protected void realExit() {
        if (webViewWindowAboveChannelWindow() == false) goto L5;
        z.i().l(y.a(a0.Q));
    L5:
        y r0 = y.a(a0.t0);
        r0.b = this.mWebEnvSettings;
        z.i().l(r0);
        if (this.mWindowMgr.f() == getWebWindow()) goto L8;
        this.mWindowMgr.u(getWebWindow(), webWindowAnimator());
        return;
    L8:
        if (isDelayHideAnimator() == false) goto L10;
        u.X(new AnonymousClass4(this), 300);
        return;
    L10:
        this.mWindowMgr.p(webWindowAnimator(), getWebWindow());
    }

    @Override // com.yy.webservice.IWebDisplayController
    public void releaseCache() {
        if (this.windowDettach == false) goto L6;
        releaseWeb();
        return;
    }

    protected void releaseWeb() {
        if (this.mWebUi != null) goto L5;
    L21:
        com.yy.base.logger.m.l("Web_WebDisplayController", "release mWebViewBussiness", new Object[0]);
        this.mWebUi = null;
        this.mWindow = null;
        this.windowDettach = false;
        return;
    L5:
        if (this.mWebUiController == null) goto L21;
        Iterator<WebBusinessHandlerCallback> r0 = this.mWebBusinessHandlerCallbacks.iterator();
    L8:
        if (r0.hasNext() == false) goto L10;
        r0.next().onWebViewDestroy();
        goto L8
    L10:
        ICallBack r1 = this.mCallBack;
        if (r1 == null) goto L13;
        r1.onWebBusinessDestroyed(this.mWebBusinessHandler);
    L13:
        WebEnvSettings r2 = this.mWebEnvSettings;
        if (r2 == null) goto L16;
        boolean r3 = r2.retruenRefresh;
        boolean r4 = r2.retruenRefreshPart;
        r2.webWindowReuse = -1;
    L17:
        this.mWebUiController.onDestroy();
        this.mWebUiController = null;
        ICallBack r5 = this.mCallBack;
        if (r5 == null) goto L20;
        r5.exited(this, r3, r4);
    L20:
        y r6 = y.a(a0.P);
        r6.b = this.mWebEnvSettings;
        z.i().l(r6);
        goto L21
    L16:
        r3 = false;
        r4 = false;
        goto L17
    }

    @Override // com.yy.webservice.IWebDisplayController
    public void showWebWindow(boolean r3) {
        this.isDelayShowWindow = false;
        fillStartLoadTime();
        if (this.mWebUi != null) goto L5;
        createWebUi();
        checkHideNavBar();
        this.mWindowMgr.r(getWebWindow(), webWindowAnimator());
    L7:
        if (this.loadUrlAfterWindowShown == true) goto L10;
        loadOriginUrl();
        return;
    L10:
        return;
    L5:
        checkHideNavBar();
        this.mWindowMgr.r(getWebWindow(), r3);
        goto L7
    }
}
