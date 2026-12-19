package com.yy.hiyo.gamelist.main.h5tab;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.gamelist.base.service.GameTabData;
import com.yy.hiyo.gamelist.main.h;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class d extends YYFrameLayout implements h {

    @NotNull
    private final com.yy.hiyo.gamelist.base.service.e a;

    @Nullable
    private com.yy.hiyo.gamelist.databinding.b b;

    @NotNull
    private com.yy.hiyo.gamelist.base.service.d.b c;
    private boolean d;

    @Nullable
    private e f;
    private boolean g;
    private int h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    public static final class a implements com.yy.appbase.service.web.d {
        a() {
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void a() {
            com.yy.appbase.service.web.c.a(this);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void onRefreshComplete(String r1, String r2) {
            com.yy.appbase.service.web.c.b(this, r1, r2);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void showNetError(String r1, int r2, String r3, String r4) {
            com.yy.appbase.service.web.c.c(this, r1, r2, r3, r4);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ d a;

        public b(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.lc(this.a).d(((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M());
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ d a;
        final /* synthetic */ List b;

        public c(d r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.l("HomeGameTab.H5TabPage", "preloadGames", new Object[0]);
            if (d.mc(this.a).f() == false) goto L7;
            ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).CI(this.b, GameDownloadInfo.DownloadType.no_pause);
            return;
        }
    }

    public d(@NotNull com.yy.hiyo.gamelist.base.service.e r2, @NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r2, "tabItem");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.a = r2;
        this.c = new com.yy.hiyo.gamelist.base.service.d.b("", r.m());
        this.g = true;
        this.i = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ void gc(d r0, String r1, View r2) {
        wc(r0, r1, r2);
    }

    private final com.yy.hiyo.gamelist.databinding.b getViewBinding() {
        com.yy.hiyo.gamelist.databinding.b r1 = this.b;
        if (r1 == null) goto L6;
        Intrinsics.e(r1);
        return r1;
    L6:
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r3 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        com.yy.hiyo.gamelist.databinding.b r0 = com.yy.hiyo.gamelist.databinding.b.c(r3, this, true);     // Catch: Exception -> L9
    L11:
        this.b = r0;
        Intrinsics.e(r0);
        ViewGroup.LayoutParams r4 = r0.b().getLayoutParams();
        r4.height = this.h;
        com.yy.hiyo.gamelist.databinding.b r5 = this.b;
        Intrinsics.e(r5);
        r5.b.setWebViewHeight(this.h);
        com.yy.hiyo.gamelist.databinding.b r6 = this.b;
        Intrinsics.e(r6);
        WebTabPage r7 = r6.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding!!.webview");
        this.f = new e(r7);
        com.yy.hiyo.gamelist.databinding.b r8 = this.b;
        if (r8 == null) goto L16;
        WebTabPage r9 = r8.b;
        if (r9 == null) goto L16;
        r9.setWebPageCallback(new a());
    L16:
        com.yy.hiyo.gamelist.databinding.b r10 = this.b;
        Intrinsics.e(r10);
        return r10;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r11 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r0 = com.yy.hiyo.gamelist.databinding.b.c(r11, this, true);
        goto L11
    }

    public static /* synthetic */ void hc(d r0, String r1, int r2) {
        qc(r0, r1, r2);
    }

    public static /* synthetic */ void jc(d r0, String r1) {
        uc(r0, r1);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a lc(d r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.base.service.e mc(d r0) {
        return r0.a;
    }

    @KvoMethodAnnotation(name = "switchToTab", sourceClass = GameTabData.class, thread = 1)
    private final void onSwitchTabEvent(com.yy.base.event.kvo.b r4) {
        com.yy.hiyo.gamelist.base.service.c r5 = ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().getSwitchToTab();
        if (r5 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(r5.b().d(), this.a.d()) == true) goto L7;
        return;
    L7:
        if (this.c.b().length() <= 0) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L15;
        m.l("HomeGameTab.H5TabPage", "onSwitchTabEvent: $" + r5, new Object[0]);
        pc(false);
        return;
    L15:
        return;
    L9:
        r0 = false;
        goto L10
    }

    private final void pc(boolean r9) {
        com.yy.hiyo.gamelist.base.service.c r0 = ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().getSwitchToTab();
        if (r0 == null) goto L5;
        String r1 = r0.a();
    L6:
        String r2 = "";
        if (r1 != null) goto L9;
        r1 = "";
    L9:
        String r3 = Uri.decode(r1);
        String r4 = getViewBinding().b.getOriginUrl();
        if (r4 != null) goto L12;
        r4 = "";
    L12:
        Intrinsics.checkNotNullExpressionValue(r3, "h5Param");
        boolean r5 = !kotlin.text.h.U(r4, r3, false, 2, null);
        m.l("HomeGameTab.H5TabPage", "loadH5: isTabSwitch " + r9 + ", isLoaded " + this.d + ", " + this.c + ",, h5Param " + r3 + ", isH5ParamChanged " + r5, new Object[0]);
        if (this.d == false) goto L16;
        if (r5 == true) goto L16;
        return;
    L16:
        if (this.c.b().length() <= 0) goto L18;
        boolean r10 = true;
    L19:
        if (r10 == false) goto L32;
        this.d = true;
        StringBuilder r11 = new StringBuilder();
        r11.append(t1.a(t1.a(this.c.b(), "first_ent_type", "12"), "second_ent_type", this.a.d()));
        if (r3.length() <= 0) goto L23;
        boolean r6 = true;
    L24:
        if (r6 == false) goto L26;
        r2 = '&' + r3;
    L26:
        r11.append(r2);
        final String r12 = r11.toString();
        m.l("HomeGameTab.H5TabPage", "loadH5: loadUrl " + r12, new Object[0]);
        getViewBinding().b.pc(this.a, r12);
        if ((!this.c.a().isEmpty()) == false) goto L29;
        xc(this.c.a());
    L29:
        getViewBinding().b.setRequestCallback(new com.yy.hiyo.gamelist.main.h5tab.a(this, r12));
        getViewBinding().b.setNoDataCallback(new com.yy.hiyo.gamelist.main.h5tab.b(this, r12));
        getViewBinding().b.setOnStatusClickListener(new com.yy.hiyo.gamelist.main.h5tab.c(this, r12));
        return;
    L23:
        r6 = false;
        goto L24
    L32:
        return;
    L18:
        r10 = false;
        goto L19
    L5:
        r1 = null;
        goto L6
    }

    private static final void qc(d r0, String r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$url");
        r0.getViewBinding().b.pc(r0.a, r1);
    }

    private static final void uc(d r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$url");
        r1.getViewBinding().b.pc(r1.a, r2);
    }

    private static final void wc(d r0, String r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$url");
        r0.getViewBinding().b.pc(r0.a, r1);
    }

    private final void xc(List<String> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(this, r5), 10000, r0.a());
    }

    @Override // com.yy.hiyo.gamelist.main.h
    @NotNull
    public View getView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        if (getMeasuredHeight() <= 0) goto L6;
        this.h = getMeasuredHeight() - w0.d(40);
        return;
    }

    @Override // com.yy.hiyo.gamelist.main.h
    public void onTabHide(boolean r2) {
        getViewBinding().b.onPause();
        e r3 = this.f;
        if (r3 == null) goto L5;
        r3.b();
    L5:
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Ou("webView");
    }

    @Override // com.yy.hiyo.gamelist.main.h
    public void onTabShow(boolean r5) {
        m.l("HomeGameTab.H5TabPage", "onTabShow: " + this.a + ", isTabSwitch " + r5, new Object[0]);
        if (this.g == true) goto L5;
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).on("webView");
    L5:
        this.g = false;
        pc(r5);
        getViewBinding().b.onResume();
        e r6 = this.f;
        if (r6 == null) goto L8;
        r6.c();
    L8:
        u.X(new b(this), 0);
        com.yy.hiyo.gamelist.main.hiido.a.a.f(this.a);
    }

    @Override // com.yy.hiyo.gamelist.main.h
    public void setData(@NotNull com.yy.hiyo.gamelist.base.service.e r4) {
        Intrinsics.checkNotNullParameter(r4, "tabItem");
        m.l("HomeGameTab.H5TabPage", "setData: " + r4, new Object[0]);
        com.yy.hiyo.gamelist.base.service.d r5 = r4.a();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.gamelist.base.service.TabContent.H5");
        this.c = (com.yy.hiyo.gamelist.base.service.d.b) r5;
    }
}
