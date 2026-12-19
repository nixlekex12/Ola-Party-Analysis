package com.yy.hiyo.gamelist.home.adapter.module.horizon;

import android.content.Context;
import android.graphics.Rect;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.e0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends com.yy.hiyo.gamelist.home.adapter.module.b<GridHorizonWithMoreModuleData> implements com.yy.hiyo.gamelist.home.adapter.module.e {

    @NotNull
    private final StickyMoreLayouts g;

    @NotNull
    private final YYRecyclerView h;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.b i;

    @NotNull
    private final GridLayoutManager j;
    private boolean k;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if (e0.f() == false) goto L5;
            r2.left = CommonExtensionsKt.d(15).intValue();
        L6:
            r2.bottom = CommonExtensionsKt.d(10).intValue();
            return;
        L5:
            r2.right = CommonExtensionsKt.d(15).intValue();
            goto L6
        }
    }

    public static final class b extends GridLayoutManager.b {
        final /* synthetic */ e a;
        final /* synthetic */ GridHorizonWithMoreModuleData b;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[GridItemSpan.values().length];
                r0[GridItemSpan.NORMAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
            L9:
                r0[GridItemSpan.OVERSPREAD.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
            L5:
                a = r0;
            }
        }

        b(e r1, GridHorizonWithMoreModuleData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r3) {
            List<? super com.yy.hiyo.gamelist.base.bean.d> r0 = e.O(this.a).getData();
            if (r0 == null) goto L16;
            Object r4 = r.k0(r0, r3);
            if (r4 != null) goto L8;
            return 1;
        L8:
            if ((r4 instanceof GridItemData) == false) goto L17;
            GridItemSpan r5 = ((GridItemData) r4).getGridItemSpan();
            int r6 = a.a[r5.ordinal()];
            if (r6 != 1) goto L12;
            return 1;
        L12:
            if (r6 != 2) goto L15;
            return this.b.getRow();
        L15:
            throw new NoWhenBranchMatchedException();
        L17:
            return 1;
        L16:
            return 1;
        }
    }

    public e(@NotNull final ModuleContainer r9) {
        Intrinsics.checkNotNullParameter(r9, "itemView");
        super(r9);
        StickyMoreLayouts r0 = new StickyMoreLayouts(r9.getContext());
        this.g = r0;
        Context r2 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.context");
        YYRecyclerView r1 = new YYRecyclerView(r2, "GridHorizonViewWithMoreHolder");
        this.h = r1;
        com.yy.hiyo.gamelist.home.adapter.b r3 = new com.yy.hiyo.gamelist.home.adapter.b(r1);
        this.i = r3;
        GridLayoutManager r4 = new GridLayoutManager(r9.getContext(), 3, 0, false);
        this.j = r4;
        new g().b(r1);
        r1.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 0.0f));
        r1.setAdapter(r3);
        r1.setLayoutManager(r4);
        r1.setItemAnimator(null);
        r1.addItemDecoration(new a());
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        r0.addView(r1);
        r0.setOnMoreTriggerListener(new d(this, r9));
        r9.setModuleContentView(r0);
    }

    public static /* synthetic */ void N(e r0, ModuleContainer r1) {
        S(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.b O(e r0) {
        return r0.i;
    }

    private final void P(GridHorizonWithMoreModuleData r4) {
        GridLayoutManager r0 = this.j;
        r0.s(r4.getRow());
        r0.t(new b(this, r4));
        m.l("GridHorizonViewWithMore", r4.itemList.toString(), new Object[0]);
        com.yy.hiyo.gamelist.home.adapter.b r1 = this.i;
        List<AItemData> r2 = r4.itemList;
        if (r2 != null) goto L5;
        r2 = r.m();
    L5:
        r1.setData(r2);
        Q(r4.getEnableMoreOverDrag());
    }

    private final void Q(boolean r2) {
        if (r2 != this.k) goto L5;
        return;
    L5:
        this.h.setNestedScrollingEnabled(r2);
        this.k = r2;
    }

    private static final void S(e r2, ModuleContainer r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$itemView");
        r2.C(r2.w());
        Object r4 = r3.getContext().getSystemService("vibrator");     // Catch: Exception -> L5
        Intrinsics.f(r4, "null cannot be cast to non-null type android.os.Vibrator");     // Catch: Exception -> L5
        ((Vibrator) r4).vibrate(100);     // Catch: Exception -> L5
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        T((GridHorizonWithMoreModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void D(AItemData r1) {
        U((GridHorizonWithMoreModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.i.e(this.h);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        this.i.l(this.h, r3);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        T((GridHorizonWithMoreModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void M(AModuleData r1) {
        U((GridHorizonWithMoreModuleData) r1);
    }

    @NotNull
    public YYRecyclerView R() {
        return this.h;
    }

    protected void T(@NotNull GridHorizonWithMoreModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.L(r2);
        P(r2);
    }

    protected void U(@NotNull GridHorizonWithMoreModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.M(r2);
        P(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* synthetic */ boolean b1(int r1) {
        return com.yy.hiyo.gamelist.home.adapter.module.d.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* bridge */ /* synthetic */ RecyclerView getRecyclerView() {
        return R();
    }
}
