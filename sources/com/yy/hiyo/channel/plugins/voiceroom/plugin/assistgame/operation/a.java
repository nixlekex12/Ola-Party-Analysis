package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.operation;

import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.web.e;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.x0;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class a extends YYRelativeLayout {

    @NotNull
    public static final C1662a g = null;
    private final int a;
    private e b;

    @Nullable
    private com.yy.appbase.service.web.a c;

    @Nullable
    private String d;

    @Nullable
    private WebView f;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.operation.a$a, reason: collision with other inner class name */
    public static final class C1662a {
        private C1662a() {
        }

        public /* synthetic */ C1662a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends e {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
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

    static {
        g = new C1662a(null);
    }

    public a(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.a = r3;
        S();
    }

    private final void T() {
        if (this.c == null) goto L5;
        return;
    L5:
        this.b = new b(this);
        c0 r0 = ServiceManagerProxy.d();
        com.yy.appbase.service.web.a r1 = null;
        e r2 = null;
        r1 = null;
        if (r0 == null) goto L14;
        h0 r3 = (h0) r0.U(h0.class);
        if (r3 == null) goto L14;
        e r4 = this.b;
        if (r4 != null) goto L12;
        Intrinsics.x("mWebManagerCallBack");
    L13:
        r1 = r3.ku(r2, this.f);
        goto L14
    L12:
        r2 = r4;
    L14:
        this.c = r1;
        if (r1 == null) goto L18;
        r1.onResume();
        return;
    }

    public final void S() {
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        WebView r1 = WebViewXReuseProxy.obtainWebView(r0);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, this.a);
        r2.addRule(12);
        this.f = r1;
        addView(r1, r2);
    }

    public final void destroy() {
        com.yy.appbase.service.web.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    public final int getMHeight() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r1) {
        return super.onInterceptTouchEvent(r1);
    }

    public final void setData(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.d = r2;
        T();
        WebView r3 = this.f;
        if (r3 == null) goto L5;
        r3.setBackgroundColor(x0.b(R.color.transparent));
    L5:
        com.yy.appbase.service.web.a r4 = this.c;
        if (r4 == null) goto L9;
        r4.loadUrl(this.d);
        return;
    }
}
