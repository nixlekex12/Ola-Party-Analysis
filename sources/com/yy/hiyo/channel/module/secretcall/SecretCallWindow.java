package com.yy.hiyo.channel.module.secretcall;

import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SecretCallWindow extends DefaultWindow {

    @NotNull
    public static final a h = null;
    private com.yy.appbase.service.web.e a;

    @NotNull
    private YYConstraintLayout b;

    @Nullable
    private WebView c;

    @Nullable
    private com.yy.appbase.service.web.a d;

    @Nullable
    private String f;

    @Nullable
    private n g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.service.web.e {
        final /* synthetic */ SecretCallWindow a;

        b(SecretCallWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.e, com.yy.appbase.service.web.b
        public void a() {
            super.a();
            com.yy.appbase.service.web.a r0 = SecretCallWindow.uc(this.a);
            if (r0 == null) goto L6;
            r0.destroy();
            return;
        }

        @Override // com.yy.appbase.service.web.b
        @Nullable
        public Activity getActivity() {
            Context r0 = this.a.getContext();
            if ((r0 instanceof ContextThemeWrapper) == false) goto L12;
            Context r1 = ((ContextThemeWrapper) r0).getBaseContext();
            if ((r1 instanceof Activity) == false) goto L9;
            return (Activity) r1;
        L9:
            if ((r0 instanceof Activity) == true) goto L11;
            return null;
        L11:
            return (Activity) r0;
        L12:
            return null;
        }
    }

    public static final class c extends WebBusinessHandlerCallback {
        c() {
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onInterceptBack(int r3) {
            com.yy.base.logger.m.l("SecretCallWindow", "onInterceptBack type:" + r3, new Object[0]);
        }
    }

    static {
        h = new a(null);
    }

    public SecretCallWindow(@NotNull FragmentActivity r4, @NotNull com.yy.hiyo.channel.module.secretcall.b r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "controller");
        super(r4, r5, "SecretCallWindow");
        LayoutInflater.from(r4).inflate(R.layout.secret_call_window_layout, getBaseLayer(), true);
        setTag(R.id.yy_not_auto_remove_all_views, Boolean.TRUE);
        View r6 = findViewById(R.id.webViewContainer);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.webViewContainer)");
        this.b = (YYConstraintLayout) r6;
        this.c = WebViewXReuseProxy.obtainWebView(r4);
        xc();
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        if (d1.g("secret_call_watch", false) == false) goto L9;
        wc();
        return;
    }

    public static final /* synthetic */ com.yy.appbase.service.web.a uc(SecretCallWindow r0) {
        return r0.d;
    }

    private final void wc() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        n r0 = new n(r1);
        this.g = r0;
        this.b.addView(r0, -1, -1);
    }

    private final void xc() {
        if (this.d == null) goto L5;
        return;
    L5:
        Cc();
        this.a = new b(this);
        c0 r0 = ServiceManagerProxy.d();
        com.yy.appbase.service.web.a r1 = null;
        com.yy.appbase.service.web.e r2 = null;
        r1 = null;
        if (r0 == null) goto L14;
        h0 r3 = (h0) r0.U(h0.class);
        if (r3 == null) goto L14;
        com.yy.appbase.service.web.e r4 = this.a;
        if (r4 != null) goto L12;
        Intrinsics.x("mWebManagerCallBack");
    L13:
        r1 = r3.ku(r2, this.c);
        goto L14
    L12:
        r2 = r4;
    L14:
        this.d = r1;
        if (r1 == null) goto L17;
        r1.onResume();
    L17:
        com.yy.appbase.service.web.a r5 = this.d;
        if (r5 == null) goto L23;
        IWebBusinessHandler r6 = r5.a();
        if (r6 == null) goto L24;
        r6.addWebViewListener(new c());
        return;
    L24:
        return;
    }

    public final void Ac(@NotNull WebBusinessHandlerCallback r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.appbase.service.web.a r0 = this.d;
        if (r0 == null) goto L7;
        IWebBusinessHandler r1 = r0.a();
        if (r1 == null) goto L7;
        r1.removeWebViewListener(r2);
    L7:
        com.yy.appbase.service.web.a r3 = this.d;
        if (r3 == null) goto L13;
        IWebBusinessHandler r4 = r3.a();
        if (r4 == null) goto L14;
        r4.addWebViewListener(r2);
        return;
    L14:
        return;
    }

    public final void Bc() {
        this.b.removeAllViews();
        com.yy.appbase.service.web.a r0 = this.d;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.d = null;
        this.c = null;
    }

    public final void Cc() {
        WebView r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getParent() != null) goto L7;
    L15:
        this.b.addView(r0, -1, -1);
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L19;
        r1.height = -1;
    L19:
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
        if (r2 == null) goto L27;
        r2.width = -1;
        return;
    L27:
        return;
    L7:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r3 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r3).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    @Nullable
    public final View getWebView() {
        return this.c;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        com.yy.base.logger.m.l("SecretCallWindow", "onDetached", new Object[0]);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.appbase.tmp.a.a.a(true);
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        com.yy.base.logger.m.l("SecretCallWindow", "onHidden getMatchInfo", new Object[0]);
    }

    public final void setData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.f = r2;
        xc();
        WebView r3 = this.c;
        if (r3 == null) goto L5;
        r3.setBackgroundColor(x0.b(R.color.transparent));
    L5:
        com.yy.appbase.service.web.a r4 = this.d;
        if (r4 == null) goto L9;
        r4.loadUrl(this.f);
        return;
    }
}
