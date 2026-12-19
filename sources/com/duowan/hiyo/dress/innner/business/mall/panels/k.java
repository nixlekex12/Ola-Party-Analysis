package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.databinding.b2;
import com.duowan.hiyo.dress.databinding.y1;
import com.duowan.hiyo.dress.databinding.z1;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.business.mall.mount.MallMountItemHolder;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressEmptyStatusLayout;
import com.duowan.hiyo.dress.innner.service.CollectTab;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.weight.YYPlaceHolderView;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class k extends YYFrameLayout {

    @NotNull
    private final IMallLayoutBehavior a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final z1 c;

    @Nullable
    private SubMallTab d;

    @NotNull
    private final me.drakeet.multitype.f f;

    public static final class a extends BaseItemBinder<MallItem, com.duowan.hiyo.dress.innner.business.mall.clothes.c> {
        final /* synthetic */ k b;

        a(k r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected com.duowan.hiyo.dress.innner.business.mall.clothes.c q(@NotNull LayoutInflater r9, @NotNull ViewGroup r10) {
            Intrinsics.checkNotNullParameter(r9, "inflater");
            Intrinsics.checkNotNullParameter(r10, "parent");
            y1 r2 = null;
            return new com.duowan.hiyo.dress.innner.business.mall.clothes.c(r10, r2, k.lc(this.b), false, false, 26, null);
        }
    }

    public static final class b extends BaseItemBinder<MallItem, MallMountItemHolder> {
        final /* synthetic */ k b;

        b(k r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected MallMountItemHolder q(@NotNull LayoutInflater r9, @NotNull ViewGroup r10) {
            Intrinsics.checkNotNullParameter(r9, "inflater");
            Intrinsics.checkNotNullParameter(r10, "parent");
            b2 r2 = null;
            return new MallMountItemHolder(r10, r2, k.lc(this.b), false, false, 26, null);
        }
    }

    public static final class c extends GridLayoutManager.b {
        final /* synthetic */ k a;

        c(k r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r4) {
            SubMallTab r5 = k.mc(this.a);
            boolean r1 = false;
            if (r5 == null) goto L9;
            com.duowan.hiyo.dress.innner.service.c r6 = r5.getKey();
            if (r6 == null) goto L9;
            if (r6.a() != CommodityType.CommodityTypeMount.getValue()) goto L9;
            r1 = true;
        L9:
            if (r1 == false) goto L12;
            return 2;
        L12:
            return 1;
        }
    }

    public static final class d extends RecyclerView.q {
        final /* synthetic */ k a;

        d(k r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            k.pc(this.a);
            return;
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ k a;
        final /* synthetic */ SubMallTab b;

        public e(k r1, SubMallTab r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            k.pc(this.a);
            k.jc(this.a, this.b);
        }
    }

    @JvmOverloads
    public k(@NotNull Context r5, @Nullable AttributeSet r6, @NotNull IMallLayoutBehavior r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r7, "behavior");
        super(r5, r6);
        this.a = r7;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        z1 r10 = z1.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, MallListPageBinding::inflate)");
        this.c = r10;
        me.drakeet.multitype.f r11 = new me.drakeet.multitype.f();
        this.f = r11;
        r10.c.setRecycledViewPool(com.duowan.hiyo.dress.innner.business.mall.panels.b.a.b());
        r10.c.setItemAnimator(null);
        r11.v(MallItem.class).c(new me.drakeet.multitype.d[]{new a(this), new b(this)}).a(new j());
        YYRecyclerView r0 = r10.c;
        GridLayoutManager r1 = new GridLayoutManager(r5, 4);
        r1.t(new c(this));
        r0.setLayoutManager(r1);
        r10.c.setAdapter(r11);
        if (this.a.r1() == true) goto L13;
        r10.c.addOnScrollListener(new d(this));
        return;
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r12 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r10 = z1.b(r12, this);
        goto L7
    }

    public /* synthetic */ k(Context r1, AttributeSet r2, IMallLayoutBehavior r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ int gc(int r0, MallItem r1) {
        return hc(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void getVisibleItem() {
        if (this.a.r1() == true) goto L5;
        return;
    L5:
        List<?> r0 = this.f.s();
        GridLayoutManager r2 = null;
        if ((r0 instanceof List) == true) goto L9;
        r0 = null;
    L9:
        if (r0 != null) goto L11;
        return;
    L11:
        if ((!r0.isEmpty()) == true) goto L14;
        r0 = null;
    L14:
        if (r0 == null) goto L39;
        RecyclerView.m r1 = this.c.c.getLayoutManager();
        if ((r1 instanceof GridLayoutManager) == false) goto L18;
        r2 = (GridLayoutManager) r1;
    L18:
        if (r2 == null) goto L40;
        int r3 = r2.findFirstVisibleItemPosition();
        int r4 = r2.findLastVisibleItemPosition();
        ArrayList r5 = new ArrayList();
        Iterator<T> r6 = r0.iterator();
        int r7 = 0;
    L21:
        if (r6.hasNext() == false) goto L33;
        Object r8 = r6.next();
        int r9 = r7 + 1;
        if (r7 >= 0) goto L25;
        r.v();
    L25:
        MallBaseItem r10 = (MallBaseItem) r8;
        if (r3 > r7) goto L29;
        if (r7 > r4) goto L29;
        boolean r11 = true;
    L30:
        if (r11 == false) goto L32;
        r5.add(r10);
    L32:
        r7 = r9;
    L29:
        r11 = false;
        goto L30
    L33:
        this.a.w1(r0);
        return;
    L40:
        return;
    }

    private static final int hc(int r0, MallItem r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        if (r1.getKey().a() != CommodityType.CommodityTypeMount.getValue()) goto L6;
        return 1;
    L6:
        return 0;
    }

    public static final /* synthetic */ void jc(k r0, SubMallTab r1) {
        r0.qc(r1);
    }

    public static final /* synthetic */ IMallLayoutBehavior lc(k r0) {
        return r0.a;
    }

    public static final /* synthetic */ SubMallTab mc(k r0) {
        return r0.d;
    }

    @KvoMethodAnnotation(name = "items", sourceClass = SubMallTab.class, thread = 1)
    private final void onItemsChanged(com.yy.base.event.kvo.b r3) {
        com.yy.base.logger.m.l("FTDress.MallListPage", "onItemsChanged " + this + ", " + this.d, new Object[0]);
        setItems(this.d);
    }

    public static final /* synthetic */ void pc(k r0) {
        r0.getVisibleItem();
    }

    private final void qc(SubMallTab r14) {
        if (this.a.a().b(r14).getSelect().getSelected() == true) goto L5;
        return;
    L5:
        com.duowan.hiyo.dress.base.bean.g r15 = this.a.v1();
        if (r15 != null) goto L8;
        return;
    L8:
        Object r0 = r15.e();
        if ((r0 instanceof MallBaseItem) == false) goto L11;
        MallBaseItem r1 = (MallBaseItem) r0;
    L12:
        if (r1 != null) goto L14;
        return;
    L14:
        List<?> r2 = this.f.s();
        Intrinsics.checkNotNullExpressionValue(r2, "adapter.items");
        Iterator<T> r3 = r2.iterator();
        int r4 = 0;
    L16:
        if (r3.hasNext() == false) goto L36;
        Object r5 = r3.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L21;
        r.v();
    L21:
        if ((r5 instanceof MallBaseItem) == false) goto L23;
        MallBaseItem r7 = (MallBaseItem) r5;
    L24:
        if (r7 == null) goto L35;
        if (r1.getKey().b() != r7.getKey().b()) goto L35;
        if (r1.getKey().a() != r7.getKey().a()) goto L35;
        this.c.c.scrollToPosition(r4);
        if (r15.n() == false) goto L34;
        MallBaseItem r8 = (MallBaseItem) r5;
        SelectState r9 = this.a.a().c(r8).getSelect();
        if (r9.getSelected() == true) goto L34;
        com.yy.base.logger.m.l("FTDress.checkScrollToPosition", "holder itemClick " + r5, new Object[0]);
        this.a.c(r8, r9);
    L34:
        r15.o(null);
    L35:
        r4 = r6;
        goto L16
    L23:
        r7 = null;
        goto L24
    L36:
        return;
    L11:
        r1 = null;
        goto L12
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setItems(SubMallTab r7) {
        List<?> r0 = this.f.s();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.items");
        me.drakeet.multitype.f r1 = this.f;
        if (r7 != null) goto L5;
        List<MallBaseItem> r2 = r.m();
    L6:
        r1.y(r2);
        TopMallTab r3 = null;
        Object[] r4 = 0;
        Object[] r5 = 0;
        if (r7 == null) goto L11;
        com.duowan.hiyo.dress.innner.service.c r6 = r7.getKey();
        if (r6 == null) goto L11;
        Integer r8 = Integer.valueOf(r6.a());
    L12:
        SubMallTab r9 = this.d;
        if (r9 == null) goto L17;
        com.duowan.hiyo.dress.innner.service.c r10 = r9.getKey();
        if (r10 == null) goto L17;
        Integer r11 = Integer.valueOf(r10.a());
    L18:
        boolean r12 = Intrinsics.c(r8, r11);
        boolean r13 = false;
        if (r12 == true) goto L21;
        this.f.notifyDataSetChanged();
    L32:
        if (this.f.s().isEmpty() == true) goto L34;
        YYPlaceHolderView r14 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r14, "vb.emptyHolder");
        com.yy.weight.extensions.k.E(r14);
        return;
    L34:
        if (this.c.b.f() == true) goto L50;
        Context r15 = getContext();
        Intrinsics.checkNotNullExpressionValue(r15, "context");
        DressEmptyStatusLayout r16 = new DressEmptyStatusLayout(r15, r5 == true ? 1 : 0, 2, r4 == true ? 1 : 0);
        if (r7 == null) goto L39;
        r3 = r7.getTopTab();
    L39:
        if ((r3 instanceof CollectTab) == false) goto L41;
        r16.r();
    L49:
        this.c.b.c(r16);
        goto L50
    L41:
        if (r7 == null) goto L47;
        com.duowan.hiyo.dress.innner.service.c r17 = r7.getKey();
        if (r17 == null) goto L47;
        if (r17.a() != CommodityType.CommodityTypeMount.getValue()) goto L47;
        r13 = true;
    L47:
        if (r13 == false) goto L49;
        r16.s();
    L50:
        YYPlaceHolderView r18 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r18, "vb.emptyHolder");
        com.yy.weight.extensions.k.Y(r18);
        return;
    L21:
        int r19 = this.f.getItemCount();
        int r20 = r0.size();
        if (r20 >= r19) goto L26;
        if (r20 <= 0) goto L25;
        this.f.notifyItemRangeChanged(0, r20);
    L25:
        this.f.notifyItemRangeInserted(r20, r19);
        goto L32
    L26:
        if (r20 <= r19) goto L30;
        if (r19 <= 0) goto L29;
        this.f.notifyItemRangeChanged(0, r19);
    L29:
        this.f.notifyItemRangeRemoved(r19, r20);
        goto L32
    L30:
        this.f.notifyItemRangeChanged(0, r19);
    L17:
        r11 = null;
    L11:
        r8 = null;
        goto L12
    L5:
        r2 = this.a.u1(r7.getItems());
        goto L6
    }

    @NotNull
    public final me.drakeet.multitype.f getAdapter() {
        return this.f;
    }

    @Nullable
    public final com.duowan.hiyo.dress.innner.business.mall.panels.a getCollectGuideItemHolder() {
        if (this.a.r1() == true) goto L5;
        return null;
    L5:
        RecyclerView.m r0 = this.c.c.getLayoutManager();
        if ((r0 instanceof GridLayoutManager) == false) goto L8;
        GridLayoutManager r1 = (GridLayoutManager) r0;
    L9:
        if (r1 == null) goto L47;
        int r2 = r1.findFirstCompletelyVisibleItemPosition();
        int r3 = r1.findLastCompletelyVisibleItemPosition();
        boolean r5 = true;
        if (r3 < this.f.s().size()) goto L13;
        r3 = this.f.s().size() - 1;
    L13:
        int r4 = this.f.s().size();
        if (1 <= r4) goto L16;
    L18:
        r5 = false;
    L19:
        if (r5 == false) goto L31;
        View r6 = r1.getChildAt(0);
        List<?> r7 = this.f.s();
        if ((r7 instanceof List) == true) goto L24;
        r7 = null;
    L24:
        if (r7 == null) goto L26;
        MallBaseItem r8 = (MallBaseItem) r7.get(0);
    L27:
        if (r6 == null) goto L50;
        if (r8 != null) goto L30;
        return null;
    L30:
        return new com.duowan.hiyo.dress.innner.business.mall.panels.a(r6, r8);
    L50:
        return null;
    L26:
        r8 = null;
        goto L27
    L31:
        if (r2 > r3) goto L47;
    L33:
        if ((r2 % 4) != 2) goto L45;
        View r9 = r1.getChildAt(r2);
        List<?> r10 = this.f.s();
        if ((r10 instanceof List) == true) goto L38;
        r10 = null;
    L38:
        if (r10 == null) goto L40;
        MallBaseItem r11 = (MallBaseItem) r10.get(r2);
    L41:
        if (r9 == null) goto L45;
        if (r11 == null) goto L45;
        return new com.duowan.hiyo.dress.innner.business.mall.panels.a(r9, r11);
    L40:
        r11 = null;
    L45:
        if (r2 == r3) goto L47;
        r2 = r2 + 1;
        goto L33
    L16:
        if (r4 >= 3) goto L18;
    L47:
        return null;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@Nullable SubMallTab r4) {
        if (Intrinsics.c(this.d, r4) == true) goto L10;
        if (r4 == null) goto L6;
        TopMallTab r0 = r4.getTopTab();
    L8:
        if ((r0 instanceof CollectTab) == false) goto L10;
        this.b.a();
        this.b.d(r4);
    L11:
        this.d = r4;
        if (r4 == null) goto L15;
        u.X(new e(this, r4), 100);
        return;
    L15:
        return;
    L6:
        r0 = null;
    L10:
        setItems(r4);
        goto L11
    }

    public final void uc(long r8, int r10) {
        int r1 = 0;
        if (this.f.s().isEmpty() == false) goto L6;
        com.yy.base.logger.m.l("FTDress.scrollToCurrentPageDressById", "items empty!", new Object[0]);
        return;
    L6:
        List<?> r0 = this.f.s();
        Intrinsics.checkNotNullExpressionValue(r0, "adapter.items");
        Iterator<T> r2 = r0.iterator();
    L8:
        if (r2.hasNext() == false) goto L23;
        Object r3 = r2.next();
        int r4 = r1 + 1;
        if (r1 >= 0) goto L13;
        r.v();
    L13:
        if ((r3 instanceof MallBaseItem) == false) goto L15;
        MallBaseItem r5 = (MallBaseItem) r3;
    L16:
        if (r5 == null) goto L22;
        if (r8 != r5.getKey().b()) goto L22;
        if (r10 != r5.getKey().a()) goto L22;
        this.c.c.scrollToPosition(r1);
    L22:
        r1 = r4;
        goto L8
    L15:
        r5 = null;
        goto L16
    }
}
