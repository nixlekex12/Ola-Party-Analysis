package com.yy.hiyo.app.web;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.WebViewLayerConfig;
import com.yy.appbase.unifyconfig.config.p6;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.v1;
import com.yy.framework.core.x;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.webservice.IJsTitleBarAction;
import com.yy.webservice.StatParams;
import com.yy.webservice.WebConfigure;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.WebViewStyle;
import com.yy.webservice.client.IWebBusinessCallBack;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsEventDispatch;
import com.yy.webservice.event.JsEventUtils;
import com.yy.webservice.event.parqam.IJsParam;
import com.yy.webservice.event.parqam.JsReturn;
import com.yy.webservice.preload.ILoadInterceptor;
import com.yy.webservice.preload.ILoadInterceptorCallBack;
import com.yy.webservice.webwindow.webview.ICallBack;
import com.yy.webservice.webwindow.webview.IWebIntentFilter;
import com.yy.webservice.webwindow.webview.IWebViewEventListener;
import com.yy.webservice.webwindow.webview.Utils;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import com.yy.webservice.webwindow.webview.WebViewController;
import com.yy.webservice.webwindow.webview.base.WebViewSettings;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class e implements com.yy.appbase.service.web.a {
    private com.yy.appbase.service.web.b a;
    private IWebViewEventListener b;
    private WebViewController c;
    private ICallBack d;
    private IWebBusinessHandler e;
    private final List<WebBusinessHandlerCallback> f;
    private IWebBusinessCallBack g;
    private JsEventDispatch h;
    private String i;
    private long j;
    private long k;
    private String l;
    private ILoadInterceptor m;
    private WebView n;
    private com.yy.hiyo.module.webbussiness.nativeapp.a o;
    private String p;
    private final List<String> q;
    private int r;

    @NonNull
    private List<Rect> s;
    private WebViewStyle t;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ e b;

        a(e r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.f(this.b) == null) goto L11;
            if (e.f(this.b).size() <= 0) goto L11;
            Iterator r0 = e.f(this.b).iterator();
        L8:
            if (r0.hasNext() == false) goto L11;
            ((WebBusinessHandlerCallback) r0.next()).beforeLoadUrl(this.a);
        L11:
            if (e.g(this.b) == null) goto L13;
            e.g(this.b).loadOriginUrl(this.a, false);
        L13:
            e.t(this.b, this.a);
        }
    }

    class b implements ILoadInterceptorCallBack {
        final /* synthetic */ Runnable a;
        final /* synthetic */ e b;

        b(e r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.webservice.preload.ILoadInterceptorCallBack
        public void cancel() {
            m.l("WebManager", "load url canceled by Interceptor!", new Object[0]);
        }

        @Override // com.yy.webservice.preload.ILoadInterceptorCallBack
        public void continueLoad() {
            if (u.O() == false) goto L5;
            this.a.run();
            return;
        L5:
            u.W(this.a);
        }

        @Override // com.yy.webservice.preload.ILoadInterceptorCallBack
        public int from() {
            return e.u(this.b);
        }
    }

    class c implements ICallBack {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public String allSupportMethod() {
            if (e.y(this.a) != null) goto L5;
            return null;
        L5:
            return e.y(this.a).allSupportMethod();
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public String appInfo() {
            if (e.z(this.a) != null) goto L6;
            e.A(this.a, new com.yy.hiyo.module.webbussiness.nativeapp.a());
        L6:
            return e.z(this.a).a();
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public IJsParam callAppMethod(String r9, String r10, String r11, String r12, String r13) {
            if (e.y(this.a) == null) goto L7;
            return e.y(this.a).dispatchEvent(this.a.a(), r9, r10, r11, r12, r13);
        L7:
            return JsReturn.DEFAULT_ERROR;
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public boolean enabledWebContentsDebugging() {
            return com.yy.base.g.f;
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public Activity getActivity() {
            return e.w(this.a);
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public String getCurrentWebviewStyle() {
            JSONObject r0 = new JSONObject();
        L10:
            e = move-exception;
            e.printStackTrace();
        L13:
            return r0.toString();
        L4:
            if (e.B(this.a) == null) goto L7;
            WebViewStyle r2 = e.B(this.a);     // Catch: JSONException -> L10
        L8:
            r0.put("style", r2.getStyle());     // Catch: JSONException -> L10
            goto L13
        L7:
            r2 = WebViewStyle.WEB_MANGER;     // Catch: JSONException -> L10
            goto L8
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public String getDefaultUA() {
            return e.v(this.a);
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        @Nullable
        public IWebIntentFilter getIntentFilter(String r2) {
            return IntentFilterManager.a.b(r2);
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public void hideStatusView() {
            if (e.x(this.a) == null) goto L6;
            e.x(this.a).hideStatusView();
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public String myselfUserInfo() {
            UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
            return com.yy.appbase.data.f.e().f("uid", Long.valueOf(r0.uid)).f("nickname", r0.nick).a();
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public boolean nativeGetGameIsInstall(String r2) {
            if (e.x(this.a) != null) goto L5;
            return false;
        L5:
            return e.x(this.a).nativeGetGameIsInstall(r2);
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public void onDownloadStart(String r1, String r2, String r3, String r4, long r5) {
            if (getActivity() == null) goto L6;
            x.m(getActivity(), r1);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public void onRefreshComplete(String r2, String r3) {
            if (e.x(this.a) == null) goto L6;
            e.x(this.a).onRefreshComplete(r2, r3);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public void requestExitWebView() {
            if (e.x(this.a) == null) goto L6;
            e.x(this.a).a();
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public void showLoading() {
            if (e.x(this.a) == null) goto L6;
            e.x(this.a).showLoading();
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public void showNetError(String r2, int r3, String r4, String r5) {
            if (e.x(this.a) == null) goto L6;
            e.x(this.a).showNetError(r2, r3, r4, r5);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.ICallBack
        public String userToken() {
            AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
            if (r0 != null) goto L7;
            return "";
        L7:
            return r0.token;
        }
    }

    class d implements IWebBusinessHandler {
        private WebEnvSettings a;
        final /* synthetic */ e b;

        d(e r1) {
            this.b = r1;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void addJsEvent(@NonNull JsEvent r2) {
            if (e.y(this.b) == null) goto L6;
            e.y(this.b).addJsEvent(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void addWebViewListener(@Nullable WebBusinessHandlerCallback r2) {
            if (r2 != null) goto L5;
            return;
        L5:
            if (e.f(this.b).contains(r2) == true) goto L8;
            e.f(this.b).add(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public boolean addWebViweClientFilterList(String r2) {
            if (e.g(this.b) != null) goto L5;
            return false;
        L5:
            return e.g(this.b).addWebViweClientFilterList(r2);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void appendUserAgentString(String r2) {
            if (e.g(this.b) == null) goto L6;
            e.g(this.b).appendUserAgentString(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public boolean enablePushRefresh(boolean r1) {
            return false;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void exit() {
            e.h(this.b);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void focusWebviewWindow() {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public FrameLayout getBannerLayout(int r1) {
            return null;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        @Nullable
        public Context getContext() {
            if (e.g(this.b) != null) goto L5;
            return null;
        L5:
            return e.g(this.b).getContext();
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public IJsTitleBarAction getJsChangeTitleBarAction() {
            return null;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public List<Rect> getTouchAreas() {
            return null;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public String getUrl() {
            if (e.o(this.b) != null) goto L7;
            return "";
        L7:
            return e.o(this.b).getUrl();
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public String getWeId() {
            return e.m(this.b);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public WebEnvSettings getWebEnvSettings() {
            if (e.g(this.b) != null) goto L5;
        L8:
            WebEnvSettings r0 = this.a;
            if (r0 != null) goto L11;
        L14:
            return this.a;
        L11:
            if (p1.E(r0.url) == false) goto L14;
            WebEnvSettings r1 = this.a;
        L7:
            r1.url = e.s(this.b);
            StatParams r2 = this.a.statParams;
            r2.startLoadPageTime = e.i(this.b);
            goto L14
        L5:
            if (this.a != null) goto L8;
            r1 = new WebEnvSettings();
            this.a = r1;
            goto L7
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public int getWebIndex() {
            return 0;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public long getWebViewBeginTime() {
            return e.i(this.b);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public long getWebViewFinishTime() {
            return e.k(this.b);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void hideProgress() {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void interceptBack(int r1) {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public boolean isUseCacheWeb() {
            if (e.o(this.b) != null) goto L5;
            return false;
        L5:
            if ((e.o(this.b) instanceof com.hiyo.webviewx.a) == true) goto L7;
            return false;
        L7:
            return ((com.hiyo.webviewx.a) e.o(this.b)).isReused();
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void loadCallbackJs(String r2, String r3, String r4) {
            if (e.g(this.b) == null) goto L6;
            e.g(this.b).safetyLoadJs(JsEventUtils.formatLoadJs(r2, r3, r4));
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void loadNotifyJs(String r3, String r4) {
            if (e.g(this.b) == null) goto L6;
            e.g(this.b).safetyLoadJs(JsEventUtils.formatLoadJs(r3, "notify", r4));
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void loadPureJs(String r3) {
            if (p1.E(r3) == false) goto L6;
            return;
        L6:
            if (r3.replace(" ", "").startsWith("javascript:") == false) goto L11;
            if (e.g(this.b) == null) goto L15;
            WebViewController r0 = e.g(this.b);
        L13:
            r0.safetyLoadJs(r3);
            return;
        L15:
            return;
        L11:
            if (e.g(this.b) == null) goto L16;
            r0 = e.g(this.b);
            r3 = JsEventUtils.formatPureLoadJs(r3);
            goto L13
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void loadUrl(String r3) {
            if (e.g(this.b) != null) goto L5;
            return;
        L5:
            if (p1.E(r3) == true) goto L9;
            e.g(this.b).loadUrl(r3, true);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void onSetPageBackMode(String r1, String r2) {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void refreshWebView() {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public boolean registerNotify(String r4) {
            if (TextUtils.isEmpty(r4) == false) goto L7;
            m.d("Web_WebManager", "registerNotify webId: %s, notify: %s", new Object[]{e.m(this.b), r4});
            return false;
        L7:
            return e.p(this.b).add(r4);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void removeJsEvent(@NonNull JsEvent r2) {
            if (e.y(this.b) == null) goto L6;
            e.y(this.b).removeJsEvent(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void removeWebViewListener(@Nullable WebBusinessHandlerCallback r2) {
            if (r2 != null) goto L5;
            return;
        L5:
            if (e.f(this.b).contains(r2) == false) goto L8;
            e.f(this.b).remove(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void setTitleImage(int r1) {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void setTouchAreas(List<Rect> r1, boolean r2) {
            if (r1 == null) goto L4;
            e.j(this.b, r1);
            return;
        L4:
            e.j(this.b, Collections.emptyList());
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void setWebId(String r4) {
            m.l("Web_WebManager", "setWebId webId: %s", new Object[]{r4});
            e.n(this.b, r4);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void showAlertDialog(String r11, String r12, String r13, String r14, String r15, boolean r16, Utils.IAlertDialogCallBack r17) {
            if (e.x(this.b) == null) goto L6;
            Utils.showAlertDialog(e.x(this.b).getActivity(), r11, r12, r13, r14, r15, r16, r17);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void showProgressDialog(String r1, boolean r2, int r3) {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void showStatusBar(boolean r1, boolean r2, boolean r3) {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void simulateAppBack(int r3) {
            Iterator r0 = e.f(this.b).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((WebBusinessHandlerCallback) r0.next()).onInterceptBack(r3);
            goto L4
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public boolean unregisterNotify(String r4) {
            if (TextUtils.isEmpty(r4) == false) goto L7;
            m.d("Web_WebManager", "unregisterNotify webId: %s, notify: %s", new Object[]{e.m(this.b), r4});
            return false;
        L7:
            return e.p(this.b).add(r4);
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void updateRenderMode(int r2) {
            if (e.g(this.b) == null) goto L6;
            e.g(this.b).updateRenderMode(r2);
            return;
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void updateTitleMsgStatus(int r1, String r2) {
        }

        @Override // com.yy.webservice.client.IWebBusinessHandler
        public void updateUserAgentString(String r2) {
            if (e.g(this.b) == null) goto L6;
            e.g(this.b).setUserAgentString(r2);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.e$e, reason: collision with other inner class name */
    class C1047e implements IWebViewEventListener {
        final /* synthetic */ e a;

        C1047e(e r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean onJsAlert(WebView r2, String r3, String r4, JsResult r5) {
            if (e.q(this.a) != null) goto L5;
            return false;
        L5:
            return e.q(this.a).onJsAlert(r2, r3, r4, r5);
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean onJsBeforeUnload(WebView r2, String r3, String r4, JsResult r5) {
            if (e.q(this.a) != null) goto L5;
            return false;
        L5:
            return e.q(this.a).onJsBeforeUnload(r2, r3, r4, r5);
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean onJsConfirm(WebView r2, String r3, String r4, JsResult r5) {
            if (e.q(this.a) != null) goto L5;
            return false;
        L5:
            return e.q(this.a).onJsConfirm(r2, r3, r4, r5);
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean onJsPrompt(WebView r8, String r9, String r10, String r11, JsPromptResult r12) {
            if (e.q(this.a) != null) goto L5;
            return false;
        L5:
            return e.q(this.a).onJsPrompt(r8, r9, r10, r11, r12);
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean onJsTimeout() {
            if (e.q(this.a) != null) goto L5;
            return false;
        L5:
            return e.q(this.a).onJsTimeout();
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onLoadResource(WebView r2, String r3) {
            if (e.q(this.a) == null) goto L6;
            e.q(this.a).onLoadResource(r2, r3);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onPageFinished(WebView r4, String r5) {
            e.l(this.a, System.currentTimeMillis());
            Iterator r0 = e.f(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L7;
            ((WebBusinessHandlerCallback) r0.next()).onPageFinished(r4, r5);
            goto L4
        L7:
            if (e.q(this.a) == null) goto L10;
            e.q(this.a).onPageFinished(r4, r5);
        L10:
            if (e.r(this.a) == null) goto L14;
            e.r(this.a).loadNotifyJs(com.yy.appbase.web.h.n.notifyName(), "onFinishLoad");
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onPageStarted(WebView r3, String r4, Bitmap r5) {
            Iterator r0 = e.f(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L7;
            ((WebBusinessHandlerCallback) r0.next()).onPageStarted(r3, r4, r5);
            goto L4
        L7:
            if (e.q(this.a) == null) goto L11;
            e.q(this.a).onPageStarted(r3, r4, r5);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onProgressChanged(WebView r2, int r3) {
            if (e.q(this.a) == null) goto L6;
            e.q(this.a).onProgressChanged(r2, r3);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedError(WebView r3, int r4, String r5, String r6) {
            Iterator r0 = e.f(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L7;
            ((WebBusinessHandlerCallback) r0.next()).onReceivedError(r3, r4, r5, r6);
            goto L4
        L7:
            if (e.q(this.a) == null) goto L11;
            e.q(this.a).onReceivedError(r3, r4, r5, r6);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedHttpError(WebView r3, WebResourceRequest r4, WebResourceResponse r5) {
            Iterator r0 = e.f(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L7;
            ((WebBusinessHandlerCallback) r0.next()).onReceivedHttpError(r3, r4, r5);
            goto L4
        L7:
            if (e.q(this.a) == null) goto L11;
            e.q(this.a).onReceivedHttpError(r3, r4, r5);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedIcon(WebView r2, Bitmap r3) {
            if (e.q(this.a) == null) goto L6;
            e.q(this.a).onReceivedIcon(r2, r3);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedTitle(WebView r2, String r3) {
            if (e.q(this.a) == null) goto L6;
            e.q(this.a).onReceivedTitle(r2, r3);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedTouchIconUrl(WebView r2, String r3, boolean r4) {
            if (e.q(this.a) == null) goto L6;
            e.q(this.a).onReceivedTouchIconUrl(r2, r3, r4);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onRequestFocus(WebView r2) {
            if (e.q(this.a) == null) goto L6;
            e.q(this.a).onRequestFocus(r2);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public WebResourceResponse shouldInterceptRequest(WebView r3, WebResourceRequest r4) {
            Iterator r0 = e.f(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            WebResourceResponse r1 = ((WebBusinessHandlerCallback) r0.next()).shouldInterceptRequest(r3, r4);
            if (r1 == null) goto L4;
            return r1;
        L8:
            return null;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean shouldOverrideUrlLoading(WebView r2, String r3) {
            if (e.q(this.a) != null) goto L5;
            return true;
        L5:
            return e.q(this.a).shouldOverrideUrlLoading(r2, r3);
        }
    }

    public e(com.yy.appbase.service.web.b r2, WebView r3, String r4, @Nullable WebViewSettings r5, IWebBusinessCallBack r6) {
        this.f = new CopyOnWriteArrayList();
        this.i = "";
        this.q = new CopyOnWriteArrayList();
        this.s = Collections.emptyList();
        this.a = r2;
        this.g = r6;
        this.i = r4;
        this.r = r2.from();
        I(r3, r5);
    }

    static /* synthetic */ com.yy.hiyo.module.webbussiness.nativeapp.a A(e r0, com.yy.hiyo.module.webbussiness.nativeapp.a r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ WebViewStyle B(e r0) {
        return r0.t;
    }

    private IWebBusinessHandler C() {
        return new d(this);
    }

    private IWebViewEventListener D() {
        return new C1047e(this);
    }

    private WebConfigure E() {
        WebConfigure r0 = new WebConfigure();
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.WEB_INTENT_FILTER);
        if ((r1 instanceof p6) == false) goto L5;
        r0.setIgnoreOverrideBlack(((p6) r1).b());
    L5:
        return r0;
    }

    private Activity F() {
        com.yy.appbase.service.web.b r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getActivity();
    }

    private ICallBack G() {
        ICallBack r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        c r1 = new c(this);
        this.d = r1;
        return r1;
    }

    private void H() {
        com.yy.appbase.service.web.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    private void I(WebView r4, @Nullable WebViewSettings r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        WebViewSettings r0 = new WebViewSettings();
        if (r5 == null) goto L7;
        r0.useYYJsInterface = r5.useYYJsInterface;
        r0.renderMode = r5.renderMode;
    L7:
        r0.forceEnableSwLayer = K(com.yy.base.g.b);
        this.n = r4;
        this.c = new WebViewController(r0, r4, E(), G());
        this.e = a();
        this.h = new JsEventDispatch();
        this.c.setWebViewEventListener(D());
        IWebBusinessCallBack r6 = this.g;
        if (r6 == null) goto L11;
        r6.onWebBusinessCreated(this.e);
        return;
    }

    private boolean K(Context r6) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.WEBVIEW_LAYER_CONFIG);
        if ((r0 instanceof WebViewLayerConfig) == false) goto L25;
        WebViewLayerConfig.WebViewLayerConfigData r1 = ((WebViewLayerConfig) r0).a();
        if (r1 != null) goto L7;
        return false;
    L7:
        if (r1.getConfigs() != null) goto L9;
        return false;
    L9:
        if (r1.getConfigs().isEmpty() == true) goto L37;
        int r2 = Build.VERSION.SDK_INT;
        PackageInfo r7 = v1.a.a(r6);
        if (r7 != null) goto L13;
        return false;
    L13:
        if (TextUtils.isEmpty(r7.versionName) == true) goto L39;
        String r8 = r7.versionName;
        int r3 = this.r;
        Iterator<WebViewLayerConfig.b> r4 = r1.getConfigs().iterator();
    L16:
        if (r4.hasNext() == false) goto L40;
        WebViewLayerConfig.b r5 = r4.next();
        if (r5.b() != r2) goto L16;
        if (r5.a() != r3) goto L16;
        if (r8.equals(r5.c()) == false) goto L16;
        return true;
    L40:
        return false;
    L39:
        return false;
    L37:
        return false;
    L25:
        return false;
    }

    static /* synthetic */ List f(e r0) {
        return r0.f;
    }

    static /* synthetic */ WebViewController g(e r0) {
        return r0.c;
    }

    static /* synthetic */ void h(e r0) {
        r0.H();
    }

    static /* synthetic */ long i(e r2) {
        return r2.j;
    }

    static /* synthetic */ List j(e r0, List r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ long k(e r2) {
        return r2.k;
    }

    static /* synthetic */ long l(e r0, long r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ String m(e r0) {
        return r0.p;
    }

    static /* synthetic */ String n(e r0, String r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ WebView o(e r0) {
        return r0.n;
    }

    static /* synthetic */ List p(e r0) {
        return r0.q;
    }

    static /* synthetic */ IWebViewEventListener q(e r0) {
        return r0.b;
    }

    static /* synthetic */ IWebBusinessHandler r(e r0) {
        return r0.e;
    }

    static /* synthetic */ String s(e r0) {
        return r0.l;
    }

    static /* synthetic */ String t(e r0, String r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ int u(e r0) {
        return r0.r;
    }

    static /* synthetic */ String v(e r0) {
        return r0.i;
    }

    static /* synthetic */ Activity w(e r0) {
        return r0.F();
    }

    static /* synthetic */ com.yy.appbase.service.web.b x(e r0) {
        return r0.a;
    }

    static /* synthetic */ JsEventDispatch y(e r0) {
        return r0.h;
    }

    static /* synthetic */ com.yy.hiyo.module.webbussiness.nativeapp.a z(e r0) {
        return r0.o;
    }

    public void J(ILoadInterceptor r1) {
        this.m = r1;
    }

    @Override // com.yy.appbase.service.web.a
    public IWebBusinessHandler a() {
        if (this.e != null) goto L6;
        this.e = C();
    L6:
        return this.e;
    }

    @Override // com.yy.appbase.service.web.a
    @NonNull
    public List<Rect> b() {
        return this.s;
    }

    @Override // com.yy.appbase.service.web.a
    public void c(IWebViewEventListener r1) {
        this.b = r1;
    }

    @Override // com.yy.appbase.service.web.a
    public void d(WebViewController.AbsAppearanceCallback r2) {
        WebViewController r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAppearanceCallback(r2);
        return;
    }

    @Override // com.yy.appbase.service.web.a
    public void destroy() {
        IWebBusinessHandler r0 = this.e;
        if (r0 == null) goto L5;
        r0.loadNotifyJs(com.yy.appbase.web.h.n.notifyName(), "onDestroy");
    L5:
        WebViewController r1 = this.c;
        if (r1 == null) goto L8;
        r1.setWebViewEventListener(null);
        this.c.destroy();
    L8:
        Iterator<WebBusinessHandlerCallback> r2 = this.f.iterator();
    L10:
        if (r2.hasNext() == false) goto L12;
        r2.next().onWebViewDestroy();
        goto L10
    L12:
        IWebBusinessCallBack r3 = this.g;
        if (r3 == null) goto L15;
        r3.onWebBusinessDestroyed(this.e);
    L15:
        this.b = null;
        this.f.clear();
        this.g = null;
        this.e = null;
        this.a = null;
        this.c = null;
        this.d = null;
        this.r = -1;
    }

    @Override // com.yy.appbase.service.web.a
    public void e(WebViewStyle r1) {
        this.t = r1;
    }

    @Override // com.yy.appbase.service.web.a
    public void loadUrl(String r5) {
        this.j = System.currentTimeMillis();
        a r0 = new a(this, r5);
        ILoadInterceptor r1 = this.m;
        if (r1 == null) goto L9;
        IWebBusinessHandler r2 = this.e;
        if (r2 == null) goto L7;
        WebEnvSettings r3 = r2.getWebEnvSettings();
    L8:
        r1.onLoadInterceptor(r5, r3, new b(this, r0));
        return;
    L7:
        r3 = null;
        goto L8
    L9:
        r0.run();
    }

    @Override // com.yy.appbase.service.web.a
    public void onPause() {
        IWebBusinessHandler r0 = this.e;
        if (r0 == null) goto L6;
        r0.loadNotifyJs(com.yy.appbase.web.h.n.notifyName(), "onPause");
        return;
    }

    @Override // com.yy.appbase.service.web.a
    public void onResume() {
        IWebBusinessHandler r0 = this.e;
        if (r0 == null) goto L6;
        r0.loadNotifyJs(com.yy.appbase.web.h.n.notifyName(), "onResume");
        return;
    }
}
