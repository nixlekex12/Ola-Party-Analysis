package com.yy.hiyo.channel.component.act.rightbanner.ui;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.web.e;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.RoomActivityAction;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.webwindow.webviewx.WebViewXReuseProxy;

/* JADX INFO: loaded from: classes6.dex */
public class a extends d {
    private WebView b;
    private RoomActivityAction c;
    private com.yy.appbase.service.web.a d;
    private boolean f;
    private String g;
    private boolean h;
    private com.yy.appbase.service.web.b i;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.act.rightbanner.ui.a$a, reason: collision with other inner class name */
    class C1241a extends e {
        final /* synthetic */ a a;

        C1241a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.e, com.yy.appbase.service.web.b
        public int from() {
            return 2;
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
    }

    public a(Context r2) {
        super(r2);
        this.g = "";
        this.i = new C1241a(this);
        WebView r3 = WebViewXReuseProxy.obtainWebView(r2);     // Catch: Exception -> L5
        this.b = r3;     // Catch: Exception -> L5
        r3.setBackgroundColor(0);     // Catch: Exception -> L5
        ViewGroup.LayoutParams r4 = new ViewGroup.LayoutParams(-1, -1);     // Catch: Exception -> L5
        addView(this.b, r4);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.e("ActEmbedWebView", e);
    }

    private com.yy.appbase.service.web.a getWebManager() {
        if (this.d != null) goto L6;
        this.d = ((h0) ServiceManagerProxy.d().U(h0.class)).ku(this.i, this.b);
    L6:
        return this.d;
    }

    private void mc(String r2) {
        if (this.b != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return;
    L7:
        if (r2.equals(this.g) == true) goto L16;
        this.g = r2;
        if (r2.indexOf("?") <= 0) goto L11;
        StringBuilder r0 = new StringBuilder();
        r0.append(r2);
        String r3 = "&isOwner=";
    L12:
        r0.append(r3);
        r0.append(this.f);
        String r4 = r0.toString();
        getWebManager();
        this.d.loadUrl(r4);
        return;
    L11:
        r0 = new StringBuilder();
        r0.append(r2);
        r3 = "?isOwner=";
        goto L12
    }

    public IWebBusinessHandler getBussinessHandler() {
        com.yy.appbase.service.web.a r0 = getWebManager();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.a();
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.ui.d
    public RoomActivityAction getData() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.ui.d
    public View getView() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.ui.d, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void onDestroy() {
        removeAllViews();
        if (this.b == null) goto L6;
        this.d.destroy();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onPause() {
        com.yy.appbase.service.web.a r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.h == false) goto L9;
        this.h = false;
        r0.onPause();
        return;
    }

    public void onResume() {
        com.yy.appbase.service.web.a r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.h == true) goto L9;
        this.h = true;
        r0.onResume();
        return;
    }

    public boolean pc(RoomActivityAction r9) {
        if (r9 != this.c) goto L6;
        return true;
    L6:
        if (r9 != null) goto L8;
    L18:
        return false;
    L8:
        if (TextUtils.isEmpty(r9.iconUrl) == true) goto L18;
        RoomActivityAction r2 = this.c;
        if (r2 == null) goto L18;
        if (r2.id == r9.id) goto L14;
    L16:
        return false;
    L14:
        if (r9.iconUrl.equals(r2.iconUrl) == false) goto L16;
        return true;
    }

    @Override // com.yy.hiyo.channel.component.act.rightbanner.ui.d
    public void setData(RoomActivityAction r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.pictureType != ActivityAction.PictureType.H5) goto L13;
        this.c = r3;
        if (TextUtils.isEmpty(r3.iconUrl) == true) goto L9;
        mc(r3.iconUrl);
    L9:
        if (r3.isUpdateSize == false) goto L14;
        hc(this.b, r3);
        return;
    L14:
        return;
    }

    public void setIsOwner(boolean r1) {
        this.f = r1;
    }
}
