package com.yy.hiyo.gamelist.home.adapter.module.horizon;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.e0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.room.ChannelSpecialDataCenter;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.ui.j;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.gamelist.home.adapter.module.b<GridHorizonModuleData> implements com.yy.hiyo.gamelist.home.adapter.module.e {

    @NotNull
    private final YYRecyclerView g;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.b h;

    @NotNull
    private final GridLayoutManager i;

    public static final class a extends RecyclerView.l {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r5, @NotNull View r6, @NotNull RecyclerView r7, @NotNull RecyclerView.x r8) {
            Intrinsics.checkNotNullParameter(r5, "outRect");
            Intrinsics.checkNotNullParameter(r6, "view");
            Intrinsics.checkNotNullParameter(r7, "parent");
            Intrinsics.checkNotNullParameter(r8, "state");
            super.getItemOffsets(r5, r6, r7, r8);
            int r9 = c.O(this.a).o().getSpanGroupIndex(c.P(this.a).getChildAdapterPosition(r6), c.O(this.a).k());
            int r10 = c.N(this.a).getData().size();
            if (r9 >= 0) goto L5;
            return;
        L5:
            r5.top = 0;
            int r0 = AModuleData.DP_10;
            r5.bottom = r0;
            if (r9 != 0) goto L8;
            r0 = AModuleData.DP_15;
        L8:
            r5.left = r0;
            if (r9 != (((int) Math.ceil(((double) r10) / ((double) c.O(this.a).k()))) - 1)) goto L11;
            r5.right = AModuleData.DP_15;
        L13:
            if (e0.i() == false) goto L16;
            int r11 = r5.left;
            r5.left = r5.right;
            r5.right = r11;
            return;
        L16:
            return;
        L11:
            r5.right = 0;
            goto L13
        }
    }

    public static final class b extends RecyclerView.q {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r3 != 0) goto L6;
            ChannelSpecialDataCenter.j.e(r2);
            return;
        }
    }

    public c(@NotNull ModuleContainer r6) {
        Intrinsics.checkNotNullParameter(r6, "itemView");
        super(r6);
        Context r1 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.context");
        YYRecyclerView r0 = new YYRecyclerView(r1, "GridHorizonViewHolder");
        this.g = r0;
        GridLayoutManager r2 = new GridLayoutManager(r6.getContext(), 2, 0, false);
        this.i = r2;
        com.yy.hiyo.gamelist.home.adapter.b r3 = new com.yy.hiyo.gamelist.home.adapter.b(r0);
        this.h = r3;
        new j().a(r0);
        r0.setAdapter(r3);
        r0.setLayoutManager(r2);
        r0.setItemAnimator(null);
        r0.setClipChildren(false);
        r0.setClipToPadding(false);
        r0.addItemDecoration(new a(this));
        r0.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(true));
        r0.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.g(r0));
        r0.addOnScrollListener(new b());
        r6.setModuleContentView(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.home.adapter.b N(c r0) {
        return r0.h;
    }

    public static final /* synthetic */ GridLayoutManager O(c r0) {
        return r0.i;
    }

    public static final /* synthetic */ YYRecyclerView P(c r0) {
        return r0.g;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        R((GridHorizonModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void D(AItemData r1) {
        S((GridHorizonModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.h.e(this.g);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        this.h.l(this.g, r3);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        R((GridHorizonModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void M(AModuleData r1) {
        S((GridHorizonModuleData) r1);
    }

    @NotNull
    public YYRecyclerView Q() {
        return this.g;
    }

    protected void R(@NotNull GridHorizonModuleData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.L(r3);
        this.i.s(r3.getRow());
        com.yy.hiyo.gamelist.home.adapter.b r0 = this.h;
        List<AItemData> r4 = r3.itemList;
        if (r4 != null) goto L5;
        r4 = r.m();
    L5:
        r0.setData(r4);
    }

    protected void S(@NotNull GridHorizonModuleData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.M(r2);
        this.h.setData(r2.itemList);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* synthetic */ boolean b1(int r1) {
        return com.yy.hiyo.gamelist.home.adapter.module.d.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* bridge */ /* synthetic */ RecyclerView getRecyclerView() {
        return Q();
    }
}
