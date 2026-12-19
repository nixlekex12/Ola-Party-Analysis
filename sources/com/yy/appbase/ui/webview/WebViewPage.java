package com.yy.appbase.ui.webview;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.web.b;
import com.yy.appbase.service.web.d;
import com.yy.appbase.service.web.e;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;

/* JADX INFO: loaded from: classes5.dex */
public class WebViewPage extends CommonStatusLayout {
    protected com.yy.appbase.service.web.a a;
    private String b;
    protected WebView c;
    private b d;
    private d f;

    class a extends e {
        final /* synthetic */ WebViewPage a;

        a(WebViewPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.e, com.yy.appbase.service.web.b
        public void a() {
            super.a();
            if (WebViewPage.gc(this.a) == null) goto L6;
            WebViewPage.gc(this.a).a();
            return;
        }

        @Override // com.yy.appbase.service.web.b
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

        @Override // com.yy.appbase.service.web.e, com.yy.appbase.service.web.b
        public void hideStatusView() {
            super.hideStatusView();
            this.a.hideAllStatus();
        }

        @Override // com.yy.appbase.service.web.e, com.yy.appbase.service.web.b
        public void onRefreshComplete(@Nullable String r2, @Nullable String r3) {
            super.onRefreshComplete(r2, r3);
            this.a.hideAllStatus();
            if (WebViewPage.gc(this.a) == null) goto L6;
            WebViewPage.gc(this.a).onRefreshComplete(r2, r3);
            return;
        }

        @Override // com.yy.appbase.service.web.e, com.yy.appbase.service.web.b
        public void showLoading() {
            super.showLoading();
            this.a.showLoading();
        }

        @Override // com.yy.appbase.service.web.e, com.yy.appbase.service.web.b
        public void showNetError(String r2, int r3, String r4, String r5) {
            super.showNetError(r2, r3, r4, r5);
            this.a.showNetworkError();
            if (WebViewPage.gc(this.a) == null) goto L6;
            WebViewPage.gc(this.a).showNetError(r2, r3, r4, r5);
            return;
        }
    }

    public WebViewPage(Context r1) {
        super(r1);
        this.b = "";
        hc(null);
    }

    public WebViewPage(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.b = "";
        hc(r2);
    }

    public WebViewPage(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.b = "";
        hc(r2);
    }

    static /* synthetic */ d gc(WebViewPage r0) {
        return r0.f;
    }

    public void destroy() {
        com.yy.appbase.service.web.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    public String getOriginUrl() {
        return this.b;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hc(@Nullable AttributeSet r3) {
        WebView r4 = WebViewXReuseProxy.obtainWebView(getContext());
        r4.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.c = r4;
        addView(r4);
    }

    protected void jc() {
        if (this.a == null) goto L5;
        return;
    L5:
        this.d = new a(this);
        com.yy.appbase.service.web.a r0 = ((h0) ServiceManagerProxy.d().U(h0.class)).ku(this.d, this.c);
        this.a = r0;
        r0.onResume();
    }

    public void lc(String r1, String r2) {
        showLoading();
        this.b = r2;
        jc();
        this.a.loadUrl(this.b);
    }

    public void setBackground(int r2) {
        WebView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setBackgroundColor(r2);
        return;
    }

    public void setWebPageCallback(d r1) {
        this.f = r1;
    }
}
