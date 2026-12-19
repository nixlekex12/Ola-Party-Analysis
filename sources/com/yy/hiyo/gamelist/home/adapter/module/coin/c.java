package com.yy.hiyo.gamelist.home.adapter.module.coin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.adapter.item.topgame.TopGameData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.x2c.X2CUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends com.yy.hiyo.gamelist.home.adapter.module.b<CoinActivityModuleData> implements com.yy.hiyo.gamelist.home.adapter.module.e {

    @NotNull
    private final LinearLayout g;

    @NotNull
    private final FrameLayout h;

    @NotNull
    private final RecyclerView i;
    private com.yy.hiyo.gamelist.home.adapter.b j;
    private GridLayoutManager k;
    private com.yy.hiyo.gamelist.home.adapter.module.grid.a l;

    @Nullable
    private CoinHeaderView m;

    @Nullable
    private CoinOperationView n;

    @NotNull
    private List<CommonGameCardItemData> o;

    @NotNull
    private List<CoinBannerItemData> p;

    public static final class a extends GridLayoutManager.b {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r2) {
            if (this.a.w() != 0) goto L5;
        L9:
            AItemData r3 = null;
        L11:
            if ((r3 instanceof TopGameData) == true) goto L15;
            return 1;
        L15:
            return ((CoinActivityModuleData) this.a.w()).column;
        L5:
            if (((CoinActivityModuleData) this.a.w()).itemList == null) goto L9;
            if (((CoinActivityModuleData) this.a.w()).itemList.size() <= r2) goto L9;
            r3 = ((CoinActivityModuleData) this.a.w()).itemList.get(r2);
            goto L11
        }
    }

    public static final class b implements com.yy.appbase.growth.m {
        final /* synthetic */ Ref$ObjectRef<WeakReference<c>> a;

        b(Ref$ObjectRef<WeakReference<c>> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.growth.m
        public void u(@Nullable Object r3) {
            com.yy.base.logger.m.l("CoinGuideExperiment", "onExposure", new Object[0]);
            c r4 = this.a.element.get();
            if (r4 == null) goto L6;
            c.N(r4);
            return;
        }
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [T, java.lang.ref.WeakReference] */
    public c(@NotNull ModuleContainer r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7);
        View r0 = X2CUtils.inflate(r7.getContext(), R.layout.layout_home_module_coin_activity, r7, false);
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout r1 = (LinearLayout) r0;
        this.g = r1;
        this.o = new ArrayList();
        this.p = new ArrayList();
        View r2 = r1.findViewById(R.id.header_container);
        Intrinsics.checkNotNullExpressionValue(r2, "layout.findViewById(R.id.header_container)");
        this.h = (FrameLayout) r2;
        View r3 = r1.findViewById(R.id.rl_content);
        Intrinsics.checkNotNullExpressionValue(r3, "layout.findViewById(R.id.rl_content)");
        RecyclerView r4 = (RecyclerView) r3;
        this.i = r4;
        r4.setNestedScrollingEnabled(false);
        com.yy.hiyo.gamelist.home.adapter.b r5 = new com.yy.hiyo.gamelist.home.adapter.b(r4);
        this.j = r5;
        r4.setAdapter(r5);
        GridLayoutManager r6 = new GridLayoutManager(r7.getContext(), 3);
        r6.t(new a(this));
        r6.setInitialPrefetchItemCount(6);
        this.k = r6;
        r4.setLayoutManager(r6);
        com.yy.hiyo.gamelist.home.adapter.module.grid.a r8 = new com.yy.hiyo.gamelist.home.adapter.module.grid.a();
        this.l = r8;
        r4.addItemDecoration(r8);
        r4.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(true));
        getRecyclerView().addOnScrollListener(new com.yy.hiyo.gamelist.statistics.g(getRecyclerView()));
        r7.setModuleContentView(r1);
        Ref$ObjectRef r9 = new Ref$ObjectRef();
        r9.element = new WeakReference(this);
        b r10 = new b(r9);
        v.r().e(com.yy.appbase.growth.l.p, new com.yy.appbase.growth.f(new com.yy.hiyo.coins.base.growth.a(0, r1), r10));
    }

    public static final /* synthetic */ void N(c r0) {
        r0.R();
    }

    private final void O(CoinOperationView r2) {
        J().A0(r2);
    }

    private final void P() {
        CoinOperationView r0 = this.n;
        if (r0 == null) goto L5;
        r0.removeAllViews();
    L5:
        J().v0();
    }

    private final void R() {
        if (J().getHeaderOperationViewContainer() != null) goto L5;
        return;
    L5:
        if (J().getHeaderOperationViewContainer().getChildCount() <= 0) goto L11;
        FrameLayout r0 = J().getHeaderOperationViewContainer();
        Intrinsics.checkNotNullExpressionValue(r0, "container.headerOperationViewContainer");
        View r1 = com.yy.weight.extensions.l.a(r0, 0);
        if ((r1 instanceof CoinOperationView) == false) goto L12;
        ((CoinOperationView) r1).t3();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Q((CoinActivityModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void D(AItemData r1) {
        S((CoinActivityModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        com.yy.hiyo.gamelist.home.adapter.b r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("mContentAdapter");
        r0 = null;
    L5:
        r0.e(this.i);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        com.yy.hiyo.gamelist.home.adapter.b r0 = this.j;
        if (r0 != null) goto L5;
        Intrinsics.x("mContentAdapter");
        r0 = null;
    L5:
        r0.l(this.i, r3);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        Q((CoinActivityModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void M(AModuleData r1) {
        S((CoinActivityModuleData) r1);
    }

    protected void Q(@NotNull CoinActivityModuleData r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.L(r8);
        this.o.clear();
        this.p.clear();
        List<AItemData> r0 = r8.itemList;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L20;
        Iterator<AItemData> r2 = r8.itemList.iterator();
    L12:
        if (r2.hasNext() == false) goto L20;
        AItemData r3 = r2.next();
        if ((r3 instanceof CommonGameCardItemData) == true) goto L15;
        if ((r3 instanceof CoinBannerItemData) == false) goto L12;
        List r4 = this.p;
    L16:
        r4.add(r3);
        goto L12
    L15:
        r4 = this.o;
    L20:
        GridLayoutManager r5 = this.k;
        if (r5 != null) goto L23;
        Intrinsics.x("mContentLayoutManager");
        r5 = null;
    L23:
        r5.s(r8.column);
        com.yy.hiyo.gamelist.home.adapter.module.grid.a r6 = this.l;
        if (r6 != null) goto L26;
        Intrinsics.x("mContentItemDecoration");
        r6 = null;
    L26:
        r6.d(r8.column);
        com.yy.hiyo.gamelist.home.adapter.b r9 = this.j;
        if (r9 != null) goto L29;
        Intrinsics.x("mContentAdapter");
        r9 = null;
    L29:
        r9.setData(this.o);
        if (this.p.size() <= 0) goto L40;
        com.yy.weight.extensions.k.Y(this.h);
        if (this.m != null) goto L34;
        Context r7 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.context");
        CoinHeaderView r10 = new CoinHeaderView(r7, null, 0, 6, null);
        this.h.addView(r10, new ViewGroup.LayoutParams(-1, -2));
        this.m = r10;
    L34:
        CoinHeaderView r11 = this.m;
        if (r11 == null) goto L38;
        r11.X3(this.p);
    L38:
        if (this.n != null) goto L51;
        Context r12 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.context");
        CoinOperationView r13 = new CoinOperationView(r12, null, 0, 6, null);
        O(r13);
        this.n = r13;
        return;
    L51:
        return;
    L40:
        com.yy.base.logger.m.l("CoinGuidePresenter", "coinHeader setGone", new Object[0]);
        this.h.removeAllViews();
        CoinHeaderView r14 = this.m;
        if (r14 == null) goto L43;
        r14.removeAllViews();
    L43:
        this.m = null;
        com.yy.weight.extensions.k.E(this.h);
        P();
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    protected void S(@NotNull CoinActivityModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.M(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* synthetic */ boolean b1(int r1) {
        return com.yy.hiyo.gamelist.home.adapter.module.d.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    @NotNull
    public RecyclerView getRecyclerView() {
        return this.i;
    }
}
