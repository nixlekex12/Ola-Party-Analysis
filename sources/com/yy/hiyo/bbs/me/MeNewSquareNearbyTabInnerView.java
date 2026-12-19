package com.yy.hiyo.bbs.me;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.bbs.a1;
import com.yy.hiyo.bbs.base.PublishPostGuideView;
import com.yy.hiyo.bbs.bussiness.tag.square.s0;
import com.yy.hiyo.bbs.databinding.q1;
import com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class MeNewSquareNearbyTabInnerView extends YYFrameLayout implements com.yy.framework.core.t {

    @NotNull
    public static final b i = null;

    @NotNull
    private final MeSquareNearbyTopicTypeView a;

    @NotNull
    private final n b;

    @NotNull
    private final s0 c;

    @NotNull
    private final q1 d;

    @NotNull
    private final MeHeaderHelper f;

    @NotNull
    private final com.yy.hiyo.bbs.base.p g;
    private int h;

    public static final class a implements HomeNestedScrollView.a {
        final /* synthetic */ MeNewSquareNearbyTabInnerView a;

        a(MeNewSquareNearbyTabInnerView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
        public void Na(boolean r1) {
            HomeNestedScrollView.a.C1494a.a(this, r1);
        }

        @Override // com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView.a
        public void c5(boolean r2) {
            SmartRefreshLayout r0 = MeNewSquareNearbyTabInnerView.pc(this.a).f;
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

    static {
        i = new b(null);
    }

    public MeNewSquareNearbyTabInnerView(@NotNull Context r6, @NotNull MeSquareNearbyTopicTypeView r7, @NotNull n r8, @NotNull s0 r9) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "squareTabView");
        Intrinsics.checkNotNullParameter(r8, "repository");
        Intrinsics.checkNotNullParameter(r9, "guideRepository");
        super(r6);
        this.a = r7;
        this.b = r8;
        this.c = r9;
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r11 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");     // Catch: Exception -> L5
        q1 r12 = q1.c(r11, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(this, Lay…yTabViewBinding::inflate)");
        this.d = r12;
        MeHeaderHelper r13 = new MeHeaderHelper();
        this.f = r13;
        com.yy.hiyo.bbs.base.p r14 = new com.yy.hiyo.bbs.base.p(false);
        this.g = r14;
        PageSpeedMonitor r0 = PageSpeedMonitor.a;
        r0.b("friend_square");
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L10;
        r2.d(com.yy.hiyo.voice.base.voiceprogressbar.b.class, new h(this));
    L10:
        YYPlaceHolderView r3 = r12.d;
        MeSquareNearbyTopicTypeView r4 = this.a;
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.View");
        r3.c(r4);
        YYRecyclerView r5 = r12.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.headerRecyclerView");
        r5.setAdapter(r13.c(r5));
        r12.g.setOuterCallback(new a(this));
        r12.f.T(new i(this));
        r14.b(this);
        this.a.setOnRefreshEnd(new AnonymousClass4(this));
        r0.a("friend_square");
        this.a.refreshData(false);
        this.c.b();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r15 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");
        r12 = q1.c(r15, this, true);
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

    private final void Bc(com.yy.hiyo.bbs.bussiness.tag.bean.o r3, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.c r4, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.b r5, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.e r6) {
        com.yy.base.logger.m.l("SquareTabViewV3", "setHeadData " + r3 + ", " + r4 + ", " + r5, new Object[0]);
        if (this.d.c.getLayoutManager() != null) goto L5;
        MeHeaderHelper r7 = this.f;
        YYRecyclerView r8 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.headerRecyclerView");
        r7.e(r8);
    L5:
        this.f.g(r6);
    }

    public static /* synthetic */ void gc(MeNewSquareNearbyTabInnerView r0, com.yy.hiyo.voice.base.voiceprogressbar.b r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void hc(Function1 r0, Object r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void jc(MeNewSquareNearbyTabInnerView r0, com.scwang.smartrefresh.layout.api.i r1) {
        mc(r0, r1);
    }

    private static final void lc(MeNewSquareNearbyTabInnerView r8, com.yy.hiyo.voice.base.voiceprogressbar.b r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r8.d.j == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r9, "it");
        YYPlaceHolderView r3 = r8.d.j;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.progressHolder");
        com.yy.hiyo.voice.base.voiceprogressbar.b.a.a(r9, 5, r3, false, null, 12, null);
        return;
    }

    private static final void mc(MeNewSquareNearbyTabInnerView r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.a.refreshData(true);
        r1.c.b();
        z.i().l(y.a(a0.X));
    }

    public static final /* synthetic */ q1 pc(MeNewSquareNearbyTabInnerView r0) {
        return r0.d;
    }

    public static final /* synthetic */ s0 qc(MeNewSquareNearbyTabInnerView r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.p uc(MeNewSquareNearbyTabInnerView r0) {
        return r0.g;
    }

    public static final /* synthetic */ void wc(MeNewSquareNearbyTabInnerView r0, com.yy.hiyo.bbs.bussiness.tag.bean.o r1, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.c r2, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.b r3, com.yy.hiyo.bbs.bussiness.tag.square.v3.header.e r4) {
        r0.Bc(r1, r2, r3, r4);
    }

    private static final void xc(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        super.dispatchDraw(r2);
        PageSpeedMonitor.a.c("friend_square");
    }

    @NotNull
    public final MeSquareNearbyTopicTypeView getSquareTabView() {
        return this.a;
    }

    @NotNull
    public final View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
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
        this.h++;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.appbase.safelivedata.a<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a> r0 = this.b.p();
        final Function1<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, Unit> r1 = new AnonymousClass1(this);
        r0.k(new g(r1));
        this.a.onAttach();
        z.i().p(com.yy.framework.core.e.e, this);
        Ac();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z.i().t(com.yy.framework.core.e.e, this);
    }

    public final void onPageHide() {
        this.a.onPageHide();
        z.i().l(y.a(a1.a.o()));
        PublishPostGuideView r0 = this.d.h;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    public final void onPageShow() {
        this.a.onPageShow();
        if (this.h != 2) goto L6;
        this.h = 0;
        Ac();
    L6:
        if (this.d.g.r() == false) goto L9;
        this.f.f();
        return;
    }
}
