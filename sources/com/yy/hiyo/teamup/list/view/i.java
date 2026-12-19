package com.yy.hiyo.teamup.list.view;

import android.app.Dialog;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class i implements com.yy.framework.core.ui.dialog.frame.f {
    public YYImageView a;
    public YYTextView b;
    public YYTextView c;
    public YYImageView d;
    public Dialog f;

    public i() {
    }

    public static /* synthetic */ void a(i r0, String r1, Boolean r2, View r3) {
        q(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        i(r0, r1);
    }

    private final WebEnvSettings f(String r4) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webWindowAnimator = true;
        r0.hideLastWindow = false;
        r0.url = r4;
        return r0;
    }

    private static final void i(Dialog r0, View r1) {
        r0.dismiss();
    }

    private static final void q(i r1, String r2, Boolean r3, View r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$url");
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L7;
        h0 r6 = (h0) r5.U(h0.class);
        if (r6 == null) goto L7;
        r6.loadUrl(r1.f(r2));
    L7:
        r1.g().dismiss();
        com.yy.hiyo.teamup.list.o.a.v(r3);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @NotNull
    public final YYTextView c() {
        YYTextView r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("btn");
        return null;
    }

    @NotNull
    public final YYImageView d() {
        YYImageView r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("closedBtn");
        return null;
    }

    @NotNull
    public final YYImageView e() {
        YYImageView r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("dialogIv");
        return null;
    }

    @NotNull
    public final Dialog g() {
        Dialog r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mDialog");
        return null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.S0;
    }

    @NotNull
    public final YYTextView h() {
        YYTextView r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("title");
        return null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        Intrinsics.e(r3);
        o(r3);
        r3.setContentView(R.layout.team_up_activity_dialog);
        View r0 = r3.findViewById(R.id.iv_dialog);
        Intrinsics.checkNotNullExpressionValue(r0, "dialog.findViewById(R.id.iv_dialog)");
        n((YYImageView) r0);
        View r1 = r3.findViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.findViewById(R.id.tv_title)");
        r((YYTextView) r1);
        View r2 = r3.findViewById(R.id.tvBtn);
        Intrinsics.checkNotNullExpressionValue(r2, "dialog.findViewById(R.id.tvBtn)");
        k((YYTextView) r2);
        View r4 = r3.findViewById(R.id.icon_close);
        Intrinsics.checkNotNullExpressionValue(r4, "dialog.findViewById(R.id.icon_close)");
        m((YYImageView) r4);
        d().setOnClickListener(new h(r3));
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        com.yy.base.imageloader.g.Q(e(), r2);
    }

    public final void k(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        c().setText(r2);
    }

    public final void m(@NotNull YYImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void n(@NotNull YYImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void o(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void p(@NotNull final String r3, @Nullable final Boolean r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        c().setOnClickListener(new g(this, r3, r4));
    }

    public final void r(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        h().setText(r2);
    }

    public final void t(@Nullable Boolean r2) {
        g().show();
        com.yy.hiyo.teamup.list.o.a.w(r2);
    }
}
