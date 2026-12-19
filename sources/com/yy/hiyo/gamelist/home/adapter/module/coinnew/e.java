package com.yy.hiyo.gamelist.home.adapter.module.coinnew;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.growth.l;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.data.parse.CoinHorizonModuleData;
import com.yy.hiyo.gamelist.home.ui.j;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends com.yy.hiyo.gamelist.home.adapter.module.b<CoinHorizonModuleData> {

    @NotNull
    private final RecyclerView g;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.b h;

    @NotNull
    private final GridLayoutManager i;

    @NotNull
    private final YYPlaceHolderView j;

    @Nullable
    private CoinBottomView k;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r6, @NotNull View r7, @NotNull RecyclerView r8, @NotNull RecyclerView.x r9) {
            Intrinsics.checkNotNullParameter(r6, "outRect");
            Intrinsics.checkNotNullParameter(r7, "view");
            Intrinsics.checkNotNullParameter(r8, "parent");
            Intrinsics.checkNotNullParameter(r9, "state");
            super.getItemOffsets(r6, r7, r8, r9);
            int r10 = e.O(this.a).o().getSpanGroupIndex(e.P(this.a).getChildAdapterPosition(r7), e.O(this.a).k());
            int r11 = e.N(this.a).getData().size();
            if (r10 >= 0) goto L6;
            return;
        L6:
            if (r10 != 0) goto L8;
            int r1 = 15;
        L9:
            r6.left = CommonExtensionsKt.d(r1).intValue();
            if (r10 != (((int) Math.ceil(((double) r11) / ((double) e.O(this.a).k()))) - 1)) goto L13;
            r6.right = CommonExtensionsKt.d(15).intValue();
        L13:
            if (e0.i() == false) goto L15;
            int r12 = r6.left;
            r6.left = r6.right;
            r6.right = r12;
        L15:
            r6.bottom = CommonExtensionsKt.d(10).intValue();
            return;
        L8:
            r1 = 10;
            goto L9
        }
    }

    public e(@NotNull ModuleContainer r6) {
        Intrinsics.checkNotNullParameter(r6, "itemView");
        super(r6);
        GridLayoutManager r0 = new GridLayoutManager(r6.getContext(), 2, 0, false);
        this.i = r0;
        View r1 = X2CUtils.inflate(r6.getContext(), R.layout.home_module_coin, (ViewGroup) r6.findViewById(R.id.module_content), false);
        r6.setModuleContentView(r1);
        View r7 = r1.findViewById(R.id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(r7, "contentView.findViewById(R.id.recyclerView)");
        RecyclerView r8 = (RecyclerView) r7;
        this.g = r8;
        new j().a(r8);
        com.yy.hiyo.gamelist.home.adapter.b r2 = new com.yy.hiyo.gamelist.home.adapter.b(r8);
        this.h = r2;
        r8.setNestedScrollingEnabled(false);
        r8.setAdapter(r2);
        r8.setLayoutManager(r0);
        r8.addItemDecoration(new a(this));
        r8.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(true));
        View r9 = r1.findViewById(R.id.footerHolder);
        Intrinsics.checkNotNullExpressionValue(r9, "contentView.findViewById(R.id.footerHolder)");
        this.j = (YYPlaceHolderView) r9;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.b N(e r0) {
        return r0.h;
    }

    public static final /* synthetic */ GridLayoutManager O(e r0) {
        return r0.i;
    }

    public static final /* synthetic */ RecyclerView P(e r0) {
        return r0.g;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Q((CoinHorizonModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void D(AItemData r1) {
        R((CoinHorizonModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.h.e(this.g);
        CoinBottomView r0 = this.k;
        if (r0 == null) goto L6;
        r0.M();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        this.h.l(this.g, r3);
        CoinBottomView r4 = this.k;
        if (r4 == null) goto L6;
        r4.L3();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        Q((CoinHorizonModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void M(AModuleData r1) {
        R((CoinHorizonModuleData) r1);
    }

    protected void Q(@NotNull CoinHorizonModuleData r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        r9.getContentMargin().a();
        super.L(r9);
        this.i.s(r9.getRow());
        com.yy.hiyo.gamelist.home.adapter.b r0 = this.h;
        List<AItemData> r1 = r9.itemList;
        if (r1 != null) goto L5;
        r1 = r.m();
    L5:
        r0.setData(r1);
        List<CarouselData> r2 = r9.getCarouselDataList();
        if (r2 != null) goto L8;
    L11:
        boolean r3 = true;
    L12:
        if (r3 == true) goto L20;
        if (this.k != null) goto L16;
        Context r4 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.context");
        CoinBottomView r5 = new CoinBottomView(r4, null, 0, 6, null);
        this.j.c(r5);
        r5.setLayoutParams(new LinearLayout.LayoutParams(-1, w0.d(50.0f)));
        this.k = r5;
    L16:
        CoinBottomView r6 = this.k;
        if (r6 == null) goto L20;
        r6.setData(r9.getCarouselDataList());
    L20:
        if (this.k == null) goto L23;
        v r10 = v.r();
        int r7 = l.p;
        View r8 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r8, "itemView");
        r10.e(r7, new com.yy.appbase.growth.f(new com.yy.hiyo.coins.base.growth.a(0, r8), null, 2, null));
        return;
    L23:
        return;
    L8:
        if (r2.isEmpty() == true) goto L11;
        r3 = false;
        goto L12
    }

    protected void R(@NotNull CoinHorizonModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.M(r2);
        Q(r2);
    }
}
