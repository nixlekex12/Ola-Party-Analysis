package com.duowan.hiyo.dress.innner.business.collect.dialog.list;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.databinding.b2;
import com.duowan.hiyo.dress.databinding.y1;
import com.duowan.hiyo.dress.innner.business.mall.mount.MallMountItemHolder;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCollectWishContentView extends YYRecyclerView {

    @NotNull
    private final f f;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.mall.a g;

    @NotNull
    private List<MallBaseItem> h;

    public static final class a extends BaseItemBinder<MallItem, com.duowan.hiyo.dress.innner.business.mall.clothes.c> {
        final /* synthetic */ com.duowan.hiyo.dress.innner.business.mall.a b;
        final /* synthetic */ boolean c;

        a(com.duowan.hiyo.dress.innner.business.mall.a r1, boolean r2) {
            this.b = r1;
            this.c = r2;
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
            boolean r4 = true;
            return new com.duowan.hiyo.dress.innner.business.mall.clothes.c(r10, r2, this.b, r4, this.c, 2, null);
        }
    }

    public static final class b extends BaseItemBinder<MallItem, MallMountItemHolder> {
        final /* synthetic */ com.duowan.hiyo.dress.innner.business.mall.a b;
        final /* synthetic */ boolean c;

        b(com.duowan.hiyo.dress.innner.business.mall.a r1, boolean r2) {
            this.b = r1;
            this.c = r2;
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
            boolean r4 = true;
            return new MallMountItemHolder(r10, r2, this.b, r4, this.c, 2, null);
        }
    }

    public static final class c extends BaseItemBinder<WishTabItem, com.duowan.hiyo.dress.innner.business.collect.dialog.list.b> {
        c() {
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
        protected com.duowan.hiyo.dress.innner.business.collect.dialog.list.b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            return new com.duowan.hiyo.dress.innner.business.collect.dialog.list.b(r4, null, 2, null);
        }
    }

    public static final class d extends GridLayoutManager.b {
        final /* synthetic */ DressCollectWishContentView a;

        d(DressCollectWishContentView r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            if (r2 < DressCollectWishContentView.c(this.a).size()) goto L6;
            return 1;
        L6:
            MallBaseItem r3 = (MallBaseItem) DressCollectWishContentView.c(this.a).get(r2);
            if ((r3 instanceof WishTabItem) == false) goto L10;
            return 6;
        L10:
            if (r3.getKey().a() != CommodityType.CommodityTypeMount.getValue()) goto L12;
            return 3;
        L12:
            return 2;
        }
    }

    @JvmOverloads
    public DressCollectWishContentView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.f = new f();
        this.h = new ArrayList();
    }

    public static /* synthetic */ int b(int r0, MallItem r1) {
        return e(r0, r1);
    }

    public static final /* synthetic */ List c(DressCollectWishContentView r0) {
        return r0.h;
    }

    private static final int e(int r0, MallItem r1) {
        Intrinsics.checkNotNullParameter(r1, "t");
        if (r1.getKey().a() != CommodityType.CommodityTypeMount.getValue()) goto L6;
        return 1;
    L6:
        return 0;
    }

    public final void d(@NotNull com.duowan.hiyo.dress.innner.business.mall.a r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "behavior");
        if (this.g == null) goto L5;
        return;
    L5:
        this.g = r5;
        this.f.v(MallItem.class).c(new me.drakeet.multitype.d[]{new a(r5, r6), new b(r5, r6)}).a(new com.duowan.hiyo.dress.innner.business.collect.dialog.list.a());
        this.f.w(WishTabItem.class, new c());
        GridLayoutManager r7 = new GridLayoutManager(getContext(), 6);
        r7.t(new d(this));
        setLayoutManager(r7);
        this.f.y(this.h);
        setAdapter(this.f);
    }

    public final void f(long r7, int r9) {
        Iterator<MallBaseItem> r0 = this.h.iterator();
        int r1 = -1;
    L4:
        if (r0.hasNext() == false) goto L9;
        MallBaseItem r2 = r0.next();
        r1 = r1 + 1;
        if (r2.getKey().b() != r7) goto L4;
        if (r2.getKey().a() != r9) goto L4;
    L9:
        if (r1 >= 0) goto L11;
        return;
    L11:
        if (r1 >= this.h.size()) goto L21;
        scrollToPosition(r1);
        return;
    }

    public final int getListDataCount() {
        List<MallBaseItem> r0 = this.h;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        Object r3 = r2.next();
        if ((!(((MallBaseItem) r3) instanceof WishTabItem)) == false) goto L4;
        r1.add(r3);
        goto L4
    L9:
        return r1.size();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setCollectWishData(@NotNull List<com.duowan.hiyo.dress.innner.business.collect.bean.a> r6) {
        Intrinsics.checkNotNullParameter(r6, "wishData");
        this.h.clear();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L14;
        com.duowan.hiyo.dress.innner.business.collect.bean.a r0 = (com.duowan.hiyo.dress.innner.business.collect.bean.a) r7.next();
        int r1 = r0.a();
        if (r1 != CommodityType.CommodityTypeMakeUp.getValue()) goto L10;
        int r2 = R.string.dress_top_tab_name1;
    L8:
        String r3 = x0.k(r2);
        List<MallBaseItem> r4 = this.h;
        WishTabItem.a r5 = WishTabItem.Companion;
        Intrinsics.checkNotNullExpressionValue(r3, "tabName");
        r4.add(r5.a(r3, r0.a()));
        this.h.addAll(r0.b());
        goto L4
    L10:
        if (r1 != CommodityType.CommodityTypeMount.getValue()) goto L12;
        r2 = R.string.dress_top_tab_name3;
        goto L8
    L12:
        r2 = R.string.dress_top_tab_name2;
        goto L8
    L14:
        this.f.notifyDataSetChanged();
    }
}
