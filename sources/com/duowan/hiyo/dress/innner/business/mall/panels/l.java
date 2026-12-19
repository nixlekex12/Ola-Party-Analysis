package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class l extends YYFrameLayout {

    @NotNull
    private final IMallLayoutBehavior a;

    @NotNull
    private final String b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @NotNull
    private final com.duowan.hiyo.dress.databinding.p d;

    @NotNull
    private final m f;

    @NotNull
    private final a g;

    @NotNull
    private final h h;

    @Nullable
    private TopMallTab i;

    public static final class a implements Function1<Integer, Unit> {
        final /* synthetic */ l a;

        a(l r1) {
            this.a = r1;
        }

        public void a(int r2) {
            l.gc(this.a).c(r2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1) {
            a(r1.intValue());
            return Unit.a;
        }
    }

    @JvmOverloads
    public l(@NotNull Context r4, @Nullable AttributeSet r5, @NotNull IMallLayoutBehavior r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r6, "behavior");
        super(r4, r5);
        this.a = r6;
        this.b = "FTDress.SecondTabPage";
        this.c = new com.yy.base.event.kvo.helper.a(this);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.dress.databinding.p r8 = com.duowan.hiyo.dress.databinding.p.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Dre…dTabPageBinding::inflate)");
        this.d = r8;
        m r9 = new m(r4, this.a);
        this.f = r9;
        a r10 = new a(this);
        this.g = r10;
        h r0 = new h(this.a, r10);
        this.h = r0;
        r8.f.setAdapter(r9);
        AdaptiveSlidingTabLayout r11 = r8.c;
        YYViewPager r12 = r8.f;
        Intrinsics.checkNotNullExpressionValue(r12, "vb.vpProductList");
        r11.setupViewPager(r12);
        r8.c.setTabAdapter(r0);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r13 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r8 = com.duowan.hiyo.dress.databinding.p.c(r13, this, true);
        goto L7
    }

    public /* synthetic */ l(Context r1, AttributeSet r2, IMallLayoutBehavior r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ m gc(l r0) {
        return r0.f;
    }

    private final void jc(TopMallTab r11) {
        com.yy.base.logger.m.l(this.b, "updateTabs, " + r11, new Object[0]);
        if (r11 != null) goto L5;
    L25:
        com.yy.base.logger.m.d(this.b, "updateTabs sub tab is empty", new Object[0]);
        AdaptiveSlidingTabLayout r4 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.layoutTab");
        com.yy.weight.extensions.k.E(r4);
        this.d.d.showNoData();
        this.d.f.setOffscreenPageLimit(0);
        this.f.d(r11);
        h r5 = this.h;
        if (r11 == null) goto L28;
        List<SubMallTab> r12 = r11.getSubTabs();
    L29:
        r5.d(r12);
        AdaptiveSlidingTabLayout r13 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r13, "vb.layoutTab");
        AdaptiveSlidingTabLayout.g(r13, false, 1, null);
        return;
    L28:
        r12 = null;
        goto L29
    L5:
        if (r11.getSubTabs().isEmpty() == true) goto L25;
        this.d.d.hideAllStatus();
        if (r11.getSubTabs().isEmpty() == false) goto L10;
    L15:
        AdaptiveSlidingTabLayout r6 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.layoutTab");
        com.yy.weight.extensions.k.E(r6);
        YYView r7 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.divider");
        com.yy.weight.extensions.k.E(r7);
    L16:
        Iterator<SubMallTab> r8 = r11.getSubTabs().iterator();
        int r9 = 0;
    L18:
        if (r8.hasNext() == false) goto L23;
        if (this.a.a().b(r8.next()).getSelect().getSelected() == true) goto L24;
        r9 = r9 + 1;
    L24:
        this.d.c.setCurTabIdx(-1);
        this.d.f.setOffscreenPageLimit(r11.getSubTabs().size());
        this.f.d(r11);
        this.h.d(r11.getSubTabs());
        AdaptiveSlidingTabLayout r14 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r14, "vb.layoutTab");
        AdaptiveSlidingTabLayout.g(r14, false, 1, null);
        this.d.c.setCurrentTab(Math.max(0, r9));
        return;
    L23:
        r9 = -1;
        goto L24
    L10:
        if (r11.getSubTabs().size() == 1) goto L12;
    L14:
        AdaptiveSlidingTabLayout r10 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r10, "vb.layoutTab");
        com.yy.weight.extensions.k.Y(r10);
        YYView r15 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r15, "vb.divider");
        com.yy.weight.extensions.k.Y(r15);
        goto L16
    L12:
        if (r11.getSubTabs().get(0).getKey().b() != (-1)) goto L14;
        goto L14
    }

    @KvoMethodAnnotation(name = "subTabs", sourceClass = TopMallTab.class, thread = 1)
    private final void onTabsChanged(com.yy.base.event.kvo.b r1) {
        jc((TopMallTab) r1.t());
    }

    @Nullable
    public final k getCurrentMallListPage() {
        int r0 = this.d.f.getCurrentItem();
        if (r0 >= this.f.getCount()) goto L11;
        if (r0 < 0) goto L12;
        View r1 = this.f.b(r0).getChildAt(0);
        if (r1 != null) goto L8;
        return null;
    L8:
        if ((r1 instanceof k) == true) goto L10;
        return null;
    L10:
        return (k) r1;
    L12:
        return null;
    L11:
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc(long r2, int r4) {
        k r0 = getCurrentMallListPage();
        if (r0 == null) goto L6;
        r0.uc(r2, r4);
        return;
    }

    public final void setData(@Nullable TopMallTab r2) {
        this.c.a();
        this.i = r2;
        if (r2 != null) goto L5;
        jc(null);
        return;
    L5:
        this.c.d(r2);
    }
}
