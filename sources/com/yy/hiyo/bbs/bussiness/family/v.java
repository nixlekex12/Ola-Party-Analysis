package com.yy.hiyo.bbs.bussiness.family;

import android.content.Context;
import android.webkit.WebView;
import com.live.party.R;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.utils.x0;
import com.yy.webservice.webwindow.webview.WebViewController;

/* JADX INFO: loaded from: classes6.dex */
public class v extends WebViewPage {
    public v(Context r1, final String r2) {
        super(r1);
        pc(r2);
        setRequestCallback(new u(this, r2));
    }

    public static /* synthetic */ void mc(v r0, String r1, int r2) {
        r0.qc(r1, r2);
    }

    private void pc(String r2) {
        lc("", r2);
    }

    private /* synthetic */ void qc(String r1, int r2) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
        return;
    L5:
        hideAllStatus();
        lc("", r1);
    }

    @Override // com.yy.appbase.ui.webview.WebViewPage, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public boolean uc() {
        WebView r0 = this.c;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L11;
        this.c.goBack();
        return true;
    L11:
        return false;
    L5:
        if (WebViewController.canGoBack(r0) == false) goto L7;
        r1 = true;
        goto L8
    }
}
