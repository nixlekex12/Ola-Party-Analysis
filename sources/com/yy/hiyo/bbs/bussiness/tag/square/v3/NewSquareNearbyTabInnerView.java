package com.yy.hiyo.bbs.bussiness.tag.square.v3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.m;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.base.PublishPostGuideView;
import com.yy.hiyo.bbs.base.n;
import com.yy.hiyo.bbs.base.p;
import com.yy.hiyo.bbs.bussiness.tag.bean.o;
import com.yy.hiyo.bbs.bussiness.tag.square.c1;
import com.yy.hiyo.bbs.bussiness.tag.square.s0;
import com.yy.hiyo.bbs.databinding.q1;
import com.yy.hiyo.bbs.h1;
import com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.PostGuideInfoClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class NewSquareNearbyTabInnerView extends YYFrameLayout implements n, m, t {

    @NotNull
    public static final b j = null;

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final SquareNearbyTopicTypeView b;

    @NotNull
    private final c1 c;

    @NotNull
    private final s0 d;

    @NotNull
    private final q1 f;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.square.v3.header.d g;

    @NotNull
    private final p h;
    private int i;

    public static final class a implements HomeNestedScrollView.a {
        final /* synthetic */ NewSquareNearbyTabInnerView a;

        a(NewSquareNearbyTabInnerView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
        public void Na(boolean r1) {
            HomeNestedScrollView.a.C1494a.a(this, r1);
        }

        @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
        public void c5(boolean r2) {
            SmartRefreshLayout r0 = NewSquareNearbyTabInnerView.pc(this.a).f;
            if (r0 == null) goto L7;
            r0.L(r2);
            return;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ NewSquareNearbyTabInnerView a;

        public c(NewSquareNearbyTabInnerView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NewSquareNearbyTabInnerView.qc(this.a).getLifecycle().a(this.a);
        }
    }

    static {
        j = new b(null);
    }

    public NewSquareNearbyTabInnerView(@NotNull com.yy.hiyo.mvp.base.h r7, @NotNull SquareNearbyTopicTypeView r8, @NotNull c1 r9, @NotNull s0 r10) {
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        Intrinsics.checkNotNullParameter(r8, "squareTabView");
        Intrinsics.checkNotNullParameter(r9, "repository");
        Intrinsics.checkNotNullParameter(r10, "guideRepository");
        super(r7.getContext());
        this.a = r7;
        this.b = r8;
        this.c = r9;
        this.d = r10;
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        q1 r13 = q1.c(r12, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, Lay…yTabViewBinding::inflate)");
        this.f = r13;
        com.yy.hiyo.bbs.bussiness.tag.square.v3.header.d r14 = new com.yy.hiyo.bbs.bussiness.tag.square.v3.header.d();
        this.g = r14;
        p r15 = new p(false);
        this.h = r15;
        PageSpeedMonitor r1 = PageSpeedMonitor.a;
        r1.b("friend_square");
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L10;
        r3.d(com.yy.hiyo.voice.base.voiceprogressbar.b.class, new e(this));
    L10:
        YYPlaceHolderView r4 = r13.d;
        SquareNearbyTopicTypeView r5 = this.b;
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.View");
        r4.c(r5);
        r14.b(this.a);
        YYRecyclerView r6 = r13.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.headerRecyclerView");
        r6.setAdapter(r14.a(r6));
        r13.g.setOuterCallback(new a(this));
        r13.f.T(new f(this));
        r15.b(this);
        this.b.setOnRefreshEnd(new AnonymousClass4(this));
        u.X(new c(this), 0);
        r1.a("friend_square");
        com.yy.appbase.recommend.base.a.C0758a.e(this, false, 1, null);
        xc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r16 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r13 = q1.c(r16, this, true);
        goto L7
    }

    private final void Ac() {
        d1.s(getContext());
        String r0 = "comeInSquareUser-" + com.yy.appbase.account.b.n();
        int r1 = d1.k(r0) + 1;
        if (r1 < 3) goto L5;
        z r2 = z.i();
        int r3 = a1.a.q();
    L6:
        r2.l(y.a(r3));
        d1.w(r0, r1);
        return;
    L5:
        r2 = z.i();
        r3 = a1.a.p();
        goto L6
    }

    private final void Bc(o r7, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.c r8, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.b r9, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.e r10) {
        boolean r1 = false;
        com.yy.base.logger.m.l("SquareTabViewV3", "setHeadData " + r7 + ", " + r8 + ", " + r9, new Object[0]);
        if (this.g.d() == false) goto L12;
        this.g.b(this.a);
        YYRecyclerView r0 = this.f.c;
        com.yy.hiyo.bbs.bussiness.tag.square.v3.header.d r4 = this.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.headerRecyclerView");
        r0.setAdapter(r4.a(r0));
        com.yy.hiyo.bbs.bussiness.tag.square.v3.header.d r2 = this.g;
        YYRecyclerView r5 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.headerRecyclerView");
        if (r8.a() == true) goto L7;
    L9:
        boolean r6 = false;
    L10:
        r2.c(r5, r6);
        goto L12
    L7:
        if (r9.a() == false) goto L9;
        r6 = true;
    L12:
        if (this.f.c.getLayoutManager() != null) goto L19;
        com.yy.hiyo.bbs.bussiness.tag.square.v3.header.d r3 = this.g;
        YYRecyclerView r11 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.headerRecyclerView");
        if (r8.a() == true) goto L16;
    L18:
        r3.c(r11, r1);
        goto L19
    L16:
        if (r9.a() == false) goto L18;
        r1 = true;
    L19:
        this.g.g(r7, r8, r9, r10);
    }

    private final void Cc() {
        if (this.d.a().f() == null) goto L6;
        PostToolGuideView r0 = this.f.i;
        PostGuideInfoClient r1 = this.d.a().f();
        Intrinsics.e(r1);
        r0.setData(r1);
        return;
    }

    public static /* synthetic */ void gc(NewSquareNearbyTabInnerView r0, com.yy.hiyo.voice.base.voiceprogressbar.b r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void hc(NewSquareNearbyTabInnerView r0, com.scwang.smartrefresh.layout.api.i r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void jc(NewSquareNearbyTabInnerView r0, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a r1) {
        wc(r0, r1);
    }

    private static final void lc(NewSquareNearbyTabInnerView r8, com.yy.hiyo.voice.base.voiceprogressbar.b r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r8.f.j == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r9, "it");
        YYPlaceHolderView r3 = r8.f.j;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.progressHolder");
        com.yy.hiyo.voice.base.voiceprogressbar.b.a.a(r9, 5, r3, false, null, 12, null);
        return;
    }

    private static final void mc(NewSquareNearbyTabInnerView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.refreshData(true);
        r1.xc();
        z.i().l(y.a(a0.X));
    }

    public static final /* synthetic */ q1 pc(NewSquareNearbyTabInnerView r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.mvp.base.h qc(NewSquareNearbyTabInnerView r0) {
        return r0.a;
    }

    public static final /* synthetic */ p uc(NewSquareNearbyTabInnerView r0) {
        return r0.h;
    }

    private static final void wc(NewSquareNearbyTabInnerView r4, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 == null) goto L5;
        r4.Bc(r5.c(), new com.yy.hiyo.bbs.bussiness.tag.square.v3.header.c(r5.b()), new com.yy.hiyo.bbs.bussiness.tag.square.v3.header.b(r5.a()), r5.d());
    L5:
        r4.Cc();
    }

    private final void xc() {
        this.d.b();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        super.dispatchDraw(r2);
        PageSpeedMonitor.a.c("friend_square");
    }

    @Override // com.yy.hiyo.bbs.base.n
    @Nullable
    public com.yy.hiyo.bbs.base.bean.a1 getCurrTopic() {
        return this.b.getCurrTopic();
    }

    @NotNull
    public final SquareNearbyTopicTypeView getSquareTabView() {
        return this.b;
    }

    @Override // com.yy.appbase.recommend.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(int r2) {
        this.b.loadMore(r2);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        Intrinsics.e(r3);
        Object r0 = r3.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (com.yy.framework.core.e.e != r3.a) goto L9;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
        ((Boolean) r0).booleanValue();
        this.i++;
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onAttach(boolean r4) {
        this.c.p().j(this.a.G2(), new d(this));
        this.b.onAttach(r4);
        z.i().p(com.yy.framework.core.e.e, this);
        Ac();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onDetach() {
        z.i().t(com.yy.framework.core.e.e, this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageHide() {
        this.b.onPageHide();
        z.i().l(y.a(a1.a.o()));
        PublishPostGuideView r0 = this.f.h;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShow() {
        this.b.onPageShow();
        if (this.i != 2) goto L6;
        this.i = 0;
        Ac();
    L6:
        if (this.f.g.r() == false) goto L8;
        this.g.f();
        return;
    L8:
        this.g.e();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShown() {
        this.b.onPageShown();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void publishPost(@Nullable Object r4) {
        n.a.d(this, r4);
        if ((r4 instanceof h1) == true) goto L5;
        return;
    L5:
        if (((h1) r4).c() != 2) goto L15;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "share_panel_show").p("share_source", "9");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"200368….put(\"share_source\", \"9\")");
        com.yy.appbase.extensions.e.b(r0);
        PublishPostGuideView r1 = this.f.h;
        if (r1 == null) goto L9;
        r1.D3(r4, 32);
    L9:
        PublishPostGuideView r5 = this.f.h;
        if (r5 == null) goto L16;
        r5.setVisibility(8);
        return;
    L16:
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshData(boolean r2) {
        this.b.refreshData(r2);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshTabPage() {
        this.b.refreshTabPage();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r2, boolean r3) {
        this.b.scrollTopRefresh(r2, r3);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.b.setRefreshCallback(r2);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setSource(int r2) {
        this.b.setSource(r2);
    }

    @Override // com.yy.hiyo.bbs.base.n
    public void setSquareToTargetTopicTab(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "topicId");
        this.b.setSquareToTargetTopicTab(r2);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setUpdateText(@Nullable String r2) {
        this.b.setUpdateText(r2);
    }
}
