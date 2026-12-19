package com.yy.hiyo.tools.revenue.adremove;

import android.text.TextUtils;
import com.hgrouter.HgRouter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.i0;
import com.yy.webservice.WebEnvSettings;
import com.yy.webservice.WebViewStyle;
import com.yy.webservice.webpanel.IWebPanelManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    @NotNull
    private final String a;

    @NotNull
    private final IWebPanelManager b;
    private volatile boolean c;

    @Nullable
    private WebEnvSettings d;

    @Nullable
    private com.yy.hiyo.channel.base.js.a e;

    public static final class a implements com.yy.hiyo.channel.base.js.a {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.js.a
        public void a(@Nullable WebEnvSettings r2) {
            if (r2 != null) goto L4;
            f r3 = this.a;
            f.a(r3, f.c(r3));
            return;
        L4:
            f.d(this.a, r2);
            WebEnvSettings r4 = f.b(this.a);
            Intrinsics.e(r4);
            r4.webViewStyle = WebViewStyle.WEB_PANEL;
            IWebPanelManager r5 = this.a.g();
            WebEnvSettings r0 = f.b(this.a);
            Intrinsics.e(r0);
            r5.loadUrl(r0);
        }
    }

    public f(@NotNull String r2, @NotNull IWebPanelManager r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "webPanelManager");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ void a(f r0, String r1) {
        r0.e(r1);
    }

    public static final /* synthetic */ WebEnvSettings b(f r0) {
        return r0.d;
    }

    public static final /* synthetic */ String c(f r0) {
        return r0.f();
    }

    public static final /* synthetic */ void d(f r0, WebEnvSettings r1) {
        r0.d = r1;
    }

    private final void e(String r2) {
        WebEnvSettings r0 = WebEnvSettings.obtain();
        this.d = r0;
        if (r0 == null) goto L6;
        r0.url = r2;
        r0.webViewBackgroundColor = 0;
        IWebPanelManager r3 = this.b;
        Intrinsics.e(r0);
        r3.loadUrl(r0);
        return;
    }

    private final String f() {
        return this.a;
    }

    private final void j() {
        if (this.c == false) goto L5;
        return;
    L5:
        this.c = true;
        h();
    }

    @NotNull
    public final IWebPanelManager g() {
        return this.b;
    }

    public final void h() {
        String r0 = f();
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L7:
        this.e = new a(this);
        i0 r1 = (i0) HgRouter.g(i0.class);
        if (r1 == null) goto L12;
        r1.oe(r0, this.e);
        return;
    L12:
        return;
    L5:
        if (kotlin.text.h.P(r0, "http", false, 2, null) == false) goto L7;
        e(r0);
    }

    public final void i() {
        if (this.c == true) goto L5;
        j();
    L5:
        this.b.onShown();
    }
}
