package com.yy.hiyo.tools.revenue.actweb;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.WebViewStyle;
import com.yy.webservice.webpanel.IWebPanelManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final com.yy.hiyo.channel.cbase.tools.actweb.data.a a;

    @NotNull
    private final IWebPanelManager b;

    @Nullable
    private final com.yy.hiyo.channel.cbase.tools.actweb.data.b c;
    private volatile boolean d;

    @Nullable
    private WebEnvSettings e;

    @Nullable
    private com.yy.hiyo.channel.base.js.a f;

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.actweb.a$a, reason: collision with other inner class name */
    public static final class C2363a implements com.yy.hiyo.channel.base.js.a {
        final /* synthetic */ a a;

        C2363a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.js.a
        public void a(@Nullable WebEnvSettings r2) {
            if (r2 != null) goto L4;
            a r3 = this.a;
            a.a(r3, a.c(r3));
            return;
        L4:
            a.d(this.a, r2);
            WebEnvSettings r4 = a.b(this.a);
            Intrinsics.e(r4);
            r4.webViewStyle = WebViewStyle.WEB_PANEL;
            IWebPanelManager r5 = this.a.j();
            WebEnvSettings r0 = a.b(this.a);
            Intrinsics.e(r0);
            r5.loadUrl(r0);
        }
    }

    public a(@NotNull com.yy.hiyo.channel.cbase.tools.actweb.data.a r2, @NotNull IWebPanelManager r3, @Nullable com.yy.hiyo.channel.cbase.tools.actweb.data.b r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "webPanelManager");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public static final /* synthetic */ void a(a r0, String r1) {
        r0.e(r1);
    }

    public static final /* synthetic */ WebEnvSettings b(a r0) {
        return r0.e;
    }

    public static final /* synthetic */ String c(a r0) {
        return r0.i();
    }

    public static final /* synthetic */ void d(a r0, WebEnvSettings r1) {
        r0.e = r1;
    }

    private final void e(String r2) {
        WebEnvSettings r0 = WebEnvSettings.obtain();
        this.e = r0;
        Intrinsics.e(r0);
        r0.url = r2;
        WebEnvSettings r3 = this.e;
        Intrinsics.e(r3);
        r3.webViewStyle = WebViewStyle.WEB_PANEL;
        IWebPanelManager r4 = this.b;
        WebEnvSettings r1 = this.e;
        Intrinsics.e(r1);
        r4.loadUrl(r1);
    }

    private final String i() {
        String r0 = String.valueOf(this.a.d());
        com.yy.hiyo.channel.cbase.tools.actweb.data.b r1 = this.c;
        if (r1 == null) goto L6;
        String r2 = r1.a();
        if (r2 == null) goto L6;
    L8:
        if (Intrinsics.c(r0, r2) == false) goto L16;
        com.yy.hiyo.channel.cbase.tools.actweb.data.b r3 = this.c;
        if (r3 == null) goto L17;
        String r4 = r3.b();
        if (r4 != null) goto L18;
        return "";
    L18:
        return r4;
    L17:
        return "";
    L16:
        return this.a.g();
    L6:
        r2 = "";
        goto L8
    }

    private final void n() {
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        k();
    }

    public final void f(boolean r2) {
        if (r2 == false) goto L7;
        WebEnvSettings r3 = this.e;
        if (r3 == null) goto L13;
        WebViewStyle r0 = WebViewStyle.WEB_PANEL_FULL;
    L11:
        r3.webViewStyle = r0;
        return;
    L13:
        return;
    L7:
        r3 = this.e;
        if (r3 == null) goto L14;
        r0 = WebViewStyle.WEB_PANEL;
        goto L11
    }

    public final void g() {
        this.f = null;
        this.b.destroy();
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.tools.actweb.data.a h() {
        return this.a;
    }

    @NotNull
    public final IWebPanelManager j() {
        return this.b;
    }

    public final void k() {
        String r0 = i();
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L7:
        this.f = new C2363a(this);
        ((i0) ServiceManagerProxy.getService(i0.class)).oe(r0, this.f);
        return;
    L5:
        if (h.P(r0, "http", false, 2, null) == false) goto L7;
        e(r0);
    }

    public final void l() {
        this.b.onHidden();
    }

    public final void m() {
        if (this.d == true) goto L5;
        n();
    L5:
        this.b.onShown();
    }
}
