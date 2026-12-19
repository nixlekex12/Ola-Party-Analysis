package com.yy.webservice.webwindow.webview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.MimeTypeMap;
import android.webkit.PermissionRequest;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.impl.adview.f0;
import com.applovin.impl.sdk.d2;
import com.live.party.R;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.v1;
import com.yy.base.utils.x0;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.webservice.WebConfigure;
import com.yy.webservice.YYWebViewFeature;
import com.yy.webservice.webwindow.webview.base.WebViewSettings;
import com.yy.webservice.webwindow.webview.js.IJsInterfaceCallback;
import com.yy.webservice.webwindow.webview.js.NativeAppJavaScriptInterface;
import com.yy.webservice.webwindow.webview.js.YYJsInterface;
import com.yy.webservice.webwindow.webview.webviewclient.CommonWebViewClient;
import com.yy.webservice.webwindow.webview.webviewclient.WebClientFilter;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;
import com.yy.yylite.commonbase.hiido.i;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class WebViewController {
    private static boolean ENABLE_DEBUG_LOG;
    private static String H5_HOST;
    private static String H5_HOST_PRE;
    private static String H5_HOST_TEST;
    private static String H5_PAY_HOST;
    private static String H5_PAY_HOST_PRE;
    private static String H5_PAY_HOST_TEST;
    private static String IHAGO_NET;
    private static volatile IWebInterceptor sWebInterceptor;
    private final String clientLoadUrl;
    private AbsAppearanceCallback mAppearanceCallback;
    private String mBeReplacedOriginUrl;
    private ICallBack mCallBack;
    private String mCurrentWebUrl;
    private NativeAppJavaScriptInterface mNativeAppJavaScriptInterface;
    private String mOriginUrl;
    private boolean mRecvError;
    private RenderProcessGoneCatherWebViewClient mRenderProcessGoneCatherWebViewClient;
    private MyWebChromeClient mWebChromeClient;
    private WebClientFilter mWebClientFilter;
    private WebConfigure mWebConfigure;
    private final WebViewSettings mWebEnvSettings;
    private WebSettings mWebSettings;
    private WebView mWebView;
    private MyWebViewClient mWebViewClient;
    private volatile IWebViewEventListener mWebViewEventListener;
    private YYJsInterface mYYJsInterface;

    public static abstract class AbsAppearanceCallback implements MyWebChromeClient.AppearanceCallback {
        public AbsAppearanceCallback() {
        }

        public abstract void changeHeight(int r1);

        public Animation createAnim(int r1, boolean r2, int r3) {
            return null;
        }

        protected abstract void handleBackAction(Object r1);

        @Override // com.yy.webservice.webwindow.webview.WebViewController.MyWebChromeClient.AppearanceCallback
        public void onHideCustomView() {
        }

        protected void onJsHandlerNotFound(String r1) {
        }

        public void onPageFinished(WebView r1, String r2) {
        }

        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
        }

        public void onReceivedError(WebView r1, int r2, String r3, String r4) {
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.MyWebChromeClient.AppearanceCallback
        public void onShowCustomView(View r1, WebChromeClient.CustomViewCallback r2) {
        }

        public void onViewCreated(View r1) {
        }

        public void shouldOverrideUrlLoading(WebView r1, String r2) {
        }
    }

    public interface IWebInterceptor {
        boolean isOurHost(String r1);

        boolean isOurUrl(String r1);

        String replaceUrl(String r1);
    }

    @DontProguardClass
    @SuppressLint({"SetJavaScriptEnabled"})
    protected static class JSWebViewClient extends WebViewClient {
        private boolean ignoreSslError;
        private ICallBack mJsCallBack;
        private WebConfigure mWebConfigure;

        public JSWebViewClient(WebView r1, WebConfigure r2) {
            this.mWebConfigure = r2;
        }

        static /* synthetic */ boolean access$1202(JSWebViewClient r0, boolean r1) {
            r0.ignoreSslError = r1;
            return r1;
        }

        static /* synthetic */ void access$200(WebView r0, String r1) {
            safetyLoadJs(r0, r1);
        }

        private boolean ignoreOverride(String r4) {
            if (r4.startsWith("http") == false) goto L5;
            return false;
        L5:
            WebConfigure r0 = this.mWebConfigure;
            if (r0 != null) goto L8;
            return true;
        L8:
            if (r0.getIgnoreOverrideBlack() == null) goto L20;
            Iterator<String> r1 = this.mWebConfigure.getIgnoreOverrideBlack().iterator();
        L11:
            if (r1.hasNext() == false) goto L21;
            if (r4.startsWith(r1.next()) == false) goto L11;
            return false;
        L21:
            return true;
        L20:
            return true;
        }

        private void playWebViewVideo(Activity r1, String r2) {
        }

        @TargetApi(11)
        public static void removeJavascriptInterface(WebView r0, String r1) {
            r0.removeJavascriptInterface(r1);
        }

        private void reportRenderGone(RenderProcessGoneDetail r4, String r5, String r6) {
            StatisContent r0 = new StatisContent();
            r0.h("act", "hagoperf");
            r0.h("perftype", "webviewRenderGone");
            r0.h("sfieldtwo", r6);
            r0.h("sfieldthree", r5);
            PackageInfo r7 = v1.a.a(g.b);
            if (r7 == null) goto L5;
            r0.h("sfieldfour", r7.packageName);
            r0.h("sfieldfive", r7.versionName);
        L5:
            if (r4 != null) goto L7;
        L9:
            i.M(r0);
            return;
        L7:
            if (Build.VERSION.SDK_INT < 26) goto L9;
            r0.f("ifield", f0.a(r4) ? 1 : 0);
            r0.f("ifieldtwo", d2.a(r4));
            goto L9
        }

        private void reportSslError(SslError r4) {
            if (r4 == null) goto L14;
            String r0 = r4.getUrl();
            if (r0 != null) goto L12;
        L9:
            String r1 = "";
        L10:
            i.I("sslerr/" + r1, 0, String.valueOf(r4.getPrimaryError()));
            return;
        L12:
            r1 = new URL(r0).getHost();     // Catch: MalformedURLException -> L7
        L7:
            e = move-exception;
            m.e("Web_WebViewController", e);
            goto L9
        }

        private static void safetyLoadJs(final WebView r1, final String r2) {
            if (r1 != null) goto L4;
            return;
        L4:
            if (p1.E(r2) == true) goto L8;
            u.X(new AnonymousClass3(r1, r2), 0);
            return;
        }

        private static void safetyLoadUrl(final WebView r1, final String r2) {
            if (r1 == null) goto L6;
            if (r2 == null) goto L7;
            u.X(new AnonymousClass2(r1, r2), 0);
            return;
        L7:
            return;
        }

        private void startFlushMessageQueue(WebView r2) {
            safetyLoadJs(r2, "javascript:WebViewJavascriptBridge._fetchQueue();");
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView r1, String r2) {
            super.onLoadResource(r1, r2);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r1, String r2) {
            super.onPageFinished(r1, r2);
            m.o();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
            super.onPageStarted(r1, r2, r3);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r3, int r4, String r5, String r6) {
            super.onReceivedError(r3, r4, r5, r6);
            m.d("Web_WebViewController", "onReceivedError errorCode:" + r4 + ",description:" + r5 + ",failingUrl:" + r6, new Object[0]);
            r3.clearView();
            safetyLoadUrl(r3, "file:///android_asset/load_page_fail.html");
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView r1, WebResourceRequest r2, WebResourceResponse r3) {
            if (m.p() == true) goto L7;
            if (r1 == null) goto L8;
            r1.getOriginalUrl();
            return;
        L8:
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView r7, final SslErrorHandler r8, SslError r9) {
            m.d("MyWebViewClient", "onReceivedSslError %s", new Object[]{r9});
            reportSslError(r9);
            if (d1.g("ignore_all_ssl_error", false) == false) goto L7;
            m.w("Web_WebViewController", "onReceivedSslError, process by KEY_IGNORE_ALL_SSL_ERROR", new Object[0]);
            r8.proceed();
            return;
        L7:
            if (d1.l("cancel_webview_on_ssl_error", 0) != 1) goto L17;
            m.l("Web_WebViewController", "onReceivedSslError, cancel load", new Object[0]);
            r8.cancel();
            if (l.F() == false) goto L11;
            ToastUtils.n(r7.getContext(), "dev: " + r9);
        L11:
            String r10 = x0.k(R.string.ssl_error_tips);
            if (com.yy.base.utils.g.e() == false) goto L14;
            r10 = r10 + "\n" + r9.toString();
        L14:
            r7.loadData(r10, "", "utf-8");
            return;
        L17:
            if (this.ignoreSslError == false) goto L20;
            r8.proceed();
            return;
        L20:
            if (r9 != null) goto L22;
        L41:
            Activity r11 = null;
            if (r7 != null) goto L44;
        L46:
            ICallBack r12 = this.mJsCallBack;
            if (r12 == null) goto L49;
            r11 = r12.getActivity();
        L49:
            Activity r0 = r11;
            if (r0 == null) goto L54;
            Utils.showAlertDialog(r0, r0.getString(R.string.current_web_page_error), r0.getString(R.string.web_page_error_detail), r0.getString(R.string.dialog_btn_yes), r0.getString(R.string.dialog_btn_no), new AnonymousClass1(this, r8));
            return;
        L54:
            return;
        L44:
            if ((r7.getContext() instanceof Activity) == false) goto L46;
            r11 = (Activity) r7.getContext();
            goto L49
        L22:
            if (r9.getUrl() == null) goto L41;
            String r13 = new URL(r9.getUrl()).getHost();     // Catch: MalformedURLException -> L39
            m.l("Web_WebViewController", "onReceivedSslError:%s", new Object[]{r13});     // Catch: MalformedURLException -> L39
            if (r13.endsWith(".hiido.com") == false) goto L27;
        L37:
            r8.proceed();     // Catch: MalformedURLException -> L39
            return;
        L27:
            if (r13.endsWith("yystatic.com") == true) goto L37;
            if (r13.endsWith("hm.baidu.com") == true) goto L37;
            if (WebViewController.access$1100() == null) goto L41;
            if (WebViewController.access$1100().isOurHost(r13) == false) goto L41;
            r8.proceed();     // Catch: MalformedURLException -> L39
            return;
        L39:
            e = move-exception;
            m.e("Web_WebViewController", e);
            goto L41
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView r7, RenderProcessGoneDetail r8) {
            if (r8 != null) goto L5;
        L7:
            String r0 = p1.o("webview render process is crash ,url: %s, mOriginUrl: %s", new Object[]{r7.getUrl(), r7.getOriginalUrl()});
            boolean r3 = false;
        L8:
            m.d("Web_WebViewController", r0, new Object[0]);
            if (com.yy.base.utils.g.e() == false) goto L15;
            if (r8 == null) goto L15;
            if (r3 == false) goto L15;
            throw new IllegalStateException(r0);
        L15:
            reportRenderGone(r8, r7.getUrl(), r7.getOriginalUrl());
            return super.onRenderProcessGone(r7, r8);
        L5:
            if (Build.VERSION.SDK_INT < 26) goto L7;
            r3 = f0.a(r8);
            r0 = p1.o("webview render process is crash didCrash: %b, rendererPriorityAtExit:%d ,url: %s, mOriginUrl: %s", new Object[]{Boolean.valueOf(f0.a(r8)), Integer.valueOf(d2.a(r8)), r7.getUrl(), r7.getOriginalUrl()});
            goto L8
        }

        public void removeJavascriptInterface(WebView r1) {
        }

        public void setJsCallBack(ICallBack r1) {
            this.mJsCallBack = r1;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r8, String r9) {
            m.p();
            if (r9.startsWith("jsbridge") == false) goto L6;
            return true;
        L6:
            if (r9.startsWith("intent://platformapi/startapp?") == true) goto L43;
            MimeTypeMap.getSingleton();
            if ("mp4".equalsIgnoreCase(MimeTypeMap.getFileExtensionFromUrl(r9)) == false) goto L33;
            m.p();
            if (r8 != null) goto L27;
        L29:
            ICallBack r10 = this.mJsCallBack;
            if (r10 == null) goto L39;
            Activity r11 = r10.getActivity();
        L32:
            playWebViewVideo(r11, r9);
        L39:
            if (ignoreOverride(r9) == false) goto L42;
            m.l("Web_WebViewController", "shouldOverrideUrlLoading ignoreOverride url: %s", new Object[]{r9});
            return true;
        L42:
            return false;
        L27:
            if ((r8.getContext() instanceof Activity) == false) goto L29;
            r11 = (Activity) r8.getContext();
            goto L32
        L33:
            Uri r0 = Uri.parse(r9);
            if (r0.getScheme().equalsIgnoreCase("wvjbscheme") == false) goto L39;
            if (r0.getHost().equalsIgnoreCase("__WVJB_QUEUE_MESSAGE__") == false) goto L39;
            startFlushMessageQueue(r8);
            goto L39
        L43:
            Intent r12 = Intent.parseUri(r9, 1);     // Catch: Exception -> L13 URISyntaxException -> L15
            r12.addCategory("android.intent.category.BROWSABLE");     // Catch: URISyntaxException -> L11 Exception -> L13
            r12.setComponent(null);     // Catch: URISyntaxException -> L11 Exception -> L13
            r12.setSelector(null);     // Catch: URISyntaxException -> L11 Exception -> L13
        L18:
            r8.getContext().startActivity(r12);     // Catch: Exception -> L13
        L21:
            return true;
        L11:
            URISyntaxException e = e;
        L17:
            m.d("Web_WebViewController", e.getMessage(), new Object[0]);     // Catch: Exception -> L13
        L13:
            e = move-exception;
            m.d("Web_WebViewController", e.getMessage(), new Object[0]);
        L15:
            e = move-exception;
            e = e;
            r12 = null;
            goto L17
        }
    }

    protected static class MyWebChromeClient extends WebChromeClient {
        private AppearanceCallback mAppearanceCallack;
        private ICallBack mCallBack;
        private IWebViewEventListener mEventListener;
        private WebViewFileChooser mWebViewFileChooser;

        public interface AppearanceCallback {
            void onHideCustomView();

            void onPermissionRequested(String r1, IWebViewPermissionCallback r2);

            void onReceivedTitle(WebView r1, String r2);

            void onShowCustomView(View r1, WebChromeClient.CustomViewCallback r2);
        }

        MyWebChromeClient(ICallBack r1) {
            this.mCallBack = r1;
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return super.getDefaultVideoPoster();
        }

        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            return super.getVideoLoadingProgressView();
        }

        @Override // android.webkit.WebChromeClient
        public void onConsoleMessage(String r1, int r2, String r3) {
            m.p();
            WebViewController.access$1300();
            super.onConsoleMessage(r1, r2, r3);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage r1) {
            WebViewController.access$1300();
            return super.onConsoleMessage(r1);
        }

        public void onDestroy() {
            WebViewFileChooser r0 = this.mWebViewFileChooser;
            if (r0 == null) goto L5;
            r0.destroy();
            this.mWebViewFileChooser = null;
        L5:
            this.mCallBack = null;
            this.mEventListener = null;
            this.mAppearanceCallack = null;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            WebViewController.access$1300();
            super.onHideCustomView();
            m.p();
            AppearanceCallback r0 = this.mAppearanceCallack;
            if (r0 == null) goto L6;
            r0.onHideCustomView();
            return;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView r2, String r3, String r4, final JsResult r5) {
            if (this.mCallBack == null) goto L5;
            WebViewController.access$1300();
            Activity r6 = this.mCallBack.getActivity();
            if (r6 != null) goto L10;
            m.d("Web_WebViewController", "onJsAlert context null", new Object[0]);
            return false;
        L10:
            AlertDialog.Builder r0 = new AlertDialog.Builder(r6);
            r0.setMessage(r4);
            r0.setPositiveButton(android.R.string.ok, new AnonymousClass1(this, r5));
            r0.setCancelable(false);
            r0.create().show();
            return true;
        L5:
            return super.onJsAlert(r2, r3, r4, r5);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsConfirm(WebView r2, String r3, String r4, final JsResult r5) {
            if (this.mCallBack == null) goto L5;
            WebViewController.access$1300();
            AlertDialog.Builder r6 = new AlertDialog.Builder(this.mCallBack.getActivity());
            r6.setMessage(r4);
            r6.setPositiveButton(android.R.string.ok, new AnonymousClass2(this, r5));
            r6.setNegativeButton(android.R.string.cancel, new AnonymousClass3(this, r5));
            r6.create().show();
            return true;
        L5:
            return super.onJsConfirm(r2, r3, r4, r5);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView r1, String r2, String r3, String r4, JsPromptResult r5) {
            WebViewController.access$1300();
            return super.onJsPrompt(r1, r2, r3, r4, r5);
        }

        @Override // android.webkit.WebChromeClient
        @RequiresApi
        public void onPermissionRequest(final PermissionRequest r7) {
            if (r7.getResources().length <= 0) goto L12;
            String[] r0 = r7.getResources();
            int r1 = r0.length;
            int r2 = 0;
        L5:
            if (r2 >= r1) goto L17;
            final String r3 = r0[r2];
            if (r3.equals("android.webkit.resource.VIDEO_CAPTURE") == false) goto L11;
            AppearanceCallback r4 = this.mAppearanceCallack;
            if (r4 == null) goto L11;
            r4.onPermissionRequested(r3, new AnonymousClass4(this, r3, r7));
        L11:
            r2 = r2 + 1;
            goto L5
        L17:
            return;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView r2, int r3) {
            WebViewController.access$1300();
            IWebViewEventListener r0 = this.mEventListener;
            if (r0 == null) goto L6;
            r0.onProgressChanged(r2, r3);
            return;
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView r2, String r3) {
            m.p();
            WebViewController.access$1300();
            super.onReceivedTitle(r2, r3);
            AppearanceCallback r0 = this.mAppearanceCallack;
            if (r0 == null) goto L5;
            r0.onReceivedTitle(r2, r3);
        L5:
            IWebViewEventListener r1 = this.mEventListener;
            if (r1 == null) goto L9;
            r1.onReceivedTitle(r2, r3);
            return;
        }

        @Override // android.webkit.WebChromeClient
        @TargetApi(14)
        public void onShowCustomView(View r1, int r2, WebChromeClient.CustomViewCallback r3) {
            WebViewController.access$1300();
            super.onShowCustomView(r1, r2, r3);
            AppearanceCallback r4 = this.mAppearanceCallack;
            if (r4 == null) goto L5;
            r4.onShowCustomView(r1, r3);
        L5:
            m.p();
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View r2, WebChromeClient.CustomViewCallback r3) {
            WebViewController.access$1300();
            super.onShowCustomView(r2, r3);
            m.p();
            AppearanceCallback r0 = this.mAppearanceCallack;
            if (r0 == null) goto L6;
            r0.onShowCustomView(r2, r3);
            return;
        }

        @Override // android.webkit.WebChromeClient
        @RequiresApi
        public boolean onShowFileChooser(WebView r3, ValueCallback<Uri[]> r4, WebChromeClient.FileChooserParams r5) {
            WebViewController.access$1300();
            if (this.mWebViewFileChooser != null) goto L6;
            this.mWebViewFileChooser = new WebViewFileChooser();
        L6:
            return this.mWebViewFileChooser.onShowFileChooser(this.mCallBack.getActivity(), r3, r4, r5);
        }

        public void openFileChooser(ValueCallback<Uri> r3, String r4, String r5) {
            if (this.mWebViewFileChooser != null) goto L5;
            this.mWebViewFileChooser = new WebViewFileChooser();
        L5:
            this.mWebViewFileChooser.openFileChooser(this.mCallBack.getActivity(), r3, r4, r5);
        }

        public void setAppearanceCallack(AppearanceCallback r1) {
            this.mAppearanceCallack = r1;
        }

        public void setCallBack(ICallBack r1) {
            this.mCallBack = r1;
        }

        public void setWebEventListener(IWebViewEventListener r1) {
            this.mEventListener = r1;
        }
    }

    protected class MyWebViewClient extends JSWebViewClient {
        private boolean mStartDownloadRes;
        private WebView theWebView;
        final /* synthetic */ WebViewController this$0;

        public MyWebViewClient(WebViewController r1, WebView r2, WebConfigure r3) {
            this.this$0 = r1;
            super(r2, r3);
            this.theWebView = r2;
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.JSWebViewClient, android.webkit.WebViewClient
        public void onLoadResource(WebView r4, String r5) {
            if (l.E() == false) goto L5;
            m.l("Web_WebViewController", "xuwakao, WebViewClient onLoadResource url = " + r5, new Object[0]);
        L5:
            super.onLoadResource(r4, r5);
            this.mStartDownloadRes = true;
            if (WebViewController.access$700(this.this$0) == null) goto L9;
            WebViewController.access$700(this.this$0).onLoadResource(r4, r5);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.JSWebViewClient, android.webkit.WebViewClient
        @TargetApi(14)
        public void onPageFinished(WebView r6, String r7) {
            m.l("Web_WebViewController", "xuwakao, WebViewClient onPageFinished url = " + r7, new Object[0]);
            if (p1.E(r7) == true) goto L8;
            if (r7.startsWith("http") == false) goto L8;
            WebViewController.access$502(this.this$0, r7);
        L8:
            if (r6.getSettings().getBlockNetworkImage() == false) goto L11;
            r6.getSettings().setBlockNetworkImage(false);
            m.l("Web_WebViewController", "setBlockNetworkImage:false!", new Object[0]);
        L11:
            if (WebViewController.access$800(this.this$0) != null) goto L13;
        L15:
            super.onPageFinished(r6, r7);
            if (p1.k(r7, "about:blank") == false) goto L23;
            ViewParent r0 = this.theWebView;
            if ((r0 instanceof com.hiyo.webviewx.a) == false) goto L23;
            if (((com.hiyo.webviewx.a) r0).isReused() == false) goto L23;
            this.theWebView.clearHistory();
            this.theWebView.clearCache(false);
            m.l("Web_WebViewController", "onPageFinish clearHistory = " + r7, new Object[0]);
        L23:
            if (p1.k(r7, WebViewController.access$1000(this.this$0)) == false) goto L30;
            ViewParent r1 = this.theWebView;
            if ((r1 instanceof com.hiyo.webviewx.a) == false) goto L30;
            if (((com.hiyo.webviewx.a) r1).isReused() == false) goto L30;
            this.theWebView.clearHistory();
            m.l("Web_WebViewController", "onPageStart clearHistory = " + r7, new Object[0]);
        L30:
            if (WebViewController.access$000(this.this$0) == null) goto L35;
            WebViewController.access$000(this.this$0).hideStatusView();
            WebViewController.access$000(this.this$0).onRefreshComplete(WebViewController.access$1000(this.this$0), r7);
            if (WebViewController.access$900(this.this$0) == false) goto L35;
            WebViewController.access$000(this.this$0).showNetError(WebViewController.access$1000(this.this$0), -1, "had onReceivedError", r7);
        L35:
            if (WebViewController.access$600(this.this$0) == null) goto L38;
            WebViewController.access$600(this.this$0).onPageFinished(r6, r7);
        L38:
            if (WebViewController.access$700(this.this$0) == null) goto L41;
            WebViewController.access$700(this.this$0).onPageFinished(r6, r7);
        L41:
            if (this.mStartDownloadRes == false) goto L43;
            this.mStartDownloadRes = false;
        L43:
            CookieManager.getInstance();
            return;
        L13:
            if (WebViewController.access$800(this.this$0).canDownload() == false) goto L15;
            this.this$0.setWebViewDownLoadListener();
            goto L15
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.JSWebViewClient, android.webkit.WebViewClient
        public void onPageStarted(WebView r5, String r6, Bitmap r7) {
            m.l("Web_WebViewController", "xuwakao, WebViewClient onPageStarted url = " + r6 + ",----WebView=" + r5, new Object[0]);
            super.onPageStarted(r5, r6, r7);
            if (r6 == null) goto L8;
            if (r6.startsWith("http") == false) goto L8;
            WebViewController.access$502(this.this$0, r6);
        L8:
            if (WebViewController.access$600(this.this$0) == null) goto L11;
            WebViewController.access$600(this.this$0).onPageStarted(r5, r6, r7);
        L11:
            if (WebViewController.access$700(this.this$0) == null) goto L14;
            WebViewController.access$700(this.this$0).onPageStarted(r5, r6, r7);
        L14:
            if (p1.k(r6, "about:blank") == false) goto L21;
            ViewParent r8 = this.theWebView;
            if ((r8 instanceof com.hiyo.webviewx.a) == true) goto L18;
            return;
        L18:
            if (((com.hiyo.webviewx.a) r8).isReused() == false) goto L23;
            this.theWebView.clearHistory();
            this.theWebView.clearCache(false);
            m.l("Web_WebViewController", "onPageFinish clearHistory = " + r6, new Object[0]);
            return;
        L23:
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.JSWebViewClient, android.webkit.WebViewClient
        public void onReceivedError(WebView r4, int r5, String r6, String r7) {
            m.l("Web_WebViewController", "xuwakao, WebViewClient onReceivedError failingUrl = " + r7 + " errorCode = " + r5 + " description = " + r6, new Object[0]);
            WebViewController.access$902(this.this$0, true);
            if (WebViewController.access$000(this.this$0) == null) goto L6;
            WebViewController.access$000(this.this$0).showNetError(WebViewController.access$1000(this.this$0), r5, r6, r7);
        L6:
            if (WebViewController.access$600(this.this$0) == null) goto L9;
            WebViewController.access$600(this.this$0).onReceivedError(r4, r5, r6, r7);
        L9:
            if (WebViewController.access$700(this.this$0) == null) goto L12;
            WebViewController.access$700(this.this$0).onReceivedError(r4, r5, r6, r7);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.JSWebViewClient, android.webkit.WebViewClient
        public void onReceivedHttpError(WebView r2, WebResourceRequest r3, WebResourceResponse r4) {
            boolean r0 = g.a;
            if (WebViewController.access$700(this.this$0) == null) goto L6;
            WebViewController.access$700(this.this$0).onReceivedHttpError(r2, r3, r4);
            return;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView r3, WebResourceRequest r4) {
            IWebViewEventListener r0 = WebViewController.access$700(this.this$0);
            if (r0 == null) goto L5;
            WebResourceResponse r1 = r0.shouldInterceptRequest(r3, r4);
        L6:
            if (r1 != null) goto L9;
            boolean r2 = g.a;
            return super.shouldInterceptRequest(r3, r4);
        L9:
            Map<String, String> r5 = r1.getResponseHeaders();
            if (r5 != null) goto L13;
            r5 = new HashMap();
            r1.setResponseHeaders(r5);
        L13:
            if (r5.get("Access-Control-Allow-Origin") == null) goto L15;
        L17:
            boolean r6 = g.a;
            return r1;
        L15:
            if (r5.get("access-control-allow-origin") != null) goto L17;
            r5.put("access-control-allow-origin", "*");
            goto L17
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.JSWebViewClient, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r6, String r7) {
            boolean r0 = g.a;
            IWebIntentFilter r1 = WebViewController.access$400(this.this$0);
            if (r1 == null) goto L11;
            IWebIntentFilter.Result r2 = r1.shouldOverrideUrlLoading(r6, r7);
            if (r2 != IWebIntentFilter.Result.TRUE) goto L8;
            return true;
        L8:
            if (r2 != IWebIntentFilter.Result.FALSE) goto L11;
            return false;
        L11:
            if (r7.startsWith("objc://clientLoadUrl/") == false) goto L14;
            r7 = r7.substring(21);
        L14:
            if (d1.l("force_redirect_https", 1) != 1) goto L22;
            if (r7.startsWith("http://") == false) goto L22;
            if (t1.i(r7) == false) goto L22;
            m.w("Web_WebViewController", "redirect to https: %s", new Object[]{r7});
            r6.loadUrl(r7.replaceFirst("http://", "https://"));
            return true;
        L22:
            if (p1.E(r7) == true) goto L27;
            if (r7.startsWith("http") == false) goto L27;
            WebViewController.access$502(this.this$0, r7);
        L27:
            if (WebViewController.access$600(this.this$0) == null) goto L30;
            WebViewController.access$600(this.this$0).shouldOverrideUrlLoading(r6, r7);
        L30:
            if (WebViewController.access$700(this.this$0) == null) goto L33;
            WebViewController.access$700(this.this$0).shouldOverrideUrlLoading(r6, r7);
        L33:
            if (WebViewController.access$800(this.this$0) == null) goto L41;
            CommonWebViewClient.LoadValue r3 = WebViewController.access$800(this.this$0).shouldOverrideUrlLoading(r6, r7);
            if (CommonWebViewClient.LoadValue.TRUE.equals(r3) == false) goto L38;
            return true;
        L38:
            if (CommonWebViewClient.LoadValue.FALSE.equals(r3) == false) goto L41;
            return false;
        L41:
            return super.shouldOverrideUrlLoading(r6, r7);
        }
    }

    private class WebViewDownLoadListener implements DownloadListener {
        final /* synthetic */ WebViewController this$0;

        private WebViewDownLoadListener(WebViewController r1) {
            this.this$0 = r1;
        }

        /* synthetic */ WebViewDownLoadListener(WebViewController r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String r9, String r10, String r11, String r12, long r13) {
            if (WebViewController.access$000(this.this$0) == null) goto L6;
            WebViewController.access$000(this.this$0).onDownloadStart(r9, r10, r11, r12, r13);
            return;
        }
    }

    static {
        ENABLE_DEBUG_LOG = g.f;
        IHAGO_NET = ".olaparty.com/a/";
        H5_HOST = "www" + IHAGO_NET;
        H5_HOST_TEST = "test" + IHAGO_NET;
        H5_HOST_PRE = "pre" + IHAGO_NET;
        H5_PAY_HOST = "pay" + IHAGO_NET;
        H5_PAY_HOST_TEST = "pay-test" + IHAGO_NET;
        H5_PAY_HOST_PRE = "pay-preview" + IHAGO_NET;
    }

    public WebViewController(WebViewSettings r2, WebView r3, WebConfigure r4, ICallBack r5) {
        this.clientLoadUrl = "objc://clientLoadUrl/";
        this.mCallBack = r5;
        this.mWebEnvSettings = r2;
        this.mWebView = r3;
        this.mWebConfigure = r4;
        initSettings();
        WebViewProtecter.onWebInit(r3);
    }

    public static /* synthetic */ void a(WebViewController r0, WebView r1) {
        r0.lambda$initSettings$0(r1);
    }

    static /* synthetic */ ICallBack access$000(WebViewController r0) {
        return r0.mCallBack;
    }

    static /* synthetic */ boolean access$100(WebViewController r0) {
        return r0.checkUrlForToken();
    }

    static /* synthetic */ String access$1000(WebViewController r0) {
        return r0.mOriginUrl;
    }

    static /* synthetic */ IWebInterceptor access$1100() {
        return sWebInterceptor;
    }

    static /* synthetic */ boolean access$1300() {
        return ENABLE_DEBUG_LOG;
    }

    static /* synthetic */ IWebIntentFilter access$400(WebViewController r0) {
        return r0.getIntentFilter();
    }

    static /* synthetic */ String access$502(WebViewController r0, String r1) {
        r0.mCurrentWebUrl = r1;
        return r1;
    }

    static /* synthetic */ AbsAppearanceCallback access$600(WebViewController r0) {
        return r0.mAppearanceCallback;
    }

    static /* synthetic */ IWebViewEventListener access$700(WebViewController r0) {
        return r0.mWebViewEventListener;
    }

    static /* synthetic */ WebClientFilter access$800(WebViewController r0) {
        return r0.mWebClientFilter;
    }

    static /* synthetic */ boolean access$900(WebViewController r0) {
        return r0.mRecvError;
    }

    static /* synthetic */ boolean access$902(WebViewController r0, boolean r1) {
        r0.mRecvError = r1;
        return r1;
    }

    private void applyWebViewFeature() {
        if (this.mWebView != null) goto L25;
        m.w("Web_WebViewController", "warnning: fail apply webview feature, target webview is null.", new Object[0]);
        return;
    L25:
    L11:
        th = move-exception;
        m.l("Web_WebViewController", "t=" + th, new Object[0]);
    L14:
        if (YYWebViewFeature.isSupportFeature(this.mWebEnvSettings.webviewFeature, 8) == false) goto L16;
        m.l("Web_WebViewController", "applyWebViewFeature: clear cache", new Object[0]);
    L16:
        setCacheMode();
        if (YYWebViewFeature.isSupportFeature(this.mWebEnvSettings.webviewFeature, 32) == false) goto L20;
        m.l("Web_WebViewController", "applyWebViewFeature: clear from data", new Object[0]);
        this.mWebView.clearFormData();
    L20:
        if (YYWebViewFeature.isSupportFeature(this.mWebEnvSettings.webviewFeature, 64) == false) goto L22;
        m.l("Web_WebViewController", "applyWebViewFeature: clear history", new Object[0]);
        this.mWebView.clearHistory();
    L22:
        this.mWebView.getSettings().setRenderPriority(WebSettings.RenderPriority.HIGH);
        return;
    L7:
        if (YYWebViewFeature.isSupportFeature(this.mWebEnvSettings.webviewFeature, 1) == false) goto L9;
        m.l("Web_WebViewController", "applyWebViewFeature: support js true", new Object[0]);     // Catch: Throwable -> L11
        this.mWebView.getSettings().setJavaScriptEnabled(true);     // Catch: Throwable -> L11
    L24:
        goto L14
    L9:
        m.l("Web_WebViewController", "applyWebViewFeature: support false", new Object[0]);     // Catch: Throwable -> L11
        this.mWebView.getSettings().setJavaScriptEnabled(false);     // Catch: Throwable -> L11
        goto L24
    }

    public static boolean canGoBack(WebView r2) {
        boolean r0 = false;
        if (r2 != null) goto L5;
    L15:
        return r0;
    L5:
        if (r2.canGoBack() == true) goto L7;
        return false;
    L7:
        WebBackForwardList r3 = r2.copyBackForwardList();
        r0 = true;
        if (r3 == null) goto L15;
        if (r3.getSize() <= 0) goto L15;
        int r1 = r3.getCurrentIndex() - 1;
        if (r1 < 0) goto L15;
        return !p1.k(r3.getItemAtIndex(r1).getUrl(), "about:blank");
    }

    private boolean checkUrlForToken() {
        String r0 = this.mOriginUrl;
        if (r0 != null) goto L5;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == false) goto L14;
        return r1;
    L14:
        if (sWebInterceptor != null) goto L16;
        return r1;
    L16:
        return sWebInterceptor.isOurUrl(this.mOriginUrl);
    L5:
        if (r0.contains("ihago.net") == false) goto L7;
    L10:
        r1 = true;
        goto L12
    L7:
        if (this.mOriginUrl.contains("iyoco.net") == true) goto L10;
        if (this.mOriginUrl.contains("olaparty.com") == false) goto L11;
        goto L10
    }

    private Context getContextFromView(View r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Context r4 = r3.getContext();
        if ((r4 instanceof Activity) == false) goto L9;
        return r4;
    L9:
        if ((r4 instanceof ContextThemeWrapper) == false) goto L13;
        Context r0 = ((ContextThemeWrapper) r4).getBaseContext();
        if ((r0 instanceof Activity) == false) goto L13;
        return r0;
    L13:
        return r4;
    }

    @Nullable
    private IWebIntentFilter getIntentFilter() {
        ICallBack r0 = this.mCallBack;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getIntentFilter(this.mOriginUrl);
    }

    private void initSettings() {
        if (this.mWebView != null) goto L5;
        return;
    L5:
        MyWebChromeClient r1 = new MyWebChromeClient(this.mCallBack);
        this.mWebChromeClient = r1;
        this.mWebView.setWebChromeClient(r1);
        this.mWebViewClient = new MyWebViewClient(this, this.mWebView, this.mWebConfigure);
        if (this.mRenderProcessGoneCatherWebViewClient != null) goto L8;
        this.mRenderProcessGoneCatherWebViewClient = new RenderProcessGoneCatherWebViewClient();
    L8:
        this.mRenderProcessGoneCatherWebViewClient.setProxyWebViewClient(this.mWebViewClient);
        this.mWebView.setWebViewClient(this.mRenderProcessGoneCatherWebViewClient);
        ViewParent r2 = this.mWebView;
        if ((r2 instanceof com.hiyo.webviewx.a) == false) goto L11;
        ((com.hiyo.webviewx.a) r2).setWebViewCrashListener(new c(this));
    L11:
        ICallBack r3 = this.mCallBack;
        if (r3 == null) goto L14;
        setWebContentsDebuggingEnabled(r3.enabledWebContentsDebugging());
        this.mWebViewClient.setJsCallBack(this.mCallBack);
    L14:
        applyWebViewFeature();
        WebSettings r4 = this.mWebView.getSettings();
        r4.setMediaPlaybackRequiresUserGesture(false);
        this.mWebSettings = r4;
        final IJsInterfaceCallback r5 = new AnonymousClass1(this);
        NativeAppJavaScriptInterface r6 = new NativeAppJavaScriptInterface(new AnonymousClass2(this, r5));
        this.mNativeAppJavaScriptInterface = r6;
        this.mWebView.addJavascriptInterface(r6, "nativeApp");
        if (this.mWebEnvSettings.useYYJsInterface == true) goto L17;
    L20:
        this.mWebSettings.setBuiltInZoomControls(false);
        this.mWebSettings.setUseWideViewPort(true);
        String r7 = this.mWebSettings.getUserAgentString();
        ICallBack r8 = this.mCallBack;
        String r9 = "";
        if (r8 == null) goto L23;
        String r10 = r8.getDefaultUA();
    L24:
        if (r7 != null) goto L26;
    L28:
        r9 = r10;
    L43:
        this.mWebSettings.setUserAgentString(r7 + r9);     // Catch: Exception -> L31
    L33:
        this.mWebSettings.setDomStorageEnabled(true);
        if (this.mWebSettings.getBlockNetworkImage() == false) goto L36;
        m.l("Web_WebViewController", "setBlockNetworkImage:false!", new Object[0]);
        this.mWebSettings.setBlockNetworkImage(false);
    L36:
        this.mWebView.getSettings().setMixedContentMode(0);
        if (this.mWebEnvSettings.forceEnableSwLayer == false) goto L40;
        com.yy.base.utils.u.z(this.mWebView, 1);
        return;
    L40:
        if (d1.g("webviewhardware", true) == false) goto L46;
        com.yy.base.utils.u.z(this.mWebView, 2);
        return;
    L46:
        return;
    L31:
        e = move-exception;
        m.c("Web_WebViewController", "setUserAgentString error:", e, new Object[0]);
        goto L33
    L26:
        if (r7.contains(r10) == false) goto L28;
    L23:
        r10 = "";
        goto L24
    L17:
        if (this.mYYJsInterface != null) goto L19;
        this.mYYJsInterface = new YYJsInterface(r5);
    L19:
        this.mWebView.addJavascriptInterface(this.mYYJsInterface, "AndroidJSInterfaceV2");
        goto L20
    }

    private /* synthetic */ void lambda$initSettings$0(WebView r3) {
        if (this.mCallBack == null) goto L6;
        m.w("Web_WebViewController", "onCrash: requestExit", new Object[0]);
        this.mCallBack.requestExitWebView();
        return;
    }

    private void loadUrl(String r6) {
        m.l("Web_WebViewController", "loadUrl, url = %s", new Object[]{r6});
        if (this.mWebView == null) goto L70;
        if (r6 != null) goto L7;
        return;
    L7:
        if (sWebInterceptor == null) goto L10;
        r6 = sWebInterceptor.replaceUrl(r6);
    L10:
        if (com.yy.base.utils.g.e() == false) goto L59;
        int r1 = d1.l("ENV_WEB_URL_REPLACE", 0);
        if (r1 != 1) goto L28;
        if (r6.contains(H5_HOST_TEST) == false) goto L18;
        String r2 = H5_HOST_TEST;
        String r4 = H5_HOST;
    L16:
        r6 = r6.replace(r2, r4);
    L21:
        if (r6.contains(H5_HOST_PRE) == false) goto L25;
        String r3 = H5_HOST_PRE;
        String r5 = H5_HOST;
    L23:
        r6 = r6.replace(r3, r5);
    L57:
        m.l("Web_WebViewController", "replace loadUrl, url = %s", new Object[]{r6});
        goto L59
    L25:
        if (r6.contains(H5_PAY_HOST_PRE) == false) goto L57;
        r3 = H5_PAY_HOST_PRE;
        r5 = H5_PAY_HOST;
        goto L23
    L18:
        if (r6.contains(H5_PAY_HOST_TEST) == false) goto L21;
        r2 = H5_PAY_HOST_TEST;
        r4 = H5_PAY_HOST;
        goto L16
    L28:
        if (r1 != 2) goto L43;
        if (r6.contains(H5_HOST) == false) goto L34;
        String r7 = H5_HOST;
        String r8 = H5_HOST_PRE;
    L32:
        r6 = r6.replace(r7, r8);
    L37:
        if (r6.contains(H5_HOST_TEST) == false) goto L40;
        r3 = H5_HOST_TEST;
        r5 = H5_HOST_PRE;
        goto L23
    L40:
        if (r6.contains(H5_PAY_HOST_TEST) == false) goto L57;
        r3 = H5_PAY_HOST_TEST;
        r5 = H5_PAY_HOST_PRE;
        goto L23
    L34:
        if (r6.contains(H5_PAY_HOST) == false) goto L37;
        r7 = H5_PAY_HOST;
        r8 = H5_PAY_HOST_PRE;
        goto L32
    L43:
        if (r1 != 3) goto L57;
        if (r6.contains(H5_HOST) == false) goto L49;
        String r9 = H5_HOST;
        String r10 = H5_HOST_TEST;
    L47:
        r6 = r6.replace(r9, r10);
    L52:
        if (r6.contains(H5_HOST_PRE) == false) goto L55;
        r3 = H5_HOST_PRE;
        r5 = H5_HOST_TEST;
        goto L23
    L55:
        if (r6.contains(H5_PAY_HOST_PRE) == false) goto L57;
        r3 = H5_PAY_HOST_PRE;
        r5 = H5_PAY_HOST_TEST;
        goto L23
    L49:
        if (r6.contains(H5_PAY_HOST) == false) goto L52;
        r9 = H5_PAY_HOST;
        r10 = H5_PAY_HOST_TEST;
    L59:
        if (r6.startsWith("http") == false) goto L68;
        this.mCurrentWebUrl = r6;
        if (this.mWebEnvSettings.renderMode != 1) goto L66;
        if (this.mWebView.getSettings().getBlockNetworkImage() == false) goto L68;
        this.mWebView.getSettings().setBlockNetworkImage(false);
        m.l("Web_WebViewController", "setBlockNetworkImage:false!", new Object[0]);
        goto L68
    L66:
        if (this.mWebView.getSettings().getBlockNetworkImage() == true) goto L68;
        this.mWebView.getSettings().setBlockNetworkImage(true);
        m.l("Web_WebViewController", "setBlockNetworkImage:true!", new Object[0]);
    L68:
        this.mWebView.loadUrl(r6);
        this.mRecvError = false;
        return;
    }

    private void setCacheMode() {
        if (YYWebViewFeature.isSupportFeature(this.mWebEnvSettings.webviewFeature, 16) == false) goto L5;
        m.l("Web_WebViewController", "applyWebViewFeature: enable cache", new Object[0]);
        WebSettings r0 = this.mWebView.getSettings();
        int r1 = -1;
    L6:
        r0.setCacheMode(r1);
        return;
    L5:
        r0 = this.mWebView.getSettings();
        r1 = 2;
        goto L6
    }

    public static void setInterceptor(IWebInterceptor r0) {
        sWebInterceptor = r0;
    }

    private static void setWebContentsDebuggingEnabled(boolean r0) {
        WebView.setWebContentsDebuggingEnabled(r0);
    }

    public boolean addWebViweClientFilterList(String r2) {
        WebClientFilter r0 = this.mWebClientFilter;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.addWebViweClientFilterList(r2);
    }

    public void appendUserAgentString(String r3) {
        String r0 = getUserAgentString();
        if (r0 != null) goto L5;
    L7:
        setUserAgentString(r0 + r3);
        return;
    L5:
        if (r0.contains(r3) == false) goto L7;
    }

    public boolean canGoBack() {
        return canGoBack(this.mWebView);
    }

    public WebBackForwardList copyBackForwardList() {
        WebView r0 = this.mWebView;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.copyBackForwardList();
    }

    public void destroy() {
        WebView r0 = this.mWebView;
        if (r0 == null) goto L16;
        r0.setDownloadListener(null);
        this.mWebView.setWebChromeClient(null);
        MyWebViewClient r1 = this.mWebViewClient;
        if (r1 == null) goto L7;
        r1.setJsCallBack(null);
        this.mWebViewClient.removeJavascriptInterface(this.mWebView);
    L7:
        MyWebChromeClient r2 = this.mWebChromeClient;
        if (r2 == null) goto L10;
        r2.onDestroy();
    L10:
        setUserAgentString(null);
        this.mWebView.removeAllViews();
        this.mWebView.loadUrl("about:blank");
        this.mWebView.clearCache(false);
        this.mRenderProcessGoneCatherWebViewClient.setProxyWebViewClient(null);
        this.mWebView.clearHistory();
        if (WebViewXReuseProxy.recycle(this.mWebView) == true) goto L13;
        WebViewProtecter.destroy(this.mWebView);
    L14:
        this.mWebView = null;
        this.mCallBack = null;
        this.mWebViewEventListener = null;
        this.mAppearanceCallback = null;
        return;
    L13:
        WebViewProtecter.onWebRecycled(this.mWebView);
        goto L14
    }

    public String getAppIdFromUrl() {
        WebClientFilter r0 = this.mWebClientFilter;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getAppIDFromUrl();
    }

    @Nullable
    public Context getContext() {
        ICallBack r0 = this.mCallBack;
        if (r0 != null) goto L5;
    L8:
        Context r1 = getContextFromView(this.mWebView);
        if ((r1 instanceof Activity) == false) goto L11;
        return r1;
    L11:
        WebView r2 = this.mWebView;
        if (r2 != null) goto L14;
        return r1;
    L14:
        if ((r2.getParent() instanceof View) == true) goto L16;
        return r1;
    L16:
        return getContextFromView((View) this.mWebView.getParent());
    L5:
        if (r0.getActivity() == null) goto L8;
        return this.mCallBack.getActivity();
    }

    public boolean getRecvError() {
        return this.mRecvError;
    }

    public String getUserAgentString() {
        WebView r0 = this.mWebView;
        if (r0 != null) goto L5;
        return "";
    L5:
        WebSettings r1 = r0.getSettings();
        if (r1 != null) goto L8;
        return "";
    L8:
        return r1.getUserAgentString();
    }

    public String getWebCurrentTitle() {
        WebView r0 = this.mWebView;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getTitle();
    }

    public String getWebCurrentUrl() {
        return this.mCurrentWebUrl;
    }

    public WebSettings getWebSettings() {
        return this.mWebSettings;
    }

    public void goBack() {
        WebView r0 = this.mWebView;
        if (r0 == null) goto L6;
        r0.goBack();
        return;
    }

    public void loadOriginUrl(String r2, boolean r3) {
        if (this.mWebView != null) goto L5;
        return;
    L5:
        if (r3 == false) goto L9;
        ICallBack r4 = this.mCallBack;
        if (r4 == null) goto L9;
        r4.showLoading();
    L9:
        this.mBeReplacedOriginUrl = r2;
        if (sWebInterceptor == null) goto L12;
        r2 = sWebInterceptor.replaceUrl(r2);
    L12:
        this.mOriginUrl = r2;
        if (p1.k(this.mBeReplacedOriginUrl, this.mOriginUrl) == true) goto L15;
        m.l("Web_WebViewController", "replace url:%s, newUrl:%s", new Object[]{this.mBeReplacedOriginUrl, this.mOriginUrl});
    L15:
        loadUrl(this.mOriginUrl);
        this.mWebClientFilter = new WebClientFilter(this.mOriginUrl, this.mWebSettings);
    }

    public void loadUrl(String r2, boolean r3) {
        if (this.mWebView != null) goto L6;
        return;
    L6:
        if (p1.E(r2) == false) goto L9;
        m.p();
        return;
    L9:
        if (r3 == false) goto L12;
    L10:
        loadUrl(r2);
        return;
    L12:
        if (r2.equals(getWebCurrentUrl()) == false) goto L10;
    }

    @TargetApi(11)
    public void onPause() {
        WebView r0 = this.mWebView;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 == null) goto L8;
        r0.onPause();
        return;
    }

    public void onResume() {
        WebView r0 = this.mWebView;
        if (r0 == null) goto L5;
        r0.onResume();
    L5:
        loadUrl(getWebCurrentUrl(), false);
    }

    public void refresh() {
        loadUrl(getWebCurrentUrl());
    }

    public void safetyLoadJs(String r2) {
        JSWebViewClient.access$200(this.mWebView, r2);
    }

    public void setAppearanceCallback(AbsAppearanceCallback r2) {
        this.mAppearanceCallback = r2;
        MyWebChromeClient r0 = this.mWebChromeClient;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setAppearanceCallack(r2);
    }

    public void setDownloadListenerToNull() {
        WebView r0 = this.mWebView;
        if (r0 == null) goto L6;
        r0.setDownloadListener(null);
        return;
    }

    public void setUserAgentString(String r2) {
        WebView r0 = this.mWebView;
        if (r0 != null) goto L5;
        return;
    L5:
        WebSettings r1 = r0.getSettings();
        if (r1 == null) goto L9;
        r1.setUserAgentString(r2);
        return;
    }

    public void setWebViewDownLoadListener() {
        WebView r0 = this.mWebView;
        if (r0 == null) goto L6;
        r0.setDownloadListener(new WebViewDownLoadListener(this, null));
        return;
    }

    public void setWebViewEventListener(IWebViewEventListener r2) {
        this.mWebViewEventListener = r2;
        this.mWebChromeClient.setWebEventListener(r2);
    }

    public void updateRenderMode(int r5) {
        WebViewSettings r0 = this.mWebEnvSettings;
        if (r0.renderMode == r5) goto L10;
        r0.renderMode = r5;
        m.l("Web_WebViewController", "updateRenderMode:%d", new Object[]{Integer.valueOf(r5)});
        if (this.mWebEnvSettings.renderMode == 1) goto L7;
        return;
    L7:
        if (this.mWebView.getSettings().getBlockNetworkImage() == false) goto L12;
        this.mWebView.getSettings().setBlockNetworkImage(false);
        return;
    L12:
        return;
    }
}
