package com.yy.hiyo.gamelist.home.adapter.module.grid;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.topgame.TopGameData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.d;
import com.yy.hiyo.gamelist.home.adapter.module.e;
import com.yy.hiyo.gamelist.statistics.g;
import com.yy.weight.extensions.k;
import com.yy.weight.recyclerview.FocusTouchRecyclerView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.gamelist.home.adapter.module.b<GridModuleItemData> implements e {

    @NotNull
    private static final b l = null;

    @NotNull
    private final RecyclerView g;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.b h;

    @NotNull
    private final GridLayoutManager i;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.module.grid.a j;

    @Nullable
    private View k;

    public static final class a extends GridLayoutManager.b {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r4) {
            GridModuleItemData r0 = (GridModuleItemData) this.a.w();
            AItemData r1 = null;
            if (r0 == null) goto L5;
            List<AItemData> r2 = r0.itemList;
        L6:
            if (r2 == null) goto L11;
            if (r0.itemList.size() <= r4) goto L11;
            r1 = r0.itemList.get(r4);
        L11:
            if ((r1 instanceof TopGameData) == false) goto L15;
            if (r0 != null) goto L14;
            return 1;
        L14:
            return r0.column;
        L15:
            return 1;
        L5:
            r2 = null;
            goto L6
        }
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new b(null);
    }

    public c(@NotNull ModuleContainer r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4);
        FocusTouchRecyclerView r0 = new FocusTouchRecyclerView(r4.getContext(), "GridModuleViewHolder");
        this.g = r0;
        r0.setNestedScrollingEnabled(false);
        r4.setModuleContentView(r0);
        com.yy.hiyo.gamelist.home.adapter.b r1 = new com.yy.hiyo.gamelist.home.adapter.b(r0);
        this.h = r1;
        r0.setAdapter(r1);
        GridLayoutManager r2 = new GridLayoutManager(r4.getContext(), 3);
        this.i = r2;
        r2.t(new a(this));
        r2.setInitialPrefetchItemCount(6);
        com.yy.hiyo.gamelist.home.adapter.module.grid.a r5 = new com.yy.hiyo.gamelist.home.adapter.module.grid.a();
        this.j = r5;
        r0.addItemDecoration(r5);
        r0.setLayoutManager(r2);
        r0.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(true));
        r0.addOnScrollListener(new g(r0));
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        N((GridModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void D(AItemData r1) {
        O((GridModuleItemData) r1);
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
        N((GridModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void M(AModuleData r1) {
        O((GridModuleItemData) r1);
    }

    protected void N(@NotNull GridModuleItemData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.L(r5);
        if (r5.column <= 0) goto L5;
    L7:
        int r0 = r5.column;
        if (r0 <= 0) goto L10;
        this.i.s(r0);
        this.j.d(r5.column);
    L10:
        this.h.setData(r5.itemList);
        if (r5.hasBottomMore == true) goto L13;
        return;
    L13:
        if (this.k != null) goto L15;
        this.k = this.itemView.findViewById(R.id.more_icon);
    L15:
        View r6 = this.k;
        if (r6 == null) goto L20;
        k.E(r6);
        return;
    L20:
        return;
    L5:
        if (l.E() == false) goto L7;
        m.e("FTHomePageGridModuleViewHolder", new RuntimeException("column <= 0: " + r5.title + ", " + r5.tabId));
        goto L7
    }

    protected void O(@NotNull GridModuleItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        N(r2);
        super.M(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* synthetic */ boolean b1(int r1) {
        return d.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    @NotNull
    public RecyclerView getRecyclerView() {
        return this.g;
    }
}
