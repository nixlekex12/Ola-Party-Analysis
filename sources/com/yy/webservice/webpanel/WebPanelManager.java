package com.yy.webservice.webpanel;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.webservice.IJsTitleBarAction;
import com.yy.webservice.IWebUICallBack;
import com.yy.webservice.StatParams;
import com.yy.webservice.WebConfigure;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.WebViewStyle;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.client.IWebServiceCallBack;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsEventDispatch;
import com.yy.webservice.event.JsEventUtils;
import com.yy.webservice.preload.ILoadInterceptor;
import com.yy.webservice.webwindow.WebUIController;
import com.yy.webservice.webwindow.webview.Utils;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class WebPanelManager implements IWebPanelManager {

    @NotNull
    public static final Companion Companion = null;
    private static int mIndex;

    @NotNull
    private final ViewGroup containerLayout;

    @NotNull
    private final String defaultUa;
    private long mFinishLoadTime;

    @Nullable
    private ILoadInterceptor mInterceptor;

    @Nullable
    private JsEventDispatch mJsEventDispatch;

    @NotNull
    private final j mNotifyList$delegate;
    private long mOBeginLoadTime;

    @Nullable
    private IWebBusinessHandler mWebBusinessHandler;

    @NotNull
    private final j mWebBusinessHandlerCallbacks$delegate;

    @NotNull
    private String mWebId;

    @Nullable
    private IWebUICallBack mWebUICallBack;

    @Nullable
    private final IWebPanelCallback panelCallback;

    @NotNull
    private final IWebServiceCallBack serviceCallback;

    @Nullable
    private List<Rect> touchAreaList;

    @Nullable
    private WebUIController uiController;

    @NotNull
    private final WebConfigure webConfig;

    @Nullable
    private WebPanelView webPanelView;

    @Nullable
    private WebEnvSettings webSettings;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.webservice.webpanel.WebPanelManager$getWebBussinessHandler$1, reason: invalid class name */
    public static final class AnonymousClass1 implements IWebBusinessHandler {
        final /* synthetic */ WebPanelManager this$0;

        AnonymousClass1(WebPanelManager r1) {
            this.this$0 = r1;
        }

        public static /* synthetic */ void a(WebPanelManager r0, List r1, boolean r2) {
            setTouchAreas$lambda$0(r0, r1, r2);
        }

        private static final void setTouchAreas$lambda$0(WebPanelManager r1, List r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            WebPanelView r4 = WebPanelManager.access$getWebPanelView$p(r1);
            if (r4 == null) goto L6;
            r4.showDebugTouchAreaView(r2, r3);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void addJsEvent(@NotNull JsEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            if (WebPanelManager.access$getMJsEventDispatch$p(this.this$0) == null) goto L6;
            JsEventDispatch r0 = WebPanelManager.access$getMJsEventDispatch$p(this.this$0);
            Intrinsics.e(r0);
            r0.addJsEvent(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void addWebViewListener(@Nullable WebBusinessHandlerCallback r2) {
            if (r2 != null) goto L5;
            return;
        L5:
            if (WebPanelManager.access$getMWebBusinessHandlerCallbacks(this.this$0).contains(r2) == true) goto L8;
            WebPanelManager.access$getMWebBusinessHandlerCallbacks(this.this$0).add(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public boolean addWebViweClientFilterList(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "jsonData");
            WebUIController r0 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.addWebViweClientFilterList(r2);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void appendUserAgentString(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "ua");
            WebUIController r0 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r0 == null) goto L6;
            r0.appendUserAgentString(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public boolean enablePushRefresh(boolean r2) {
            WebPanelView r0 = WebPanelManager.access$getWebPanelView$p(this.this$0);
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.setPullRefreshEnable(r2);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void exit() {
            WebUIController r0 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r0 == null) goto L6;
            r0.checkExit(false);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void focusWebviewWindow() {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        @Nullable
        public FrameLayout getBannerLayout(int r2) {
            WebPanelView r0 = WebPanelManager.access$getWebPanelView$p(this.this$0);
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.getBanner(r2);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        @Nullable
        public Context getContext() {
            WebPanelView r0 = WebPanelManager.access$getWebPanelView$p(this.this$0);
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.getContext();
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        @Nullable
        public IJsTitleBarAction getJsChangeTitleBarAction() {
            return null;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        @Nullable
        public List<Rect> getTouchAreas() {
            return WebPanelManager.access$getTouchAreaList$p(this.this$0);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        @NotNull
        public String getUrl() {
            WebPanelView r0 = WebPanelManager.access$getWebPanelView$p(this.this$0);
            if (r0 == null) goto L7;
            WebView r1 = r0.getWebView();
            if (r1 == null) goto L7;
            String r2 = r1.getUrl();
        L8:
            if (r2 != null) goto L11;
            return "";
        L11:
            return r2;
        L7:
            r2 = null;
            goto L8
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        @NotNull
        public String getWeId() {
            return WebPanelManager.access$getMWebId$p(this.this$0);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        @Nullable
        public WebEnvSettings getWebEnvSettings() {
            return WebPanelManager.access$getWebSettings$p(this.this$0);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public int getWebIndex() {
            return WebPanelManager.access$getMIndex$cp();
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public long getWebViewBeginTime() {
            return WebPanelManager.access$getMOBeginLoadTime$p(this.this$0);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public long getWebViewFinishTime() {
            return WebPanelManager.access$getMFinishLoadTime$p(this.this$0);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void hideProgress() {
            WebUIController r0 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r0 == null) goto L6;
            r0.hideProgress();
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void interceptBack(int r2) {
            WebUIController r0 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r0 == null) goto L6;
            r0.interceptBack(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public boolean isUseCacheWeb() {
            WebPanelView r0 = WebPanelManager.access$getWebPanelView$p(this.this$0);
            com.hiyo.webviewx.a r1 = null;
            if (r0 == null) goto L5;
            WebView r2 = r0.getWebView();
        L7:
            if ((r2 instanceof com.hiyo.webviewx.a) == false) goto L9;
            r1 = (com.hiyo.webviewx.a) r2;
        L9:
            if (r1 != null) goto L13;
            return false;
        L13:
            return r1.isReused();
        L5:
            r2 = null;
            goto L7
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void loadCallbackJs(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "callbackName");
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
            m.o();
            WebPanelManager.access$loadCallbackJs(this.this$0, r2, r3, r4);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void loadNotifyJs(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "notifyName");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
            m.o();
            WebPanelManager.access$loadNotifyJs(this.this$0, r2, r3);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void loadPureJs(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "js");
            m.o();
            WebPanelManager.access$loadPureJs(this.this$0, r2);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void loadUrl(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            WebUIController r0 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r0 == null) goto L6;
            r0.loadUrl(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void onSetPageBackMode(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "backMode");
            Intrinsics.checkNotNullParameter(r3, "lastLayerUrl");
            WebUIController r0 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r0 == null) goto L6;
            r0.onSetPageBackMode(r2, r3);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void refreshWebView() {
            WebPanelView r0 = WebPanelManager.access$getWebPanelView$p(this.this$0);
            if (r0 == null) goto L6;
            r0.refresh();
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public boolean registerNotify(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            if (TextUtils.isEmpty(r4) == false) goto L7;
            m.d("WebPanelController", "registerNotify webId: %s, notify: %s", new Object[]{WebPanelManager.access$getMWebId$p(this.this$0), r4});
            return false;
        L7:
            return WebPanelManager.access$getMNotifyList(this.this$0).add(r4);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void removeJsEvent(@NotNull JsEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            if (WebPanelManager.access$getMJsEventDispatch$p(this.this$0) == null) goto L6;
            JsEventDispatch r0 = WebPanelManager.access$getMJsEventDispatch$p(this.this$0);
            Intrinsics.e(r0);
            r0.removeJsEvent(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void removeWebViewListener(@Nullable WebBusinessHandlerCallback r2) {
            if (r2 != null) goto L5;
            return;
        L5:
            if (WebPanelManager.access$getMWebBusinessHandlerCallbacks(this.this$0).contains(r2) == false) goto L8;
            WebPanelManager.access$getMWebBusinessHandlerCallbacks(this.this$0).remove(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void setTitleImage(int r1) {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void setTouchAreas(@Nullable final List<Rect> r3, final boolean r4) {
            WebPanelManager.access$setTouchAreaList$p(this.this$0, r3);
            final WebPanelManager r0 = this.this$0;
            u.W(new a(r0, r3, r4));
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void setWebId(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "webId");
            m.l("WebPanelController", "setWebId webId: %s", new Object[]{r4});
            WebPanelManager.access$setMWebId$p(this.this$0, r4);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void showAlertDialog(@NotNull String r10, @NotNull String r11, @NotNull String r12, @NotNull String r13, @NotNull String r14, boolean r15, @NotNull Utils.IAlertDialogCallBack r16) {
            Intrinsics.checkNotNullParameter(r10, "title");
            Intrinsics.checkNotNullParameter(r11, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r12, "positiveButton");
            Intrinsics.checkNotNullParameter(r13, "neutralButton");
            Intrinsics.checkNotNullParameter(r14, "negativeButton");
            Intrinsics.checkNotNullParameter(r16, "callBack");
            WebUIController r1 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r1 == null) goto L6;
            r1.showAlertDialog(r10, r11, r12, r13, r14, r15, r16);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void showProgressDialog(@NotNull String r2, boolean r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "label");
            WebUIController r0 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r0 == null) goto L6;
            r0.showProgressDialog(r2, r3, r4);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void showStatusBar(boolean r1, boolean r2, boolean r3) {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void simulateAppBack(int r2) {
            if (r2 != 1) goto L5;
            WebUIController r3 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r3 == null) goto L16;
            r3.onBackBtnBack();
            return;
        L16:
            return;
        L5:
            if (r2 != 2) goto L17;
            WebUIController r4 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r4 == null) goto L14;
            r4.onKeyBack();
            return;
        L14:
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public boolean unregisterNotify(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            if (TextUtils.isEmpty(r4) == false) goto L7;
            m.d("WebPanelController", "unregisterNotify webId: %s, notify: %s", new Object[]{WebPanelManager.access$getMWebId$p(this.this$0), r4});
            return false;
        L7:
            return WebPanelManager.access$getMNotifyList(this.this$0).add(r4);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void updateRenderMode(int r2) {
            WebUIController r0 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r0 == null) goto L6;
            r0.updateRenderMode(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void updateTitleMsgStatus(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "badge");
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void updateUserAgentString(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "ua");
            WebUIController r0 = WebPanelManager.access$getUiController$p(this.this$0);
            if (r0 == null) goto L6;
            r0.updateUserAgentString(r2);
            return;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public WebPanelManager(@NotNull ViewGroup r2, @NotNull String r3, @NotNull WebConfigure r4, @NotNull IWebServiceCallBack r5, @Nullable IWebPanelCallback r6) {
        Intrinsics.checkNotNullParameter(r2, "containerLayout");
        Intrinsics.checkNotNullParameter(r3, "defaultUa");
        Intrinsics.checkNotNullParameter(r4, "webConfig");
        Intrinsics.checkNotNullParameter(r5, "serviceCallback");
        this.containerLayout = r2;
        this.defaultUa = r3;
        this.webConfig = r4;
        this.serviceCallback = r5;
        this.panelCallback = r6;
        this.mWebId = "";
        this.mWebBusinessHandlerCallbacks$delegate = k.b(WebPanelManager$mWebBusinessHandlerCallbacks$2.INSTANCE);
        this.mNotifyList$delegate = k.b(WebPanelManager$mNotifyList$2.INSTANCE);
    }

    public static final /* synthetic */ void access$exitWebView(WebPanelManager r0) {
        r0.exitWebView();
    }

    public static final /* synthetic */ long access$getMFinishLoadTime$p(WebPanelManager r2) {
        return r2.mFinishLoadTime;
    }

    public static final /* synthetic */ int access$getMIndex$cp() {
        return mIndex;
    }

    public static final /* synthetic */ JsEventDispatch access$getMJsEventDispatch$p(WebPanelManager r0) {
        return r0.mJsEventDispatch;
    }

    public static final /* synthetic */ CopyOnWriteArrayList access$getMNotifyList(WebPanelManager r0) {
        return r0.getMNotifyList();
    }

    public static final /* synthetic */ long access$getMOBeginLoadTime$p(WebPanelManager r2) {
        return r2.mOBeginLoadTime;
    }

    public static final /* synthetic */ CopyOnWriteArrayList access$getMWebBusinessHandlerCallbacks(WebPanelManager r0) {
        return r0.getMWebBusinessHandlerCallbacks();
    }

    public static final /* synthetic */ String access$getMWebId$p(WebPanelManager r0) {
        return r0.mWebId;
    }

    public static final /* synthetic */ IWebServiceCallBack access$getServiceCallback$p(WebPanelManager r0) {
        return r0.serviceCallback;
    }

    public static final /* synthetic */ List access$getTouchAreaList$p(WebPanelManager r0) {
        return r0.touchAreaList;
    }

    public static final /* synthetic */ WebUIController access$getUiController$p(WebPanelManager r0) {
        return r0.uiController;
    }

    public static final /* synthetic */ WebPanelView access$getWebPanelView$p(WebPanelManager r0) {
        return r0.webPanelView;
    }

    public static final /* synthetic */ WebEnvSettings access$getWebSettings$p(WebPanelManager r0) {
        return r0.webSettings;
    }

    public static final /* synthetic */ void access$loadCallbackJs(WebPanelManager r0, String r1, String r2, String r3) {
        r0.loadCallbackJs(r1, r2, r3);
    }

    public static final /* synthetic */ void access$loadNotifyJs(WebPanelManager r0, String r1, String r2) {
        r0.loadNotifyJs(r1, r2);
    }

    public static final /* synthetic */ void access$loadOriginUrlNow(WebPanelManager r0, String r1) {
        r0.loadOriginUrlNow(r1);
    }

    public static final /* synthetic */ void access$loadPureJs(WebPanelManager r0, String r1) {
        r0.loadPureJs(r1);
    }

    public static final /* synthetic */ void access$setMFinishLoadTime$p(WebPanelManager r0, long r1) {
        r0.mFinishLoadTime = r1;
    }

    public static final /* synthetic */ void access$setMWebId$p(WebPanelManager r0, String r1) {
        r0.mWebId = r1;
    }

    public static final /* synthetic */ void access$setTouchAreaList$p(WebPanelManager r0, List r1) {
        r0.touchAreaList = r1;
    }

    private final void exitWebView() {
        IWebPanelCallback r0 = this.panelCallback;
        if (r0 != null) goto L5;
        releaseWeb();
        return;
    L5:
        r0.onExitWebView(this);
    }

    private final void fillStartLoadTime() {
        WebEnvSettings r0 = this.webSettings;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        if (r0.statParams.startLoadPageTime <= 0) goto L7;
        WebEnvSettings r1 = this.webSettings;
        Intrinsics.e(r1);
        long r2 = r1.statParams.startLoadPageTime;
    L9:
        this.mOBeginLoadTime = r2;
        return;
    L7:
        this.mOBeginLoadTime = System.currentTimeMillis();
        WebEnvSettings r3 = this.webSettings;
        Intrinsics.e(r3);
        StatParams r4 = r3.statParams;
        r4.startLoadPageTime = this.mOBeginLoadTime;
        return;
    L8:
        r2 = System.currentTimeMillis();
        goto L9
    }

    private final CopyOnWriteArrayList<String> getMNotifyList() {
        return (CopyOnWriteArrayList) this.mNotifyList$delegate.getValue();
    }

    private final CopyOnWriteArrayList<WebBusinessHandlerCallback> getMWebBusinessHandlerCallbacks() {
        return (CopyOnWriteArrayList) this.mWebBusinessHandlerCallbacks$delegate.getValue();
    }

    private final void initWebUICallBack() {
        if (this.mWebUICallBack != null) goto L6;
        this.mWebUICallBack = new C40721(this);
        return;
    }

    private final void loadCallbackJs(String r2, String r3, String r4) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        loadJsString(JsEventUtils.formatLoadJs(r2, r3, r4));
    }

    private final void loadJsString(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        WebUIController r0 = this.uiController;
        if (r0 == null) goto L9;
        r0.webViewSafeLoadJs(r2);
        return;
    }

    private final void loadNotifyJs(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        loadJsString(JsEventUtils.formatLoadJs(r2, "notify", r3));
    }

    private final void loadOriginUrl() {
        WebEnvSettings r0 = this.webSettings;
        Unit r2 = null;
        if (r0 == null) goto L20;
        final String r1 = r0.url;
        if (r1 == null) goto L20;
        if (r1.length() <= 0) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == true) goto L13;
        r1 = null;
    L13:
        if (r1 == null) goto L20;
        ILoadInterceptor r4 = this.mInterceptor;
        if (r4 == null) goto L17;
        r4.onLoadInterceptor(r1, this.webSettings, new WebPanelManager$loadOriginUrl$2$1$1(this, r1));
        r2 = Unit.a;
    L17:
        if (r2 != null) goto L19;
        loadOriginUrlNow(r1);
    L19:
        r2 = Unit.a;
        goto L20
    L9:
        r3 = false;
    L20:
        if (r2 != null) goto L23;
        m.d("WebPanelController", "loadOriginUrl url is empty", new Object[0]);
        return;
    }

    private final void loadOriginUrlNow(String r3) {
        Iterator<WebBusinessHandlerCallback> r0 = getMWebBusinessHandlerCallbacks().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().beforeLoadUrl(r3);
        goto L4
    L6:
        WebUIController r1 = this.uiController;
        if (r1 == null) goto L11;
        r1.loadOriginUrl(r3);
        return;
    }

    private final void loadPureJs(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        loadJsString(JsEventUtils.formatPureLoadJs(r2));
    }

    private final void onWebCreate() {
        mIndex++;
        this.serviceCallback.onWebBusinessCreated(getWebBussinessHandler());
    }

    private final void onWebDestroy() {
        mIndex--;
        this.serviceCallback.onWebBusinessDestroyed(getWebBussinessHandler());
    }

    private final void releaseWeb() {
        if (this.webPanelView != null) goto L5;
    L14:
        m.l("WebPanelController", "release mWebViewBussiness", new Object[0]);
        this.webPanelView = null;
        return;
    L5:
        if (this.uiController == null) goto L14;
        Iterator<WebBusinessHandlerCallback> r0 = getMWebBusinessHandlerCallbacks().iterator();
    L8:
        if (r0.hasNext() == false) goto L10;
        r0.next().onWebViewDestroy();
        goto L8
    L10:
        onWebDestroy();
        WebUIController r1 = this.uiController;
        if (r1 == null) goto L13;
        r1.onDestroy();
    L13:
        this.uiController = null;
        goto L14
    }

    private final void showWebView() {
        WebEnvSettings r0 = this.webSettings;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        WebViewStyle r1 = r0.webViewStyle;
        WebViewStyle r2 = WebViewStyle.WEB_PANEL;
        if (r1 == r2) goto L10;
        WebEnvSettings r3 = this.webSettings;
        Intrinsics.e(r3);
        if (r3.webViewStyle == WebViewStyle.WEB_PANEL_FULL) goto L10;
        WebEnvSettings r4 = this.webSettings;
        Intrinsics.e(r4);
        r4.webViewStyle = r2;
    L10:
        WebEnvSettings r5 = this.webSettings;
        Intrinsics.e(r5);
        if (p1.E(r5.defaultUa) == false) goto L13;
        WebEnvSettings r6 = this.webSettings;
        Intrinsics.e(r6);
        String r7 = this.defaultUa;
    L14:
        r6.defaultUa = r7;
        if (this.webPanelView != null) goto L18;
        Context r8 = this.containerLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "containerLayout.context");
        WebEnvSettings r9 = this.webSettings;
        Intrinsics.e(r9);
        this.webPanelView = new WebPanelView(r8, r9);
        this.containerLayout.addView(this.webPanelView, new ViewGroup.LayoutParams(-1, -1));
    L18:
        if (this.uiController != null) goto L20;
        this.mJsEventDispatch = new JsEventDispatch();
        initWebUICallBack();
        this.uiController = new WebUIController(this.webPanelView, this.webSettings, this.webConfig, this.mWebUICallBack);
        fillStartLoadTime();
        onWebCreate();
    L20:
        loadOriginUrl();
        return;
    L13:
        r6 = this.webSettings;
        Intrinsics.e(r6);
        r7 = r6.defaultUa + this.defaultUa;
        goto L14
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    public boolean canWebBack() {
        WebUIController r0 = this.uiController;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.canGoBack();
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    public void destroy() {
        releaseWeb();
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    @NotNull
    public ViewGroup getContainerLayout() {
        return this.containerLayout;
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    @Nullable
    public List<Rect> getTouchAreaList() {
        return this.touchAreaList;
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    @Nullable
    public synchronized IWebBusinessHandler getWebBussinessHandler() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.mWebBusinessHandler != null) goto L6;
        this.mWebBusinessHandler = new AnonymousClass1(this);     // Catch: Throwable -> L9
    L6:
        IWebBusinessHandler r0 = this.mWebBusinessHandler;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    public void loadUrl(@NotNull WebEnvSettings r3) {
        Intrinsics.checkNotNullParameter(r3, "settings");
        String r0 = r3.url;
        WebEnvSettings r1 = this.webSettings;
        if (r1 == null) goto L5;
        String r2 = r1.url;
    L7:
        if (Intrinsics.c(r0, r2) == false) goto L9;
        return;
    L9:
        this.webSettings = r3;
        if (this.uiController == null) goto L13;
        loadOriginUrl();
        return;
    L13:
        if ((!r3.isDelayShow) == false) goto L17;
        showWebView();
        return;
    L17:
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    public void loadUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        WebEnvSettings r0 = this.webSettings;
        if (r0 == null) goto L5;
        String r1 = r0.url;
    L7:
        if (Intrinsics.c(r2, r1) == false) goto L9;
        return;
    L9:
        WebEnvSettings r3 = WebEnvSettings.obtain();
        r3.url = r2;
        Intrinsics.checkNotNullExpressionValue(r3, "settings");
        loadUrl(r3);
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    public void onHidden() {
        this.serviceCallback.onWebHidden(getWebBussinessHandler());
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    public boolean onKeyEvent(int r2, @Nullable KeyEvent r3) {
        WebUIController r0 = this.uiController;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.onKeyEvent(r2, r3);
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    public void onShown() {
        WebEnvSettings r0 = this.webSettings;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
    L12:
        this.serviceCallback.onWebShown(getWebBussinessHandler(), false);
        return;
    L10:
        if (this.webPanelView != null) goto L12;
        showWebView();
        goto L12
    L5:
        if (r0.isDelayShow != true) goto L7;
        goto L7
    }

    @Override // com.yy.webservice.webpanel.IWebPanelManager
    public void refresh() {
        WebPanelView r0 = this.webPanelView;
        if (r0 == null) goto L6;
        r0.refresh();
        return;
    }

    public final void setLoadInterceptor(@Nullable ILoadInterceptor r1) {
        this.mInterceptor = r1;
    }
}
