package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.databinding.t0;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.business.mall.widget.NoSwipeAnimViewPager;
import com.duowan.hiyo.dress.innner.service.CollectTab;
import com.duowan.hiyo.dress.innner.service.DressMallCategoryData;
import com.duowan.hiyo.dress.innner.service.MallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressMallLayout extends YYRelativeLayout {

    @NotNull
    private final t0 a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @Nullable
    private IMallLayoutBehavior c;

    @NotNull
    private final n d;

    @NotNull
    private final a f;

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.mall.panels.c g;

    @Nullable
    private DressMallCategoryData h;
    private boolean i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.collect.guide.d l;

    @NotNull
    private final kotlin.j m;

    public static final class a implements Function2<Integer, Integer, Unit> {
        final /* synthetic */ DressMallLayout a;

        a(DressMallLayout r1) {
            this.a = r1;
        }

        public void a(int r2, int r3) {
            DressMallLayout.U(this.a).d(r2, r3);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, Integer r2) {
            a(r1.intValue(), r2.intValue());
            return Unit.a;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ DressMallLayout a;
        final /* synthetic */ List b;

        public b(DressMallLayout r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IMallLayoutBehavior r0 = this.a.getBehavior();
            if (r0 == null) goto L6;
            r0.p1(this.b);
            return;
        }
    }

    public static final class c implements com.duowan.hiyo.dress.innner.business.collect.guide.a {
        final /* synthetic */ DressMallLayout a;

        c(DressMallLayout r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.collect.guide.a
        public void a() {
            DressMallLayout.Y(this.a);
        }

        @Override // com.duowan.hiyo.dress.innner.business.collect.guide.a
        public void onDismiss() {
            com.duowan.hiyo.dress.innner.business.collect.guide.a.C0273a.a(this);
        }
    }

    public static final class d implements com.duowan.hiyo.dress.innner.business.collect.guide.a {
        final /* synthetic */ DressMallLayout a;

        d(DressMallLayout r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.collect.guide.a
        public void a() {
            com.duowan.hiyo.dress.innner.business.collect.guide.a.C0273a.b(this);
        }

        @Override // com.duowan.hiyo.dress.innner.business.collect.guide.a
        public void onDismiss() {
            DressMallLayout.W(this.a, null);
        }
    }

    @JvmOverloads
    public DressMallLayout(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        t0 r7 = t0.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ressMallBinding::inflate)");
        this.a = r7;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        n r0 = new n(r4);
        this.d = r0;
        a r8 = new a(this);
        this.f = r8;
        com.duowan.hiyo.dress.innner.business.mall.panels.c r2 = new com.duowan.hiyo.dress.innner.business.mall.panels.c(r8);
        this.g = r2;
        this.j = kotlin.k.b(new DressMallLayout$scrollTabTask$2(this));
        this.k = kotlin.k.b(new DressMallLayout$showCollectGuideTask$2(this));
        this.m = kotlin.k.b(DressMallLayout$mParamsParse$2.INSTANCE);
        setBackgroundResource(R.drawable.dress_mall_layout_bg);
        r7.d.setAdapter(r0);
        AdaptiveSlidingTabLayout r9 = r7.b;
        NoSwipeAnimViewPager r3 = r7.d;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.vpProductList");
        r9.setupViewPager(r3);
        r7.b.setTabAdapter(r2);
        r7.c.showLoading();
        setOnClickListener(new e());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = t0.b(r10, this);
        goto L7
    }

    public static /* synthetic */ void S(View r0) {
        T(r0);
    }

    private static final void T(View r0) {
    }

    public static final /* synthetic */ n U(DressMallLayout r0) {
        return r0.d;
    }

    public static final /* synthetic */ void V(DressMallLayout r0) {
        r0.d0();
    }

    public static final /* synthetic */ void W(DressMallLayout r0, com.duowan.hiyo.dress.innner.business.collect.guide.d r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void X(DressMallLayout r0) {
        r0.i0();
    }

    public static final /* synthetic */ void Y(DressMallLayout r0) {
        r0.j0();
    }

    private final void Z() {
        IMallLayoutBehavior r0 = this.c;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.e());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L9;
        return;
    L9:
        u.Y(getShowCollectGuideTask());
        u.X(getShowCollectGuideTask(), 500);
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final int b0(List<? extends TopMallTab> r4) {
        Iterator<? extends TopMallTab> r5 = r4.iterator();
        int r0 = 0;
    L4:
        if (r5.hasNext() == false) goto L9;
        TopMallTab r1 = r5.next();
        IMallLayoutBehavior r2 = this.c;
        Intrinsics.e(r2);
        if (r2.a().a(r1).getSelect().getSelected() == true) goto L13;
        r0 = r0 + 1;
        goto L4
    L13:
        return r0;
    L9:
        return -1;
    }

    private final void c0(List<? extends TopMallTab> r4) {
        IMallLayoutBehavior r0 = this.c;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.e());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L9;
    L12:
        this.a.b.setCurTabIdx(-1);
        this.g.h(r4);
        this.d.f(r4);
        this.a.b.f(false);
        return;
    L9:
        if (r4.size() > 1) goto L11;
        AdaptiveSlidingTabLayout r2 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.layoutTopTab");
        com.yy.weight.extensions.k.E(r2);
        goto L12
    L11:
        AdaptiveSlidingTabLayout r3 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.layoutTopTab");
        com.yy.weight.extensions.k.Y(r3);
        goto L12
    L5:
        r1 = null;
        goto L7
    }

    private final void d0() {
        if (((com.duowan.hiyo.dress.innner.business.send.services.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.send.services.b.class)).o1() == true) goto L13;
        IMallLayoutBehavior r0 = this.c;
        if (r0 == null) goto L7;
        Boolean r1 = Boolean.valueOf(r0.o1());
    L9:
        if (com.yy.appbase.extension.a.a(r1) == true) goto L14;
        ((com.duowan.hiyo.dress.innner.service.o) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.service.o.class)).c2(new com.duowan.hiyo.dress.base.bean.b(com.yy.appbase.account.b.n(), false, false, true, false, 22, null), new DressMallLayout$realCheckShowCollectGuideWindow$1(this));
        return;
    L14:
        return;
    L7:
        r1 = null;
        goto L9
    }

    private final int getDefaultSelectIndex() {
        IMallLayoutBehavior r0 = this.c;
        CollectTab r1 = null;
        if (r0 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r0.e());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L9;
        return 0;
    L9:
        DressMallCategoryData r3 = this.h;
        if (r3 == null) goto L12;
        r1 = r3.getCollectTab();
    L12:
        if (r1 != null) goto L14;
        return 1;
    L14:
        return 2;
    L5:
        r2 = null;
        goto L7
    }

    private final DressPageTabParamsParse getMParamsParse() {
        return (DressPageTabParamsParse) this.m.getValue();
    }

    private final Runnable getScrollTabTask() {
        return (Runnable) this.j.getValue();
    }

    private final Runnable getShowCollectGuideTask() {
        return (Runnable) this.k.getValue();
    }

    private final void h0(int r4, List<? extends TopMallTab> r5) {
        int r0 = this.a.d.getCurrentItem();
        int r1 = getDefaultSelectIndex();
        if (r1 > 0) goto L5;
    L7:
        if (r4 < 0) goto L9;
    L14:
        if (r4 < 0) goto L18;
        if (r0 != r4) goto L17;
    L16:
        this.f.a(r0, this.a.b.getCurTabIdx());
        return;
    L17:
        this.a.b.setCurrentTab(r4);
        return;
    L18:
        if (r1 < 0) goto L23;
    L19:
        this.a.b.setCurrentTab(r1);
        return;
    L23:
        return;
    L9:
        if ((r.k0(r5, r1) instanceof MallTab) == false) goto L11;
    L12:
        if (r0 != r1) goto L19;
    L11:
        if ((r.k0(r5, r1) instanceof CollectTab) == false) goto L14;
    L5:
        if (r1 < r5.size()) goto L7;
        r1 = r5.size() - 1;
        goto L7
    }

    private final void i0() {
        int r0 = this.a.d.getCurrentItem();
        if (r0 < 0) goto L24;
        List<TopMallTab> r1 = this.g.f();
        if (r1 == null) goto L7;
        int r2 = r1.size();
    L8:
        if (r0 <= r2) goto L10;
        return;
    L10:
        if (this.l != null) goto L29;
        View r3 = this.d.c(r0).getChildAt(0);
        l r4 = null;
        if (r3 != null) goto L15;
    L17:
        if (r4 == null) goto L26;
        k r5 = r4.getCurrentMallListPage();
        if (r5 == null) goto L27;
        com.duowan.hiyo.dress.innner.business.mall.panels.a r6 = r5.getCollectGuideItemHolder();
        if (r6 == null) goto L28;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        com.duowan.hiyo.dress.innner.business.collect.guide.d r8 = new com.duowan.hiyo.dress.innner.business.collect.guide.d(r7, false);
        this.l = r8;
        Intrinsics.e(r8);
        r8.f(r6.a());
        com.duowan.hiyo.dress.innner.business.collect.guide.d r9 = this.l;
        Intrinsics.e(r9);
        r9.e(new c(this));
        ((com.duowan.hiyo.dress.innner.service.o) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.service.o.class)).LN(true);
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L15:
        if ((r3 instanceof l) == false) goto L17;
        r4 = (l) r3;
        goto L17
    L29:
        return;
    L7:
        r2 = 0;
        goto L8
    }

    private final void j0() {
        List<TopMallTab> r0 = this.g.f();
        int r1 = -1;
        if (r0 == null) goto L14;
        int r2 = 0;
        Iterator<T> r3 = r0.iterator();
    L6:
        if (r3.hasNext() == false) goto L14;
        Object r4 = r3.next();
        int r5 = r2 + 1;
        if (r2 >= 0) goto L11;
        r.v();
    L11:
        if ((((TopMallTab) r4) instanceof CollectTab) == false) goto L13;
        r1 = r2;
    L13:
        r2 = r5;
    L14:
        if (r1 < 0) goto L23;
        com.duowan.hiyo.dress.innner.business.mall.panels.d r6 = this.g.e(r1);
        if (r6 != null) goto L18;
        return;
    L18:
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        com.duowan.hiyo.dress.innner.business.collect.guide.d r8 = new com.duowan.hiyo.dress.innner.business.collect.guide.d(r7, true);
        this.l = r8;
        Intrinsics.e(r8);
        r8.f(r6);
        com.duowan.hiyo.dress.innner.business.collect.guide.d r9 = this.l;
        Intrinsics.e(r9);
        r9.e(new d(this));
        return;
    }

    private final void k0(com.duowan.hiyo.dress.base.bean.g r4, List<? extends TopMallTab> r5) {
        u.Y(getScrollTabTask());
        if (this.c != null) goto L5;
    L7:
        StringBuilder r6 = new StringBuilder();
        r6.append("updateTabUiState error:");
        boolean r0 = true;
        if (this.c != null) goto L10;
        boolean r7 = true;
    L11:
        r6.append(r7);
        r6.append(", ");
        if (this.h == null) goto L15;
        r0 = false;
    L15:
        r6.append(r0);
        com.yy.base.logger.m.d("FTDress.DressMallLayout", r6.toString(), new Object[0]);
        return;
    L10:
        r7 = false;
        goto L11
    L5:
        if (this.h == null) goto L7;
        DressPageTabParamsParse r1 = getMParamsParse();
        DressMallCategoryData r2 = this.h;
        Intrinsics.e(r2);
        int r3 = r2.getCategory();
        IMallLayoutBehavior r8 = this.c;
        Intrinsics.e(r8);
        r1.a(r4, r3, r5, r8);
    }

    @KvoMethodAnnotation(name = "tabs", sourceClass = DressMallCategoryData.class, thread = 1)
    private final void onTabListLoaded(com.yy.base.event.kvo.b r6) {
        List<? extends TopMallTab> r0 = (List) r6.o();
        if (r0 != null) goto L5;
        return;
    L5:
        List r1 = (List) r6.p();
        DressMallCategoryData r2 = this.h;
        if (r2 != null) goto L8;
    L10:
        boolean r7 = false;
    L12:
        if (r7 == true) goto L15;
        com.yy.base.logger.m.l("FTDress.DressMallLayout", "onTabListLoaded notify no equal current", new Object[0]);
        return;
    L15:
        IMallLayoutBehavior r8 = this.c;
        if (r8 != null) goto L19;
        com.yy.base.logger.m.d("FTDress.DressMallLayout", "onTabListLoaded behavior is null", new Object[0]);
        return;
    L19:
        Intrinsics.e(r8);
        List<TopMallTab> r9 = r8.t1(r0);
        boolean r3 = Intrinsics.c(r1, r0);
        if ((!r9.isEmpty()) == false) goto L31;
        IMallLayoutBehavior r4 = this.c;
        Intrinsics.e(r4);
        com.duowan.hiyo.dress.base.bean.g r5 = r4.v1();
        if (r5 != null) goto L24;
    L30:
        this.a.c.hideAllStatus();
    L38:
        int r10 = b0(r9);
        n r11 = this.d;
        IMallLayoutBehavior r12 = this.c;
        Intrinsics.e(r12);
        r11.e(r12);
        com.duowan.hiyo.dress.innner.business.mall.panels.c r13 = this.g;
        IMallLayoutBehavior r14 = this.c;
        Intrinsics.e(r14);
        r13.g(r14);
        c0(r9);
        this.a.d.setOffscreenPageLimit(r9.size());
        h0(r10, r9);
        u.X(new b(this, r9), 0);
        Z();
        return;
    L24:
        if (r5.f() == true) goto L30;
        if (this.i == false) goto L29;
        if (r3 == true) goto L29;
        k0(r5, r9);
    L29:
        u.X(getScrollTabTask(), 10000);
        goto L30
    L31:
        if (r3 == true) goto L34;
    L32:
        this.a.c.showNoData();
        goto L38
    L34:
        if ((!r0.isEmpty()) == false) goto L38;
        if (r9.isEmpty() == false) goto L38;
    L8:
        if (((DressMallCategoryData) r6.t()).getCategory() != r2.getCategory()) goto L10;
        r7 = true;
        goto L12
    }

    public final void f0(long r3, int r5) {
        int r0 = this.a.d.getCurrentItem();
        if (r0 >= this.d.getCount()) goto L14;
        if (r0 < 0) goto L15;
        View r1 = this.d.c(r0).getChildAt(0);
        if (r1 != null) goto L8;
        return;
    L8:
        if ((r1 instanceof l) == false) goto L10;
        l r2 = (l) r1;
    L11:
        if (r2 == null) goto L17;
        r2.hc(r3, r5);
        return;
    L17:
        return;
    L10:
        r2 = null;
        goto L11
    L15:
        return;
    }

    public final void g0() {
        List<TopMallTab> r0 = this.g.f();
        if (r0 != null) goto L5;
        return;
    L5:
        IMallLayoutBehavior r1 = this.c;
        if (r1 == null) goto L16;
        com.duowan.hiyo.dress.base.bean.g r2 = r1.v1();
        if (r2 != null) goto L10;
        return;
    L10:
        if (r2.f() == true) goto L12;
        k0(r2, r0);
    L12:
        int r3 = b0(r0);
        if (r3 == (-1)) goto L18;
        h0(r3, r0);
        return;
    L18:
        return;
    }

    @Nullable
    public final IMallLayoutBehavior getBehavior() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.duowan.hiyo.dress.innner.business.mall.panels.b.a.a();
        this.b.a();
        u.Y(getScrollTabTask());
        u.Y(getShowCollectGuideTask());
        com.duowan.hiyo.dress.innner.business.collect.guide.d r0 = this.l;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        this.l = null;
    }

    public final void setBehavior(@Nullable IMallLayoutBehavior r1) {
        this.c = r1;
    }

    public final void setData(@NotNull DressMallCategoryData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if (this.c == null) goto L5;
    L12:
        DressMallCategoryData r0 = this.h;
        if (r0 != null) goto L15;
    L17:
        this.h = r4;
        IMallLayoutBehavior r1 = this.c;
        Intrinsics.e(r1);
        this.i = r1.q1(r4);
        this.b.d(r4);
        return;
    L15:
        if (Intrinsics.c(r0, r4) == true) goto L17;
        this.b.a();
        goto L17
    L5:
        if (com.yy.base.env.l.F() == true) goto L11;
        if (com.yy.base.utils.g.e() == false) goto L9;
        ToastUtils.n(com.yy.base.g.b, "需要先设置 IMallLayoutBehavior");
    L9:
        com.yy.base.logger.m.d("FTDress.DressMallLayout", "setData 需要先设置 IMallLayoutBehavior", new Object[0]);
        goto L12
    L11:
        throw new IllegalAccessException("需要先设置 IMallLayoutBehavior");
    }
}
