package com.yy.appbase.ui.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.webservice.webwindow.webview.base.YYWebView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final String a;
    private final boolean b;
    private final boolean c;

    @Nullable
    private com.yy.appbase.service.web.a d;
    private com.yy.appbase.service.web.e f;

    public static final class a extends com.yy.appbase.service.web.e {
        final /* synthetic */ Dialog a;

        a(Dialog r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.b
        @Nullable
        public Activity getActivity() {
            Context r0 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "dialog.context");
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

    public k(@NotNull String r2, boolean r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ k(String r1, boolean r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = true;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = false;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void b(k r0, Dialog r1, View r2) {
        f(r0, r1, r2);
    }

    public static /* synthetic */ void c(Dialog r0, View r1) {
        d(r0, r1);
    }

    private static final void d(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    private static final void e(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    private static final void f(k r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$dialog");
        if (r0.b == false) goto L6;
        r1.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.P0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r6) {
        Intrinsics.checkNotNullParameter(r6, "dialog");
        this.f = new a(r6);
        r6.setCancelable(this.b);
        r6.setCanceledOnTouchOutside(this.b);
        Window r0 = r6.getWindow();
        if (r0 == null) goto L26;
        r0.setContentView(R.layout.layout_webview_explain_dialog);
        r0.setLayout(-1, w0.f() - StatusBarManager.INSTANCE.getStatusBarHeight(com.yy.base.g.b));
        View r1 = r0.findViewById(R.id.closeBtn);
        if (this.c == false) goto L7;
        int r2 = 0;
    L8:
        r1.setVisibility(r2);
        r1.setOnClickListener(new h(r6));
        r0.findViewById(R.id.okBtn).setOnClickListener(new i(r6));
        r0.findViewById(R.id.dialog_container).setOnClickListener(new j(this, r6));
        YYWebView r7 = (YYWebView) r0.findViewById(R.id.webview);
        com.yy.appbase.service.c0 r3 = ServiceManagerProxy.d();
        com.yy.appbase.service.web.a r4 = null;
        com.yy.appbase.service.web.e r5 = null;
        r4 = null;
        if (r3 == null) goto L17;
        com.yy.appbase.service.h0 r8 = (com.yy.appbase.service.h0) r3.U(com.yy.appbase.service.h0.class);
        if (r8 == null) goto L17;
        com.yy.appbase.service.web.e r9 = this.f;
        if (r9 != null) goto L15;
        Intrinsics.x("mWebManagerCallBack");
    L16:
        r4 = r8.ku(r5, r7);
        goto L17
    L15:
        r5 = r9;
    L17:
        this.d = r4;
        if (r4 == null) goto L20;
        r4.onResume();
    L20:
        if (r7 == null) goto L22;
        r7.setBackgroundColor(x0.b(R.color.transparent));
    L22:
        com.yy.appbase.service.web.a r10 = this.d;
        if (r10 == null) goto L27;
        r10.loadUrl(this.a);
        return;
    L27:
        return;
    L7:
        r2 = 8;
        goto L8
    }
}
