package com.yy.hiyo.gamelist.main.h5tab;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.webservice.WebViewStyle;
import com.yy.webservice.webwindow.webview.WebViewEventListener;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class WebTabPage extends WebViewPage {
    private boolean g;

    public static final class a extends WebViewEventListener {
        private boolean a;
        final /* synthetic */ WebTabPage b;
        final /* synthetic */ long c;
        final /* synthetic */ com.yy.hiyo.gamelist.base.service.e d;
        final /* synthetic */ String e;

        a(WebTabPage r1, long r2, com.yy.hiyo.gamelist.base.service.e r4, String r5) {
            this.b = r1;
            this.c = r2;
            this.d = r4;
            this.e = r5;
            this.a = true;
        }

        private final String a(String r7) {
            int r0 = h.h0(r7, "?", 0, false, 6, null);
            if (r0 <= 0) goto L6;
            String r8 = r7.substring(0, r0);
            Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String…ing(startIndex, endIndex)");
            return r8;
        L6:
            return r7;
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewEventListener, com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onPageFinished(@Nullable WebView r5, @Nullable String r6) {
            super.onPageFinished(r5, r6);
            m.l("HomeGameTab.H5TabPage", "onPageFinished: " + (System.currentTimeMillis() - this.c) + " ms", new Object[0]);
            StringBuilder r7 = new StringBuilder();
            r7.append("game_tab/h5/");
            if (r6 != null) goto L5;
            r6 = "";
        L5:
            r7.append(a(r6));
            i.I(r7.toString(), System.currentTimeMillis() - this.c, "0");
            com.yy.hiyo.gamelist.main.hiido.a r8 = com.yy.hiyo.gamelist.main.hiido.a.a;
            r8.e(this.d, System.currentTimeMillis() - this.c);
            r8.d(this.d, this.a);
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewEventListener, com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onProgressChanged(@Nullable WebView r1, int r2) {
            super.onProgressChanged(r1, r2);
            if (r2 < 70) goto L6;
            this.b.hideAllStatus();
            return;
        }

        @Override // com.yy.webservice.webwindow.webview.WebViewEventListener, com.yy.webservice.webwindow.webview.IWebViewEventListener
        public void onReceivedError(@Nullable WebView r6, int r7, @Nullable String r8, @Nullable String r9) {
            super.onReceivedError(r6, r7, r8, r9);
            m.l("HomeGameTab.H5TabPage", "onReceivedError: failingUrl " + r9, new Object[0]);
            StringBuilder r10 = new StringBuilder();
            r10.append("game_tab/h5/");
            String r11 = this.e;
            if (r11 != null) goto L5;
            r11 = "";
        L5:
            r10.append(a(r11));
            i.I(r10.toString(), System.currentTimeMillis() - this.c, "1");
            if (Intrinsics.c(this.e, r9) == false) goto L9;
            m.l("HomeGameTab.H5TabPage", "onReceivedError: fail", new Object[0]);
            this.a = false;
            return;
        }
    }

    @JvmOverloads
    public WebTabPage(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    public static /* synthetic */ boolean mc(View r0) {
        return qc(r0);
    }

    private static final boolean qc(View r0) {
        return true;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int r1) {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@NotNull MotionEvent r6) {
        Intrinsics.checkNotNullParameter(r6, "ev");
        List<Rect> r1 = this.a.b();     // Catch: Exception -> L16
        Intrinsics.checkNotNullExpressionValue(r1, "mWebManager.webTouchArea");     // Catch: Exception -> L16
        if ((r1 instanceof Collection) == true) goto L6;
    L8:
        Iterator<T> r2 = r1.iterator();     // Catch: Exception -> L16
    L10:
        if (r2.hasNext() == false) goto L7;
        if (((Rect) r2.next()).contains((int) r6.getX(), (int) r6.getY()) == false) goto L10;
        boolean r3 = true;
    L14:
        this.g = r3;     // Catch: Exception -> L16
    L19:
        return super.dispatchTouchEvent(r6);
    L7:
        r3 = false;
        goto L14
    L6:
        if (r1.isEmpty() == false) goto L8;
    L16:
        e = move-exception;
        m.d("HomeGameTab.H5TabPage", "dispatchTouchEvent error: " + kotlin.e.b(e), new Object[0]);
        goto L19
    }

    @Override // com.yy.appbase.ui.webview.WebViewPage, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.framework.core.t
    public void notify(@NotNull y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        super.notify(r4);
        if (r4.a != com.yy.framework.core.e.q) goto L8;
        String r5 = this.c.getUrl();
        if (r5 == null) goto L9;
        m.l("HomeGameTab.H5TabPage", "WebTabPage N_LOGIN_SUCCESS: reload " + r5, new Object[0]);
        this.a.loadUrl(r5);
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.appbase.service.web.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    public final void onPause() {
        m.l("HomeGameTab.H5TabPage", "onPause WebTabPage", new Object[0]);
        com.yy.appbase.service.web.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.onPause();
        return;
    }

    public final void onResume() {
        m.l("HomeGameTab.H5TabPage", "onResume WebTabPage", new Object[0]);
        com.yy.appbase.service.web.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.onResume();
        return;
    }

    public final void pc(@NotNull com.yy.hiyo.gamelist.base.service.e r10, @Nullable String r11) {
        Intrinsics.checkNotNullParameter(r10, "tabItem");
        long r3 = System.currentTimeMillis();
        String r0 = "";
        super.lc("", r11);
        WebView r1 = this.c;
        if (r1 == null) goto L5;
        r1.setOnLongClickListener(new f());
    L5:
        this.a.e(WebViewStyle.WEB_PANEL);
        this.a.c(new a(this, r3, r10, r11));
        if (r11 == null) goto L10;
        r0 = r11;
    L10:
        if (h.P(r0, "http", false, 2, null) == true) goto L14;
        m.d("HomeGameTab.H5TabPage", "url is not valid: " + r11, new Object[0]);
        showNoData();
        if (g.f == false) goto L14;
        ToastUtils.q(getContext(), "url is not valid: " + r11, 1);
    L14:
        this.a.a().setWebId("home_game_h5_tab");
        z.i().p(com.yy.framework.core.e.q, this);
    }

    public final void setWebViewHeight(int r2) {
        getLayoutParams().height = r2;
        this.c.getLayoutParams().height = r2;
        this.c.requestLayout();
    }
}
