package com.yy.hiyo.newhome.homgdialog;

import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.webkit.WebView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.client.IWebBusinessCallBack;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback;

/* JADX INFO: loaded from: classes8.dex */
public class h {
    private static String j = "WebDialogPresenter";
    private com.yy.hiyo.home.base.b a;
    private boolean b;
    private WebEnvSettings c;
    private IWebBusinessCallBack d;
    private String e;
    private String f;
    private String g;
    private String h;
    WebBusinessHandlerCallback i;

    class a implements IWebBusinessCallBack {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.client.IWebBusinessCallBack
        public void onWebBusinessCreated(IWebBusinessHandler r2) {
            r2.addWebViewListener(this.a.i);
        }

        @Override // com.yy.webservice.client.IWebBusinessCallBack
        public void onWebBusinessDestroyed(IWebBusinessHandler r1) {
        }
    }

    class b extends WebBusinessHandlerCallback {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webwindow.webview.WebBusinessHandlerCallback
        public void onPageFinished(WebView r1, String r2) {
            super.onPageFinished(r1, r2);
            if (h.a(this.a) == false) goto L6;
            h.c(this.a).d(com.yy.framework.core.ui.dialog.frame.g.T);
            h.d(this.a);
            h.b(this.a, false);
            h.e(this.a, null);
            return;
        }
    }

    static {
    }

    public h(com.yy.hiyo.home.base.b r2) {
        this.i = new b(this);
        this.a = r2;
    }

    static /* synthetic */ boolean a(h r0) {
        return r0.b;
    }

    static /* synthetic */ boolean b(h r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.home.base.b c(h r0) {
        return r0.a;
    }

    static /* synthetic */ void d(h r0) {
        r0.j();
    }

    static /* synthetic */ WebEnvSettings e(h r0, WebEnvSettings r1) {
        r0.c = r1;
        return r1;
    }

    private void f() {
        String r2 = j;
        com.yy.hiyo.home.base.b r4 = this.a;
        HomeNaviType r6 = HomeNaviType.CHANNEL;
        m.l(r2, "checkShowDialog isShowDialog %s, dialogCallback.isTabShow(HomeNaviType.CHANNEL) %s, dialogCallback.canShowDialog(false) %s, contains(activityId) %s", new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(r4.b(r6)), Boolean.valueOf(this.a.c(false)), Boolean.valueOf(g(this.g))});
        if (this.b == true) goto L5;
        return;
    L5:
        if (this.a.b(r6) == true) goto L7;
        return;
    L7:
        if (this.a.c(false) == true) goto L10;
        return;
    L10:
        if (p1.E(this.g) == false) goto L12;
        return;
    L12:
        if (g(this.g) == true) goto L39;
        k(this.g);
        m.l(j, "checkShowDialog mWebEnvSettings " + this.c, new Object[0]);
        if (this.c != null) goto L18;
        return;
    L18:
        if (this.d != null) goto L20;
        this.d = new a(this);
        ((h0) ServiceManagerProxy.d().U(h0.class)).Ze(this.d);
        m.l(j, "checkShowDialog registerWebBusiness", new Object[0]);
    L20:
        int r3 = p1.O(this.f, 0);
        int r5 = h();
        int r7 = r3 & r5;
        m.l(j, "checkShowDialog load encode url type = %d, result = %d", new Object[]{Integer.valueOf(r3), Integer.valueOf(r7)});
        if (r7 != r5) goto L24;
        ((h0) ServiceManagerProxy.d().U(h0.class)).loadUrl(this.c);
        return;
    L24:
        if (p1.G(this.h) == true) goto L26;
        return;
    L26:
        if (((i0) ServiceManagerProxy.d().U(i0.class)).nO(this.h) == (-1)) goto L28;
        return;
    L28:
        if (this.h.startsWith("hago://web/url/") == false) goto L37;
        ((i0) ServiceManagerProxy.d().U(i0.class)).nO("hago://web/url/" + Uri.encode(this.h.replaceFirst("hago://web/url/", "")));
        return;
    L37:
        return;
    }

    private boolean g(String r9) {
        String r1 = d1.p("key_web_dialog_activity_id", "");
        if (p1.E(r1) == false) goto L5;
        return false;
    L5:
        String[] r2 = r1.split(",");
        int r4 = r2.length;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L12;
        if (r2[r5].equals(r9) == true) goto L10;
        r5 = r5 + 1;
        goto L7
    L10:
        boolean r10 = true;
    L14:
        if (r2.length <= 4) goto L19;
        StringBuilder r6 = new StringBuilder(r1);
        String r3 = r2[0];
        int r7 = r3.length() + 1;
        int r8 = r6.indexOf(r3);
        if (r7 >= r6.length()) goto L18;
        r6.delete(r8, r7 + r8);
    L18:
        d1.y("key_web_dialog_activity_id", r6.toString());
    L19:
        return r10;
    L12:
        r10 = false;
        goto L14
    }

    private int h() {
        int r0 = com.yy.appbase.account.b.m();
        if (r0 != 2) goto L6;
        return 2;
    L6:
        if (r0 != 1) goto L10;
        return 8;
    L10:
        if (r0 != 3) goto L14;
        return 4;
    L14:
        if (com.yy.appbase.account.b.r() == false) goto L17;
        return 16;
    L17:
        return 1;
    }

    private void j() {
        this.b = false;
        this.c = null;
        this.e = "";
        this.g = "";
        this.h = "";
        this.f = "";
    }

    private void k(String r4) {
        d1.y("key_web_dialog_activity_id", d1.p("key_web_dialog_activity_id", "") + "," + r4);
    }

    public void i() {
        f();
    }

    public void l(Message r4, boolean r5) {
        Object r0 = r4.obj;
        if ((r0 instanceof WebEnvSettings) == false) goto L5;
        this.c = (WebEnvSettings) r0;
    L5:
        Bundle r6 = r4.getData();
        this.e = r6.getString("showStrategy");
        this.f = r6.getString("userType");
        this.g = r6.getString("activityId");
        this.h = r6.getString("extraUrl");
        if ("2".equals(this.e) == false) goto L8;
    L10:
        this.b = true;
    L11:
        m.l(j, "showStrategy = %s, activityId= %s,extraUrl= %s, userType = %s", new Object[]{this.e, this.g, this.h, this.f});
        return;
    L8:
        if ("1".equals(this.e) == false) goto L11;
        if (r5 == false) goto L11;
        goto L10
    }
}
