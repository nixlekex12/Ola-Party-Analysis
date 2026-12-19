package com.yy.hiyo.channel.component.youtubeshare.search;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.logger.m;
import com.yy.webservice.webwindow.webview.IWebViewEventListener;
import com.yy.webservice.webwindow.webview.IWebViewPermissionCallback;
import com.yy.webservice.webwindow.webview.WebViewController;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class SearchWebViewPage extends WebViewPage {

    @NotNull
    public static final a h = null;

    @Nullable
    private b g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {

        public static final class a {
            public static void a(@NotNull b r0, @Nullable String r1) {
            }

            public static void b(@NotNull b r0, @NotNull String r1, int r2) {
                Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.URL);
            }

            public static void c(@NotNull b r0, @Nullable String r1) {
            }
        }

        void Ua(@Nullable String r1);

        void Vb(@Nullable String r1);

        void onHideCustomView();

        void onShowCustomView(@NotNull View r1, @Nullable WebChromeClient.CustomViewCallback r2);

        void ta(@NotNull String r1, int r2);
    }

    public static final class c implements IWebViewEventListener {
        final /* synthetic */ SearchWebViewPage a;

        c(SearchWebViewPage r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean onJsAlert(@Nullable WebView r1, @Nullable String r2, @Nullable String r3, @Nullable JsResult r4) {
            return false;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean onJsBeforeUnload(@Nullable WebView r1, @Nullable String r2, @Nullable String r3, @Nullable JsResult r4) {
            return false;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean onJsConfirm(@Nullable WebView r1, @Nullable String r2, @Nullable String r3, @Nullable JsResult r4) {
            return false;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean onJsPrompt(@Nullable WebView r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable JsPromptResult r5) {
            return false;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean onJsTimeout() {
            return false;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onLoadResource(@Nullable WebView r1, @Nullable String r2) {
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onPageFinished(@Nullable WebView r1, @Nullable String r2) {
            b r3 = this.a.getPageAction();
            if (r3 == null) goto L6;
            r3.Vb(r2);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onPageStarted(@Nullable WebView r1, @Nullable String r2, @Nullable Bitmap r3) {
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onProgressChanged(@Nullable WebView r2, int r3) {
            b r0 = this.a.getPageAction();
            if (r0 == null) goto L10;
            if (r2 == null) goto L7;
            String r4 = r2.getUrl();
            if (r4 == null) goto L7;
        L8:
            r0.ta(r4, r3);
            return;
        L7:
            r4 = "";
            goto L8
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedError(@Nullable WebView r1, int r2, @Nullable String r3, @Nullable String r4) {
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedHttpError(@Nullable WebView r1, @Nullable WebResourceRequest r2, @Nullable WebResourceResponse r3) {
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedIcon(@Nullable WebView r1, @Nullable Bitmap r2) {
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedTitle(@Nullable WebView r1, @Nullable String r2) {
            b r3 = this.a.getPageAction();
            if (r3 == null) goto L6;
            r3.Ua(r2);
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedTouchIconUrl(@Nullable WebView r1, @Nullable String r2, boolean r3) {
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onRequestFocus(@Nullable WebView r1) {
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        @RequiresApi
        @Nullable
        public WebResourceResponse shouldInterceptRequest(@Nullable WebView r3, @Nullable WebResourceRequest r4) {
            StringBuilder r5 = new StringBuilder();
            r5.append("shouldInterceptRequest request: ");
            if (r4 == null) goto L5;
            Uri r6 = r4.getUrl();
        L6:
            r5.append(r6);
            m.b("SearchWebViewPage", r5.toString(), new Object[0]);
            return null;
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.webservice.webwindow.webview.IWebViewEventListener
        public boolean shouldOverrideUrlLoading(@Nullable WebView r1, @Nullable String r2) {
            return false;
        }
    }

    public static final class d extends WebViewController.AbsAppearanceCallback {
        final /* synthetic */ SearchWebViewPage a;

        d(SearchWebViewPage r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.AbsAppearanceCallback
        public void changeHeight(int r1) {
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.AbsAppearanceCallback
        protected void handleBackAction(@Nullable Object r1) {
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.AbsAppearanceCallback, com.yy.webservice.webwindow.webview.WebViewController.MyWebChromeClient.AppearanceCallback
        public void onHideCustomView() {
            b r0 = this.a.getPageAction();
            if (r0 == null) goto L6;
            r0.onHideCustomView();
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.MyWebChromeClient.AppearanceCallback
        public void onPermissionRequested(@Nullable String r1, @Nullable IWebViewPermissionCallback r2) {
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.MyWebChromeClient.AppearanceCallback
        public void onReceivedTitle(@Nullable WebView r1, @Nullable String r2) {
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewController.AbsAppearanceCallback, com.yy.webservice.webwindow.webview.WebViewController.MyWebChromeClient.AppearanceCallback
        public void onShowCustomView(@NotNull View r2, @Nullable WebChromeClient.CustomViewCallback r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            b r0 = this.a.getPageAction();
            if (r0 == null) goto L6;
            r0.onShowCustomView(r2, r3);
            return;
        }
    }

    static {
        h = new a(null);
    }

    public SearchWebViewPage(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "cxt");
        this(r2, r3, 0);
    }

    public SearchWebViewPage(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "cxt");
        super(r2, r3, r4);
        setBackgroundColor(Color.rgb(0, 0, 0));
    }

    @Nullable
    public final b getPageAction() {
        return this.g;
    }

    @NotNull
    public final String getUrl() {
        String r0 = this.c.getUrl();
        Intrinsics.e(r0);
        return r0;
    }

    @Override // com.yy.appbase.ui.webview.WebViewPage, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.ui.webview.WebViewPage
    protected void jc() {
        super.jc();
        this.a.c(new c(this));
        this.a.d(new d(this));
    }

    public final void mc() {
        if (WebViewController.canGoBack(this.c) == false) goto L6;
        this.c.goBack();
        return;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.destroy();
    }

    public final void pc() {
        if (this.c.canGoForward() == false) goto L6;
        this.c.goForward();
        return;
    }

    public final void qc() {
        this.c.reload();
    }

    public final void setPageAction(@Nullable b r1) {
        this.g = r1;
    }
}
