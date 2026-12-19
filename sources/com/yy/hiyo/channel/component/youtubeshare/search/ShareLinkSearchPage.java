package com.yy.hiyo.channel.component.youtubeshare.search;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebChromeClient;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.databinding.p4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ShareLinkSearchPage extends YYFrameLayout implements SearchWebViewPage.b {

    @NotNull
    public static final a g = null;
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final p4 c;

    @Nullable
    private View d;

    @Nullable
    private b f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void onBackPress();

        void y4(@NotNull String r1);
    }

    static {
        g = new a(null);
    }

    public ShareLinkSearchPage(@NotNull Context r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
        super(r4);
        this.a = r5;
        this.b = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        p4 r9 = p4.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…archPageBinding::inflate)");
        this.c = r9;
        wc();
        uc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = p4.c(r10, this, true);
        goto L7
    }

    private static final void Ac(ShareLinkSearchPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045757").p("function_id", "share_u_like_next_page_click").p("user_role", String.valueOf(r2.a)));
        r2.c.k.pc();
    }

    private static final void Bc(ShareLinkSearchPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045757").p("function_id", "share_u_like_reflash_click").p("user_role", String.valueOf(r2.a)));
        r2.c.k.qc();
    }

    private static final void Cc(ShareLinkSearchPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045757").p("function_id", "share_u_like_more_click").p("user_role", String.valueOf(r2.a)));
        r2.Ic();
    }

    private static final void Ec(ShareLinkSearchPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.f;
        if (r2 == null) goto L6;
        r2.y4(r0.c.k.getUrl());
        return;
    }

    private static final void Fc(ShareLinkSearchPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.f;
        if (r2 == null) goto L6;
        r2.onBackPress();
        return;
    }

    private final void Ic() {
        if ((getContext() instanceof FragmentActivity) == false) goto L6;
        Context r0 = getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager r1 = ((FragmentActivity) r0).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(r1, "context as FragmentActiv…y).supportFragmentManager");
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        c r3 = new c(r2, this.a);
        r3.g(new ShareLinkSearchPage$showMorePopupDialog$dialog$1$1(this));
        r3.show(r1, "ShareLinkSearchPage");
        return;
    }

    private final void Jc(String r5) {
        if (kotlin.text.h.U(r5, "watch?v=", false, 2, null) == false) goto L5;
        this.c.i.setVisibility(0);
        return;
    L5:
        this.c.i.setVisibility(8);
    }

    public static /* synthetic */ void gc(ShareLinkSearchPage r0, View r1) {
        Fc(r0, r1);
    }

    public static /* synthetic */ void hc(ShareLinkSearchPage r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void jc(ShareLinkSearchPage r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void lc(ShareLinkSearchPage r0, View r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void mc(ShareLinkSearchPage r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void pc(ShareLinkSearchPage r0, View r1) {
        Ec(r0, r1);
    }

    public static final /* synthetic */ p4 qc(ShareLinkSearchPage r0) {
        return r0.c;
    }

    private final void uc() {
        this.c.k.lc("", this.b);
    }

    private final void wc() {
        this.c.c.setOnClickListener(new e(this));
        this.c.f.setOnClickListener(new f(this));
        this.c.d.setOnClickListener(new g(this));
        this.c.g.setOnClickListener(new h(this));
        this.c.i.setOnClickListener(new i(this));
        this.c.h.setNavigationOnClickListener(new j(this));
        this.c.k.setPageAction(this);
    }

    private static final void xc(ShareLinkSearchPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045757").p("function_id", "share_u_like_previous_page_click").p("user_role", String.valueOf(r2.a)));
        r2.c.k.mc();
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage.b
    public void Ua(@Nullable String r4) {
        m.l("ShareLinkSearchPage", "onReceivedTitle title: " + r4, new Object[0]);
        if (CommonExtensionsKt.k(r4) == false) goto L6;
        this.c.h.setTitle(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage.b
    public void Vb(@Nullable String r1) {
        if (r1 == null) goto L5;
        Jc(r1);
        return;
    }

    @Nullable
    public final View getFullScreenView() {
        return this.d;
    }

    @Nullable
    public final b getShareLinkAction() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage.b
    public void onHideCustomView() {
        View r0 = this.d;
        if (r0 == null) goto L8;
        this.c.b.removeView(r0);
        this.c.b.setVisibility(8);
        if ((getContext() instanceof Activity) == false) goto L9;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        Activity r2 = (Activity) r1;
        com.yy.hiyo.channel.component.youtubeshare.g.a r3 = com.yy.hiyo.channel.component.youtubeshare.g.a;
        Window r4 = r2.getWindow();
        Intrinsics.checkNotNullExpressionValue(r4, "activity.window");
        r3.b(r4);
        r2.setRequestedOrientation(1);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage.b
    public void onShowCustomView(@NotNull View r4, @Nullable WebChromeClient.CustomViewCallback r5) {
        Intrinsics.checkNotNullParameter(r4, "view");
        if ((getContext() instanceof Activity) == false) goto L6;
        Context r6 = getContext();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.app.Activity");
        Activity r7 = (Activity) r6;
        this.d = r4;
        this.c.b.addView(r4, new ViewGroup.LayoutParams(-1, -1));
        this.c.b.setVisibility(0);
        com.yy.hiyo.channel.component.youtubeshare.g.a r8 = com.yy.hiyo.channel.component.youtubeshare.g.a;
        Window r1 = r7.getWindow();
        Intrinsics.checkNotNullExpressionValue(r1, "activity.window");
        r8.a(r1);
        r7.setRequestedOrientation(0);
        return;
    }

    public final void setFullScreenView(@Nullable View r1) {
        this.d = r1;
    }

    public final void setShareLinkAction(@Nullable b r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage.b
    public void ta(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        m.l("ShareLinkSearchPage", "onProgressChanged url: " + r4 + ", progress: " + r5, new Object[0]);
        if (r5 != 100) goto L6;
        Jc(r4);
        return;
    }
}
