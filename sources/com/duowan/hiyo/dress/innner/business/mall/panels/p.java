package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.databinding.a2;
import com.duowan.hiyo.dress.databinding.i2;
import com.duowan.hiyo.dress.databinding.j2;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressEmptyStatusLayout;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeItem;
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
public final class p extends YYFrameLayout {

    @NotNull
    private final IMallLayoutBehavior a;

    @NotNull
    private final i2 b;

    @Nullable
    private SubMallTab c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    @NotNull
    private final me.drakeet.multitype.f f;

    public static final class a extends BaseItemBinder<WardrobeItem, com.duowan.hiyo.dress.innner.business.mall.clothes.f> {
        final /* synthetic */ p b;

        a(p r1) {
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
        protected com.duowan.hiyo.dress.innner.business.mall.clothes.f q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
            Intrinsics.checkNotNullParameter(r7, "inflater");
            Intrinsics.checkNotNullParameter(r8, "parent");
            a2 r2 = null;
            return new com.duowan.hiyo.dress.innner.business.mall.clothes.f(r8, r2, p.jc(this.b), 2, null);
        }
    }

    public static final class b extends BaseItemBinder<WardrobeItem, com.duowan.hiyo.dress.innner.business.mall.mount.d> {
        final /* synthetic */ p b;

        b(p r1) {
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
        protected com.duowan.hiyo.dress.innner.business.mall.mount.d q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
            Intrinsics.checkNotNullParameter(r7, "inflater");
            Intrinsics.checkNotNullParameter(r8, "parent");
            j2 r2 = null;
            return new com.duowan.hiyo.dress.innner.business.mall.mount.d(r8, r2, p.jc(this.b), 2, null);
        }
    }

    public static final class c extends GridLayoutManager.b {
        final /* synthetic */ p a;

        c(p r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r4) {
            SubMallTab r5 = p.lc(this.a);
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
        final /* synthetic */ p a;

        d(p r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            if (r3 != 0) goto L6;
            p.mc(this.a);
            return;
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ p a;

        public e(p r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            p.mc(this.a);
        }
    }

    @JvmOverloads
    public p(@NotNull Context r5, @Nullable AttributeSet r6, @NotNull IMallLayoutBehavior r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r7, "behavior");
        super(r5, r6);
        this.a = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        i2 r10 = i2.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, War…ListPageBinding::inflate)");
        this.b = r10;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        me.drakeet.multitype.f r11 = new me.drakeet.multitype.f();
        this.f = r11;
        com.yy.base.logger.m.l("FTDress.WardrobeListPage", "init " + this, new Object[0]);
        r10.c.setRecycledViewPool(com.duowan.hiyo.dress.innner.business.mall.panels.b.a.c());
        r11.v(WardrobeItem.class).c(new me.drakeet.multitype.d[]{new a(this), new b(this)}).a(new o());
        YYRecyclerView r0 = r10.c;
        GridLayoutManager r1 = new GridLayoutManager(r5, 4);
        r1.t(new c(this));
        r0.setLayoutManager(r1);
        r10.c.setAdapter(r11);
        r10.c.addOnScrollListener(new d(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r12 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r10 = i2.b(r12, this);
        goto L7
    }

    public /* synthetic */ p(Context r1, AttributeSet r2, IMallLayoutBehavior r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ int gc(int r0, WardrobeItem r1) {
        return hc(r0, r1);
    }

    private final void getVisibleItem() {
        if (this.a.r1() == true) goto L5;
        return;
    L5:
        SubMallTab r0 = this.c;
        if (r0 == null) goto L37;
        List<MallBaseItem> r1 = r0.getItems();
        if (r1 == null) goto L38;
        GridLayoutManager r3 = null;
        if ((!r1.isEmpty()) == true) goto L13;
        r1 = null;
    L13:
        if (r1 == null) goto L39;
        RecyclerView.m r2 = this.b.c.getLayoutManager();
        if ((r2 instanceof GridLayoutManager) == false) goto L17;
        r3 = (GridLayoutManager) r2;
    L17:
        if (r3 == null) goto L40;
        int r4 = r3.findFirstVisibleItemPosition();
        int r5 = r3.findLastVisibleItemPosition();
        ArrayList r6 = new ArrayList();
        Iterator<T> r7 = r1.iterator();
        int r8 = 0;
    L20:
        if (r7.hasNext() == false) goto L32;
        Object r9 = r7.next();
        int r10 = r8 + 1;
        if (r8 >= 0) goto L24;
        r.v();
    L24:
        MallBaseItem r11 = (MallBaseItem) r9;
        if (r4 > r8) goto L28;
        if (r8 > r5) goto L28;
        boolean r12 = true;
    L29:
        if (r12 == false) goto L31;
        r6.add(r11);
    L31:
        r8 = r10;
    L28:
        r12 = false;
        goto L29
    L32:
        this.a.w1(r1);
        return;
    L40:
        return;
    L39:
        return;
    L38:
        return;
    }

    private static final int hc(int r0, WardrobeItem r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        if (r1.getKey().a() != CommodityType.CommodityTypeMount.getValue()) goto L6;
        return 1;
    L6:
        return 0;
    }

    public static final /* synthetic */ IMallLayoutBehavior jc(p r0) {
        return r0.a;
    }

    public static final /* synthetic */ SubMallTab lc(p r0) {
        return r0.c;
    }

    public static final /* synthetic */ void mc(p r0) {
        r0.getVisibleItem();
    }

    @KvoMethodAnnotation(name = "items", sourceClass = SubMallTab.class, thread = 1)
    private final void onItemsChanged(com.yy.base.event.kvo.b r3) {
        com.yy.base.logger.m.l("FTDress.WardrobeListPage", "onItemsChanged " + this + ", " + this.c, new Object[0]);
        setItems(this.c);
    }

    private final void setItems(SubMallTab r6) {
        if (r6 != null) goto L5;
    L8:
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        DressEmptyStatusLayout r1 = new DressEmptyStatusLayout(r2, null, 2, null);
        boolean r3 = false;
        if (r6 == null) goto L15;
        com.duowan.hiyo.dress.innner.service.c r7 = r6.getKey();
        if (r7 == null) goto L15;
        if (r7.a() != CommodityType.CommodityTypeMount.getValue()) goto L15;
        r3 = true;
    L15:
        if (r3 == false) goto L17;
        r1.s();
    L17:
        this.b.b.c(r1);
        YYPlaceHolderView r8 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.emptyHolder");
        com.yy.weight.extensions.k.Y(r8);
        this.f.y(r.m());
        this.f.notifyDataSetChanged();
        return;
    L5:
        if (r6.getItems().isEmpty() == true) goto L8;
        YYPlaceHolderView r4 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.emptyHolder");
        com.yy.weight.extensions.k.E(r4);
        this.f.y(r6.getItems());
        this.f.notifyDataSetChanged();
        u.X(new e(this), 100);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@Nullable SubMallTab r2) {
        if (Intrinsics.c(this.c, r2) == false) goto L5;
    L8:
        this.c = r2;
        setItems(r2);
        return;
    L5:
        if (this.c == null) goto L7;
        this.d.a();
    L7:
        this.d.d(r2);
        goto L8
    }
}
