package com.hago.android.discover.modules.square.page;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import com.hago.android.discover.DiscoverTabScene;
import com.hago.android.discover.data.DiscoverModuleData;
import com.hago.android.discover.data.DiscoverRankListType;
import com.hago.android.discover.databinding.t;
import com.hago.android.discover.modules.game.DiscoverGameVH;
import com.hago.android.discover.o;
import com.hago.android.discover.q;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class GameMasterPage extends CommonStatusLayout implements e {

    @NotNull
    private final String a;

    @NotNull
    private final t b;

    @NotNull
    private final DiscoverModuleData c;

    @NotNull
    private final com.yy.base.event.kvo.list.a<com.hago.android.discover.data.d> d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;
    private long h;

    @NotNull
    private final DiscoverRankListType i;

    @NotNull
    private final GameMasterPage j;

    @NotNull
    private final String k;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public GameMasterPage(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.a = "GameMasterPage";
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        t r6 = t.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, PageMasterBinding::inflate)");
        this.b = r6;
        DiscoverModuleData r7 = ((q) ServiceManagerProxy.getService(q.class)).M();
        this.c = r7;
        com.yy.base.event.kvo.list.a<com.hago.android.discover.data.d> r8 = r7.getGameMasterList().datas;
        Intrinsics.checkNotNullExpressionValue(r8, "moduleData.gameMasterList.datas");
        this.d = r8;
        this.f = new me.drakeet.multitype.f();
        this.g = new com.yy.base.event.kvo.helper.a(this);
        setOnStatusClickListener(new com.hago.android.discover.modules.square.page.a(this));
        Ac();
        this.i = DiscoverRankListType.GAME;
        this.j = this;
        String r9 = x0.k(R.string.title_master_square_game);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.title_master_square_game)");
        this.k = r9;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r10 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r6 = t.b(r10, this);
        goto L7
    }

    private final void Ac() {
        this.b.c.T(new b(this));
        this.b.c.R(new c(this));
        this.b.c.L(true);
        this.b.c.K(false);
        this.b.c.J(true);
        this.b.b.setLayoutManager(new GridLayoutManager(getContext(), 2));
        this.b.b.addItemDecoration(new j());
        this.b.b.setAdapter(this.f);
        this.f.w(com.hago.android.discover.data.d.class, DiscoverGameVH.j.a(DiscoverTabScene.MASTER_SQUARE));
        uc();
    }

    private static final void Bc(GameMasterPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.i();
    }

    private static final void Cc(GameMasterPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h();
    }

    private final void Ec() {
        if (this.d.isEmpty() == true) goto L5;
        return;
    L5:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L7;
        showNoData(R.string.tips_master_square_no_data);
        return;
    L7:
        showNetworkError();
    }

    public static /* synthetic */ void gc(GameMasterPage r0, View r1) {
        mc(r0, r1);
    }

    public static /* synthetic */ void hc(GameMasterPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void jc(GameMasterPage r0) {
        wc(r0);
    }

    public static /* synthetic */ void lc(GameMasterPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        Cc(r0, r1);
    }

    private static final void mc(GameMasterPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
    }

    public static final /* synthetic */ t pc(GameMasterPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ void qc(GameMasterPage r0) {
        r0.Ec();
    }

    private final boolean uc() {
        return post(new d(this));
    }

    private static final void wc(GameMasterPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.xc();
        r2.f.y(r2.d);
        r2.g.d(r2.c.getGameMasterList());
    }

    private final void xc() {
        showLoading();
        ((q) ServiceManagerProxy.getService(q.class)).xi(new GameMasterPage$requestGameMasters$1(this), new GameMasterPage$requestGameMasters$2(this));
    }

    @Override // com.hago.android.discover.modules.square.page.e
    public /* bridge */ /* synthetic */ View getPage() {
        return getPage();
    }

    @Override // com.hago.android.discover.modules.square.page.e
    @NotNull
    public GameMasterPage getPage() {
        return this.j;
    }

    @Override // com.hago.android.discover.modules.square.page.e
    @NotNull
    public String getTitle() {
        return this.k;
    }

    @Override // com.hago.android.discover.modules.square.page.e
    @NotNull
    public DiscoverRankListType getType() {
        return this.i;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void h() {
        ((q) ServiceManagerProxy.getService(q.class)).M6(new GameMasterPage$onLoadMore$1(this), new GameMasterPage$onLoadMore$2(this));
    }

    public void i() {
        ((q) ServiceManagerProxy.getService(q.class)).xi(new GameMasterPage$onRefresh$1(this), new GameMasterPage$onRefresh$2(this));
    }

    @KvoMethodAnnotation(name = "datas", sourceClass = KvoPageList.class)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void onGameMasterListUpdate(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        KvoListHelper.a r0 = KvoListHelper.a(r3);
        KvoListHelper.KvoListChangeType r4 = KvoListHelper.b(r3);
        int r5 = a.a[r4.ordinal()];
        if (r5 != 1) goto L8;
        this.f.notifyDataSetChanged();
        return;
    L8:
        if (r5 == 2) goto L10;
        com.yy.base.logger.m.d(this.a, "error notify type.", new Object[0]);
        return;
    L10:
        this.f.notifyItemRangeInserted(r0.a, r0.b);
    }

    @KvoMethodAnnotation(name = "hasMore", sourceClass = KvoPageList.class)
    public final void onHasMoreGameMasterUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.caseNewValue(false)");
        boolean r4 = ((Boolean) r3).booleanValue();
        this.b.c.K(r4);
    }

    @Override // com.hago.android.discover.modules.square.page.e
    public void onHide() {
        o.a.m(1, System.currentTimeMillis() - this.h);
        this.h = 0;
    }

    @Override // com.hago.android.discover.modules.square.page.e
    public void onShow() {
        this.h = System.currentTimeMillis();
    }
}
