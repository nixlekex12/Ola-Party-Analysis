package com.yy.webservice.webwindow.webviewx;

import android.content.Context;
import android.webkit.WebView;
import android.widget.Toast;
import com.hiyo.webviewx.WebViewX;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.webservice.webwindow.webview.base.WebViewReuse;
import com.yy.webservice.webwindow.webview.base.YYWebView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SdkWebViewXReuse implements WebViewXReuseApi {

    @NotNull
    private static final Companion Companion = null;

    @Deprecated
    @NotNull
    public static final String TAG = "SdkWebViewReuse";

    @NotNull
    private WebViewXReuseProxy.WebViewReuseCallBack sCallBack;

    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.webservice.webwindow.webviewx.SdkWebViewXReuse$obtainWebView$1, reason: invalid class name */
    public static final class AnonymousClass1 implements WebViewX.b {
        final /* synthetic */ Context $context;

        AnonymousClass1(Context r1) {
            this.$context = r1;
        }

        public static /* synthetic */ void a(Context r0) {
            onStartIntercepting$lambda$0(r0);
        }

        private static final void onStartIntercepting$lambda$0(Context r2) {
            Intrinsics.checkNotNullParameter(r2, "$context");
            Toast.makeText(r2, "当前 Web 页面请求已接管！", 1).show();
        }

        @Override // com.hiyo.webviewx.WebViewX.b
        public void onStartIntercepting() {
            if (g.e() == false) goto L6;
            final Context r0 = this.$context;
            u.W(new a(r0));
            return;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public SdkWebViewXReuse() {
        this.sCallBack = new SdkWebViewXReuse$sCallBack$1();
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public boolean loadUrlBeforeWindowShownSwitchOn() {
        if (3 != com.yy.base.g.a()) goto L8;
        if (d1.g("webviewstartloadopt", true) == false) goto L8;
        return true;
    L8:
        return this.sCallBack.isSwitchOn();
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    @NotNull
    public WebView obtainWebView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if (this.sCallBack.isSwitchOn() == true) goto L5;
        WebViewX r0 = new WebViewX(r4, null, 2, null);
    L6:
        if (r0 == null) goto L9;
        r0.setInterceptionListener(new AnonymousClass1(r4));
        return r0;
    L9:
        m.w(TAG, "obtainWebView: WebViewX obtain fail", new Object[0]);
        YYWebView r5 = WebViewReuse.obtainWebView(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "obtainWebView(context)");
        return r5;
    L5:
        r0 = WebViewX.k.f();
        goto L6
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public boolean preCreateWebView(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        if (WebViewX.k.b() <= 0) goto L8;
        if (com.yy.base.g.e != 1) goto L8;
        return false;
    L8:
        if (this.sCallBack.isSwitchOn() == false) goto L10;
        this.sCallBack.canCacheNow();
    L10:
        return false;
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public boolean recycle(@Nullable WebView r3) {
        if (this.sCallBack.isSwitchOn() == true) goto L5;
    L14:
        return false;
    L5:
        if (this.sCallBack.canCacheNow() == false) goto L14;
        if ((r3 instanceof WebViewX) == true) goto L10;
        return false;
    L10:
        boolean r4 = ((WebViewX) r3).m();
        if (r4 == false) goto L13;
        this.sCallBack.onWebReused();
    L13:
        return r4;
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public void releaseOldestWebView(int r2) {
        WebViewX.k.g(1);
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public void setCallBack(@NotNull WebViewXReuseProxy.WebViewReuseCallBack r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.sCallBack = r2;
    }

    @Override // com.yy.webservice.webwindow.webviewx.WebViewXReuseApi
    public void setMaxCount(int r2) {
        WebViewX.k.h(r2);
    }

    @NotNull
    public String toString() {
        return "SDK";
    }
}
